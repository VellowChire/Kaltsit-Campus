package mtopsdk.xstate;

import android.content.Context;
import android.os.RemoteException;
import com.p1450ta.utdid2.device.UTDevice;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.AsyncServiceBinder;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.RemoteConfig;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.xstate.aidl.IXState;
import mtopsdk.xstate.util.PhoneInfo;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes8.dex */
public class XState {
    private static final String PARAMETER_DEVICEID = "deviceId";
    private static final String TAG = "mtopsdk.XState";
    private static AsyncServiceBinder<IXState> asyncServiceBinder;
    private static XStateLocalProxy xStateLocalProxy;
    private static final ConcurrentHashMap<String, String> localMap = new ConcurrentHashMap<>();
    private static AtomicBoolean isSyncToProxy = new AtomicBoolean(false);
    private static AtomicBoolean isInited = new AtomicBoolean(false);
    static volatile AtomicBoolean isSyncToRemote = new AtomicBoolean(false);
    private static Context mContext = null;

    public static void init(Context context, HashMap<String, Object> map) {
        if (map != null) {
            try {
                String str = (String) map.get("deviceId");
                if (str != null) {
                    localMap.put("utdid", str);
                }
            } catch (Throwable unused) {
                TBSdkLog.m86610e(TAG, "[init]init error, params get exception");
                return;
            }
        }
        RemoteConfig.getInstance().loadLocalChannelLazyConfig(context.getApplicationContext());
        if (SwitchConfig.getInstance().getEnableChannelLazy() && "com.taobao.taobao:channel".equals(MtopUtils.getCurrentProcessName(context))) {
            TBSdkLog.m86610e(TAG, "[init]channel process init, Don't init XState");
        } else {
            init(context);
        }
    }

    public static void init(Context context) {
        if (context == null) {
            TBSdkLog.m86610e(TAG, "[init]init error,context is null");
            return;
        }
        if (!isInited.compareAndSet(false, true)) {
            TBSdkLog.m86610e(TAG, "[init]isInited = true");
            return;
        }
        mContext = context.getApplicationContext();
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
            TBSdkLog.m86610e(TAG, "[init]XState init called");
        }
        try {
            RemoteConfig.getInstance().loadLocalUserAgentConfig(context.getApplicationContext());
            initPhoneInfo(context);
        } catch (Throwable unused) {
        }
        String currentProcessName = MtopUtils.getCurrentProcessName(context);
        try {
            RemoteConfig.getInstance().loadLocalWidgetConfig(context.getApplicationContext());
            if (SwitchConfig.getInstance().isWidgetUseLocalData()) {
                if (!Mtop.WIDGET_PROCESS_NAME.equals(currentProcessName)) {
                    if (Mtop.XIAOMI_WIDGET_PROCESS_NAME.equals(currentProcessName)) {
                    }
                }
                TBSdkLog.m86610e(TAG, "[widgetProcess] use local data, process=" + currentProcessName);
                return;
            }
        } catch (Throwable th) {
            TBSdkLog.m86610e(TAG, "[widgetProcess] use local data error: " + th.getMessage());
        }
        if (SwitchConfig.getInstance().isSimpleLinkEnable(context) && "com.taobao.taobao".equals(currentProcessName)) {
            if (xStateLocalProxy == null) {
                xStateLocalProxy = new XStateLocalProxy(context);
            }
            TBSdkLog.m86610e(TAG, "[init]main process use local proxy.");
            xStateLocalProxy.init();
            for (Map.Entry<String, String> entry : localMap.entrySet()) {
                xStateLocalProxy.setValue(entry.getKey(), entry.getValue());
            }
            isSyncToProxy.set(true);
            return;
        }
        if (asyncServiceBinder == null) {
            AsyncServiceBinder<IXState> asyncServiceBinder2 = new AsyncServiceBinder<IXState>(IXState.class, XStateService.class) { // from class: mtopsdk.xstate.XState.1
                @Override // mtopsdk.common.util.AsyncServiceBinder
                public void afterAsyncBind() {
                    XState.isSyncToRemote.compareAndSet(true, false);
                    MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.xstate.XState.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            XState.syncToRemote();
                        }
                    });
                }
            };
            asyncServiceBinder = asyncServiceBinder2;
            asyncServiceBinder2.asyncBind(context);
            return;
        }
        syncToRemote();
    }

    public static void unInit() {
        if (SwitchConfig.getInstance().isXStateOpt()) {
            TBSdkLog.m86613e(TAG, "[unInit]XState not need to unInit.", new Throwable());
            return;
        }
        XStateLocalProxy xStateLocalProxy2 = xStateLocalProxy;
        if (xStateLocalProxy2 != null) {
            xStateLocalProxy2.unInit();
        }
        if (checkBindAndRetryAsyncBind()) {
            try {
                ((IXState) asyncServiceBinder.getService()).unInit();
            } catch (RemoteException e) {
                TBSdkLog.m86613e(TAG, "[unInit] unInit error", e);
            }
        }
        localMap.clear();
        isInited.set(false);
    }

    private static void initPhoneInfo(Context context) {
        String utdid;
        try {
            String phoneBaseInfo = PhoneInfo.getPhoneBaseInfo(context);
            if (phoneBaseInfo != null) {
                localMap.put("ua", phoneBaseInfo);
            }
            ConcurrentHashMap<String, String> concurrentHashMap = localMap;
            if (concurrentHashMap.get("utdid") == null && (utdid = UTDevice.getUtdid(context)) != null) {
                concurrentHashMap.put("utdid", utdid);
            }
            concurrentHashMap.put(XStateConstants.KEY_TIME_OFFSET, "0");
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, "[initPhoneInfo]initPhoneInfo error", th);
        }
    }

    public static String getTimeOffset() {
        return getValue(XStateConstants.KEY_TIME_OFFSET);
    }

    public static String getLat() {
        return getValue("lat");
    }

    public static String getLng() {
        return getValue("lng");
    }

    public static String getNetworkQuality() {
        return getValue(XStateConstants.KEY_NQ);
    }

    public static String getNetworkType() {
        return getValue(XStateConstants.KEY_NETTYPE);
    }

    public static boolean isAppBackground() {
        String value = getValue(XStateConstants.KEY_APP_BACKGROUND);
        if (value != null) {
            try {
                return Boolean.valueOf(value).booleanValue();
            } catch (Exception unused) {
                TBSdkLog.m86610e(TAG, "[isAppBackground] parse KEY_APP_BACKGROUND error");
            }
        }
        return false;
    }

    public static void setAppBackground(boolean z) {
        setValue(XStateConstants.KEY_APP_BACKGROUND, String.valueOf(z));
    }

    public static String getValue(String str) {
        return getValue(null, str);
    }

    public static String getValue(String str, String str2) {
        if (StringUtils.isBlank(str2)) {
            return null;
        }
        if (StringUtils.isNotBlank(str)) {
            str2 = StringUtils.concatStr(str, str2);
        }
        if (xStateLocalProxy != null) {
            if (isSyncToProxy.get()) {
                return xStateLocalProxy.getValue(str2);
            }
            return localMap.get(str2);
        }
        if (checkBindAndRetryAsyncBind() && isSyncToRemote.get()) {
            try {
                return ((IXState) asyncServiceBinder.getService()).getValue(str2);
            } catch (Exception e) {
                TBSdkLog.m86613e(TAG, "[getValue] IXState.getValue(Key) failed,key:" + str2, e);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[getValue]Attention :Use XState Local Mode: key:" + str2);
                }
                return localMap.get(str2);
            }
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, "[getValue]Attention :Use XState Local Mode: key:" + str2);
        }
        return localMap.get(str2);
    }

    public static String removeKey(String str) {
        return removeKey(null, str);
    }

    public static String removeKey(String str, String str2) {
        if (StringUtils.isBlank(str2)) {
            return null;
        }
        if (StringUtils.isNotBlank(str)) {
            str2 = StringUtils.concatStr(str, str2);
        }
        if (xStateLocalProxy != null) {
            if (isSyncToProxy.get()) {
                return xStateLocalProxy.removeKey(str2);
            }
            localMap.remove(str2);
        }
        if (checkBindAndRetryAsyncBind() && isSyncToRemote.get()) {
            try {
                return ((IXState) asyncServiceBinder.getService()).removeKey(str2);
            } catch (Exception e) {
                TBSdkLog.m86613e(TAG, "[removeKey] IXState.removeKey(key) failed,key:" + str2, e);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[removeKey]Attention :Use XState Local Mode: key:" + str2);
                }
                localMap.remove(str2);
            }
        } else {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[removeKey]Attention :Use XState Local Mode: key:" + str2);
            }
            localMap.remove(str2);
        }
        return null;
    }

    public static void setValue(String str, String str2) {
        setValue(null, str, str2);
    }

    public static void setValue(String str, String str2, String str3) {
        if (StringUtils.isBlank(str2) || StringUtils.isBlank(str3)) {
            return;
        }
        if (StringUtils.isNotBlank(str)) {
            str2 = StringUtils.concatStr(str, str2);
        }
        if (xStateLocalProxy != null) {
            if (isSyncToProxy.get()) {
                xStateLocalProxy.setValue(str2, str3);
                return;
            } else {
                localMap.put(str2, str3);
                return;
            }
        }
        if (checkBindAndRetryAsyncBind() && isSyncToRemote.get()) {
            try {
                ((IXState) asyncServiceBinder.getService()).setValue(str2, str3);
                return;
            } catch (Exception e) {
                TBSdkLog.m86613e(TAG, "[setValue] IXState.setValue(key,value) failed,key:" + str2 + ",value:" + str3, e);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[setValue]Attention :Use XState Local Mode: key:" + str2 + ",value:" + str3);
                }
                localMap.put(str2, str3);
                return;
            }
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.WarnEnable)) {
            TBSdkLog.m86614i(TAG, "[setValue]Attention :Use XState Local Mode: key:" + str2 + ",value:" + str3);
        }
        localMap.put(str2, str3);
    }

    public static void syncToRemote() {
        if (checkBindAndRetryAsyncBind()) {
            IXState iXState = (IXState) asyncServiceBinder.getService();
            try {
                iXState.init();
                for (Map.Entry<String, String> entry : localMap.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    try {
                        iXState.setValue(key, value);
                        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                            TBSdkLog.m86614i(TAG, "[syncToRemote] sync succeed, key:" + key + ",value:" + value);
                        }
                    } catch (Exception e) {
                        TBSdkLog.m86613e(TAG, "[syncToRemote] sync error, key:" + key + ",value:" + value, e);
                    }
                }
                isSyncToRemote.compareAndSet(false, true);
            } catch (Throwable th) {
                TBSdkLog.m86613e(TAG, "syncToRemote error.", th);
            }
        }
    }

    private static boolean checkBindAndRetryAsyncBind() {
        AsyncServiceBinder<IXState> asyncServiceBinder2 = asyncServiceBinder;
        if (asyncServiceBinder2 == null) {
            return false;
        }
        if (asyncServiceBinder2.getService() != null) {
            return true;
        }
        asyncServiceBinder.asyncBind(mContext);
        return false;
    }

    public static boolean isInited() {
        return isInited.get();
    }
}
