package anetwork.channel.http;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import anet.channel.AwcnConfig;
import anet.channel.DetectorCenter;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.SessionCenter;
import anet.channel.detect.NetworkDetector;
import anet.channel.entity.ENV;
import anet.channel.session.dns.NavigationHelper;
import anet.channel.status.HandoverSignalMonitor;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.StrategyTemplate;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.GlobalAppListener;
import anet.channel.util.Utils;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.cookie.CookieManager;
import anetwork.channel.monitor.Monitor;
import anetwork.channel.monitor.WifiFgDetector;
import anetwork.channel.unified.QosTaskQueue;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;

/* JADX INFO: loaded from: classes.dex */
public class NetworkSdkSetting implements Serializable {
    private static final String TAG = "anet.NetworkSdkSetting";
    private static Context context;
    public static ENV CURRENT_ENV = ENV.ONLINE;
    private static AtomicBoolean isInit = new AtomicBoolean(false);
    private static AtomicBoolean isInitAsync = new AtomicBoolean(false);
    private static HashMap<String, Object> initParams = null;
    private static final Object sLock = new Object();

    @GuardedBy("sLock")
    private static boolean sInitialized = false;

    public static void init(final Context context2) {
        if (context2 == null) {
            return;
        }
        try {
            if (isInit.compareAndSet(false, true)) {
                ALog.m356e(TAG, "[Launcher] NetworkSdkSetting init start!!!", null, new Object[0]);
                context = context2;
                GlobalAppRuntimeInfo.setLaunchTime();
                GlobalAppRuntimeInfo.setInitTime(System.currentTimeMillis());
                GlobalAppRuntimeInfo.setContext(context2);
                AwcnConfig.init(context2);
                StrategyTemplate.getInstance().loadStrategyInit();
                initTaobaoAdapter();
                if (AwcnConfig.isLaunchOptEnable()) {
                    ALog.m356e(TAG, "[Launcher] NetworkSdkSetting init CookieManager start [1] !!! ", null, "isTbNextLaunch", Boolean.valueOf(AwcnConfig.isTbNextLaunch()), "isLaunchOptV2Opened", Boolean.valueOf(AwcnConfig.isLaunchOptV2Opened()));
                    if (!AwcnConfig.isNotAllowCookieOpened() && !AwcnConfig.isTbNextLaunch()) {
                        CookieManager.setup(context2);
                    }
                    initAsync(context2);
                } else {
                    if (!AwcnConfig.isLaunchOptOpened()) {
                        initAsync(context2);
                    }
                    if (NetworkConfigCenter.isInitConfigAsync()) {
                        ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anetwork.channel.http.NetworkSdkSetting.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Monitor.init();
                                ALog.m356e(NetworkSdkSetting.TAG, "[Launcher] NetworkSdkSetting init CookieManager start [2] !!!", null, "isTbNextLaunch", Boolean.valueOf(AwcnConfig.isTbNextLaunch()), "isLaunchOptV2Opened", Boolean.valueOf(AwcnConfig.isLaunchOptV2Opened()));
                                if (!AwcnConfig.isNotAllowCookieOpened() && !AwcnConfig.isTbNextLaunch()) {
                                    CookieManager.setup(context2);
                                }
                                DetectorCenter.init();
                                NetworkSdkSetting.initAsync(context2);
                            }
                        });
                    } else {
                        Monitor.init();
                        ALog.m356e(TAG, "[Launcher] NetworkSdkSetting init CookieManager start [3] !!!", null, "isTbNextLaunch", Boolean.valueOf(AwcnConfig.isTbNextLaunch()), "isLaunchOptV2Opened", Boolean.valueOf(AwcnConfig.isLaunchOptV2Opened()));
                        if (!AwcnConfig.isNotAllowCookieOpened() && !AwcnConfig.isTbNextLaunch()) {
                            CookieManager.setup(context2);
                        }
                        DetectorCenter.init();
                        initAsync(context2);
                    }
                }
                SessionCenter.init(context2);
                ALog.m356e(TAG, "[Launcher] NetworkSdkSetting init end!!!", null, new Object[0]);
            }
        } catch (Throwable th) {
            ALog.m355e(TAG, "[Launcher] NetworkSdkSetting initial failed!", null, th, new Object[0]);
        }
    }

    public static void initAsync(final Context context2) {
        if (isInitAsync.compareAndSet(false, true)) {
            ALog.m356e(TAG, "[Launcher] NetworkSdkSetting initAsync start!!!", null, new Object[0]);
            NetworkConfigCenter.init();
            AwcnConfig.initAsync(context2);
            initTaobaoAdapterAsync();
            ThreadPoolExecutorFactory.submitHRTask(new Runnable() { // from class: anetwork.channel.http.NetworkSdkSetting.2
                @Override // java.lang.Runnable
                public void run() {
                    NetworkSdkSetting.loadTNet(context2);
                }
            });
            if (NetworkConfigCenter.isInitConfigAsync()) {
                ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anetwork.channel.http.NetworkSdkSetting.3
                    @Override // java.lang.Runnable
                    public void run() {
                        NetworkSdkSetting.initAsyncConfig(context2);
                    }
                });
            } else {
                initAsyncConfig(context2);
            }
            ALog.m356e(TAG, "[Launcher] NetworkSdkSetting initAsync end!!!", null, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initAsyncConfig(Context context2) {
        if (context2 == null) {
            context2 = GlobalAppRuntimeInfo.getContext();
        }
        if (context2 == null) {
            return;
        }
        Monitor.init();
        if (!AwcnConfig.isNotAllowCookieOpened() && !AwcnConfig.isTbNextLaunch()) {
            CookieManager.setup(context2);
        }
        DetectorCenter.init();
        GlobalAppListener.registerApmGlobalAppEventListener();
        HandoverSignalMonitor.initialize(context2);
        if (GlobalAppRuntimeInfo.getCurrentProcess() != null && "com.taobao.taobao".equals(GlobalAppRuntimeInfo.getCurrentProcess())) {
            WifiFgDetector.registerListener();
        }
        NetworkStatusHelper.startListener(context2);
        if (GlobalAppRuntimeInfo.isTargetProcess()) {
            NetworkDetector.registerListener();
        }
    }

    public static void init(Application application, HashMap<String, Object> map) {
        Object obj = sLock;
        synchronized (obj) {
            try {
                if (sInitialized) {
                    return;
                }
                if (map == null && application == null) {
                    application = GlobalAppRuntimeInfo.getApplication();
                    map = GlobalAppRuntimeInfo.getBasicParams();
                    ALog.m356e(TAG, "[Launcher] Launch use basic application or params!", null, new Object[0]);
                    if (map == null || map.isEmpty() || application == null) {
                        ALog.m356e(TAG, "[Launcher] Launch basic application or params is null!", null, new Object[0]);
                        return;
                    }
                }
                try {
                    initInner(application, map);
                    sInitialized = true;
                    obj.notifyAll();
                } catch (Throwable th) {
                    try {
                        sInitialized = false;
                        ALog.m355e(TAG, "[Launcher] Launch init failed!", null, th, new Object[0]);
                    } finally {
                        sLock.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void initInner(Application application, HashMap<String, Object> map) {
        int iIntValue;
        if (map != null) {
            try {
                if (!map.isEmpty() && application != null) {
                    ALog.m356e(TAG, "[Launcher] Network SDK init start", null, new Object[0]);
                    Object obj = map.get("envIndex");
                    if (obj != null) {
                        if (obj instanceof String) {
                            iIntValue = Integer.valueOf((String) obj).intValue();
                        } else if (obj instanceof Number) {
                            iIntValue = ((Number) obj).intValue();
                        }
                        if (iIntValue == 1 && map.containsKey("isNextLaunch")) {
                            ENV env = ENV.PREPARE;
                            CURRENT_ENV = env;
                            GlobalAppRuntimeInfo.setEnv(env);
                        }
                    }
                    GlobalAppRuntimeInfo.setAppkey((String) map.get("onlineAppKey"));
                    GlobalAppRuntimeInfo.setTtid((String) map.get("ttid"));
                    GlobalAppRuntimeInfo.setUtdid((String) map.get("deviceId"));
                    String str = (String) map.get("process");
                    if (!TextUtils.isEmpty(str)) {
                        GlobalAppRuntimeInfo.setCurrentProcess(str);
                    }
                    initParams = new HashMap<>(map);
                    init(application.getApplicationContext());
                    initParams = null;
                    ALog.m356e(TAG, "[Launcher] Network SDK init end", null, new Object[0]);
                    return;
                }
            } catch (Exception e) {
                ALog.m355e(TAG, "[Launcher] Network SDK initial failed!", null, e, new Object[0]);
                return;
            }
        }
        ALog.m356e(TAG, "[Launcher] Network SDK init failed! params null, application null! ", null, new Object[0]);
    }

    public static void setTtid(String str) {
        GlobalAppRuntimeInfo.setTtid(str);
    }

    public static Context getContext() {
        return context;
    }

    private static void initTaobaoAdapter() {
        try {
            Utils.invokeStaticMethodThrowException("anet.channel.TaobaoNetworkAdapter", "init", new Class[]{Context.class, HashMap.class}, context, initParams);
            if (GlobalAppRuntimeInfo.getCurrentProcess() != null && "com.taobao.taobao".equals(GlobalAppRuntimeInfo.getCurrentProcess())) {
                NavigationHelper.setup(QosTaskQueue.getInstance());
            }
            ALog.m357i(TAG, "init taobao adapter success", null, new Object[0]);
        } catch (Throwable th) {
            ALog.m355e(TAG, "initTaobaoAdapter failed. maybe not taobao app", null, th, new Object[0]);
        }
    }

    private static void initTaobaoAdapterAsync() {
        try {
            Utils.invokeStaticMethodThrowException("anet.channel.TaobaoNetworkAdapter", "initAsync", new Class[]{Context.class}, context);
            ALog.m357i(TAG, "init async taobao adapter success", null, new Object[0]);
        } catch (Throwable th) {
            ALog.m355e(TAG, "initTaobaoAdapterAsync failed. maybe not taobao app", null, th, new Object[0]);
        }
    }

    public static void loadTNet(final Context context2) {
        if (AwcnConfig.isLaunchOptV2Opened()) {
            ThreadPoolExecutorFactory.submitPriorityTask(new Runnable() { // from class: anetwork.channel.http.NetworkSdkSetting.4
                @Override // java.lang.Runnable
                public void run() {
                    SpdyAgent.getInstance(context2, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
                }
            }, ThreadPoolExecutorFactory.Priority.NORMAL);
        } else {
            SpdyAgent.getInstance(context2, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        }
    }
}
