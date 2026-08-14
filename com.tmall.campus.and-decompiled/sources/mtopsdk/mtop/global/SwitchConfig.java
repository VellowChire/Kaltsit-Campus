package mtopsdk.mtop.global;

import android.content.Context;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.config.MtopConfigListener;
import mtopsdk.common.util.LocalConfig;
import mtopsdk.common.util.RemoteConfig;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.security.SignConfig;

/* JADX INFO: loaded from: classes8.dex */
public class SwitchConfig {
    public static final String AB_CANCEL_CONN_READ_TIMEOUT = "mtop_cancel_conn_read_timeout";
    public static final String AB_JSON1_ENABLE = "mtop_fast_json_1";
    public static final String AB_JSON2_ENABLE = "mtop_fast_json_2";
    public static final String AB_JS_TIMEOUT = "mtop_js_bridge_timeout";
    public static final String AB_OPT_STREAM_PARSED = "mtop_opt_stream_parse_v2";
    public static final String AB_OPT_THREAD = "mtop_opt_thread";
    public static final String AB_PREFETCH_LOCAL_MODE = "mtop_prefetch_local_mode_close";
    public static final String AB_SIGN_DEGRADED = "mtop_sign_degraded";
    public static final String AB_STREAM_JSON_ENABLE = "mtop_stream_json";
    public static final String AB_STREAM_JSON_OBJECT_ENABLE = "mtop_stream_json_parse_object";
    public static final String AB_WAIT_MAIN_THREAD = "wait_main_thread";
    private static final String TAG = "mtopsdk.SwitchConfig";
    private static Class abGlobalClazz;
    public static final HashSet<String> authErrorCodeSet;
    public static final Map<String, String> errorMappingMsgMap;
    private static Method isABFeatureOpened;
    private static final SwitchConfig config = new SwitchConfig();
    private static final RemoteConfig remoteConfig = RemoteConfig.getInstance();
    private static final LocalConfig localConfig = LocalConfig.getInstance();
    private static MtopConfigListener mtopConfigListener = null;
    private static volatile Map<String, String> individualApiLockIntervalMap = new ConcurrentHashMap(8);
    public volatile Set<String> degradeApiCacheSet = null;
    public volatile Set<String> degradeBizErrorMappingApiSet = null;
    public volatile Set<String> allowSwitchToPostApiSet = null;
    public volatile Set<String> allowPageUrlCutApiSet = null;
    public volatile Set<String> allowRefererCutApiSet = null;
    public volatile Map<String, Set<String>> globalHeadersMap = new ConcurrentHashMap();
    public volatile Map<String, Set<String>> ssrGlobalHeadersMap = new ConcurrentHashMap();
    public volatile Set<String> allowCustomPrefetchExpireTimeApiSet = null;
    private boolean enablePrefetchIgnore = false;
    private boolean enableSignDegraded = false;
    public volatile Set<String> signDegradedApiSet = null;
    public volatile Set<SignConfig> signDegradedApiSet2 = null;
    private boolean enableJsBridgeTimeout = false;
    private boolean cancelDefaultConnTimeout = false;
    private boolean supportZstd = true;
    private boolean optThreadAliveTime = false;
    private boolean optStreamParse = false;
    private boolean streamJsonEnable = false;
    private boolean streamJsonParseObjectEnable = false;
    private boolean fastJson1Enable = false;
    private boolean fastJson2Enable = false;
    private boolean unitProtectCheckEnable = true;
    private boolean prefetchLocalMode = true;
    public volatile Set<String> jsBridgeTimeoutApiSet = null;
    public volatile Set<String> supportZstdApiSet = new HashSet();
    public volatile Set<String> cookieDisableApiSet = null;
    public volatile boolean waitMainThread = true;

    public boolean isSimpleLinkEnable(Context context) {
        return true;
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(8);
        errorMappingMsgMap = concurrentHashMap;
        HashSet<String> hashSet = new HashSet<>(8);
        authErrorCodeSet = hashSet;
        concurrentHashMap.put(ErrorConstant.ErrorMappingType.NETWORK_ERROR_MAPPING, ErrorConstant.MappingMsg.NETWORK_MAPPING_MSG);
        concurrentHashMap.put(ErrorConstant.ErrorMappingType.FLOW_LIMIT_ERROR_MAPPING, ErrorConstant.MappingMsg.FLOW_LIMIT_MAPPING_MSG);
        concurrentHashMap.put(ErrorConstant.ErrorMappingType.SERVICE_ERROR_MAPPING, ErrorConstant.MappingMsg.SERVICE_MAPPING_MSG);
        hashSet.add(ErrorConstant.ERRCODE_FAIL_SYS_ACCESS_TOKEN_EXPIRED);
        hashSet.add(ErrorConstant.ERRCODE_FAIL_SYS_ILLEGAL_ACCESS_TOKEN);
        try {
            Class<?> cls = Class.forName("com.taobao.android.ab.api.ABGlobal");
            abGlobalClazz = cls;
            isABFeatureOpened = cls.getMethod("isFeatureOpened", Context.class, String.class);
        } catch (Throwable unused) {
        }
    }

    private SwitchConfig() {
        this.supportZstdApiSet.add(AtomString.ATOM__star_);
    }

    public static SwitchConfig getInstance() {
        return config;
    }

    public void initConfig(Context context) {
        MtopConfigListener mtopConfigListener2 = mtopConfigListener;
        if (mtopConfigListener2 != null) {
            mtopConfigListener2.initConfig(context);
        }
        initABGlobal(context);
    }

    private void initABGlobal(Context context) {
        try {
            this.enablePrefetchIgnore = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, RemoteConfig.TB_IGNORE_PREFETCH)).booleanValue();
            this.enableSignDegraded = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, AB_SIGN_DEGRADED)).booleanValue();
            this.enableJsBridgeTimeout = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, AB_JS_TIMEOUT)).booleanValue();
            this.cancelDefaultConnTimeout = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, AB_CANCEL_CONN_READ_TIMEOUT)).booleanValue();
            this.optThreadAliveTime = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, AB_OPT_THREAD)).booleanValue();
            this.optStreamParse = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, AB_OPT_STREAM_PARSED)).booleanValue();
            this.streamJsonEnable = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, AB_STREAM_JSON_ENABLE)).booleanValue();
            this.streamJsonParseObjectEnable = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, AB_STREAM_JSON_OBJECT_ENABLE)).booleanValue();
            this.fastJson2Enable = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, AB_JSON2_ENABLE)).booleanValue();
            this.fastJson1Enable = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, AB_JSON1_ENABLE)).booleanValue();
            this.prefetchLocalMode = !((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, AB_PREFETCH_LOCAL_MODE)).booleanValue();
            TBSdkLog.m86610e(TAG, "[initABGlobal]enablePrefetchIgnore = " + this.enablePrefetchIgnore + ", enableSignDegraded = " + this.enableSignDegraded + ", enableJsBridgeTimeout = " + this.enableJsBridgeTimeout + ", cancelDefaultConnTimeout = " + this.cancelDefaultConnTimeout + ", optThreadAliveTime = " + this.optThreadAliveTime + ", optStreamParse = " + this.optStreamParse + ", streamJsonEnable = " + this.streamJsonEnable + ", streamJsonParseObjectEnable = " + this.streamJsonParseObjectEnable + ", prefetchLocalMode = " + this.prefetchLocalMode);
        } catch (Throwable unused) {
        }
    }

    public boolean isABGlobalFeatureOpened(Context context, String str) {
        boolean zBooleanValue = false;
        try {
            zBooleanValue = ((Boolean) isABFeatureOpened.invoke(abGlobalClazz, context, str)).booleanValue();
            TBSdkLog.m86610e(TAG, "[isABGlobalFeatureOpened] key = " + str + ", opened = " + zBooleanValue);
            return zBooleanValue;
        } catch (Throwable unused) {
            TBSdkLog.m86610e(TAG, "[isABGlobalFeatureOpened] error key = " + str + ", opened = " + zBooleanValue);
            return zBooleanValue;
        }
    }

    public void setMtopConfigListener(MtopConfigListener mtopConfigListener2) {
        mtopConfigListener = mtopConfigListener2;
    }

    public static MtopConfigListener getMtopConfigListener() {
        return mtopConfigListener;
    }

    public boolean isGlobalErrorCodeMappingOpen() {
        return localConfig.enableErrorCodeMapping && remoteConfig.enableErrorCodeMapping;
    }

    public boolean isBizErrorCodeMappingOpen() {
        return localConfig.enableBizErrorCodeMapping && remoteConfig.enableBizErrorCodeMapping;
    }

    public boolean isGlobalSpdySwitchOpen() {
        return localConfig.enableSpdy && remoteConfig.enableSpdy;
    }

    public SwitchConfig setGlobalSpdySwitchOpen(boolean z) {
        localConfig.enableSpdy = z;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, "[setGlobalSpdySwitchOpen]set local spdySwitchOpen=" + z);
        }
        return this;
    }

    public boolean isGlobalSpdySslSwitchOpen() {
        return localConfig.enableSsl && remoteConfig.enableSsl;
    }

    public SwitchConfig setGlobalSpdySslSwitchOpen(boolean z) {
        localConfig.enableSsl = z;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, "[setGlobalSpdySslSwitchOpen]set local spdySslSwitchOpen=" + z);
        }
        return this;
    }

    public long getGlobalApiLockInterval() {
        return remoteConfig.apiLockInterval;
    }

    public long getGlobalAttackAttackWaitInterval() {
        return remoteConfig.antiAttackWaitInterval;
    }

    public long getGlobalBizErrorMappingCodeLength() {
        return remoteConfig.bizErrorMappingCodeLength;
    }

    @Deprecated
    public boolean isGlobalUnitSwitchOpen() {
        return localConfig.enableUnit && remoteConfig.enableUnit;
    }

    public boolean isGlobalCacheSwitchOpen() {
        return remoteConfig.enableCache;
    }

    @Deprecated
    public SwitchConfig setGlobalUnitSwitchOpen(boolean z) {
        localConfig.enableUnit = z;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, "[setGlobalUnitSwitchOpen]set local unitSwitchOpen=" + z);
        }
        return this;
    }

    public boolean isMtopsdkPropertySwitchOpen() {
        return localConfig.enableProperty && remoteConfig.enableProperty;
    }

    public SwitchConfig setMtopsdkPropertySwitchOpen(boolean z) {
        localConfig.enableProperty = z;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, "[setMtopsdkPropertySwitchOpen]set local mtopsdkPropertySwitchOpen=" + z);
        }
        return this;
    }

    public Map<String, String> getIndividualApiLockIntervalMap() {
        return individualApiLockIntervalMap;
    }

    public long getIndividualApiLockInterval(String str) {
        if (StringUtils.isBlank(str)) {
            return 0L;
        }
        String str2 = individualApiLockIntervalMap.get(str);
        if (StringUtils.isBlank(str2)) {
            return 0L;
        }
        try {
            return Long.parseLong(str2);
        } catch (Exception e) {
            TBSdkLog.m86610e(TAG, "[getIndividualApiLockInterval]parse individual apiLock interval error.apiKey=" + str + " ---" + e.toString());
            return 0L;
        }
    }

    public int getUseSecurityAdapter() {
        return remoteConfig.useSecurityAdapter;
    }

    public boolean getProcessBgMethodNew() {
        return remoteConfig.processBgMethodNew;
    }

    public boolean getEnableFullTraceId() {
        return remoteConfig.enableFullTraceId;
    }

    public boolean getEnableFalcoId() {
        return remoteConfig.enableFalcoId;
    }

    public boolean getEnableChannelLazy() {
        return remoteConfig.enableChannelLazy;
    }

    public boolean isWidgetUseLocalData() {
        return remoteConfig.isWidgetUseLocalData;
    }

    public boolean getEnableExtDataAlignIos() {
        return remoteConfig.enableExtDataAlignIos;
    }

    public boolean getEnableResponseHeader() {
        return remoteConfig.responseHeader;
    }

    public boolean isEnablePrefetchIgnore() {
        return this.enablePrefetchIgnore;
    }

    public boolean isEnableLongParamOptimize() {
        return remoteConfig.enableLongParamOptimize;
    }

    public long getSwitchToPostThreshold() {
        return remoteConfig.switchToPostThreshold;
    }

    public int getHeaderCutThreshold() {
        return remoteConfig.headerCutThreshold;
    }

    public boolean allowRemoveDeviceInfo() {
        return remoteConfig.removeDeviceInfo;
    }

    public boolean dynamicInjectMtopInstance() {
        return remoteConfig.dynamicInjectMtopInstance;
    }

    public boolean fetchRemoteMtopInstance() {
        return remoteConfig.fetchRemoteMtopInstance;
    }

    public boolean removePreLimitOfLogin() {
        return remoteConfig.removePreLimitOfLogin;
    }

    public boolean checkLoginStatus() {
        return remoteConfig.checkLoginStatus;
    }

    public boolean isEnableSignDegraded() {
        return this.enableSignDegraded;
    }

    public boolean isAddRefererField() {
        return remoteConfig.addRefererField;
    }

    public boolean isEnableJsBridgeTimeout() {
        return this.enableJsBridgeTimeout;
    }

    public boolean isCancelDefaultConnTimeout() {
        return this.cancelDefaultConnTimeout;
    }

    public boolean isSupportZstd() {
        return this.supportZstd;
    }

    public boolean removeWifiInfo() {
        return remoteConfig.removeWifiInfo;
    }

    public boolean isOptThreadAliveTime() {
        return this.optThreadAliveTime;
    }

    public boolean isOptStreamParse() {
        return this.optStreamParse;
    }

    public boolean isStreamJsonEnable() {
        return this.streamJsonEnable;
    }

    public boolean isStreamJsonParseObjectEnable() {
        return this.streamJsonParseObjectEnable;
    }

    public boolean isFastJson2Enable() {
        return this.fastJson2Enable;
    }

    public boolean isFastJson1Enable() {
        return this.fastJson1Enable;
    }

    public boolean isOptH5LoginTimeout() {
        return remoteConfig.optH5LoginTimeout;
    }

    public boolean uaAddDeviceType() {
        return remoteConfig.uaAddDeviceType;
    }

    public boolean isXStateOpt() {
        return remoteConfig.xstateOptEnable;
    }

    public boolean isUnitProtectEnable() {
        return remoteConfig.unitProtectEnable;
    }

    public boolean isSsrSupportZstd() {
        return remoteConfig.ssrSupportZstd;
    }

    public boolean isUnitCalibrationEnable() {
        return remoteConfig.unitCalibrationEnable;
    }

    public long getUnitCalibrationTTL() {
        return remoteConfig.unitCalibrationTTL;
    }

    public boolean isPrefetchLocalModeEnable() {
        return this.prefetchLocalMode;
    }

    public boolean isSecPipuHeaderEnable() {
        return remoteConfig.secPipuHeaderEnable;
    }
}
