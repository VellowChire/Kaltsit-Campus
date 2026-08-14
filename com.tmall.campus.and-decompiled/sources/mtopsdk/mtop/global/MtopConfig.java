package mtopsdk.mtop.global;

import android.content.Context;
import androidx.annotation.NonNull;
import anetwork.network.cache.Cache;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.log.LogAdapter;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.manager.FilterManager;
import mtopsdk.framework.manager.IFilterManager;
import mtopsdk.mtop.antiattack.AntiAttackHandler;
import mtopsdk.mtop.common.MtopRequestStListener;
import mtopsdk.mtop.common.MtopStatsListener;
import mtopsdk.mtop.domain.EntranceEnum;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopUnitStrategy;
import mtopsdk.mtop.network.NetworkPropertyService;
import mtopsdk.mtop.stat.IUploadStats;
import mtopsdk.network.Call;
import mtopsdk.security.ISign;

/* JADX INFO: loaded from: classes8.dex */
public class MtopConfig {
    private static final String TAG = "mtopsdk.MtopConfig";
    public static LogAdapter logAdapterImpl;
    public AntiAttackHandler antiAttackHandler;
    public String appKey;
    public int appKeyIndex;
    public String appVersion;
    public String authCode;
    public Cache cacheImpl;
    public Context context;
    public String deviceId;

    @NonNull
    public final String instanceId;
    public Mtop mtopInstance;
    public MtopStatsListener mtopStatsListener;
    public volatile NetworkPropertyService networkPropertyService;
    public String placeId;
    public int processId;
    public MtopRequestStListener requestStListener;
    public String routerId;
    public volatile ISign sign;
    public String ttid;
    public IUploadStats uploadStats;
    public String utdid;
    public String wuaAuthCode;
    public volatile long xAppConfigVersion;
    public String xOrangeQ;
    public EnvModeEnum envMode = EnvModeEnum.ONLINE;
    public EntranceEnum entrance = EntranceEnum.GW_INNER;
    public int onlineAppKeyIndex = 0;
    public int dailyAppkeyIndex = 0;
    public final byte[] lock = new byte[0];
    public AtomicBoolean isAllowSwitchEnv = new AtomicBoolean(true);
    public volatile boolean notifySessionResult = false;
    public volatile boolean enableNewDeviceId = true;
    public volatile boolean enableHeaderUrlEncode = false;
    public final Set<Integer> mtopFeatures = new CopyOnWriteArraySet();
    protected final Map<String, String> mtopProperties = new ConcurrentHashMap();
    public final Map<String, String> mtopGlobalHeaders = new ConcurrentHashMap();
    public final Map<String, String> mtopGlobalQuerys = new ConcurrentHashMap();
    public final Map<String, String> mtopGlobalABTestParams = new ConcurrentHashMap();
    protected AtomicBoolean loadPropertyFlag = new AtomicBoolean(false);
    public Call.Factory callFactory = null;
    public FilterManager filterManager = null;
    public IFilterManager mFilterManager = null;
    public final MtopDomain mtopDomain = new MtopDomain();

    public MtopConfig(String str) {
        this.instanceId = str;
    }

    /* JADX INFO: renamed from: mtopsdk.mtop.global.MtopConfig$1 */
    public static /* synthetic */ class C254721 {
        static final /* synthetic */ int[] $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class MtopDomain {
        public static final int FOR_DAILY = 2;
        public static final int FOR_DAILY_2ND = 3;
        public static final int FOR_ONLINE = 0;
        public static final int FOR_PREPARED = 1;
        final String[] defaultDomains = {MtopUnitStrategy.CENTER_ONLINE_DOMAIN, MtopUnitStrategy.CENTER_PRE_DOMAIN, MtopUnitStrategy.CENTER_DAILY_DOMAIN, "api.waptest2nd.taobao.com"};

        public String getDomain(EnvModeEnum envModeEnum) {
            int i = C254721.$SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[envModeEnum.ordinal()];
            if (i == 1) {
                return this.defaultDomains[0];
            }
            if (i == 2) {
                return this.defaultDomains[1];
            }
            if (i == 3) {
                return this.defaultDomains[2];
            }
            if (i == 4) {
                return this.defaultDomains[3];
            }
            return this.defaultDomains[0];
        }

        public void updateDomain(EnvModeEnum envModeEnum, String str) {
            int i = C254721.$SwitchMap$mtopsdk$mtop$domain$EnvModeEnum[envModeEnum.ordinal()];
            if (i == 1) {
                this.defaultDomains[0] = str;
                return;
            }
            if (i == 2) {
                this.defaultDomains[1] = str;
            } else if (i == 3) {
                this.defaultDomains[2] = str;
            } else {
                if (i != 4) {
                    return;
                }
                this.defaultDomains[3] = str;
            }
        }
    }

    public void registerMtopSdkProperty(@NonNull String str, @NonNull String str2) {
        if (StringUtils.isNotBlank(str) && StringUtils.isNotBlank(str2)) {
            getMtopProperties().put(str, str2);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m86607d(TAG, "[registerMtopSdkProperty]register MtopSdk Property succeed,key=" + str + ",value=" + str2);
            }
        }
    }

    public Map<String, String> getMtopProperties() {
        Object key;
        Object value;
        if (this.loadPropertyFlag.compareAndSet(false, true)) {
            try {
                InputStream inputStreamOpen = this.context.getAssets().open("mtopsdk.property");
                Properties properties = new Properties();
                properties.load(inputStreamOpen);
                if (!properties.isEmpty()) {
                    for (Map.Entry entry : properties.entrySet()) {
                        try {
                            key = entry.getKey();
                            value = entry.getValue();
                        } catch (Exception e) {
                            TBSdkLog.m86613e(TAG, "load mtopsdk.property in android assets directory error.", e);
                        }
                        if (key == null || value == null) {
                            TBSdkLog.m86610e(TAG, "invalid mtopsdk property,key=" + key + ",value=" + value);
                        } else {
                            this.mtopProperties.put(key.toString(), value.toString());
                        }
                    }
                }
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, " load mtopsdk.property file in android assets directory succeed");
                }
            } catch (Exception unused) {
                TBSdkLog.m86610e(TAG, "load mtopsdk.property in android assets directory failed!");
            }
        }
        return this.mtopProperties;
    }
}
