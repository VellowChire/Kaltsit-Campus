package mtopsdk.mtop.intf;

import android.content.Context;
import androidx.annotation.NonNull;
import anetwork.network.cache.Cache;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.config.MtopConfigListener;
import mtopsdk.common.log.LogAdapter;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SwitchConfigUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.antiattack.AntiAttackHandler;
import mtopsdk.mtop.common.MtopRequestStListener;
import mtopsdk.mtop.common.MtopStatsListener;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.features.MtopFeatureManager;
import mtopsdk.mtop.global.MtopConfig;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.stat.IUploadStats;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.network.Call;
import mtopsdk.security.ISign;

/* JADX INFO: loaded from: classes8.dex */
public final class MtopSetting {
    private static final String TAG = "mtopsdk.MtopSetting";
    protected static final Map<String, MtopConfig> mtopConfigMap = new HashMap();
    public static volatile IWVRequestInterceptor sWVRequestInterceptor;

    @Deprecated
    public static void setSecurityAppKey(String str) {
    }

    private MtopSetting() {
    }

    public static MtopConfig getMtopConfigByID(String str) {
        MtopConfig mtopConfig;
        if (!StringUtils.isNotBlank(str)) {
            str = Mtop.InterfaceC25476Id.INNER;
        }
        Map<String, Mtop> map = Mtop.instanceMap;
        Mtop mtop = map.get(str);
        if (mtop == null) {
            synchronized (Mtop.class) {
                try {
                    mtop = map.get(str);
                    if (mtop == null) {
                        Map<String, MtopConfig> map2 = mtopConfigMap;
                        MtopConfig mtopConfig2 = map2.get(str);
                        if (mtopConfig2 == null) {
                            synchronized (MtopSetting.class) {
                                mtopConfig = map2.get(str);
                                if (mtopConfig == null) {
                                    mtopConfig = new MtopConfig(str);
                                    map2.put(str, mtopConfig);
                                }
                            }
                            mtopConfig2 = mtopConfig;
                        }
                        return mtopConfig2;
                    }
                } catch (Throwable th) {
                    throw th;
                } finally {
                }
            }
        }
        return mtop.getMtopConfig();
    }

    public static void setAppKeyIndex(String str, int i, int i2) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.onlineAppKeyIndex = i;
        mtopConfigByID.dailyAppkeyIndex = i2;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + " [setAppKeyIndex] onlineAppKeyIndex=" + i + ",dailyAppkeyIndex=" + i2);
        }
    }

    @Deprecated
    public static void setAppKeyIndex(int i, int i2) {
        setAppKeyIndex(null, i, i2);
    }

    public static void setAuthCode(String str, String str2) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.authCode = str2;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + " [setAuthCode] authCode=" + str2);
        }
    }

    @Deprecated
    public static void setAuthCode(String str) {
        setAuthCode(null, str);
    }

    public static void setWuaAuthCode(String str, String str2) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.wuaAuthCode = str2;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + " [setWuaAuthCode] wuaAuthCode=" + str2);
        }
    }

    public static void setAppVersion(String str, String str2) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.appVersion = str2;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + " [setAppVersion] appVersion=" + str2);
        }
    }

    public static void setAppKey(String str, String str2) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.appKey = str2;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + " [setAppKey] appKey=" + str2);
        }
    }

    @Deprecated
    public static void setAppVersion(String str) {
        setAppVersion(null, str);
    }

    public static void setMtopDomain(String str, String str2, String str3, String str4) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        if (StringUtils.isNotBlank(str2)) {
            mtopConfigByID.mtopDomain.updateDomain(EnvModeEnum.ONLINE, str2);
        }
        if (StringUtils.isNotBlank(str3)) {
            mtopConfigByID.mtopDomain.updateDomain(EnvModeEnum.PREPARE, str3);
        }
        if (StringUtils.isNotBlank(str4)) {
            mtopConfigByID.mtopDomain.updateDomain(EnvModeEnum.TEST, str4);
        }
    }

    @Deprecated
    public static void setMtopDomain(String str, String str2, String str3) {
        setMtopDomain(null, str, str2, str3);
    }

    @Deprecated
    public static void setMtopFeatureFlag(MtopFeatureManager.MtopFeatureEnum mtopFeatureEnum, boolean z) {
        setMtopFeatureFlag(null, MtopFeatureManager.getMtopFeatureByFeatureEnum(mtopFeatureEnum), z);
    }

    public static void setMtopFeatureFlag(String str, int i, boolean z) {
        if (i < 1) {
            return;
        }
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        if (z) {
            mtopConfigByID.mtopFeatures.add(Integer.valueOf(i));
        } else {
            mtopConfigByID.mtopFeatures.remove(Integer.valueOf(i));
        }
    }

    public static void setAntiAttackHandler(String str, AntiAttackHandler antiAttackHandler) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.antiAttackHandler = antiAttackHandler;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + " [setAntiAttackHandler] set antiAttackHandler succeed.");
        }
    }

    public static void setMtopRequestStListener(String str, @NonNull MtopRequestStListener mtopRequestStListener) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.requestStListener = mtopRequestStListener;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + " [setMtopRequestStListener] set request security track listener succeed");
        }
    }

    @Deprecated
    public static void setXOrangeQ(String str) {
        setXOrangeQ(null, str);
    }

    public static void setXOrangeQ(String str, String str2) {
        if (StringUtils.isNotBlank(str2)) {
            MtopConfig mtopConfigByID = getMtopConfigByID(str);
            mtopConfigByID.xOrangeQ = str2;
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + " [setXOrangeQ] set xOrangeQ succeed.xOrangeQ=" + str2);
            }
        }
    }

    public static void setMtopConfigListener(final MtopConfigListener mtopConfigListener) {
        SwitchConfig.getInstance().setMtopConfigListener(mtopConfigListener);
        SwitchConfigUtil.setMtopConfigListener(mtopConfigListener);
        TBSdkLog.m86614i(TAG, "[setMtopConfigListener] set MtopConfigListener succeed.");
        MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.mtop.intf.MtopSetting.1
            @Override // java.lang.Runnable
            public void run() {
                Context context;
                if (mtopConfigListener == null || (context = MtopSetting.getMtopConfigByID(null).context) == null) {
                    return;
                }
                mtopConfigListener.initConfig(context);
            }
        });
    }

    public static void setLogAdapterImpl(LogAdapter logAdapter) {
        if (logAdapter != null) {
            MtopConfig.logAdapterImpl = logAdapter;
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[setLogAdapterImpl] set logAdapter succeed.logAdapterImpl=" + logAdapter);
            }
        }
    }

    @Deprecated
    public static void setCacheImpl(Cache cache) {
        setCacheImpl(null, cache);
    }

    public static void setCacheImpl(String str, Cache cache) {
        if (cache != null) {
            MtopConfig mtopConfigByID = getMtopConfigByID(str);
            mtopConfigByID.getClass();
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + " [setCacheImpl] set CacheImpl succeed.cacheImpl=" + cache);
            }
        }
    }

    public static void setISignImpl(String str, ISign iSign) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.sign = iSign;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + "[setISignImpl] set ISign succeed.signImpl=" + iSign);
        }
    }

    public static void setUploadStats(String str, IUploadStats iUploadStats) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.uploadStats = iUploadStats;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + "[setUploadStats] set IUploadStats succeed.uploadStats=" + iUploadStats);
        }
    }

    public static void setCallFactoryImpl(String str, Call.Factory factory) {
        if (factory != null) {
            MtopConfig mtopConfigByID = getMtopConfigByID(str);
            mtopConfigByID.callFactory = factory;
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + "[setCallFactoryImpl] set CallFactoryImpl succeed.callFactory=" + factory);
            }
        }
    }

    public static void setEnableProperty(String str, String str2, boolean z) {
        MtopConfig mtopConfigByID;
        if (str2 != null) {
            mtopConfigByID = getMtopConfigByID(str);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + "[setEnableProperty] set enableProperty succeed.property=" + str2 + ",enable=" + z);
            }
            str2.hashCode();
            switch (str2) {
                case "ENABLE_NOTIFY_SESSION_RET":
                    mtopConfigByID.notifySessionResult = z;
                    break;
                case "ENABLE_HEADER_URL_ENCODE":
                    mtopConfigByID.enableHeaderUrlEncode = z;
                    break;
                case "ENABLE_NEW_DEVICE_ID":
                    mtopConfigByID.enableNewDeviceId = z;
                    break;
            }
        }
    }

    public static void setParam(String str, String str2, @NonNull String str3, @NonNull String str4) {
        MtopConfig mtopConfigByID;
        if (str2 == null || str3 == null || str4 == null) {
            return;
        }
        mtopConfigByID = getMtopConfigByID(str);
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + "[setParam] set Param succeed.mtopParamType=" + str2 + ",key=" + str3 + ",value=" + str4);
        }
        str2.hashCode();
        switch (str2) {
            case "QUERY":
                mtopConfigByID.mtopGlobalQuerys.put(str3, str4);
                break;
            case "ABTEST":
                mtopConfigByID.mtopGlobalABTestParams.put(str3, str4);
                break;
            case "HEADER":
                mtopConfigByID.mtopGlobalHeaders.put(str3, str4);
                break;
        }
    }

    public static void removeParam(String str, String str2, @NonNull String str3) {
        MtopConfig mtopConfigByID;
        if (str2 == null || str3 == null) {
            return;
        }
        mtopConfigByID = getMtopConfigByID(str);
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + "[removeParam] remove Param succeed.mtopParamType=" + str2 + ",key=" + str3);
        }
        str2.hashCode();
        switch (str2) {
            case "QUERY":
                mtopConfigByID.mtopGlobalQuerys.remove(str3);
                break;
            case "ABTEST":
                mtopConfigByID.mtopGlobalABTestParams.remove(str3);
                break;
            case "HEADER":
                mtopConfigByID.mtopGlobalHeaders.remove(str3);
                break;
        }
    }

    public static void addMtopStatisListener(String str, @NonNull MtopStatsListener mtopStatsListener) {
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.mtopStatsListener = mtopStatsListener;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + " [addMtopStatisListener] set MtopStatsListener succeed.");
        }
    }

    public static void setRouterId(String str, String str2) {
        if (StringUtils.isEmpty(str2)) {
            return;
        }
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.routerId = str2;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + "[setRouterId] set routerId succeed.routerId=" + str2);
        }
    }

    public static void setPlaceId(String str, String str2) {
        if (StringUtils.isEmpty(str2)) {
            return;
        }
        MtopConfig mtopConfigByID = getMtopConfigByID(str);
        mtopConfigByID.placeId = str2;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, mtopConfigByID.instanceId + "[setPlaceId] set placeId succeed.placeId=" + str2);
        }
    }

    public static void registerWVRequestInterceptor(IWVRequestInterceptor iWVRequestInterceptor) {
        sWVRequestInterceptor = iWVRequestInterceptor;
    }
}
