package mtopsdk.xstate;

import android.content.Context;
import android.content.IntentFilter;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.xstate.network.NetworkStateReceiver;

/* JADX INFO: loaded from: classes8.dex */
public class XStateDelegate {
    private static final String TAG = "mtopsdk.XStateDelegate";
    private static Context context;
    private static NetworkStateReceiver netReceiver;
    private static ConcurrentHashMap<String, String> stateIDs = new ConcurrentHashMap<>();
    private static volatile boolean isInit = false;

    public static Context getContext() {
        return context;
    }

    private static void checkInit(Context context2) {
        try {
            if (isInit) {
                return;
            }
            TBSdkLog.m86610e(TAG, "[checkInit]XState init called.");
            if (context2 == null) {
                TBSdkLog.m86610e(TAG, "[checkInit]parameter context for init(Context context) is null.");
                return;
            }
            context = context2;
            if (netReceiver == null) {
                netReceiver = new NetworkStateReceiver();
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    context2.registerReceiver(netReceiver, intentFilter);
                } catch (Throwable th) {
                    TBSdkLog.m86613e(TAG, "[registerReceive]registerReceive failed", th);
                }
            }
            isInit = true;
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[checkInit] init XState OK,isInit=" + isInit);
            }
        } catch (Throwable th2) {
            TBSdkLog.m86610e(TAG, "[checkInit] checkInit error --" + th2.toString());
        }
    }

    public static void init(Context context2) {
        if (isInit) {
            return;
        }
        checkInit(context2);
    }

    public static void unInit() {
        if (isInit) {
            try {
                if (SwitchConfig.getInstance().isXStateOpt()) {
                    TBSdkLog.m86613e(TAG, "[unInit]XState not need to unInit.", new Throwable());
                    return;
                }
                TBSdkLog.m86613e(TAG, "[unInit]XState unInit called.", new Throwable());
                if (isInit) {
                    ConcurrentHashMap<String, String> concurrentHashMap = stateIDs;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.clear();
                    }
                    Context context2 = context;
                    if (context2 == null) {
                        TBSdkLog.m86610e(TAG, "[unInit] context in Class XState is null.");
                        return;
                    }
                    try {
                        NetworkStateReceiver networkStateReceiver = netReceiver;
                        if (networkStateReceiver != null) {
                            context2.unregisterReceiver(networkStateReceiver);
                            netReceiver = null;
                        }
                    } catch (Throwable th) {
                        TBSdkLog.m86613e(TAG, "[unRegisterReceive]unRegisterReceive failed", th);
                    }
                    isInit = false;
                    if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                        TBSdkLog.m86614i(TAG, "[unInit] unInit XState OK,isInit=" + isInit);
                    }
                }
            } catch (Exception e) {
                TBSdkLog.m86610e(TAG, "[unInit] unInit error --" + e.toString());
            }
        }
    }

    public static String getValue(String str) {
        ConcurrentHashMap<String, String> concurrentHashMap = stateIDs;
        if (concurrentHashMap == null || str == null) {
            return null;
        }
        return concurrentHashMap.get(str);
    }

    public static void setValue(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap = stateIDs;
        if (concurrentHashMap != null && str != null && str2 != null) {
            concurrentHashMap.put(str, str2);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m86607d(TAG, "[setValue]set  XStateID succeed," + str + "=" + str2);
                return;
            }
            return;
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
            TBSdkLog.m86610e(TAG, "[setValue]set  XStateID failed,key=" + str + ",value=" + str2);
        }
    }

    public static String removeKey(String str) {
        if (stateIDs == null || str == null) {
            return null;
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m86607d(TAG, "remove XState key=" + str);
        }
        return stateIDs.remove(str);
    }
}
