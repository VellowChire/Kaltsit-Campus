package anet.channel;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.widget.Toast;
import anet.channel.Config;
import anet.channel.entity.ENV;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.util.ALog;
import anet.channel.util.Utils;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.taobao.adaemon.LocalProcessMonitor;
import com.taobao.android.autosize.TBDeviceUtils;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.launcher.common.LauncherParam;
import com.taobao.android.launcher.common.LauncherRuntime;
import com.taobao.android.launcher.statistics.common.SimpleContext;
import com.taobao.monitor.adapter.TBAPMAdapterProperty;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class GlobalAppRuntimeInfo {
    public static String appVersion = null;
    public static String appkey = null;
    public static Context context = null;
    public static volatile long initTime = 0;
    public static volatile String launchTime = null;
    public static long simpleIndex = -2147483648L;
    public static String ttid;
    public static String userId;
    public static String utdid;
    public static ENV env = ENV.ONLINE;
    public static String targetProcess = "";
    public static String currentProcess = "";
    public static volatile boolean isBackground = true;
    public static volatile int globalNetworkQuality = 2;

    /* JADX INFO: renamed from: sp */
    public static SharedPreferences f122sp = null;
    public static volatile CopyOnWriteArrayList<String> bucketInfos = null;
    public static long networkStatusChangedTime = 0;
    public static long statusChangedTime = -1;
    public static Map<String, Integer> requestIndexMap = null;
    public static Map<String, Integer> sessionIndexMap = null;
    public static AtomicBoolean isThreadCountInited = new AtomicBoolean();
    public static HashMap<String, Object> launcherParam = null;
    public static AtomicBoolean toastStatus = new AtomicBoolean(false);
    public static Handler uiHandler = new Handler(Looper.getMainLooper());
    public static volatile int notPhoneFlag = -1;
    public static String amdcInfo = "";

    public enum NetworkChangeRequestStatus {
        NONE,
        YES_SUCCESS,
        YES_FAIL,
        NO
    }

    public static void setNetworkStatusChangedTime(long j) {
        networkStatusChangedTime = j;
    }

    public static synchronized void setStatusChangedTime(long j) {
        statusChangedTime = j;
    }

    public static synchronized boolean isStatusChangedRequest(String str) {
        if (statusChangedTime > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - statusChangedTime;
            if (jCurrentTimeMillis <= AwcnConfig.getVpnFastDegradTime()) {
                ALog.m356e("awcn.GlobalAppRuntimeInfo", "[ap] isStatusChangedRequest, time=" + jCurrentTimeMillis, str, new Object[0]);
                return true;
            }
        }
        return false;
    }

    public static long getNetworkStatusChangedTime() {
        return networkStatusChangedTime;
    }

    public static void setContext(Context context2) {
        HashMap<String, Object> basicParams;
        context = context2;
        if (context2 != null) {
            if (TextUtils.isEmpty(currentProcess) && (basicParams = getBasicParams()) != null && !basicParams.isEmpty()) {
                String str = (String) basicParams.get("process");
                if (!TextUtils.isEmpty(str)) {
                    ALog.m356e("awcn.GlobalAppRuntimeInfo", "[Launcher] setContext, currentProcess=" + str, null, new Object[0]);
                    currentProcess = str;
                }
            }
            if (TextUtils.isEmpty(currentProcess)) {
                currentProcess = Utils.getProcessNameNormal(context2);
                ALog.m356e("awcn.GlobalAppRuntimeInfo", "[Launcher] setContext, getProcessName=" + currentProcess, null, new Object[0]);
            }
            if (TextUtils.isEmpty(targetProcess)) {
                targetProcess = Utils.getMainProcessName(context2);
            }
            if (f122sp == null) {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context2);
                f122sp = defaultSharedPreferences;
                userId = defaultSharedPreferences.getString("UserId", null);
            }
            ALog.m356e("awcn.GlobalAppRuntimeInfo", "", null, "CurrentProcess", currentProcess, "TargetProcess", targetProcess);
        }
    }

    public static Context getContext() {
        return context;
    }

    public static boolean isTargetProcess() {
        if (TextUtils.isEmpty(targetProcess) || TextUtils.isEmpty(currentProcess)) {
            return true;
        }
        return targetProcess.equalsIgnoreCase(currentProcess);
    }

    public static boolean isChannelProcess(Context context2) {
        if (TextUtils.isEmpty(currentProcess)) {
            currentProcess = Utils.getProcessNameNormal(context2);
        }
        return "com.taobao.taobao:channel".equalsIgnoreCase(currentProcess);
    }

    public static boolean isChannelProcess() {
        Context context2;
        if (TextUtils.isEmpty(currentProcess) && (context2 = context) != null) {
            currentProcess = Utils.getProcessNameNormal(context2);
        }
        return "com.taobao.taobao:channel".equalsIgnoreCase(currentProcess);
    }

    public static boolean isLightMainProcess() {
        try {
            if (simpleIndex <= -2147483648L) {
                simpleIndex = SimpleContext.getIndex(SimpleContext.obtain());
                ALog.m356e("awcn.GlobalAppRuntimeInfo", "[Launcher] simpleIndex =" + simpleIndex, null, new Object[0]);
            }
            if (simpleIndex == -2) {
                return !LocalProcessMonitor.isLaunched();
            }
            return false;
        } catch (Throwable th) {
            ALog.m356e("awcn.GlobalAppRuntimeInfo", "[Launcher] get isLightMainProcess fail, error=" + th.toString(), null, new Object[0]);
            return false;
        }
    }

    public static String getCurrentProcess() {
        return currentProcess;
    }

    public static void setCurrentProcess(String str) {
        currentProcess = str;
    }

    public static void setAppkey(String str) {
        ALog.m356e("awcn.GlobalAppRuntimeInfo", "[isAllowLightAmdcRequest] key = " + str, null, new Object[0]);
        appkey = str;
    }

    public static String getAppkey() {
        return appkey;
    }

    public static void setEnv(ENV env2) {
        env = env2;
    }

    public static ENV getEnv() {
        return env;
    }

    public static HashMap<String, Object> getBasicParams() {
        try {
            HashMap<String, Object> map = launcherParam;
            if (map == null || map.isEmpty()) {
                launcherParam = LauncherParam.getParams();
                ALog.m356e("awcn.GlobalAppRuntimeInfo", "[Launcher] TaobaoNetworkAdapter getBasicParams!!!", null, new Object[0]);
            }
        } catch (Throwable th) {
            ALog.m356e("awcn.GlobalAppRuntimeInfo", "[Launcher] getBasicParams fail, error=" + th.toString(), null, new Object[0]);
        }
        return launcherParam;
    }

    public static Application getApplication() {
        try {
            return LauncherRuntime.sApplication;
        } catch (Throwable th) {
            ALog.m356e("awcn.GlobalAppRuntimeInfo", "[Launcher] getApplication fail, error=" + th.toString(), null, new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public static boolean isNotPhone() {
        boolean z = true;
        ?? r5 = 0;
        if (notPhoneFlag != -1) {
            ALog.m356e("awcn.GlobalAppRuntimeInfo", "isNotPhone, notPhoneFlag=" + notPhoneFlag, null, new Object[0]);
            return notPhoneFlag == 1;
        }
        try {
            if (!TBDeviceUtils.isTablet(getContext())) {
                if (!TBDeviceUtils.isFoldDevice(getContext())) {
                    z = false;
                }
            }
            r5 = z;
        } catch (Throwable th) {
            ALog.m356e("awcn.GlobalAppRuntimeInfo", "isNotPhone error " + th.toString(), null, new Object[0]);
        }
        notPhoneFlag = r5;
        ALog.m356e("awcn.GlobalAppRuntimeInfo", "isNotPhone, notPhone=" + ((boolean) r5), null, "notPhoneFlag", Integer.valueOf(notPhoneFlag));
        return r5;
    }

    public static synchronized void setAmdcInfo(String str) {
        amdcInfo = str;
    }

    public static synchronized String getAmdcInfo() {
        return amdcInfo;
    }

    public static void onProperty(String str, Object obj) {
        try {
            TBAPMAdapterProperty.onProperty(str, obj);
        } catch (Throwable th) {
            ALog.m356e("awcn.GlobalAppRuntimeInfo", "onProperty error " + th.toString(), null, new Object[0]);
        }
    }

    public static void setTtid(String str) {
        ttid = str;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iIndexOf = str.indexOf(DinamicConstant.DINAMIC_PREFIX_AT);
            String strSubstring = null;
            String strSubstring2 = iIndexOf != -1 ? str.substring(0, iIndexOf) : null;
            String strSubstring3 = str.substring(iIndexOf + 1);
            int iLastIndexOf = strSubstring3.lastIndexOf("_");
            if (iLastIndexOf != -1) {
                String strSubstring4 = strSubstring3.substring(0, iLastIndexOf);
                strSubstring = strSubstring3.substring(iLastIndexOf + 1);
                strSubstring3 = strSubstring4;
            }
            appVersion = strSubstring;
            AmdcRuntimeInfo.setAppInfo(strSubstring3, strSubstring, strSubstring2);
        } catch (Exception unused) {
        }
    }

    public static String getTtid() {
        return ttid;
    }

    public static void setUserId(String str) {
        String str2 = userId;
        if (str2 == null || !str2.equals(str)) {
            userId = str;
            StrategyCenter.getInstance().forceRefreshStrategy(DispatchConstants.getAmdcServerDomain());
            SharedPreferences sharedPreferences = f122sp;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("UserId", str).apply();
            }
        }
    }

    public static String getUserId() {
        return userId;
    }

    public static void setUtdid(String str) {
        String str2 = utdid;
        if (str2 == null || !str2.equals(str)) {
            utdid = str;
        }
    }

    public static String getUtdid() {
        Context context2;
        if (utdid == null && (context2 = context) != null) {
            utdid = Utils.getDeviceId(context2);
        }
        return utdid;
    }

    public static void setBackground(boolean z) {
        isBackground = z;
    }

    public static boolean isAppBackground() {
        if (context == null) {
            return true;
        }
        return isBackground;
    }

    public static int getGlobalNetworkQuality() {
        return globalNetworkQuality;
    }

    public static int setGlobalNetworkQuality(int i) {
        globalNetworkQuality = i;
        return i;
    }

    public static CopyOnWriteArrayList<String> getBucketInfo() {
        return bucketInfos;
    }

    public static void setLaunchTime() {
        launchTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    public static String getLaunchTime() {
        return launchTime;
    }

    @Deprecated
    public static void setInitTime(long j) {
        initTime = j;
    }

    @Deprecated
    public static long getInitTime() {
        return initTime;
    }

    public static String getAppVersion() {
        return appVersion;
    }

    public static boolean is32Bit() {
        try {
            return !Process.is64Bit();
        } catch (Exception e) {
            ALog.m356e("awcn.GlobalAppRuntimeInfo", "[is32Bit] bitRet=false, error=" + e.toString(), null, new Object[0]);
            return false;
        }
    }

    public static SessionCenter getSessionCenter() {
        String appkey2 = getAppkey();
        if (TextUtils.isEmpty(appkey2)) {
            return SessionCenter.getInstance();
        }
        ENV env2 = getEnv();
        Config config = Config.getConfig(appkey2, env2);
        if (config == null) {
            config = new Config.Builder().setAppkey(appkey2).setEnv(env2).build();
        }
        return SessionCenter.getInstance(config);
    }

    public static synchronized void setRequestIndex(String str) {
        try {
            if (AwcnConfig.isMultiConnectOpened() && AwcnConfig.isHostInMultiConnectWhiteList(str)) {
                if (requestIndexMap == null) {
                    requestIndexMap = new HashMap();
                }
                if (requestIndexMap.containsKey(str)) {
                    Map<String, Integer> map = requestIndexMap;
                    map.put(str, Integer.valueOf(map.get(str).intValue() ^ 1));
                } else {
                    requestIndexMap.put(str, 0);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static int getRequestIndex(String str) {
        Map<String, Integer> map = requestIndexMap;
        if (map == null || map.isEmpty()) {
            return 0;
        }
        if (str == null || requestIndexMap.containsKey(str)) {
            return requestIndexMap.get(str).intValue();
        }
        return 0;
    }

    public static synchronized void updateSessionIndex(String str, String str2) {
        try {
            if (sessionIndexMap == null) {
                sessionIndexMap = new HashMap();
            }
            if (sessionIndexMap.containsKey(str2)) {
                Map<String, Integer> map = sessionIndexMap;
                map.put(str2, Integer.valueOf(map.get(str2).intValue() + 1));
            } else {
                sessionIndexMap.put(str2, 0);
            }
            ALog.m356e("awcn.GlobalAppRuntimeInfo", "[multiConnect] updateConnectIndex", str, "Host", str2, "sessionIndexMap", sessionIndexMap.get(str2));
        } catch (Throwable th) {
            throw th;
        }
    }

    public static int getSessionIndex(String str) {
        Map<String, Integer> map = sessionIndexMap;
        if (map == null || map.isEmpty()) {
            return 0;
        }
        if (str == null || sessionIndexMap.containsKey(str)) {
            return sessionIndexMap.get(str).intValue();
        }
        return 0;
    }

    public static void showUserToast() {
        Context context2;
        if (!toastStatus.compareAndSet(false, true) || (context2 = getContext()) == null) {
            return;
        }
        final SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context2);
        if (System.currentTimeMillis() - defaultSharedPreferences.getLong("network_toast_tire_time", 0L) > ((long) AwcnConfig.getMultiPathToastTireTime()) * C12930bg.f54279s) {
            uiHandler.post(new Runnable() { // from class: anet.channel.GlobalAppRuntimeInfo.1
                @Override // java.lang.Runnable
                public void run() {
                    String multiPathUserToastText = AwcnConfig.getMultiPathUserToastText();
                    Context context3 = GlobalAppRuntimeInfo.getContext();
                    if (TextUtils.isEmpty(multiPathUserToastText)) {
                        multiPathUserToastText = "使用移动数据改善浏览体验，可在设置-通用里关闭";
                    }
                    Toast.makeText(context3, multiPathUserToastText, 0).show();
                    defaultSharedPreferences.edit().putLong("network_toast_tire_time", System.currentTimeMillis()).apply();
                }
            });
        }
    }
}
