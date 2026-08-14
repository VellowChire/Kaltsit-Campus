package mtopsdk.common.util;

import android.content.Context;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.security.util.SignDegradedUtils;

/* JADX INFO: loaded from: classes8.dex */
public class RemoteConfig {
    private static final String TAG = "mtopsdk.RemoteConfig";
    public static final String TB_IGNORE_PREFETCH = "mtop_ignorePrefetch";
    public static final String TB_SPEED_TS_ENABLE = "tsEnable";
    public static final String TB_SPEED_U_LAND = "preUland";
    private static RemoteConfig instance;
    private static Map<String, Integer> segmentSizeMap;
    private Map<String, String> configItemsMap = null;
    public boolean enableErrorCodeMapping = true;
    public boolean enableBizErrorCodeMapping = false;
    public long bizErrorMappingCodeLength = 24;
    public boolean enableSpdy = true;

    @Deprecated
    public boolean enableUnit = true;
    public boolean enableSsl = true;
    public boolean enableCache = true;
    public boolean enableProperty = false;
    public boolean degradeToSQLite = false;
    public boolean enableNewExecutor = true;
    public long apiLockInterval = 10;
    public String individualApiLockInterval = "";
    public String degradeApiCacheList = "";
    public String removeCacheBlockList = "";
    public String degradeBizErrorMappingApiList = "";
    public boolean enableLongParamOptimize = true;
    public String allowSwitchToPostApiList = "";
    public String allowPageUrlCutApiList = "";
    public String allowRefererCutApiList = "";
    public long switchToPostThreshold = 8192;
    public int headerCutThreshold = 1024;
    public String allowCustomPrefetchExpiredTimeApiList = "";
    public String errorMappingMsg = "";
    public long antiAttackWaitInterval = 20;
    public int useSecurityAdapter = 6;
    public boolean prefetch = false;
    public int segmentRetryTimes = -1;
    public int uploadThreadNums = -1;
    public boolean processBgMethodNew = true;
    public boolean responseHeader = true;
    public boolean removeDeviceInfo = true;
    public boolean dynamicInjectMtopInstance = false;
    public boolean fetchRemoteMtopInstance = true;
    public boolean removePreLimitOfLogin = true;
    public boolean checkLoginStatus = true;
    public final Set<String> useHttpsBizcodeSets = new HashSet();
    public final Set<String> degradeBizcodeSets = new HashSet();
    public boolean enableArupTlog = true;
    public boolean enableFullTraceId = false;
    public boolean enableFalcoId = true;
    public boolean enableChannelLazy = false;
    public boolean isWidgetUseLocalData = false;
    public boolean enableExtDataAlignIos = true;
    public String signDegradedApiList = "";
    public String jsBridgeTimeoutApiList = "";
    public String cookieDisableApiList = "";
    public String supportZstdApiList = "";
    public String mtopGlobalHeadersList = "";
    public String ssrGlobalHeadersList = "";
    public boolean addRefererField = true;
    public boolean removeWifiInfo = true;
    public String signDegradedApiList2 = "";
    public boolean optH5LoginTimeout = true;
    public boolean uaAddDeviceType = true;
    public boolean unitProtectEnable = true;
    public boolean ssrSupportZstd = false;
    public long unitCalibrationTTL = 2592000000L;
    public boolean unitCalibrationEnable = false;
    public boolean secPipuHeaderEnable = false;
    public boolean xstateOptEnable = false;

    public static RemoteConfig getInstance() {
        if (instance == null) {
            synchronized (RemoteConfig.class) {
                try {
                    if (instance == null) {
                        instance = new RemoteConfig();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    static {
        HashMap map = new HashMap();
        segmentSizeMap = map;
        map.put("2G", 32768);
        segmentSizeMap.put("3G", 65536);
        segmentSizeMap.put("4G", 524288);
        segmentSizeMap.put("WIFI", 524288);
        segmentSizeMap.put("UNKONWN", 131072);
        segmentSizeMap.put("NET_NO", 131072);
    }

    public Integer getSegmentSize(String str) {
        if (StringUtils.isBlank(str)) {
            return null;
        }
        return segmentSizeMap.get(str);
    }

    public void setSegmentSize(String str, int i) {
        if (StringUtils.isBlank(str) || i <= 0) {
            return;
        }
        segmentSizeMap.put(str, Integer.valueOf(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x075c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x07ab  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x07d8  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x07e9  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0b20  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0b6b  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0c35  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0cb0  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0d22  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0d95  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0e08  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0e7b  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0ee9  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0467 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0a19 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x097c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0899 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0a8a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x090a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0be7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0b48 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0502 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0699 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0c5f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:437:0x04b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x09cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0828 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0b93 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0afb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0551 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:469:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03f6  */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25, types: [mtopsdk.mtop.intf.Mtop] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:355:0x0d74
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateRemoteConfig() {
        /*
            Method dump skipped, instruction units count: 3882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.common.util.RemoteConfig.updateRemoteConfig():void");
    }

    public void updateGlobalParamsConfig() {
        Map<String, String> switchConfigByGroupName = SwitchConfigUtil.getSwitchConfigByGroupName(SwitchConfigUtil.CONFIG_GROUP_MTOPSDK_PARAMS_SWITCH);
        if (switchConfigByGroupName == null) {
            return;
        }
        String str = switchConfigByGroupName.get(SwitchConfigUtil.MTOP_GLOBAL_HEADER_KEY);
        if (StringUtils.isNotBlank(str) && !str.equals(this.mtopGlobalHeadersList)) {
            this.mtopGlobalHeadersList = str;
            Mtop mtopInstance = Mtop.instance(Mtop.InterfaceC25476Id.INNER, (Context) null);
            if (mtopInstance.getMtopConfig().context != null) {
                ConfigStoreManager.getInstance().saveConfigItem(mtopInstance.getMtopConfig().context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.MTOP_GLOBAL_HEADER_KEY, str);
            } else {
                TBSdkLog.m86610e(TAG, "[setGlobalHeadersConfig]context can't be null.wait INNER mtopInstance init.");
            }
        }
        String str2 = switchConfigByGroupName.get(SwitchConfigUtil.SSR_GLOBAL_HEADER_KEY);
        if (!StringUtils.isNotBlank(str2) || str2.equals(this.ssrGlobalHeadersList)) {
            return;
        }
        this.ssrGlobalHeadersList = str2;
        Mtop mtopInstance2 = Mtop.instance(Mtop.InterfaceC25476Id.INNER, (Context) null);
        if (mtopInstance2.getMtopConfig().context != null) {
            ConfigStoreManager.getInstance().saveConfigItem(mtopInstance2.getMtopConfig().context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.SSR_GLOBAL_HEADER_KEY, str2);
        } else {
            TBSdkLog.m86610e(TAG, "[setSSRGlobalHeadersConfig]context can't be null.wait INNER mtopInstance init.");
        }
    }

    public void updateUploadRemoteConfig() {
        Map<String, String> switchConfigByGroupName = SwitchConfigUtil.getSwitchConfigByGroupName(SwitchConfigUtil.CONFIG_GROUP_MTOPSDK_UPLOAD_SWITCH);
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, "[updateUploadRemoteConfig] uploadConfigItemsMap=" + switchConfigByGroupName);
        }
        if (switchConfigByGroupName == null) {
            return;
        }
        String str = switchConfigByGroupName.get(SwitchConfigUtil.SEGMENT_RETRY_TIMES_KEY);
        if (StringUtils.isNotBlank(str)) {
            try {
                int i = Integer.parseInt(str);
                if (i >= 0) {
                    this.segmentRetryTimes = i;
                }
            } catch (Exception unused) {
                TBSdkLog.m86617w(TAG, "[updateUploadRemoteConfig]parse segmentRetryTimes error,segmentRetryTimesStr=" + str);
            }
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[updateUploadRemoteConfig]remote segmentRetryTimesStr=" + str + ",segmentRetryTimes=" + this.segmentRetryTimes);
            }
        }
        String str2 = switchConfigByGroupName.get(SwitchConfigUtil.UPLOAD_THREAD_NUMS_KEY);
        if (StringUtils.isNotBlank(str)) {
            try {
                int i2 = Integer.parseInt(str2);
                if (i2 >= 0) {
                    this.uploadThreadNums = i2;
                }
            } catch (Exception unused2) {
                TBSdkLog.m86617w(TAG, "[updateUploadRemoteConfig]parse uploadThreadNums error,uploadThreadNumsStr=" + str2);
            }
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[updateUploadRemoteConfig]remote uploadThreadNumsStr=" + str2 + ",uploadThreadNums=" + this.uploadThreadNums);
            }
        }
    }

    private String getConfigItemByKey(String str, String str2) {
        String str3 = null;
        try {
            Map<String, String> map = this.configItemsMap;
            if (map != null) {
                str3 = map.get(str);
            }
        } catch (Exception e) {
            TBSdkLog.m86620w(TAG, "[getConfigItemByKey] get config item error; key=" + str, e);
        }
        return str3 == null ? str2 : str3;
    }

    public void loadLocalConfig(Context context) {
        String configItem;
        try {
            configItem = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.USE_SECURITY_ADAPTER);
        } catch (Throwable unused) {
            configItem = "";
        }
        try {
            if (StringUtils.isNotBlank(configItem)) {
                this.useSecurityAdapter = Integer.parseInt(configItem);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local useSecurityAdapterSwitchConfig=" + configItem + ",useSecurityAdapter=" + this.useSecurityAdapter);
                }
            }
            String configItem2 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.OPEN_PREFETCH);
            if (StringUtils.isNotBlank(configItem2)) {
                this.prefetch = Boolean.parseBoolean(configItem2);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local openPrefetchStr=" + configItem2 + ",prefetch=" + this.prefetch);
                }
            }
            String configItem3 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.PROCESS_BG_METHOD);
            if (StringUtils.isNotBlank(configItem3)) {
                this.processBgMethodNew = Boolean.parseBoolean(configItem3);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local processBgMethodNewStr=" + configItem3 + ",method=" + this.processBgMethodNew);
                }
            }
            String configItem4 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ENABLE_FULL_TRACE_ID);
            if (StringUtils.isNotBlank(configItem4)) {
                this.enableFullTraceId = Boolean.parseBoolean(configItem4);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local enableFullTraceIdStr=" + configItem4 + ",enable=" + this.enableFullTraceId);
                }
            }
            String configItem5 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ENABLE_FALCO_ID);
            if (StringUtils.isNotBlank(configItem5)) {
                this.enableFalcoId = Boolean.parseBoolean(configItem5);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local enableFalcoIdStr=" + configItem5 + ",enable=" + this.enableFalcoId);
                }
            }
            String configItem6 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ENABLE_EXTDATA_ALIGIN_IOS);
            if (StringUtils.isNotBlank(configItem6)) {
                this.enableExtDataAlignIos = Boolean.parseBoolean(configItem6);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local extTypeAlignIosConfig=" + configItem6 + ",enable=" + this.enableExtDataAlignIos);
                }
            }
            String configItem7 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ENABLE_RESPONSE_HEADER);
            if (StringUtils.isNotBlank(configItem7)) {
                this.responseHeader = Boolean.parseBoolean(configItem7);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local enableResponseHeader=" + configItem7 + ",enable=" + this.responseHeader);
                }
            }
            String configItem8 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ALLOW_REMOVE_DEVICE_INFO);
            if (StringUtils.isNotBlank(configItem8)) {
                this.removeDeviceInfo = Boolean.parseBoolean(configItem8);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local allowRemoveDeviceInfo=" + configItem8 + ",allow=" + this.removeDeviceInfo);
                }
            }
            String configItem9 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ALLOW_REMOVE_WIFI_INFO);
            if (StringUtils.isNotBlank(configItem9)) {
                this.removeWifiInfo = Boolean.parseBoolean(configItem9);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local removeWifiInfo=" + configItem9 + ",allow=" + this.removeWifiInfo);
                }
            }
            String configItem10 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.OPT_H5_LOGIN_TIMEOUT);
            if (StringUtils.isNotBlank(configItem10)) {
                this.optH5LoginTimeout = Boolean.parseBoolean(configItem10);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local optH5LoginTimeout=" + configItem10 + ",allow=" + this.optH5LoginTimeout);
                }
            }
            String configItem11 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.DYNAMIC_INJECT_MTOP_INSTANCE);
            if (StringUtils.isNotBlank(configItem11)) {
                this.dynamicInjectMtopInstance = Boolean.parseBoolean(configItem11);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local dynamicInjectMtopInstance=" + configItem11 + ",allow=" + this.dynamicInjectMtopInstance);
                }
            }
            String configItem12 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.FETCH_REMOTE_MTOP_INSTANCE);
            if (StringUtils.isNotBlank(configItem12)) {
                this.fetchRemoteMtopInstance = Boolean.parseBoolean(configItem12);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local fetchRemoteMtopInstance=" + configItem12 + ",allow=" + this.fetchRemoteMtopInstance);
                }
            }
            String configItem13 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.SIGN_DEGRADED_API_LIST2);
            if (StringUtils.isNotBlank(configItem13)) {
                this.signDegradedApiList2 = configItem13;
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local signDegradedApiList2Str=" + configItem13 + ",allow=" + this.signDegradedApiList2);
                }
            }
            String configItem14 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.UNIT_PROTECT_ENABLE);
            if (StringUtils.isNotBlank(configItem14)) {
                this.unitProtectEnable = Boolean.parseBoolean(configItem14);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local unitProtectEnableStr=" + configItem14 + ",enable=" + this.unitProtectEnable);
                }
            }
            String configItem15 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.SSR_SUPPORT_ZSTD);
            if (StringUtils.isNotBlank(configItem15)) {
                this.ssrSupportZstd = Boolean.parseBoolean(configItem15);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local ssrSupportZstdStr=" + configItem15 + ",enable=" + this.ssrSupportZstd);
                }
            }
            String configItem16 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.UNIT_CALIBRATION_ENABLE);
            if (StringUtils.isNotBlank(configItem16)) {
                this.unitCalibrationEnable = Boolean.parseBoolean(configItem16);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local unitCalibrationEnableStr=" + configItem16 + ",enable=" + this.unitCalibrationEnable);
                }
            }
            String configItem17 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.SEC_PIPU_HEADER_ENABLE);
            if (StringUtils.isNotBlank(configItem17)) {
                this.secPipuHeaderEnable = Boolean.parseBoolean(configItem17);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local secPipuHeaderEnableStr=" + configItem17 + ",enable=" + this.secPipuHeaderEnable);
                }
            }
            String configItem18 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.XSTATE_OPT_ENABLE);
            if (StringUtils.isNotBlank(configItem18)) {
                this.xstateOptEnable = Boolean.parseBoolean(configItem18);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i(TAG, "[loadLocalConfig]local xstateOptEnableStr=" + configItem18 + ",enable=" + this.xstateOptEnable);
                }
            }
        } catch (Throwable unused2) {
            TBSdkLog.m86610e(TAG, "[loadLocalConfig]parse local useSecurityAdapter error, useSecAdapterStr=" + configItem);
        }
        try {
            String configItem19 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ENABLE_LONG_PARAM_OPTIMIZE);
            if (StringUtils.isNotBlank(configItem19)) {
                this.enableLongParamOptimize = Boolean.parseBoolean(configItem19);
            }
            String configItem20 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.SWITCH_TO_POST_THRESHOLD);
            if (StringUtils.isNotBlank(configItem20)) {
                this.switchToPostThreshold = Long.parseLong(configItem20);
            }
            String configItem21 = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.HEADER_CUT_THRESHOLD);
            if (StringUtils.isNotBlank(configItem21)) {
                this.headerCutThreshold = Integer.parseInt(configItem21);
            }
            this.allowSwitchToPostApiList = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ALLOW_SWITCH_TO_POST_API_LIST_KEY);
            this.allowPageUrlCutApiList = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ALLOW_PAGE_URL_CUT_API_LIST_KEY);
            this.allowRefererCutApiList = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ALLOW_REFERER_CUT_API_LIST_KEY);
            this.allowCustomPrefetchExpiredTimeApiList = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.PREFETCH_EXPIRED_TIME_API_LIST_KEY);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[loadLocalConfig]enableLongParamOptimize = " + this.enableLongParamOptimize + ", switchToPostThreshold=" + this.switchToPostThreshold + ", headerCutThreshold=" + this.headerCutThreshold + ", allowSwitchToPostApiList=" + this.allowSwitchToPostApiList + ", allowPageUrlCutApiList=" + this.allowPageUrlCutApiList + ", allowRefererCutApiList=" + this.allowRefererCutApiList + ", allowCustomPrefetchExpiredTimeApiList=" + this.allowCustomPrefetchExpiredTimeApiList);
            }
        } catch (Throwable unused3) {
            TBSdkLog.m86610e(TAG, "[loadLocalConfig]parse local long_param_optimize error.");
        }
        this.signDegradedApiList = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.SIGN_DEGRADED_API_LIST);
        this.jsBridgeTimeoutApiList = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.JS_BRIDGE_TIMEOUT_API_LIST);
        this.supportZstdApiList = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.SUPPORT_ZSTD_API_LIST);
        this.cookieDisableApiList = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.COOKIE_DISABLE_API_LIST);
        this.mtopGlobalHeadersList = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.MTOP_GLOBAL_HEADER_KEY);
        this.ssrGlobalHeadersList = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.SSR_GLOBAL_HEADER_KEY);
        SignDegradedUtils.initSignDegradedList(context);
    }

    public void loadLocalChannelLazyConfig(Context context) {
        String configItem = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ENABLE_CHANNEL_LAZY);
        if (StringUtils.isNotBlank(configItem)) {
            this.enableChannelLazy = "true".equalsIgnoreCase(configItem);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[setChannelLazyConfig]remote channelLazyConfig=" + configItem + ",enable=" + this.enableChannelLazy);
            }
        }
    }

    public void loadLocalWidgetConfig(Context context) {
        String configItem = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.WIDGET_USE_LOCAL_DATA);
        if (StringUtils.isNotBlank(configItem)) {
            this.isWidgetUseLocalData = "true".equalsIgnoreCase(configItem);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i(TAG, "[isWidgetUseLocalData]remote isWidgetUseLocalDataStr=" + configItem + ",isWidgetUseLocalData=" + this.isWidgetUseLocalData);
            }
        }
    }

    public void loadLocalUserAgentConfig(Context context) {
        String configItem = ConfigStoreManager.getInstance().getConfigItem(context, ConfigStoreManager.MTOP_CONFIG_STORE, "", SwitchConfigUtil.ADD_DEVICE_TYPE);
        if (StringUtils.isNotBlank(configItem)) {
            this.uaAddDeviceType = Boolean.parseBoolean(configItem);
        }
    }
}
