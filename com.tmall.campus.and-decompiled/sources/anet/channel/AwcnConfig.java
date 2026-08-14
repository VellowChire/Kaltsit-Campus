package anet.channel;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.heartbeat.IHeartbeat;
import anet.channel.session.dns.DnsNavConfigTask;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.StrategyTemplate;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ABSwitchUtils;
import anet.channel.util.ALog;
import anet.channel.util.SharePreferencesUtils;
import anet.channel.util.Utils;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.RomHelper;
import p007cj.mobile.utils.videocache.Pinger;

/* JADX INFO: loaded from: classes.dex */
public class AwcnConfig {
    public static final CopyOnWriteArrayList<String> ALLOW_ALL_PATH = new CopyOnWriteArrayList<>();
    public static volatile boolean isAccsSessionCreateForbiddenInBg = false;
    public static volatile boolean isHttpsSniEnable = true;
    public static volatile boolean isHorseRaceEnable = true;
    public static volatile boolean ipv6Enable = true;
    public static volatile boolean isIpv6OnlyEnable = true;
    public static volatile boolean isAllowConvertIPv4ToIPv6 = false;
    public static volatile boolean isIpv6RectificationEnable = true;
    public static boolean isAsyncLoadStrategyEnable = false;
    public static boolean isAsyncIpStackDetect = false;
    public static volatile boolean isTbNextLaunch = false;
    public static volatile boolean isNetworkDetectEnable = false;
    public static volatile boolean isMTUDetectEnable = false;
    public static volatile boolean isMTUConnectOptimize = false;
    public static volatile int accsReconnectionDelayPeriod = 10000;
    public static volatile boolean isHttp3Enable = true;
    public static volatile int xquicCongControl = -1;
    public static volatile boolean isCookieHeaderRedundantFix = true;
    public static volatile boolean isSendConnectInfoByService = true;
    public static volatile CopyOnWriteArrayList<String> httpDnsNotifyWhiteList = null;
    public static CopyOnWriteArrayList<String> http3BlackList = null;
    public static CopyOnWriteArrayList<String> http3WhiteList = null;
    public static CopyOnWriteArrayList<String> http3VipBlackList = null;
    public static CopyOnWriteArraySet<String> lunchAfterAmdcList = null;
    public static volatile boolean isHttp3DefaultEnable = true;
    public static CopyOnWriteArrayList<String> http3DefaultWhiteList = null;
    public static CopyOnWriteArrayList<String> http3_1RttWhiteList = null;
    public static CopyOnWriteArrayList<String> http3_0RttWhiteList = null;
    public static CopyOnWriteArrayList<String> http3DisabledWhiteList = null;
    public static CopyOnWriteArrayList<String> qosBizWhiteList = null;
    public static CopyOnWriteArrayList<String> qosHostWhiteList = null;
    public static boolean isLastStatusNoneOpt = false;
    public static CopyOnWriteArrayList<String> http3NetworkChangeWhiteList = null;
    public static boolean isPreSessionOptEnable = true;
    public static CopyOnWriteArrayList<String> preSessionWhiteList = null;
    public static ConcurrentHashMap<String, Integer> usePreSessionMap = null;
    public static boolean isStrategyCompareEnable = true;
    public static volatile boolean isHttp3PreHostEnable = true;
    public static volatile boolean isPreHostMccNotUseEnable = false;
    public static volatile boolean isHttp3ReconnectEnable = true;
    public static volatile boolean isReqFecSizeOptEnable = false;
    public static ConcurrentHashMap<String, List<String>> reqFecUpSizeWhiteList = null;
    public static ConcurrentHashMap<String, List<String>> reqFecSizeWhiteList = null;
    public static volatile boolean isAllowNetFullLowLatencyEnable = false;
    public static volatile long pingTime = 200;
    public static ConcurrentHashMap<String, List<String>> allowFullLowLatencyUrlWhiteList = null;
    public static ConcurrentHashMap<String, List<String>> mtuWhiteList = null;
    public static long fgSendAmdcIntervalTime = 60000;
    public static long lazyLoadTnetSecTime = 15000;
    public static boolean isLaunchOptEnable = false;
    public static boolean isAmdcStrategyOptEnable = true;
    public static long mtopAmdcThreshold = 604800000;
    public static long otherAmdcThreshold = C5735bn.f21294e;
    public static long amdcClearThreshold = 1209600000;
    public static long longAmdcThreshold = 2592000000L;
    public static volatile CopyOnWriteArrayList<String> mtopAmdcWhiteList = null;
    public static volatile CopyOnWriteArrayList<String> longAmdcWhiteList = null;
    public static boolean isAmdcStrategyUpdateEnable = false;
    public static volatile String multiPathUserToastText = null;
    public static volatile int multiPathToastTireTime = 168;
    public static boolean isZstdDictDecompressMtopEnable = false;
    public static String preHotStr = null;
    public static boolean isLaunchOptOpened = true;
    public static boolean isLaunchOptV1Opened = true;
    public static boolean isLaunchOptV2Opened = true;
    public static boolean isNotAllowCookieOpened = true;
    public static long cookieRetryTime = 10;
    public static boolean isAmdcPriorityUpdateEnable = false;
    public static boolean isCookieOptEnable = false;
    public static volatile int waitThreadCount = 8;
    public static volatile long recentWinTime = 15000;
    public static volatile long updateMetricsTime = 5000;
    public static volatile CopyOnWriteArrayList<String> exceptionDetectUrlList = null;
    public static volatile CopyOnWriteArrayList<String> httpDetectWhiteList = null;
    public static volatile boolean isHttpDetectEnable = true;
    public static volatile boolean isDetectCenterEnable = true;
    public static volatile boolean isMultiPathMonitorEnable = true;
    public static CopyOnWriteArrayList<String> multiPathHarmonyWhiteList = null;
    public static AtomicBoolean initialized = new AtomicBoolean(false);
    public static AtomicBoolean initializedAsync = new AtomicBoolean(false);
    public static volatile boolean isIpv6DetectEnable = true;
    public static volatile boolean isTicketStoreUpgrade = true;
    public static volatile boolean isTunnelEnable = true;
    public static volatile boolean isOkHttpEnable = true;
    public static CopyOnWriteArrayList<String> okhttpHostWhiteList = null;
    public static CopyOnWriteArrayList<String> okhttpPreBuildList = null;
    public static CopyOnWriteArrayList<String> socketBoostHostWhiteList = null;
    public static volatile boolean isRTTDetectEnable = true;
    public static volatile boolean isSessionReuseOptimized = false;
    public static volatile boolean isMPQuicConfigSwitch = true;
    public static volatile boolean isMPQuicUserSwitch = false;
    public static volatile boolean isComplexConnectEnable = true;
    public static volatile CopyOnWriteArrayList<String> complexConnectWhiteList = null;
    public static volatile long complexConnectDelayTime = 250;
    public static volatile boolean isEagainOptimizeEnable = true;
    public static volatile long channelAmdcTtl = 2;
    public static boolean isDecompressOpened = false;
    public static boolean isIpv6DetectOptEnable = false;
    public static boolean isSessionOptEnable = false;
    public static boolean isShortLinkConnectEnable = true;
    public static boolean isUplinkEncodeOpened = true;
    public static boolean isUplinkEncodeUpdateOpened = false;
    public static volatile boolean isSmoothReconnectEnable = true;
    public static volatile boolean isSmoothReconnectOptOpened = false;
    public static boolean isWifiUnavailableUseCellOptOpened = false;
    public static boolean isBgNotForceCellOptOpened = false;
    public static boolean isReplaceStrategyOpened = false;
    public static boolean isVpnDetectRacingOpened = false;
    public static boolean isWifiDetectOptOpened = false;
    public static CopyOnWriteArrayList<String> wifiFgForceCellWhiteList = null;
    public static volatile int continueTimeoutCount = 6;
    public static volatile int periodTimeoutCount = 3;
    public static volatile long periodTime = 5;
    public static volatile long detectIntervalTime = 60;
    public static volatile int detectReadTimeOut = 2000;
    public static volatile long allowUseCellFlowSize = 50;
    public static volatile CopyOnWriteArrayList<String> urlMonitorRequestList = null;
    public static volatile CopyOnWriteArrayList<String> supportStreamingParserList = null;
    public static volatile CopyOnWriteArrayList<String> allowNoCookieList = null;
    public static long interceptorOptType = 0;
    public static boolean isGzipDecompressOpend = false;
    public static boolean isZstdStreamDecompressOpened = true;
    public static boolean isMultiConnectOpened = true;
    public static boolean isAccessPointStatus = false;
    public static volatile ConcurrentHashMap<String, List<String>> accessPointWhiteList = null;
    public static boolean isVpnChangeDetectOpened = true;
    public static boolean isXquicRemoteEnable = true;
    public static boolean isHandoverSignalOpened = false;
    public static boolean isZstdDictDecompressOpened = false;
    public static ConcurrentHashMap<String, List<String>> zstdDictDecompressWhiteList = null;
    public static boolean isZstdDictDecompressChannelEnable = true;
    public static boolean isAmdcLocationRetryEnable = true;
    public static int zstdFileMaxCount = 10;
    public static int zstdDictMaxCount = 10;
    public static long zstdDictMaxLength = 4194304;
    public static long zstdPerDictMaxLength = 256000;
    public static long zstdDictProtectUpdateTime = C12930bg.f54279s;
    public static long zstdLinkDictIntervalTime = 300000;
    public static long zstdDictFailIntervalTime = 300000;
    public static long zstdDictFailCount = 5;
    public static boolean isAccessPointOpened = false;
    public static boolean isTnetForcePubKey = false;
    public static boolean isSslSpOptEnable = false;
    public static boolean isReqForceCellEnable = false;
    public static boolean isVpnOptOpened = true;
    public static volatile boolean isVpnFastDegradeEnable = true;
    public static volatile boolean isVpnFastDegradeABEnable = true;
    public static volatile ConcurrentHashMap<String, List<String>> vpnFastDegradeHostWhiteList = null;
    public static volatile CopyOnWriteArrayList<String> vpnFastDegradBizIdWhiteList = null;
    public static volatile CopyOnWriteArrayList<String> reqForceCellWhiteList = null;
    public static long vpnListenTimeInterval = 1500;
    public static long vpnFastDegradTime = 1200;
    public static int amdcTimeout = 3000;
    public static long amdcLightTime = 15000;
    public static long vpnFgChangeCount = 5;
    public static volatile CopyOnWriteArrayList<String> vpnProxySessionWhiteList = null;
    public static volatile CopyOnWriteArrayList<String> multiConnectWhiteList = null;
    public static volatile CopyOnWriteArrayList<String> uplinkEncodeHostWhiteList = null;
    public static volatile ConcurrentHashMap<String, List<String>> uplinkEncodeUrlWhiteList = null;
    public static volatile CopyOnWriteArrayList<String> ipv6DowngradeWhiteList = null;
    public static volatile ConcurrentHashMap<String, List<String>> presetHostHttp3WhiteList = null;
    public static volatile ConcurrentHashMap<String, List<String>> presetHostHttp2WhiteList = null;
    public static volatile ConcurrentHashMap<String, List<String>> presetHostWhiteList = null;
    public static volatile ConcurrentHashMap<String, Integer> mtopInterceptorWhiteList = null;
    public static volatile ConcurrentHashMap<String, List<String>> sceneBWEstimatorListList = null;
    public static long savePowerTimeInterval = 60000;
    public static volatile CopyOnWriteArrayList<String> detectHostWhiteList = null;
    public static volatile CopyOnWriteArrayList<String> cookiePrintLogWhiteList = null;
    public static volatile CopyOnWriteArrayList<String> acceptEncodeWhiteList = null;
    public static boolean isDownloadAsyncSwitch = false;
    public static boolean isQoSQueueABSwitch = false;
    public static boolean isQoSPacingABSwitch = true;
    public static boolean isQoSRecvWndABSwitch = false;
    public static volatile ConcurrentHashMap<String, List<String>> rumParamsMap = null;
    public static double[] THV_WIFI = {39.0d, 950.0d, 2954.0d, 892.0d, 0.5d, 63.0d, 318.0d, 783.0d, 379.0d, 0.5d, 4575.0d, 110.0d, 229.0d, 97.0d, 10223.0d, 36.0d, 68.0d, 50.0d};
    public static double[] THV_CELL = {51.0d, 2009.0d, 4552.0d, 1624.0d, 0.56d, 67.0d, 587.0d, 1317.0d, 598.0d, 0.5d, 5606.0d, 154.0d, 305.0d, 158.0d, 11864.0d, 65.0d, 105.0d, 77.0d};
    public static CopyOnWriteArrayList<String> qosReferList = null;
    public static int qosDelayUnit = 100;
    public static boolean rangeBoostOpen = true;
    public static long fragmentFileLengthThreshold = 3145728;
    public static long fragmentSize = 1048576;
    public static int networkQosSmoothWindowSize = 32;
    public static double cell5GBandwidthQualityCoeff = 1.0d;
    public static double cell4GBandwidthQualityCoeff = 1.0d;
    public static double doublePathsSlipdownCoeff = 0.20000000298023224d;
    public static int recvBpsLimitation = 1048576;
    public static double robustSpeedThreshold = 1250.0d;
    public static double poorSpeedThreshold = 100.0d;
    public static long qualityNotifyMinInterval = 5000;
    public static volatile boolean isSpdyOfflineEnable = false;
    public static boolean isRepeatThreadUseVirtualThread = true;
    public static volatile boolean isAllowForceAmdcEnable = true;
    public static volatile boolean isAllowForceFgAmdcEnable = false;
    public static boolean isAmdcLimitEnable = false;
    public static double amdcLimitRate = 0.5d;
    public static boolean isReqConfigEnable = false;
    public static boolean isNetworkInfoEnable = false;
    public static boolean isBgSocketEnable = true;
    public static boolean isMTUConnectUpdate = false;
    public static boolean isRemoteCriticalPlan = false;
    public static volatile ArrayList<DnsNavConfigTask> dnsNavTasksList = null;
    public static boolean isAmdcParcelableOrangeEnable = false;
    public static boolean isAmdcParcelableABEnable = false;
    public static AtomicBoolean firstSetAmdcParcelable = new AtomicBoolean(true);
    public static boolean isAmdcParcelableEnable = false;
    public static boolean isLaunchStrategyABEnable = false;
    public static boolean isH3DetectStrategyFilterEnable = false;
    public static boolean isStackUnknownBuildStrategyEnable = false;
    public static boolean isStrategyRetryEnable = false;
    public static boolean isStrategyTimelyUpdateEnable = false;
    public static volatile CopyOnWriteArrayList<String> strategyTimelyUpdateHostWhiteList = null;
    public static boolean isStrategyOptABEnable = false;
    public static boolean isCancelHardExpiryEnable = false;
    public static boolean isAllowRetryUseLongLinkEnable = false;
    public static CopyOnWriteArrayList<String> allowRetryUseLongLinkWhiteList = null;
    public static boolean isFixWriteStreamErrorEnable = true;
    public static boolean isSupportSetWaitTimeout = false;
    public static boolean isMTUWifiOptEnable = false;
    public static boolean isProcessNameUpdateEnable = false;
    public static boolean isHeaderIgnoreCaseEnable = false;

    public static void init(Context context) {
        if (initialized.compareAndSet(false, true)) {
            Boolean boolIsABGlobalFeatureOpened = ABSwitchUtils.isABGlobalFeatureOpened(context, "Amdc_Parcelable_Enable_AB");
            if (boolIsABGlobalFeatureOpened != null) {
                setAmdcParcelableABEnable(boolIsABGlobalFeatureOpened.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened2 = ABSwitchUtils.isABGlobalFeatureOpened(context, "Amdc_Launch_Strategy_Enable_AB");
            if (boolIsABGlobalFeatureOpened2 != null) {
                setLaunchStrategyABEnable(boolIsABGlobalFeatureOpened2.booleanValue());
            }
            Boolean boolIsABGlobalFeatureOpened3 = ABSwitchUtils.isABGlobalFeatureOpened(context, "Strategy_Opt_Enable_AB");
            if (boolIsABGlobalFeatureOpened2 != null) {
                setStrategyOptABEnable(boolIsABGlobalFeatureOpened3.booleanValue());
            }
            SharedPreferences corePreferences = SharePreferencesUtils.getCorePreferences(context);
            preHotStr = corePreferences.getString("network_pre_hot_str", null);
            initPreHotStr();
            initCoreSp(corePreferences, context);
            boolean z = isLaunchOptV1Opened;
            isAsyncIpStackDetect = z;
            isAsyncLoadStrategyEnable = z;
        }
    }

    public static void initAsync(final Context context) {
        if (initializedAsync.compareAndSet(false, true)) {
            if (isLaunchOptV1Opened()) {
                ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anet.channel.AwcnConfig.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AwcnConfig.doInitTask(context);
                    }
                });
            } else {
                doInitTask(context);
            }
        }
    }

    public static void initPreHotStr() {
        try {
            String str = preHotStr;
            if (str == null || str.isEmpty()) {
                return;
            }
            JSONObject jSONObject = new JSONObject(preHotStr);
            isLaunchOptOpened = jSONObject.optBoolean("network_launch_opt_open");
            isLaunchOptV1Opened = jSONObject.optBoolean("network_launch_opt_v1_open");
            isLaunchOptV2Opened = jSONObject.optBoolean("network_launch_opt_v2_open");
        } catch (Throwable th) {
            isLaunchOptOpened = true;
            isLaunchOptV1Opened = true;
            isLaunchOptV2Opened = true;
            ALog.m356e("awcn.AwcnConfig", "AwcnConfig initPreHotStr fail! ", null, "t", th);
        }
    }

    public static void initCoreSp(SharedPreferences sharedPreferences, Context context) {
        if (sharedPreferences == null) {
            try {
                sharedPreferences = SharePreferencesUtils.getCorePreferences(context);
            } catch (Throwable th) {
                isLaunchOptEnable = false;
                isCookieOptEnable = false;
                isRepeatThreadUseVirtualThread = true;
                isAmdcStrategyOptEnable = true;
                isNotAllowCookieOpened = true;
                isSslSpOptEnable = false;
                isAmdcStrategyUpdateEnable = false;
                cookieRetryTime = 10L;
                isStrategyCompareEnable = true;
                isAllowForceAmdcEnable = true;
                fgSendAmdcIntervalTime = 60000L;
                isAmdcLimitEnable = false;
                amdcLimitRate = 0.5d;
                isReqConfigEnable = false;
                isAllowForceFgAmdcEnable = false;
                isBgSocketEnable = true;
                isMTUConnectUpdate = false;
                isRemoteCriticalPlan = false;
                isAmdcParcelableOrangeEnable = false;
                isNetworkInfoEnable = false;
                isH3DetectStrategyFilterEnable = false;
                isStackUnknownBuildStrategyEnable = false;
                isStrategyRetryEnable = false;
                isStrategyTimelyUpdateEnable = false;
                isFixWriteStreamErrorEnable = true;
                isCancelHardExpiryEnable = false;
                ALog.m356e("awcn.AwcnConfig", "AwcnConfig initCoreSp fail! ", null, "t", th);
                return;
            }
        }
        isLaunchOptEnable = sharedPreferences.getBoolean("NETWORK_LAUNCH_OPT_ENABLE", false);
        isCookieOptEnable = sharedPreferences.getBoolean("NETWORK_COOKIE_OPT_ENABLE", false);
        isRepeatThreadUseVirtualThread = sharedPreferences.getBoolean("NETWORK_REPEAT_THREAD_VIRTUAL_ENABLE", true);
        isAmdcStrategyOptEnable = sharedPreferences.getBoolean("NETWORK_AMDC_STRATEGY_OPT_ENABLE", true);
        isNotAllowCookieOpened = sharedPreferences.getBoolean("NETWORK_COOKIE_OPT_V2_OPENED", true);
        isSslSpOptEnable = sharedPreferences.getBoolean("NETWORK_SSL_SP_OPT_ENABLE", false);
        setAllowRetryUseLongLinkWhiteList(sharedPreferences.getString("ALLOW_RETRY_USE_LONG_LINK_WHITE_LIST_KEY", null));
        isAmdcStrategyUpdateEnable = sharedPreferences.getBoolean("NETWORK_AMDC_STRATEGY_UPDATE_ENABLE", false);
        set0RttHttp3WhiteList(sharedPreferences.getString("network_http3_0rtt_write_list", null));
        cookieRetryTime = sharedPreferences.getInt("NETWORK_COOKIE_RETRY_TIME", 10);
        isStrategyCompareEnable = sharedPreferences.getBoolean("NETWORK_STRATEGY_COMPARE_ENABLE", true);
        isAllowForceAmdcEnable = sharedPreferences.getBoolean("NETWORK_ALLOW_FORCE_AMDC_ENABLE", true);
        fgSendAmdcIntervalTime = sharedPreferences.getLong("FG_SEND_AMDC_INTERVAL_TIME", 60000L);
        setAmdcLimitEnable(sharedPreferences.getString("NETWORK_LIMIT_AMDC_ENABLE", null));
        isReqConfigEnable = sharedPreferences.getBoolean("NETWORK_REQ_CONFIG_ENABLE", false);
        isAllowForceFgAmdcEnable = sharedPreferences.getBoolean("NETWORK_FG_AMDC_ENABLE", false);
        isBgSocketEnable = sharedPreferences.getBoolean("NETWORK_BG_SOCKET_ENABLE", true);
        isMTUConnectUpdate = sharedPreferences.getBoolean("NETWORK_MTU_CONNECT_UPDATE_ENABLE", false);
        isRemoteCriticalPlan = sharedPreferences.getBoolean("NETWORK_REMOTE_CRITICAL_PLAN_ENABLE", false);
        setPresetHostHttp3WhiteList(sharedPreferences.getString("network_pre_host_http3_white_list", null));
        setPresetHostHttp2WhiteList(sharedPreferences.getString("network_pre_host_http2_white_list", null));
        setIpv6DowngradeWhiteList(sharedPreferences.getString("network_ipv6_down_grade_host_white_list_key", null));
        setHttp3DisabledWhiteList(sharedPreferences.getString("network_http3_disable_host_white_list_key", null));
        isAmdcParcelableOrangeEnable = sharedPreferences.getBoolean("network_amdc_parcelable_key", false);
        isNetworkInfoEnable = sharedPreferences.getBoolean("network_info_enable_key", false);
        isH3DetectStrategyFilterEnable = sharedPreferences.getBoolean("network_h3_strategy_filter_enable_key", false);
        isStackUnknownBuildStrategyEnable = sharedPreferences.getBoolean("network_stack_unknown_build_strategy_enable_key", false);
        isStrategyRetryEnable = sharedPreferences.getBoolean("network_strategy_retry_enable_key", false);
        isStrategyTimelyUpdateEnable = sharedPreferences.getBoolean("network_strategy_timely_update_enable_key", false);
        isFixWriteStreamErrorEnable = sharedPreferences.getBoolean("network_fix_write_stream_error_enable_key", true);
        isCancelHardExpiryEnable = sharedPreferences.getBoolean("network_cancel_hard_expiry_enable_key", false);
    }

    public static void doInitTask(Context context) {
        setHarmonyWhiteList(SharePreferencesUtils.getCorePreferences(context).getString("multi_path_harmony_white_list", "[\"2.0.0\",\"3.0.0\"]"));
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        isMultiPathMonitorEnable = defaultSharedPreferences.getBoolean("multi_path_monitor", true);
        setOkhttpHostWhiteList(defaultSharedPreferences.getString("network_okhttp_white_list", null));
        setOkhttpPreBuildList(defaultSharedPreferences.getString("network_okhttp_pre_build_list", null));
        isIpv6RectificationEnable = defaultSharedPreferences.getBoolean("network_ipv6_rectification", true);
        isTunnelEnable = defaultSharedPreferences.getBoolean("network_tunnel_enable", true);
        isOkHttpEnable = defaultSharedPreferences.getBoolean("network_okhttp_key", true);
        isDecompressOpened = defaultSharedPreferences.getBoolean("NETWORK_DECOMPRESS_ENABLE", false);
        isMTUWifiOptEnable = defaultSharedPreferences.getBoolean("NETWORK_MTU_WIFI_OPT_ENABLE", false);
        isProcessNameUpdateEnable = defaultSharedPreferences.getBoolean("NETWORK_PROCESS_NAME_UPDATE_ENABLE", false);
        isHeaderIgnoreCaseEnable = defaultSharedPreferences.getBoolean("NETWORK_HEADER_IGNORE_CASE_ENABLE", false);
        isSupportSetWaitTimeout = defaultSharedPreferences.getBoolean("NETWORK_SUPPORT_SET_WAIT_TIME_OUT_ENABLE", false);
        isIpv6DetectOptEnable = defaultSharedPreferences.getBoolean("NETWORK_IPV6_DETECT_OPT_OPENED", false);
        isSessionOptEnable = defaultSharedPreferences.getBoolean("NETWORK_SESSION_OPT_ENABLE", false);
        isAllowNetFullLowLatencyEnable = defaultSharedPreferences.getBoolean("NETWORK_ALLOW_NET_FULL_LOW_LATENCY_ENABLE", false);
        isShortLinkConnectEnable = defaultSharedPreferences.getBoolean("NETWORK_SHORT_LINK_ENABLE", true);
        isUplinkEncodeOpened = defaultSharedPreferences.getBoolean("NETWORK_UPLINK_ENCODE_ENABLE", true);
        isUplinkEncodeUpdateOpened = defaultSharedPreferences.getBoolean("NETWORK_UPLINK_ENCODE_UPDATE_ENABLE", false);
        isSmoothReconnectEnable = defaultSharedPreferences.getBoolean("NETWORK_SMOOTH_RECONNECT_ENABLE", true);
        isSmoothReconnectOptOpened = defaultSharedPreferences.getBoolean("NETWORK_SMOOTH_RECONNECT_OPT_OPENED", false);
        isWifiUnavailableUseCellOptOpened = defaultSharedPreferences.getBoolean("NETWORK_WIFI_FG_FORCE_CELL_OPT_ENABLE", false);
        isBgNotForceCellOptOpened = defaultSharedPreferences.getBoolean("NETWORK_BG_NOT_FORCE_CELL_OPT_ENABLE", false);
        isReplaceStrategyOpened = defaultSharedPreferences.getBoolean("NETWORK_REPLACE_STRATEGY_ENABLE", false);
        isVpnDetectRacingOpened = defaultSharedPreferences.getBoolean("NETWORK_VPN_DETECT_RACING_ENABLE", false);
        isWifiDetectOptOpened = defaultSharedPreferences.getBoolean("NETWORK_WIFI_DETECT_OPT_ENABLE", false);
        interceptorOptType = defaultSharedPreferences.getLong("NETWORK_INTERCEPTOR_OPT_TYPE", 0L);
        isSpdyOfflineEnable = defaultSharedPreferences.getBoolean("NETWORK_SPDY_OFFLINE_ENABLE", false);
        isLastStatusNoneOpt = defaultSharedPreferences.getBoolean("NETWORK_LAST_STATUS_NONE_ENABLE", false);
        isPreSessionOptEnable = defaultSharedPreferences.getBoolean("NETWORK_PRE_SESSION_OPT_ENABLE", true);
        isHttp3PreHostEnable = defaultSharedPreferences.getBoolean("NETWORK_HTTP3_PRE_HOST_ENABLE", true);
        isAllowRetryUseLongLinkEnable = defaultSharedPreferences.getBoolean("NETWORK_RETRY_USE_LONG_LINK_ENABLE", false);
        isHttp3ReconnectEnable = defaultSharedPreferences.getBoolean("NETWORK_HTTP3_RECONNECT_ENABLE", true);
        isReqFecSizeOptEnable = defaultSharedPreferences.getBoolean("NETWORK_REQ_FEC_SIZE_OPT_ENABLE", false);
        isAccessPointOpened = defaultSharedPreferences.getBoolean("NETWORK_ACCESS_POINT_ENABLE", false);
        rangeBoostOpen = defaultSharedPreferences.getBoolean("NETWORK_RANGE_BOOST_OPEN", true);
        isReqForceCellEnable = defaultSharedPreferences.getBoolean("NETWORK_REQ_FORCE_CELL_ENABLE", false);
        isTnetForcePubKey = defaultSharedPreferences.getBoolean("NETWORK_TNET_FORCE_PUBKEY_ENABLE", false);
        ipv6Enable = defaultSharedPreferences.getBoolean("NETWORK_IPV6_ENABLE", true);
        isVpnOptOpened = defaultSharedPreferences.getBoolean("NETWORK_VPN_OPT_ENABLE", true);
        isVpnFastDegradeEnable = defaultSharedPreferences.getBoolean("NETWORK_VPN_FAST_DEGRADE_ENABLE", true);
        isVpnChangeDetectOpened = defaultSharedPreferences.getBoolean("NETWORK_VPN_CHANGE_DETECT_ENABLE", true);
        isHandoverSignalOpened = defaultSharedPreferences.getBoolean("NETWORK_HANDOVER_SIGNAL_ENABLE", false);
        isZstdDictDecompressOpened = defaultSharedPreferences.getBoolean("NETWORK_ZSTD_DICT_DECOMPRESS_ENABLE", false);
        isAmdcPriorityUpdateEnable = defaultSharedPreferences.getBoolean("NETWORK_PRIORITY_UPDATE_AMDC_ENABLE", false);
        isZstdDictDecompressMtopEnable = defaultSharedPreferences.getBoolean("NETWORK_ZSTD_DICT_DECOMPRESS_MTOP_ENABLE", false);
        isZstdDictDecompressChannelEnable = defaultSharedPreferences.getBoolean("NETWORK_ZSTD_DICT_DECOMPRESS_CHANNEL_ENABLE", true);
        isAmdcLocationRetryEnable = defaultSharedPreferences.getBoolean("NETWORK_AMDC_LOCATION_RETRY_ENABLE", true);
        isXquicRemoteEnable = defaultSharedPreferences.getBoolean("NETWORK_XQUIC_REMOTE_ENABLE", true);
        isPreHostMccNotUseEnable = defaultSharedPreferences.getBoolean("NETWORK_PRE_HOST_MCC_ENABLE", false);
        set1RttHttp3WhiteList(defaultSharedPreferences.getString("network_http3_1rtt_write_list", null));
        setDetectHostWhiteList(defaultSharedPreferences.getString("network_h3_detect_domain_write_list", null));
        setStrategyTimelyUpdateWhiteList(defaultSharedPreferences.getString("network_strategy_timely_update_domain_write_list", null));
        setCookiePrintLogHostWhiteList(defaultSharedPreferences.getString("network_cookie_log_domain_write_list", null));
        setAcceptEncodeHostWhiteList(defaultSharedPreferences.getString("network_accept_encode_domain_write_list", null));
        setMultiConnectWhiteList(defaultSharedPreferences.getString("network_multi_connect_white_list", null));
        setMtopAmdcWhiteList(defaultSharedPreferences.getString("network_mtop_amdc_white_list", null));
        setLongAmdcWhiteList(defaultSharedPreferences.getString("network_long_amdc_white_list", null));
        setMtopInterceptorWhiteList(defaultSharedPreferences.getString("network_mtop_interceptor_host_white_list", null));
        setMtopInterceptorWhiteList(defaultSharedPreferences.getString("network_mtop_interceptor_host_white_list", null));
        setUplinkEncodeHostWhiteList(defaultSharedPreferences.getString("network_uplink_compress_host_white_list", null));
        setAllowFullLowLatencyUrlWhiteList(defaultSharedPreferences.getString("network_low_latency_url_white_list_key", null));
        setMtuWhiteList(defaultSharedPreferences.getString("network_mtu_white_list_key", null));
        setUplinkEncodeUrlWhiteList(defaultSharedPreferences.getString("network_uplink_compress_url_white_list", null));
        setRumParams(defaultSharedPreferences.getString("network_rum_params_list_key", null));
        setSceneBWEstimatorList(defaultSharedPreferences.getString("network_scene_bwe_estimator_list_key", null));
        setPresetHostWhiteList(defaultSharedPreferences.getString("network_pre_host_white_list", null));
        setVpnProxySessionWhiteList(defaultSharedPreferences.getString("network_vpn_proxy_session_write_list", null));
        setVpnFastDegradeHostWhiteList(defaultSharedPreferences.getString("network_vpn_fast_degrade_host_write_list", null));
        setReqFecSizeWhiteList(defaultSharedPreferences.getString("network_req_fec_size_white_list", null));
        setReqFecUpSizeWhiteList(defaultSharedPreferences.getString("network_req_fec_up_size_white_list", null));
        setVpnFastDegradBizIdWhiteList(defaultSharedPreferences.getString("network_vpn_fast_degrade_biz_id_write_list", null));
        setReqForceCellWhiteList(defaultSharedPreferences.getString("network_req_force_cell_write_list", null));
        setZstdDictDecompressWhiteList(defaultSharedPreferences.getString("network_zstd_dict_white_list", null));
        setLunchAfterAmdcList(defaultSharedPreferences.getString("network_lunch_after_amdc_white_list", null));
        setAmdcStrategyThreshold(defaultSharedPreferences.getString("network_amdc_strategy_threshold_list", null));
        setZstdDictThreshold(defaultSharedPreferences.getString("zstd_dict_threshold_key", null));
        setZstdDictFailConfig(defaultSharedPreferences.getString("zstd_dict_fail_config_key", null));
        setWifiFgForceCellWhiteList(defaultSharedPreferences.getString("network_wifi_fg_force_cell_white_list", null));
        setUrlMonitorRequestList(defaultSharedPreferences.getString("network_url_monitor_request_white_list", null));
        setSupportStreamingParserList(defaultSharedPreferences.getString("network_support_stream_parser_white_list_key", null));
        setAllowNoCookieList(defaultSharedPreferences.getString("network_url_allow_no_cookie_white_list", null));
        setWifiFgForceCellConfigList(defaultSharedPreferences.getString("network_wifi_fg_force_cell_config_list", null));
        setHttp3NetworkChangeWhiteList(defaultSharedPreferences.getString("network_change_http3_white_list", null));
        setPreSessionWhiteList(defaultSharedPreferences.getString("network_pre_session_white_list_key", null));
        setAmdcTimeout(defaultSharedPreferences.getInt("network_amdc_timeout_key", 3000));
        setAmdcLightTime(defaultSharedPreferences.getInt("network_amdc_light_time_key", 15000));
        setLazyLoadTnetSecTime(defaultSharedPreferences.getLong("network_amdc_lazy_load_tnet_sec_key", 15000L));
        setSavePowerTimeInterval(defaultSharedPreferences.getInt("network_save_power_time_key", 60000));
        setChannelAmdcTtl(defaultSharedPreferences.getInt("network_channel_amdc_ttl_key", 2));
        setHttp3OptWhiteList(defaultSharedPreferences.getString("network_http3_opt_white_list", null));
        setWaitThreadCountConfig(defaultSharedPreferences.getString("NETWORK_WAIT_THREAD_COUNT_NEW_KEY", null));
        setNetworkMetricsTimeConfig(defaultSharedPreferences.getString("network_recent_win_time_key", null));
        String string = defaultSharedPreferences.getString("network_download_async_ratio", null);
        if (string == null) {
            setDownloadAsyncRatio(1, null, context);
        } else {
            try {
                setDownloadAsyncRatio(Integer.parseInt(string), null, context);
            } catch (Exception e) {
                ALog.m356e("awcn.AwcnConfig", "[RemoteFeatureQoS] AwcnConfig exception :" + e, null, new Object[0]);
            }
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add("download_remoteso");
        copyOnWriteArrayList.add("download_splitdownload");
        copyOnWriteArrayList.add("download_featurepreload");
        copyOnWriteArrayList.add("download_remoteso_preload");
        qosReferList = copyOnWriteArrayList;
        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList2.add("guangguang.cloudvideocdn.taobao.com");
        copyOnWriteArrayList2.add("tbm-auth.alicdn.com");
        copyOnWriteArrayList2.add("pingjia.alicdn.com");
        copyOnWriteArrayList2.add("daren-auth.alicdn.com");
        copyOnWriteArrayList2.add("tbsvideo.cloudvideocdn.taobao.com");
        copyOnWriteArrayList2.add("bizsec-auth.alicdn.com");
        qosHostWhiteList = copyOnWriteArrayList2;
        CopyOnWriteArrayList<String> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList3.add("ggpick_preload");
        qosBizWhiteList = copyOnWriteArrayList3;
    }

    public static void setDownloadAsyncRatio(int i, SharedPreferences.Editor editor, Context context) {
        if (editor != null) {
            try {
                String strValueOf = String.valueOf(i);
                if (strValueOf != null) {
                    editor.putString("network_download_async_ratio", strValueOf).apply();
                }
            } catch (Exception e) {
                ALog.m356e("awcn.AwcnConfig", "[RemoteFeatureQoS] AwcnConfig setDownloadAsyncRatio exp1 :" + e, null, new Object[0]);
            }
        }
        if (i <= 0) {
            ALog.m356e("awcn.AwcnConfig", "[RemoteFeatureQoS] AwcnConfig setDownloadAsyncRatio( 0 )", null, new Object[0]);
            isDownloadAsyncSwitch = false;
            return;
        }
        if (context == null) {
            ALog.m356e("awcn.AwcnConfig", "[RemoteFeatureQoS] AwcnConfig setDownloadAsync( false ) with context null", null, new Object[0]);
            isDownloadAsyncSwitch = false;
            return;
        }
        try {
            String deviceId = Utils.getDeviceId(context);
            ALog.m356e("awcn.AwcnConfig", "[RemoteFeatureQoS] AwcnConfig setDownloadAsync get utdid: " + deviceId, null, new Object[0]);
            if (deviceId != null) {
                int iAbs = Math.abs(deviceId.hashCode());
                if (iAbs % i == 0) {
                    ALog.m356e("awcn.AwcnConfig", "[RemoteFeatureQoS] AwcnConfig setDownloadAsync(true), deviceHash=" + iAbs, null, new Object[0]);
                    isDownloadAsyncSwitch = true;
                }
            }
        } catch (Exception e2) {
            ALog.m356e("awcn.AwcnConfig", "[RemoteFeatureQoS] AwcnConfig setDownloadAsyncRatio exp2 :" + e2, null, new Object[0]);
        }
    }

    public static String setCoreConfigSpOpenString(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = SharePreferencesUtils.getCorePreferences(GlobalAppRuntimeInfo.getContext()).edit();
            editorEdit.putString(str2, str);
            editorEdit.apply();
            return str;
        } catch (Exception e) {
            ALog.m356e("awcn.AwcnConfig", "setCoreConfigSpOpenString error " + e.toString(), null, new Object[0]);
            return str;
        }
    }

    public static boolean setCoreConfigSpOpenBool(boolean z, String str) {
        try {
            SharedPreferences.Editor editorEdit = SharePreferencesUtils.getCorePreferences(GlobalAppRuntimeInfo.getContext()).edit();
            editorEdit.putBoolean(str, z);
            editorEdit.apply();
            return z;
        } catch (Throwable th) {
            ALog.m356e("awcn.AwcnConfig", "setCoreConfigSpOpenBool error " + th.toString(), null, new Object[0]);
            return z;
        }
    }

    public static long setCoreConfigSpOpenLong(long j, String str) {
        try {
            SharedPreferences.Editor editorEdit = SharePreferencesUtils.getCorePreferences(GlobalAppRuntimeInfo.getContext()).edit();
            editorEdit.putLong(str, j);
            editorEdit.apply();
        } catch (Throwable th) {
            ALog.m356e("CookiePatch", "setPatchCookieOpened sp error " + th.toString(), null, new Object[0]);
        }
        return j;
    }

    public static boolean setConfigSpOpenBool(boolean z, String str) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            editorEdit.putBoolean(str, z);
            editorEdit.apply();
            return z;
        } catch (Exception e) {
            ALog.m356e("awcn.AwcnConfig", "setConfigSpOpenBool error " + e.toString(), null, new Object[0]);
            return z;
        }
    }

    public static long setConfigSpOpenLong(long j, String str) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(GlobalAppRuntimeInfo.getContext()).edit();
            editorEdit.putLong(str, j);
            editorEdit.apply();
            return j;
        } catch (Exception e) {
            ALog.m356e("awcn.AwcnConfig", "setConfigSpOpenLong error " + e.toString(), null, new Object[0]);
            return j;
        }
    }

    public static void setRangeBoostOpen(boolean z) {
        rangeBoostOpen = setConfigSpOpenBool(z, "NETWORK_RANGE_BOOST_OPEN");
    }

    public static void setFragmentFileLengthThreshold(long j) {
        fragmentFileLengthThreshold = j;
    }

    public static void setNetworkQosSmoothWindowSize(int i) {
        networkQosSmoothWindowSize = i;
    }

    public static void setMultiPathUserToastText(String str) {
        multiPathUserToastText = str;
    }

    public static String getMultiPathUserToastText() {
        return multiPathUserToastText;
    }

    public static void setMultiPathToastTireTime(int i) {
        if (i < 0) {
            return;
        }
        multiPathToastTireTime = i;
    }

    public static int getMultiPathToastTireTime() {
        return multiPathToastTireTime;
    }

    public static void setFragmentSize(long j) {
        fragmentSize = j;
    }

    public static int getQosDelayUnit() {
        return qosDelayUnit;
    }

    public static int getQoSRecvSpeed() {
        return recvBpsLimitation;
    }

    public static void setQoSQueueABSwitch(boolean z) {
        isQoSQueueABSwitch = z;
    }

    public static void setQoSPacingABSwitch(boolean z) {
        isQoSPacingABSwitch = z;
    }

    public static void setQoSRecvWndABSwitch(boolean z) {
        isQoSRecvWndABSwitch = z;
    }

    public static boolean isSupportQoS(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = qosReferList;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty() || str == null) {
            return false;
        }
        return qosReferList.contains(str);
    }

    public static double getRobustSpeedThreshold() {
        return robustSpeedThreshold;
    }

    public static double getPoorSpeedThreshold() {
        return poorSpeedThreshold;
    }

    public static long getQualityNotifyMinInterval() {
        return qualityNotifyMinInterval;
    }

    public static boolean getRangeBoostOpen() {
        return rangeBoostOpen;
    }

    public static long getFragmentFileLengthThreshold() {
        return fragmentFileLengthThreshold;
    }

    public static long getFragmentSize() {
        return fragmentSize;
    }

    public static int getNetworkQosSmoothWindowSize() {
        return networkQosSmoothWindowSize;
    }

    public static boolean isDownloaderAsync() {
        return isDownloadAsyncSwitch;
    }

    public static void setRepeatThreadUseVirtualThread(boolean z) {
        isRepeatThreadUseVirtualThread = setCoreConfigSpOpenBool(z, "NETWORK_REPEAT_THREAD_VIRTUAL_ENABLE");
    }

    public static boolean isUseVirtualThread() {
        String str = Build.BRAND;
        boolean z = ("HUAWEI".equalsIgnoreCase(str) || RomHelper.MANUFACTURER_HONOR.equalsIgnoreCase(str)) && Build.VERSION.SDK_INT <= 28;
        boolean zIs32Bit = GlobalAppRuntimeInfo.is32Bit();
        ALog.m356e("awcn.AwcnConfig", "[is32Bit] bitRet= " + zIs32Bit, null, "condition1", Boolean.valueOf(z), "isRepeatThreadUseVirtualThread", Boolean.valueOf(isRepeatThreadUseVirtualThread));
        if (isRepeatThreadUseVirtualThread) {
            return z || zIs32Bit;
        }
        return false;
    }

    public static void setAllowForceAmdcEnable(boolean z) {
        isAllowForceAmdcEnable = setCoreConfigSpOpenBool(z, "NETWORK_ALLOW_FORCE_AMDC_ENABLE");
    }

    public static boolean isAllowForceAmdcEnable() {
        return isAllowForceAmdcEnable;
    }

    public static void setAllowForceFgAmdcEnable(boolean z) {
        isAllowForceFgAmdcEnable = setCoreConfigSpOpenBool(z, "NETWORK_FG_AMDC_ENABLE");
    }

    public static boolean isAllowForceFgAmdcEnable() {
        return isAllowForceFgAmdcEnable;
    }

    public static void setReqConfigEnable(boolean z) {
        isReqConfigEnable = setCoreConfigSpOpenBool(z, "NETWORK_REQ_CONFIG_ENABLE");
    }

    public static boolean isReqConfigEnable() {
        return isReqConfigEnable;
    }

    public static void setNetworkInfoEnable(boolean z) {
        isNetworkInfoEnable = setCoreConfigSpOpenBool(z, "network_info_enable_key");
    }

    public static boolean isNetworkInfoEnable() {
        return isNetworkInfoEnable;
    }

    public static void setH3DetectStrategyFilterEnable(boolean z) {
        isH3DetectStrategyFilterEnable = setCoreConfigSpOpenBool(z, "network_h3_strategy_filter_enable_key");
    }

    public static boolean isH3DetectStrategyFilterEnable() {
        return isH3DetectStrategyFilterEnable && isLaunchStrategyABEnable;
    }

    public static void setStackUnknownBuildStrategyEnable(boolean z) {
        isStackUnknownBuildStrategyEnable = setCoreConfigSpOpenBool(z, "network_stack_unknown_build_strategy_enable_key");
    }

    public static boolean isStackUnknownBuildStrategyEnable() {
        return isStackUnknownBuildStrategyEnable && isLaunchStrategyABEnable;
    }

    public static void setStrategyRetryEnable(boolean z) {
        isStrategyRetryEnable = setCoreConfigSpOpenBool(z, "network_strategy_retry_enable_key");
    }

    public static boolean isStrategyRetryEnable() {
        return isStrategyRetryEnable && isLaunchStrategyABEnable;
    }

    public static void setStrategyTimelyUpdateEnable(boolean z) {
        isStrategyTimelyUpdateEnable = setCoreConfigSpOpenBool(z, "network_strategy_timely_update_enable_key");
    }

    public static boolean isStrategyTimelyUpdateEnable() {
        return isStrategyTimelyUpdateEnable && isLaunchStrategyABEnable;
    }

    public static void setFixWriteStreamErrorEnable(boolean z) {
        isFixWriteStreamErrorEnable = setCoreConfigSpOpenBool(z, "network_fix_write_stream_error_enable_key");
        ALog.m356e("awcn.AwcnConfig", "[test] AwcnConfig isFixWriteStreamErrorEnable = " + z, null, new Object[0]);
    }

    public static boolean isFixWriteStreamErrorEnable() {
        return isFixWriteStreamErrorEnable;
    }

    public static void setCancelHardExpiryEnable(boolean z) {
        isCancelHardExpiryEnable = setCoreConfigSpOpenBool(z, "network_cancel_hard_expiry_enable_key");
        ALog.m356e("awcn.AwcnConfig", "[test] AwcnConfig isCancelHardExpiryEnable = " + z, null, new Object[0]);
    }

    public static boolean isCancelHardExpiryEnable() {
        return isCancelHardExpiryEnable && isStrategyOptABEnable;
    }

    public static void setLaunchStrategyABEnable(boolean z) {
        isLaunchStrategyABEnable = z;
    }

    public static void setBgSocketEnable(boolean z) {
        isBgSocketEnable = setCoreConfigSpOpenBool(z, "NETWORK_BG_SOCKET_ENABLE");
    }

    public static boolean isBgSocketEnable() {
        return isBgSocketEnable;
    }

    public static void setMTUConnectUpdate(boolean z) {
        isMTUConnectUpdate = setCoreConfigSpOpenBool(z, "NETWORK_MTU_CONNECT_UPDATE_ENABLE");
    }

    public static boolean isMTUConnectUpdate() {
        return isMTUConnectUpdate;
    }

    public static void setRemoteCriticalPlan(boolean z) {
        isRemoteCriticalPlan = setCoreConfigSpOpenBool(z, "NETWORK_REMOTE_CRITICAL_PLAN_ENABLE");
    }

    public static boolean isRemoteCriticalPlan() {
        return isRemoteCriticalPlan;
    }

    public static void setAmdcParcelableOrangeEnable(boolean z) {
        isAmdcParcelableOrangeEnable = setCoreConfigSpOpenBool(z, "network_amdc_parcelable_key");
    }

    public static boolean isAmdcParcelableEnable() {
        if (firstSetAmdcParcelable.compareAndSet(true, false)) {
            isAmdcParcelableEnable = isAmdcParcelableOrangeEnable && isAmdcParcelableABEnable;
            ALog.m356e("awcn.AwcnConfig", "[new][amdc] AwcnConfig isAmdcParcelableEnable = " + isAmdcParcelableEnable, null, "isAmdcParcelableOrangeEnable", Boolean.valueOf(isAmdcParcelableOrangeEnable), "isAmdcParcelableABEnable", Boolean.valueOf(isAmdcParcelableABEnable));
        }
        return isAmdcParcelableEnable;
    }

    public static void setAmdcParcelableABEnable(boolean z) {
        isAmdcParcelableABEnable = z;
    }

    public static synchronized void initSetAccessPointStatus(boolean z) {
        isAccessPointStatus = z;
        accessPointWhiteList = setArrayListAllMatch("{\"guide-acs.m.taobao.com\":[\"0\"], \"trade-acs.m.taobao.com\":[\"0\"],\"heic.alicdn.com\":[\"0\"],\"img.alicdn.com\":[\"0\"], \"g.alicdn.com\":[\"0\"], \"gw.alicdn.com\":[\"0\"],\"msgacs.m.taobao.com\":[\"0\"],\"market.m.taobao.com\":[\"0\"],\"video-zb.cloudvideocdn.taobao.com\":[\"0\"],\"video-sh.cloudvideocdn.taobao.com\":[\"0\"],\"guangguang.cloudvideocdn.taobao.com\":[\"0\"],\"umsgacs.m.taobao.com\":[\"0\"],\"mtlexternal.alibabausercontent.com\":[\"0\"],\"mtop-dict.m.taobao.com\":[\"0\"],\"wh-ssr-base-biz5-guide.taobao.com\":[\"0\"],\"pages-fast.m.taobao.com\":[\"0\"],\"pages-g.m.taobao.com\":[\"0\"],\"wh-ssr-base-trade1.taobao.com\":[\"0\"]}");
    }

    public static boolean isAllowAccessPoint() {
        if (isAccessPointStatus && accessPointWhiteList != null) {
            Iterator<Map.Entry<String, List<String>>> it = accessPointWhiteList.entrySet().iterator();
            while (it.hasNext()) {
                List<String> value = it.next().getValue();
                if (value == null || value.isEmpty()) {
                    new ArrayList().add("0");
                    return true;
                }
                if ("0".equalsIgnoreCase(value.get(0))) {
                    return true;
                }
            }
            isAccessPointStatus = false;
        }
        return false;
    }

    public static synchronized void updateAccessPointStatus(String str) {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str) && accessPointWhiteList != null) {
                    for (Map.Entry<String, List<String>> entry : accessPointWhiteList.entrySet()) {
                        String key = entry.getKey();
                        List<String> value = entry.getValue();
                        if (value == null || value.isEmpty()) {
                            value = new ArrayList<>();
                            value.add("0");
                        }
                        String str2 = value.get(0);
                        if (str.equalsIgnoreCase(key) && "0".equalsIgnoreCase(str2)) {
                            value.set(0, "1");
                            accessPointWhiteList.put(key, value);
                            ALog.m356e("awcn.AwcnConfig", "[handleSession] updateAccessPointStatus: 0->1", null, "host", key);
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setDecompressOpened(boolean z) {
        isDecompressOpened = setConfigSpOpenBool(z, "NETWORK_DECOMPRESS_ENABLE");
    }

    public static boolean isLaunchOptOpened() {
        return isLaunchOptOpened;
    }

    public static boolean isLaunchOptV1Opened() {
        return isLaunchOptV1Opened;
    }

    public static boolean isLaunchOptV2Opened() {
        return isLaunchOptV2Opened;
    }

    public static void setPreHotOptOpened(String str) {
        preHotStr = setCoreConfigSpOpenString(str, "network_pre_hot_str");
        initPreHotStr();
    }

    public static boolean isDecompressOpend() {
        return isDecompressOpened;
    }

    public static void setSupportSetWaitTimeoutOpened(boolean z) {
        isSupportSetWaitTimeout = setConfigSpOpenBool(z, "NETWORK_SUPPORT_SET_WAIT_TIME_OUT_ENABLE");
    }

    public static boolean isSupportSetWaitTimeoutOpened() {
        return isSupportSetWaitTimeout;
    }

    public static void setMTUWifiOptEnable(boolean z) {
        isMTUWifiOptEnable = setConfigSpOpenBool(z, "NETWORK_MTU_WIFI_OPT_ENABLE");
    }

    public static boolean isMTUWifiOptEnable() {
        return isMTUWifiOptEnable;
    }

    public static void setProcessNameUpdateEnable(boolean z) {
        isProcessNameUpdateEnable = setConfigSpOpenBool(z, "NETWORK_PROCESS_NAME_UPDATE_ENABLE");
    }

    public static boolean isProcessNameUpdateEnable() {
        return isProcessNameUpdateEnable;
    }

    public static void setHeaderIgnoreCaseEnable(boolean z) {
        isHeaderIgnoreCaseEnable = setConfigSpOpenBool(z, "NETWORK_HEADER_IGNORE_CASE_ENABLE");
    }

    public static boolean isHeaderIgnoreCaseEnable() {
        return isHeaderIgnoreCaseEnable;
    }

    public static void setIpv6DetectOptEnable(boolean z) {
        isIpv6DetectOptEnable = setConfigSpOpenBool(z, "NETWORK_IPV6_DETECT_OPT_OPENED");
    }

    public static boolean isAmdcStrategyOptEnable() {
        return isAmdcStrategyOptEnable;
    }

    public static void setAmdcStrategyOptEnable(boolean z) {
        isAmdcStrategyOptEnable = setCoreConfigSpOpenBool(z, "NETWORK_AMDC_STRATEGY_OPT_ENABLE");
    }

    public static boolean isSessionOptEnable() {
        return isSessionOptEnable;
    }

    public static void setSessionOptEnable(boolean z) {
        isSessionOptEnable = setConfigSpOpenBool(z, "NETWORK_SESSION_OPT_ENABLE");
    }

    public static boolean isAllowNetFullLowLatencyEnable() {
        return isAllowNetFullLowLatencyEnable;
    }

    public static void setAllowNetFullLowLatencyEnable(boolean z) {
        isAllowNetFullLowLatencyEnable = setConfigSpOpenBool(z, "NETWORK_ALLOW_NET_FULL_LOW_LATENCY_ENABLE");
    }

    public static boolean isHostInMtuWhiteList(String str) {
        return isPrefixInArrayList(str, mtuWhiteList);
    }

    public static void setMtuWhiteList(String str) {
        mtuWhiteList = setArrayListAllMatch(str);
    }

    public static int getVpnMtu(String str, boolean z) {
        return getMtuVal(str, "vpnMtu", z);
    }

    public static int getHostMtu(String str, String str2, boolean z) {
        return getMtuVal(str, str2, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    public static int getMtuVal(String str, String str2, boolean z) {
        List<String> list;
        try {
            ConcurrentHashMap<String, List<String>> concurrentHashMap = mtuWhiteList;
            if (concurrentHashMap != null && !concurrentHashMap.isEmpty() && (list = mtuWhiteList.get(str2)) != null && list.size() == 2) {
                str = Integer.parseInt(z ? list.get(1) : list.get(0));
                return str;
            }
            return -1;
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[getMtuVal] error", str, th, "host", str2);
            return -1;
        }
    }

    public static boolean isUrlInLowLatencyWhiteList(String str) {
        return isPrefixUrlInArrayList(str, allowFullLowLatencyUrlWhiteList, "url");
    }

    public static void setAllowFullLowLatencyUrlWhiteList(String str) {
        allowFullLowLatencyUrlWhiteList = setArrayListAllMatch(str);
    }

    public static boolean isMncBlack(String str, String str2) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        try {
            concurrentHashMap = allowFullLowLatencyUrlWhiteList;
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[isMncBlack] error", str, th, new Object[0]);
        }
        if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
            List<String> list = allowFullLowLatencyUrlWhiteList.get("mncBlack");
            if (str2 != null && list != null && !list.isEmpty()) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (str2.equalsIgnoreCase(it.next())) {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public static long getPingTime() {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        try {
            concurrentHashMap = allowFullLowLatencyUrlWhiteList;
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[getFullLowLatencyPingTime] error", null, th, new Object[0]);
            pingTime = 200L;
        }
        if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
            List<String> list = allowFullLowLatencyUrlWhiteList.get(Pinger.PING_REQUEST);
            if (list == null) {
                return pingTime;
            }
            pingTime = Long.parseLong(list.get(0));
            return pingTime;
        }
        return pingTime;
    }

    public static boolean isShortLinkConnectEnable() {
        return isShortLinkConnectEnable;
    }

    public static void setShortLinkConnectEnable(boolean z) {
        isShortLinkConnectEnable = setConfigSpOpenBool(z, "NETWORK_SHORT_LINK_ENABLE");
    }

    public static boolean isNotAllowCookieOpened() {
        return isNotAllowCookieOpened;
    }

    public static void setNotAllowCookieOpened(boolean z) {
        isNotAllowCookieOpened = setCoreConfigSpOpenBool(z, "NETWORK_COOKIE_OPT_V2_OPENED");
    }

    public static void setSslSpOptEnable(boolean z) {
        isSslSpOptEnable = setCoreConfigSpOpenBool(z, "NETWORK_SSL_SP_OPT_ENABLE");
    }

    public static boolean isSslSpOptEnable() {
        return isSslSpOptEnable;
    }

    public static void setAmdcStrategyUpdateEnable(boolean z) {
        isAmdcStrategyUpdateEnable = setCoreConfigSpOpenBool(z, "NETWORK_AMDC_STRATEGY_UPDATE_ENABLE");
    }

    public static boolean isAmdcStrategyUpdateEnable() {
        return isAmdcStrategyUpdateEnable;
    }

    public static long getCookieRetryTime() {
        return cookieRetryTime;
    }

    public static boolean isAllowCookieOpened() {
        return cookieRetryTime != -1 && GlobalAppRuntimeInfo.isNotPhone();
    }

    public static void setCookieRetryTime(int i) {
        cookieRetryTime = setCoreConfigSpOpenLong(i, "NETWORK_COOKIE_RETRY_TIME");
        ALog.m356e("awcn.AwcnConfig", "setCookieRetryTime  time=" + i, null, new Object[0]);
    }

    public static void setFgSendAmdcIntervalTime(long j) {
        fgSendAmdcIntervalTime = setCoreConfigSpOpenLong(j, "FG_SEND_AMDC_INTERVAL_TIME");
    }

    public static long getFgSendAmdcIntervalTime() {
        return fgSendAmdcIntervalTime;
    }

    public static boolean isLaunchOptEnable() {
        return isLaunchOptEnable;
    }

    public static void setLaunchOptEnable(boolean z) {
        isLaunchOptEnable = setCoreConfigSpOpenBool(z, "NETWORK_LAUNCH_OPT_ENABLE");
    }

    public static boolean isCookieOptEnable() {
        return isCookieOptEnable;
    }

    public static void setCookieOptEnable(boolean z) {
        isCookieOptEnable = setCoreConfigSpOpenBool(z, "NETWORK_COOKIE_OPT_ENABLE");
    }

    public static void setStrategyCompareEnable(boolean z) {
        isStrategyCompareEnable = setCoreConfigSpOpenBool(z, "NETWORK_STRATEGY_COMPARE_ENABLE");
    }

    public static boolean isStrategyCompareEnable() {
        return isStrategyCompareEnable;
    }

    public static void setAmdcPresetHosts(String str) {
        if (!GlobalAppRuntimeInfo.isTargetProcess() || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            HttpDispatcher.getInstance().clearInitHost();
            HttpDispatcher.getInstance().addHosts(setArrayListCheckIp(jSONArray));
        } catch (JSONException e) {
            ALog.m355e("awcn.AwcnConfig", "setAmdcPresetHosts failed", null, e, new Object[0]);
        }
    }

    public static CopyOnWriteArrayList<String> setArrayListCheckIp(JSONArray jSONArray) {
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getString(i);
                if (anet.channel.strategy.utils.Utils.checkHostValidAndNotIp(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            return copyOnWriteArrayList;
        } catch (Exception e) {
            ALog.m355e("awcn.AwcnConfig", "[setArrayListCheckIp] error", null, e, new Object[0]);
            return null;
        }
    }

    public static void setUplinkEncodeOpened(boolean z) {
        isUplinkEncodeOpened = setConfigSpOpenBool(z, "NETWORK_UPLINK_ENCODE_ENABLE");
    }

    public static boolean isUplinkEncodeOpened() {
        return isUplinkEncodeOpened;
    }

    public static void setUplinkEncodeUpdateOpened(boolean z) {
        isUplinkEncodeUpdateOpened = setConfigSpOpenBool(z, "NETWORK_UPLINK_ENCODE_UPDATE_ENABLE");
    }

    public static boolean isUplinkEncodeUpdateOpened() {
        return isUplinkEncodeUpdateOpened;
    }

    public static void setGzipDecompressOpened(boolean z) {
        isGzipDecompressOpend = setConfigSpOpenBool(z, "NETWORK_GZIP_CLOSE_DECOMPRESS_ENABLE");
    }

    public static boolean isGzipDecompressOpend() {
        return isGzipDecompressOpend;
    }

    public static void setAccessPointOpened(boolean z) {
        isAccessPointOpened = setConfigSpOpenBool(z, "NETWORK_ACCESS_POINT_ENABLE");
    }

    public static boolean isAccessPointOpened() {
        return isAccessPointOpened;
    }

    public static void setWaitThreadCountConfig(String str) {
        CopyOnWriteArrayList<String> arrayList;
        if (str != null) {
            try {
                if (!str.isEmpty() && (arrayList = setArrayList(str)) != null && arrayList.size() == 1) {
                    waitThreadCount = Integer.parseInt(arrayList.get(0));
                }
            } catch (Throwable th) {
                ALog.m355e("awcn.AwcnConfig", "[setZstdDictThreshold] error", null, th, new Object[0]);
                waitThreadCount = 8;
            }
        }
    }

    public static int getWaitThreadCount() {
        return waitThreadCount;
    }

    public static void setNetworkMetricsTimeConfig(String str) {
        CopyOnWriteArrayList<String> arrayList;
        if (str != null) {
            try {
                if (!str.isEmpty() && (arrayList = setArrayList(str)) != null && arrayList.size() == 2) {
                    recentWinTime = Long.parseLong(arrayList.get(0));
                    updateMetricsTime = Long.parseLong(arrayList.get(1));
                }
            } catch (Throwable th) {
                ALog.m355e("awcn.AwcnConfig", "[setNetworkMetricsTimeConfig] error", null, th, new Object[0]);
                recentWinTime = 5000L;
                updateMetricsTime = 5000L;
            }
        }
    }

    public static long getRecentWinTime() {
        return recentWinTime;
    }

    public static long getUpdateMetricsTime() {
        return updateMetricsTime;
    }

    public static void setLazyLoadTnetSecTime(long j) {
        lazyLoadTnetSecTime = j;
    }

    public static boolean isTnetLazyLoadSecEnable() {
        if (lazyLoadTnetSecTime <= 0 || !"com.taobao.taobao".equalsIgnoreCase(GlobalAppRuntimeInfo.getCurrentProcess()) || GlobalAppRuntimeInfo.getInitTime() == -1) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - GlobalAppRuntimeInfo.getInitTime();
        ALog.m356e("awcn.AwcnConfig", "[LazyLoadTnetSec] isLazyLoadTnetSecTime, intervalTime=" + jCurrentTimeMillis, null, "lazyLoadTnetSecTime", Long.valueOf(lazyLoadTnetSecTime));
        return jCurrentTimeMillis <= lazyLoadTnetSecTime;
    }

    public static void setTnetForcePubKey(boolean z) {
        isTnetForcePubKey = setConfigSpOpenBool(z, "NETWORK_TNET_FORCE_PUBKEY_ENABLE");
    }

    public static boolean isTnetForcePubKey() {
        return isTnetForcePubKey;
    }

    public static void setReqForceCellEnable(boolean z) {
        isReqForceCellEnable = setConfigSpOpenBool(z, "NETWORK_REQ_FORCE_CELL_ENABLE");
    }

    public static boolean isReqForceCellEnable() {
        return isReqForceCellEnable;
    }

    public static void setVpnOptOpened(boolean z) {
        isVpnOptOpened = setConfigSpOpenBool(z, "NETWORK_VPN_OPT_ENABLE");
    }

    public static boolean isVpnOptOpened() {
        return isVpnOptOpened;
    }

    public static void setVpnFastDegradeEnabled(boolean z) {
        isVpnFastDegradeEnable = setConfigSpOpenBool(z, "NETWORK_VPN_FAST_DEGRADE_ENABLE");
    }

    public static boolean isVpnFastDegradeEnable() {
        return isVpnFastDegradeEnable;
    }

    public static void setVpnFastDegradeABEnable(boolean z) {
        isVpnFastDegradeABEnable = z;
    }

    public static boolean isVpnFastDegradeABEnable() {
        return isVpnFastDegradeABEnable;
    }

    public static void setVpnFastDegradeHostWhiteList(String str) {
        vpnFastDegradeHostWhiteList = setArrayListAllMatch(str);
    }

    public static boolean inVpnFastDegradeHostWhiteList(String str) {
        return isPrefixInArrayList(str, vpnFastDegradeHostWhiteList);
    }

    public static void setVpnFastDegradBizIdWhiteList(String str) {
        vpnFastDegradBizIdWhiteList = setArrayList(str);
    }

    public static boolean inVpnFastDegradBizIdWhiteList(String str) {
        return isHostInArrayList(str, vpnFastDegradBizIdWhiteList);
    }

    public static void setReqForceCellWhiteList(String str) {
        reqForceCellWhiteList = setArrayList(str);
    }

    public static boolean isUrlInReqForceCellWhiteList(String str) {
        return isPrefixInArrayList(str, reqForceCellWhiteList);
    }

    public static void setVpnFastDegradTime(long j) {
        vpnFastDegradTime = j;
    }

    public static long getVpnFastDegradTime() {
        return vpnFastDegradTime;
    }

    public static void setVpnListenTimeInterval(long j) {
        vpnListenTimeInterval = j;
    }

    public static long getVpnListenTimeInterval() {
        return vpnListenTimeInterval;
    }

    public static void setVpnFgChangeCount(long j) {
        vpnFgChangeCount = j;
    }

    public static long getVpnFgChangeCount() {
        return vpnFgChangeCount;
    }

    public static void setAmdcTimeout(int i) {
        amdcTimeout = i;
    }

    public static int getAmdcTimeout() {
        return amdcTimeout;
    }

    public static void setAmdcLightTime(long j) {
        amdcLightTime = j;
    }

    public static long getAmdcLightTime() {
        return amdcLightTime;
    }

    public static void setSavePowerTimeInterval(long j) {
        savePowerTimeInterval = j;
    }

    public static long getSavePowerTimeInterval() {
        return savePowerTimeInterval;
    }

    public static void setDetectHostWhiteList(String str) {
        detectHostWhiteList = setArrayList(str);
    }

    public static boolean isHostInDetectHostWhiteList(String str) {
        return isHostInArrayList(str, detectHostWhiteList);
    }

    public static void setStrategyTimelyUpdateWhiteList(String str) {
        strategyTimelyUpdateHostWhiteList = setArrayList(str);
    }

    public static boolean isHostInStrategyTimelyUpdateHostWhiteList(String str) {
        return isHostInArrayList(str, strategyTimelyUpdateHostWhiteList);
    }

    public static void setCookiePrintLogHostWhiteList(String str) {
        cookiePrintLogWhiteList = setArrayList(str);
    }

    public static boolean isHostInCookiePrintLogWhiteList(String str) {
        return isHostInArrayList(str, cookiePrintLogWhiteList);
    }

    public static void setAcceptEncodeHostWhiteList(String str) {
        acceptEncodeWhiteList = setArrayList(str);
    }

    public static boolean isHostInAcceptEncodeWhiteList(String str) {
        return isHostInArrayList(str, acceptEncodeWhiteList);
    }

    public static void setWifiUnavailableUseCellOptOpened(boolean z) {
        isWifiUnavailableUseCellOptOpened = setConfigSpOpenBool(z, "NETWORK_WIFI_FG_FORCE_CELL_OPT_ENABLE");
    }

    public static boolean isWifiUnavailableUseCellOptOpened() {
        return isWifiUnavailableUseCellOptOpened && "com.taobao.taobao".equalsIgnoreCase(GlobalAppRuntimeInfo.getCurrentProcess());
    }

    public static void setBgNotForceCellOptOpened(boolean z) {
        isBgNotForceCellOptOpened = setConfigSpOpenBool(z, "NETWORK_BG_NOT_FORCE_CELL_OPT_ENABLE");
    }

    public static boolean isBgNotForceCellOptOpened() {
        return isBgNotForceCellOptOpened;
    }

    public static void setReplaceStrategyOpened(boolean z) {
        isReplaceStrategyOpened = setConfigSpOpenBool(z, "NETWORK_REPLACE_STRATEGY_ENABLE");
    }

    public static boolean isReplaceStrategyOpened() {
        return isReplaceStrategyOpened;
    }

    public static void setVpnDetectRacingOpened(boolean z) {
        isVpnDetectRacingOpened = setConfigSpOpenBool(z, "NETWORK_VPN_DETECT_RACING_ENABLE");
    }

    public static boolean isVpnDetectRacingOpened() {
        return isVpnDetectRacingOpened;
    }

    public static void setWifiDetectOptOpened(boolean z) {
        isWifiDetectOptOpened = setConfigSpOpenBool(z, "NETWORK_WIFI_DETECT_OPT_ENABLE");
    }

    public static boolean isWifiDetectOptOpened() {
        return isWifiDetectOptOpened;
    }

    public static void setWifiFgForceCellWhiteList(String str) {
        wifiFgForceCellWhiteList = setArrayList(str);
    }

    public static boolean isHostInWifiFgForceCellWhiteList(String str) {
        return isHostInArrayList(str, wifiFgForceCellWhiteList);
    }

    public static void setAllowNoCookieList(String str) {
        allowNoCookieList = setArrayList(str);
    }

    public static boolean isAllowNoCookieList(String str) {
        return isUrlInArrayList(str, allowNoCookieList);
    }

    public static void setUrlMonitorRequestList(String str) {
        urlMonitorRequestList = setArrayList(str);
    }

    public static boolean isUrlInMonitorRequestList(String str) {
        return isUrlInArrayList(str, urlMonitorRequestList);
    }

    public static void setSupportStreamingParserList(String str) {
        supportStreamingParserList = setArrayList(str);
    }

    public static boolean isSupportStreamingParserList(String str) {
        return isUrlInArrayList(str, supportStreamingParserList);
    }

    public static void setWifiFgForceCellConfigList(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 6) {
                return;
            }
            String string = jSONArray.getString(0);
            if (string != null || !string.isEmpty()) {
                continueTimeoutCount = Integer.parseInt(string);
            }
            String string2 = jSONArray.getString(1);
            if (string2 != null || !string2.isEmpty()) {
                periodTimeoutCount = Integer.parseInt(string2);
            }
            String string3 = jSONArray.getString(2);
            if (string3 != null || !string3.isEmpty()) {
                periodTime = Long.parseLong(string3);
            }
            String string4 = jSONArray.getString(3);
            if (string4 != null || !string4.isEmpty()) {
                detectIntervalTime = Long.parseLong(string4);
            }
            String string5 = jSONArray.getString(4);
            if (string5 != null || !string5.isEmpty()) {
                allowUseCellFlowSize = Long.parseLong(string5);
            }
            String string6 = jSONArray.getString(5);
            if (string6 == null && string6.isEmpty()) {
                return;
            }
            detectReadTimeOut = Integer.parseInt(string6);
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[setWifiFgForceCellConfigList] error", null, th, new Object[0]);
        }
    }

    public static int getContinueTimeoutCount() {
        return continueTimeoutCount;
    }

    public static int getPeriodTimeoutCount() {
        return periodTimeoutCount;
    }

    public static long getPeriodTime() {
        return periodTime;
    }

    public static long getDetectIntervalTime() {
        return detectIntervalTime;
    }

    public static long getAllowUseCellFlowSize() {
        return allowUseCellFlowSize;
    }

    public static int getDetectReadTimeOut() {
        return detectReadTimeOut;
    }

    public static void setVpnProxySessionWhiteList(String str) {
        vpnProxySessionWhiteList = setArrayList(str);
    }

    public static boolean isHostInVpnProxySessionWhiteList(String str) {
        return isHostInArrayList(str, vpnProxySessionWhiteList) || isHostInArrayList(str, new CopyOnWriteArrayList(HttpDispatcher.getInstance().getInitHosts()));
    }

    public static void setMultiConnectWhiteList(String str) {
        multiConnectWhiteList = setArrayList(str);
    }

    public static boolean isHostInMultiConnectWhiteList(String str) {
        return isHostInArrayList(str, multiConnectWhiteList);
    }

    public static void setMtopAmdcWhiteList(String str) {
        mtopAmdcWhiteList = setArrayList(str);
    }

    public static boolean isHostInMtopAmdcWhiteList(String str) {
        return isHostInArrayList(str, mtopAmdcWhiteList);
    }

    public static void setLongAmdcWhiteList(String str) {
        longAmdcWhiteList = setArrayList(str);
    }

    public static boolean isHostInLongAmdcWhiteList(String str) {
        return isHostInArrayList(str, longAmdcWhiteList);
    }

    public static long getInterceptorOptType() {
        return interceptorOptType;
    }

    public static void setInterceptorOptType(long j) {
        interceptorOptType = setConfigSpOpenLong(j, "NETWORK_INTERCEPTOR_OPT_TYPE");
    }

    public static void setMtopInterceptorWhiteList(String str) {
        mtopInterceptorWhiteList = setHashMap(str);
    }

    public static boolean isHostInMtopInterceptorWhiteList(String str) {
        return (str == null || TextUtils.isEmpty(str) || mtopInterceptorWhiteList == null || mtopInterceptorWhiteList.get(str) == null) ? false : true;
    }

    public static void setMultiConnectOpened(boolean z) {
        isMultiConnectOpened = setConfigSpOpenBool(z, "NETWORK_MULTI_CONNECT_ENABLE");
    }

    public static boolean isMultiConnectOpened() {
        return isMultiConnectOpened;
    }

    public static void setUplinkEncodeHostWhiteList(String str) {
        uplinkEncodeHostWhiteList = setArrayList(str);
    }

    public static boolean isHostInUplinkEncodeHostWhiteList(String str) {
        return isHostInArrayList(str, uplinkEncodeHostWhiteList);
    }

    public static void setIpv6DowngradeWhiteList(String str) {
        ipv6DowngradeWhiteList = setArrayList(str);
    }

    public static boolean isIpv6DowngradeWhiteList(String str) {
        return isHostInArrayList(str, ipv6DowngradeWhiteList);
    }

    public static void setUplinkEncodeUrlWhiteList(String str) {
        uplinkEncodeUrlWhiteList = setArrayListAllMatch(str);
    }

    public static String getUplinkEncodeByUrlWhiteList(String str) {
        String keyInArrayList = getKeyInArrayList(str, uplinkEncodeUrlWhiteList);
        return (keyInArrayList == null || keyInArrayList.isEmpty()) ? "gzip" : keyInArrayList;
    }

    public static void setRumParams(String str) {
        rumParamsMap = setArrayListAllMatch(str);
    }

    public static double[] getRumParams(boolean z) {
        try {
            if (rumParamsMap != null && !rumParamsMap.isEmpty()) {
                List<String> list = z ? rumParamsMap.get(UtilityImpl.NET_TYPE_WIFI) : rumParamsMap.get("cell");
                if (list != null && list.size() == 18) {
                    double[] dArr = new double[18];
                    for (int i = 0; i < list.size(); i++) {
                        dArr[i] = Double.parseDouble(list.get(i));
                    }
                    return dArr;
                }
                return z ? THV_WIFI : THV_CELL;
            }
            return z ? THV_WIFI : THV_CELL;
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[getRumParams] error", null, th, new Object[0]);
            return z ? THV_WIFI : THV_CELL;
        }
    }

    public static void setPresetHostWhiteList(String str) {
        presetHostWhiteList = setArrayListAllMatch(str);
    }

    public static ConcurrentHashMap<String, List<String>> getPresetHostWhiteList() {
        return presetHostWhiteList;
    }

    public static void setSceneBWEstimatorList(String str) {
        sceneBWEstimatorListList = setArrayListAllMatch(str);
    }

    public static boolean isHostInBWEstimatorList(String str, String str2) {
        List<String> list;
        try {
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[isHostInBWEstimatorList] error", null, th, new Object[0]);
        }
        if (sceneBWEstimatorListList != null && !sceneBWEstimatorListList.isEmpty() && str != null && str2 != null && (list = sceneBWEstimatorListList.get(str2)) != null && list.size() >= 1) {
            for (int i = 1; i < list.size(); i++) {
                if (str.equalsIgnoreCase(list.get(i))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static double getSceneSpeedThreshold(String str) {
        List<String> list;
        try {
            if (sceneBWEstimatorListList != null && !sceneBWEstimatorListList.isEmpty() && str != null && (list = sceneBWEstimatorListList.get(str)) != null && list.size() >= 1) {
                return Double.parseDouble(list.get(0));
            }
            return 500.0d;
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[getSceneSpeedThreshold] error", null, th, new Object[0]);
            return 500.0d;
        }
    }

    public static void setPresetHostHttp3WhiteList(String str) {
        presetHostHttp3WhiteList = setArrayListAllMatch(str);
    }

    public static ConcurrentHashMap<String, List<String>> getPresetHostHttp3WhiteList() {
        return presetHostHttp3WhiteList;
    }

    public static void setPresetHostHttp2WhiteList(String str) {
        presetHostHttp2WhiteList = setArrayListAllMatch(str);
    }

    public static ConcurrentHashMap<String, List<String>> getPresetHostHttp2WhiteList() {
        return presetHostHttp2WhiteList;
    }

    public static void setZstdStreamDecompressOpened(boolean z) {
        isZstdStreamDecompressOpened = setConfigSpOpenBool(z, "NETWORK_ZSTD_STREAM_DECOMPRESS_ENABLE");
    }

    public static boolean isZstdStreamDecompressOpened() {
        return isZstdStreamDecompressOpened;
    }

    public static void setVpnChangeDetectOpened(boolean z) {
        isVpnChangeDetectOpened = setConfigSpOpenBool(z, "NETWORK_VPN_CHANGE_DETECT_ENABLE");
    }

    public static boolean isVpnChangeDetectOpened() {
        return isVpnChangeDetectOpened;
    }

    public static void setXquicRemoteEnable(boolean z) {
        isXquicRemoteEnable = setConfigSpOpenBool(z, "NETWORK_XQUIC_REMOTE_ENABLE");
    }

    public static boolean isXquicRemoteEnable() {
        return isXquicRemoteEnable;
    }

    public static void setHandoverSignalOpened(boolean z) {
        isHandoverSignalOpened = setConfigSpOpenBool(z, "NETWORK_HANDOVER_SIGNAL_ENABLE");
    }

    public static boolean isHandoverSignalOpened() {
        return isHandoverSignalOpened;
    }

    public static void setZstdDictDecompressOpened(boolean z) {
        isZstdDictDecompressOpened = setConfigSpOpenBool(z, "NETWORK_ZSTD_DICT_DECOMPRESS_ENABLE");
    }

    public static boolean isZstdDictDecompressOpened() {
        return isZstdDictDecompressOpened;
    }

    public static void setAmdcLimitEnable(String str) {
        try {
            CopyOnWriteArrayList<String> arrayList = setArrayList(str);
            if (arrayList != null && arrayList.size() == 2) {
                isAmdcLimitEnable = Boolean.parseBoolean(arrayList.get(0));
                amdcLimitRate = Double.parseDouble(arrayList.get(1));
            }
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[setAmdcLimitEnable] error", null, th, new Object[0]);
            isAmdcLimitEnable = false;
            amdcLimitRate = 0.5d;
        }
    }

    public static boolean isAmdcLimitEnable() {
        return isAmdcLimitEnable;
    }

    public static double getAmdcLimitRate() {
        return amdcLimitRate;
    }

    public static void setAmdcPriorityUpdateEnable(boolean z) {
        isAmdcPriorityUpdateEnable = setConfigSpOpenBool(z, "NETWORK_PRIORITY_UPDATE_AMDC_ENABLE");
    }

    public static boolean isAmdcPriorityUpdateEnable() {
        return isAmdcPriorityUpdateEnable;
    }

    public static void setZstdDictDecompressMtopEnable(boolean z) {
        isZstdDictDecompressMtopEnable = setConfigSpOpenBool(z, "NETWORK_ZSTD_DICT_DECOMPRESS_MTOP_ENABLE");
    }

    public static boolean isZstdDictDecompressMtopEnable() {
        return isZstdDictDecompressMtopEnable;
    }

    public static void setZstdDictDecompressChannelEnable(boolean z) {
        isZstdDictDecompressChannelEnable = setConfigSpOpenBool(z, "NETWORK_ZSTD_DICT_DECOMPRESS_CHANNEL_ENABLE");
    }

    public static boolean isZstdDictDecompressChannelEnable() {
        if (GlobalAppRuntimeInfo.isChannelProcess(GlobalAppRuntimeInfo.getContext())) {
            return isZstdDictDecompressChannelEnable;
        }
        return true;
    }

    public static void setAmdcLocationRetryEnable(boolean z) {
        isAmdcLocationRetryEnable = setConfigSpOpenBool(z, "NETWORK_AMDC_LOCATION_RETRY_ENABLE");
    }

    public static boolean isAmdcLocationRetryEnable() {
        return isAmdcLocationRetryEnable;
    }

    public static boolean isAccsSessionCreateForbiddenInBg() {
        return isAccsSessionCreateForbiddenInBg;
    }

    public static void setAccsSessionCreateForbiddenInBg(boolean z) {
        isAccsSessionCreateForbiddenInBg = z;
    }

    public static void setHttpsSniEnable(boolean z) {
        isHttpsSniEnable = z;
    }

    public static boolean isHttpsSniEnable() {
        return isHttpsSniEnable;
    }

    public static boolean isHorseRaceEnable() {
        return isHorseRaceEnable;
    }

    public static void setHorseRaceEnable(boolean z) {
        isHorseRaceEnable = z;
    }

    public static void registerPresetSessions(String str) {
        if (GlobalAppRuntimeInfo.isTargetProcess() && !TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString("host");
                    if (!anet.channel.strategy.utils.Utils.checkHostValidAndNotIp(string)) {
                        return;
                    }
                    StrategyTemplate.getInstance().registerConnProtocol(GlobalAppRuntimeInfo.getContext(), string, ConnProtocol.valueOf(jSONObject.getString("protocol"), jSONObject.getString("rtt"), jSONObject.getString("publicKey")));
                    if (jSONObject.getBoolean("isKeepAlive")) {
                        SessionCenter.getInstance().registerSessionInfo(SessionInfo.create(string, true, false, (IAuth) null, (IHeartbeat) null, (CustomDataFrameCb) null));
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static boolean isIpv6Enable() {
        return ipv6Enable;
    }

    public static void setIpv6Enable(boolean z) {
        ipv6Enable = setConfigSpOpenBool(z, "NETWORK_IPV6_ENABLE");
    }

    public static boolean isAsyncLoadStrategyEnable() {
        return isAsyncLoadStrategyEnable;
    }

    public static boolean isAsyncIpStackDetect() {
        return isAsyncIpStackDetect;
    }

    public static boolean isTbNextLaunch() {
        return isTbNextLaunch;
    }

    public static void setTbNextLaunch(boolean z) {
        isTbNextLaunch = z;
    }

    public static boolean isNetworkDetectEnable() {
        return isNetworkDetectEnable;
    }

    public static void setNetworkDetectEnable(boolean z) {
        isNetworkDetectEnable = z;
    }

    public static int getAccsReconnectionDelayPeriod() {
        return accsReconnectionDelayPeriod;
    }

    public static void setAccsReconnectionDelayPeriod(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i > 600000) {
            i = 600000;
        }
        accsReconnectionDelayPeriod = i;
    }

    public static void setHttp3Enable(boolean z) {
        isHttp3Enable = z;
    }

    public static boolean isHttp3Enable() {
        return isHttp3Enable;
    }

    public static boolean isLastStatusNoneOpt() {
        return isLastStatusNoneOpt;
    }

    public static void setLastStatusNoneOpt(boolean z) {
        isLastStatusNoneOpt = setConfigSpOpenBool(z, "NETWORK_LAST_STATUS_NONE_ENABLE");
    }

    public static boolean isPreSessionOptEnable() {
        return isPreSessionOptEnable;
    }

    public static void setPreSessionOptEnable(boolean z) {
        isPreSessionOptEnable = setConfigSpOpenBool(z, "NETWORK_PRE_SESSION_OPT_ENABLE");
    }

    public static boolean isSpdyOfflineEnable() {
        return isSpdyOfflineEnable;
    }

    public static void setSpdyOfflineEnable(boolean z) {
        isSpdyOfflineEnable = setConfigSpOpenBool(z, "NETWORK_SPDY_OFFLINE_ENABLE");
    }

    public static void setHttp3DefaultEnable(boolean z) {
        isHttp3DefaultEnable = z;
    }

    public static boolean isHttp3DefaultEnable() {
        return isHttp3DefaultEnable;
    }

    public static void setXquicCongControl(int i) {
        if (i < 0) {
            return;
        }
        xquicCongControl = i;
    }

    public static int getXquicCongControl() {
        return xquicCongControl;
    }

    public static void setCookieHeaderRedundantFix(boolean z) {
        isCookieHeaderRedundantFix = z;
    }

    public static boolean isCookieHeaderRedundantFix() {
        return isCookieHeaderRedundantFix;
    }

    public static void setCell5GBandwidthQualityCoeff(double d) {
        cell5GBandwidthQualityCoeff = d;
    }

    public static void setCell4GBandwidthQualityCoeff(double d) {
        cell4GBandwidthQualityCoeff = d;
    }

    public static void setDoublePathsSlipdownCoeff(double d) {
        doublePathsSlipdownCoeff = d;
    }

    public static double getCell5GBandwidthQualityCoeff() {
        return cell5GBandwidthQualityCoeff;
    }

    public static double getCell4GBandwidthQualityCoeff() {
        return cell4GBandwidthQualityCoeff;
    }

    public static double getDoublePathsSlipdownCoeff() {
        return doublePathsSlipdownCoeff;
    }

    public static void setSendConnectInfoByService(boolean z) {
        isSendConnectInfoByService = z;
    }

    public static boolean isSendConnectInfoByService() {
        return isSendConnectInfoByService;
    }

    public static CopyOnWriteArrayList<String> setArrayList(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return getArrayList(new JSONArray(str));
        } catch (Exception e) {
            ALog.m355e("awcn.AwcnConfig", "[seArraytList] error", null, e, new Object[0]);
            return null;
        }
    }

    public static void setDnsOptWhiteList(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("awcn.AwcnConfig", "setDnsOptWhiteBiz", null, "White List", str);
        }
        dnsNavTasksList = setArrayListMatchUrl(str);
    }

    public static ArrayList<DnsNavConfigTask> setArrayListMatchUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList<DnsNavConfigTask> arrayList = new ArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getString(i);
                if (!TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    arrayList.add(new DnsNavConfigTask(jSONObject.get("matchKey").toString(), jSONObject.get("matchType").toString(), setArrayList(jSONObject.get("preConnectHost").toString()), setArrayList(jSONObject.get("preDnsHost").toString())));
                }
            }
            return arrayList;
        } catch (Exception e) {
            ALog.m355e("awcn.AwcnConfig", "[setArrayListMatchUrl] error", null, e, new Object[0]);
            return null;
        }
    }

    public static ConcurrentHashMap<String, List<String>> setArrayListAllMatch(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if (AtomString.ATOM__star_.equals(obj)) {
                        concurrentHashMap.put(next, ALLOW_ALL_PATH);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i = 0; i < length; i++) {
                            Object obj2 = jSONArray.get(i);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e) {
            ALog.m355e("awcn.AwcnConfig", "setArrayListAllMatch failed", null, e, new Object[0]);
        }
        return concurrentHashMap;
    }

    public static CopyOnWriteArrayList<String> getArrayList(JSONArray jSONArray) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        try {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = jSONArray.getString(i);
                    if (!TextUtils.isEmpty(string)) {
                        copyOnWriteArrayList.add(string);
                    }
                } catch (Exception e) {
                    e = e;
                    ALog.m355e("awcn.AwcnConfig", "[getArrayList] error", null, e, new Object[0]);
                }
            }
        } catch (Exception e2) {
            e = e2;
            copyOnWriteArrayList = null;
        }
        return copyOnWriteArrayList;
    }

    public static ConcurrentHashMap<String, Integer> setHashMap(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getString(i);
                if (!TextUtils.isEmpty(string)) {
                    concurrentHashMap.put(string, Integer.valueOf(i));
                }
            }
            return concurrentHashMap;
        } catch (Exception e) {
            ALog.m355e("awcn.AwcnConfig", "[setHashMap] error", null, e, new Object[0]);
            return null;
        }
    }

    public static boolean isHostInArrayList(String str, CopyOnWriteArrayList<String> copyOnWriteArrayList) {
        if (str == null || TextUtils.isEmpty(str) || copyOnWriteArrayList == null) {
            return false;
        }
        return copyOnWriteArrayList.contains(str);
    }

    public static boolean isPrefixInArrayList(String str, CopyOnWriteArrayList<String> copyOnWriteArrayList) {
        if (str != null && !TextUtils.isEmpty(str) && copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<String> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (str.startsWith(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isUrlInArrayList(String str, CopyOnWriteArrayList<String> copyOnWriteArrayList) {
        if (str != null && !TextUtils.isEmpty(str) && copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<String> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isPrefixUrlInArrayList(String str, ConcurrentHashMap<String, List<String>> concurrentHashMap, String str2) {
        List<String> list;
        if (str != null && !TextUtils.isEmpty(str) && concurrentHashMap != null && str2 != null && (list = concurrentHashMap.get(str2)) != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.startsWith(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isPrefixInArrayList(String str, ConcurrentHashMap<String, List<String>> concurrentHashMap) {
        if (str != null && !TextUtils.isEmpty(str) && concurrentHashMap != null) {
            Iterator<Map.Entry<String, List<String>>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                if (str.startsWith(it.next().getKey())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String getKeyInArrayList(String str, ConcurrentHashMap<String, List<String>> concurrentHashMap) {
        if (str != null && !TextUtils.isEmpty(str) && concurrentHashMap != null) {
            for (Map.Entry<String, List<String>> entry : concurrentHashMap.entrySet()) {
                for (String str2 : entry.getValue()) {
                    if (AtomString.ATOM__star_.equalsIgnoreCase(str2)) {
                        return entry.getKey();
                    }
                    if (str.startsWith(str2)) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    public static boolean isHostInArrayListAllMatch(String str, List<String> list) {
        if (TextUtils.isEmpty(str) || list == null) {
            return false;
        }
        return list.contains(AtomString.ATOM__star_) || list.contains(str);
    }

    public static void setHttpDnsNotifyWhiteList(String str) {
        httpDnsNotifyWhiteList = setArrayList(str);
    }

    public static void setIpv6OnlyEnable(boolean z) {
        isIpv6OnlyEnable = z;
    }

    public static boolean isIpv6OnlyEnable() {
        return isIpv6OnlyEnable;
    }

    public static boolean isHttp3ReconnectEnable() {
        return isHttp3ReconnectEnable;
    }

    public static void setHttp3ReconnectEnable(boolean z) {
        isHttp3ReconnectEnable = setConfigSpOpenBool(z, "NETWORK_HTTP3_RECONNECT_ENABLE");
    }

    public static boolean isReqFecSizeOptEnable() {
        return isReqFecSizeOptEnable;
    }

    public static void setReqFecSizeOptEnable(boolean z) {
        isReqFecSizeOptEnable = setConfigSpOpenBool(z, "NETWORK_REQ_FEC_SIZE_OPT_ENABLE");
    }

    public static void setReqFecUpSizeWhiteList(String str) {
        reqFecUpSizeWhiteList = setArrayListAllMatch(str);
    }

    public static int getReqUpFecSize(String str, String str2) {
        return getReqFecSize(reqFecUpSizeWhiteList, str, str2);
    }

    public static void setReqFecSizeWhiteList(String str) {
        reqFecSizeWhiteList = setArrayListAllMatch(str);
    }

    public static int getReqDownFecSize(String str, String str2) {
        return getReqFecSize(reqFecSizeWhiteList, str, str2);
    }

    public static int getReqFecSize(ConcurrentHashMap<String, List<String>> concurrentHashMap, String str, String str2) {
        if (str != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                        for (Map.Entry<String, List<String>> entry : concurrentHashMap.entrySet()) {
                            List<String> value = entry.getValue();
                            if (value != null && !value.isEmpty()) {
                                int i = Integer.parseInt(entry.getKey());
                                Iterator<String> it = value.iterator();
                                while (it.hasNext()) {
                                    if (str.contains(it.next())) {
                                        return i * 1024;
                                    }
                                }
                            }
                        }
                    }
                    return 1;
                }
            } catch (Throwable th) {
                ALog.m355e("awcn.AwcnConfig", "[getReqFecSize] error", str2, th, new Object[0]);
            }
        }
        return -1;
    }

    public static void setIsAllowConvertIPv4ToIPv6(boolean z) {
        isAllowConvertIPv4ToIPv6 = z;
    }

    public static boolean isAllowConvertIPv4ToIPv6() {
        return isAllowConvertIPv4ToIPv6;
    }

    public static void setHttp3PreHostEnable(boolean z) {
        isHttp3PreHostEnable = setConfigSpOpenBool(z, "NETWORK_HTTP3_PRE_HOST_ENABLE");
    }

    public static boolean isHttp3PreHostEnable() {
        return isHttp3PreHostEnable;
    }

    public static void setAllowRetryUseLongLinkEnable(boolean z) {
        boolean configSpOpenBool = setConfigSpOpenBool(z, "NETWORK_RETRY_USE_LONG_LINK_ENABLE");
        isAllowRetryUseLongLinkEnable = configSpOpenBool;
        ALog.m356e("awcn.AwcnConfig", "[setAllowRetryUseLongLinkEnable]", null, "isAllowRetryUseLongLinkEnable", Boolean.valueOf(configSpOpenBool));
    }

    public static boolean isAllowRetryUseLongLinkEnable() {
        return isAllowRetryUseLongLinkEnable && isStrategyOptABEnable;
    }

    public static void setStrategyOptABEnable(boolean z) {
        isStrategyOptABEnable = z;
    }

    public static boolean isHostInAllowRetryUseLongLinkWhiteList(String str) {
        return isHostInArrayList(str, allowRetryUseLongLinkWhiteList);
    }

    public static void setAllowRetryUseLongLinkWhiteList(String str) {
        allowRetryUseLongLinkWhiteList = setArrayList(str);
    }

    public static void setPreHostMccNotUseEnable(boolean z) {
        isPreHostMccNotUseEnable = setConfigSpOpenBool(z, "NETWORK_PRE_HOST_MCC_ENABLE");
    }

    public static boolean isPreHostMccNotUseEnable() {
        return isPreHostMccNotUseEnable;
    }

    public static void setHttp3VipBlackList(String str) {
        http3VipBlackList = setArrayList(str);
    }

    public static boolean isHttp3VipBlackList(String str) {
        return isHostInArrayList(str, http3VipBlackList);
    }

    public static void setHttp3BlackList(String str) {
        http3BlackList = setArrayList(str);
    }

    public static boolean isHostInHttp3BlackList(String str) {
        return isHostInArrayList(str, http3BlackList);
    }

    public static void setHttp3WhiteList(String str) {
        http3WhiteList = setArrayList(str);
    }

    public static boolean isHostInHttp3WhiteList(String str) {
        return isHostInArrayList(str, http3WhiteList);
    }

    public static void setLunchAfterAmdcList(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            lunchAfterAmdcList = new CopyOnWriteArraySet<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getString(i);
                if (!TextUtils.isEmpty(string)) {
                    lunchAfterAmdcList.add(string);
                }
            }
        } catch (Exception e) {
            ALog.m355e("awcn.AwcnConfig", "[setLunchAfterAmdcList] error", null, e, new Object[0]);
        }
    }

    public static CopyOnWriteArraySet<String> getLunchAfterAmdcList() {
        return lunchAfterAmdcList;
    }

    public static void setZstdDictDecompressWhiteList(String str) {
        zstdDictDecompressWhiteList = setArrayListAllMatch(str);
    }

    public static boolean isZstdDictDecompressWhiteList(String str) {
        return isPrefixInArrayList(str, zstdDictDecompressWhiteList);
    }

    public static void setZstdDictFailConfig(String str) {
        try {
            CopyOnWriteArrayList<String> arrayList = setArrayList(str);
            if (arrayList != null && arrayList.size() == 2) {
                zstdDictFailIntervalTime = Long.parseLong(arrayList.get(0));
                zstdDictFailCount = Long.parseLong(arrayList.get(1));
            }
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[setZstdDictFailConfig] error", null, th, new Object[0]);
            zstdDictFailIntervalTime = 300000L;
            zstdDictFailCount = 5L;
        }
    }

    public static long getZstdDictFailIntervalTime() {
        return zstdDictFailIntervalTime;
    }

    public static long getZstdDictFailCount() {
        return zstdDictFailCount;
    }

    public static void setZstdDictThreshold(String str) {
        try {
            CopyOnWriteArrayList<String> arrayList = setArrayList(str);
            if (arrayList != null && arrayList.size() == 6) {
                zstdFileMaxCount = Integer.parseInt(arrayList.get(0));
                zstdDictMaxCount = Integer.parseInt(arrayList.get(1));
                zstdDictMaxLength = Long.parseLong(arrayList.get(2));
                zstdPerDictMaxLength = Long.parseLong(arrayList.get(3));
                zstdDictProtectUpdateTime = Long.parseLong(arrayList.get(4));
                zstdLinkDictIntervalTime = Long.parseLong(arrayList.get(5));
            }
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[setZstdDictThreshold] error", null, th, new Object[0]);
            zstdFileMaxCount = 10;
            zstdDictMaxCount = 10;
            zstdDictMaxLength = 4194304L;
            zstdPerDictMaxLength = 256000L;
            zstdDictProtectUpdateTime = C12930bg.f54279s;
            zstdLinkDictIntervalTime = 300000L;
        }
    }

    public static long getZstdTtl(String str) {
        return getZstdDictAttributes(str, 0);
    }

    public static int getZstdFileMaxCount() {
        return zstdFileMaxCount;
    }

    public static int getZstdDictMaxCount() {
        return zstdDictMaxCount;
    }

    public static long getZstdDictMaxLength() {
        return zstdDictMaxLength;
    }

    public static long getZstdPerDictMaxLength() {
        return zstdPerDictMaxLength;
    }

    public static long getZstdDictProtectUpdateTime() {
        return zstdDictProtectUpdateTime;
    }

    public static long getZstdLinkDictIntervalTime() {
        return zstdLinkDictIntervalTime;
    }

    public static long getZstdDictAttributes(String str, int i) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        List<String> list;
        String str2;
        try {
            concurrentHashMap = zstdDictDecompressWhiteList;
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[getZstdDictAttributes] error", null, th, new Object[0]);
        }
        if (str != null && !TextUtils.isEmpty(str) && concurrentHashMap != null && i >= 0) {
            Iterator<Map.Entry<String, List<String>>> it = concurrentHashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    list = null;
                    break;
                }
                Map.Entry<String, List<String>> next = it.next();
                if (str.startsWith(next.getKey())) {
                    list = concurrentHashMap.get(next.getKey());
                    break;
                }
            }
            if (list != null && !list.isEmpty() && list.size() > 0 && list.size() > i && (str2 = list.get(i)) != null && !str2.isEmpty()) {
                return Long.parseLong(str2);
            }
            return -1L;
        }
        return -1L;
    }

    public static void setAmdcStrategyThreshold(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 4) {
                return;
            }
            String string = jSONArray.getString(0);
            if (string != null || !string.isEmpty()) {
                mtopAmdcThreshold = Long.parseLong(string);
            }
            String string2 = jSONArray.getString(1);
            if (string2 != null || !string2.isEmpty()) {
                otherAmdcThreshold = Long.parseLong(string2);
            }
            String string3 = jSONArray.getString(2);
            if (string3 != null || !string3.isEmpty()) {
                longAmdcThreshold = Long.parseLong(string3);
            }
            String string4 = jSONArray.getString(3);
            if (string4 == null && string4.isEmpty()) {
                return;
            }
            amdcClearThreshold = Long.parseLong(string4);
        } catch (Throwable th) {
            ALog.m355e("awcn.AwcnConfig", "[setAmdcStrategyThreshold] error", null, th, new Object[0]);
        }
    }

    public static long getMtopAmdcThreshold() {
        return mtopAmdcThreshold;
    }

    public static long getOtherAmdcThreshold() {
        return otherAmdcThreshold;
    }

    public static long getLongAmdcThreshold() {
        return longAmdcThreshold;
    }

    public static long getAmdcClearThreshold() {
        return amdcClearThreshold;
    }

    public static boolean isHttp3NetworkChangeWhiteList(String str) {
        return isHostInArrayList(str, http3NetworkChangeWhiteList);
    }

    public static void setHttp3NetworkChangeWhiteList(String str) {
        http3NetworkChangeWhiteList = setArrayList(str);
    }

    public static boolean isPreSessionWhiteList(String str) {
        return isHostInArrayList(str, preSessionWhiteList);
    }

    public static void setPreSessionWhiteList(String str) {
        preSessionWhiteList = setArrayList(str);
    }

    public static boolean isAllowUsePreSession(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        if (usePreSessionMap == null) {
            usePreSessionMap = new ConcurrentHashMap<>();
        }
        if (usePreSessionMap.containsKey(str)) {
            return usePreSessionMap.get(str).intValue() == -1;
        }
        usePreSessionMap.put(str, -1);
        return true;
    }

    public static void updateUsePreSession(String str) {
        ConcurrentHashMap<String, Integer> concurrentHashMap = usePreSessionMap;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return;
        }
        usePreSessionMap.remove(str);
        usePreSessionMap.put(str, 1);
    }

    public static boolean isHostIn1RttHttp3WhiteList(String str) {
        return isHostInArrayList(str, http3_1RttWhiteList);
    }

    public static void set1RttHttp3WhiteList(String str) {
        http3_1RttWhiteList = setArrayList(str);
    }

    public static boolean isHostInHttp3DisabledWhiteList(String str) {
        return isHostInArrayList(str, http3DisabledWhiteList);
    }

    public static void setHttp3DisabledWhiteList(String str) {
        CopyOnWriteArrayList<String> arrayList = setArrayList(str);
        http3DisabledWhiteList = arrayList;
        ALog.m356e("awcn.AwcnConfig", "[setHttp3DisabledWhiteList]", null, "http3DisabledWhiteList", arrayList);
    }

    public static boolean isHostIn0RttHttp3WhiteList(String str) {
        return isHostInArrayList(str, http3_0RttWhiteList);
    }

    public static void set0RttHttp3WhiteList(String str) {
        http3_0RttWhiteList = setArrayList(str);
    }

    public static void setQosBizWhiteList(String str) {
        qosBizWhiteList = setArrayList(str);
    }

    public static boolean isQosBizWhiteList(String str) {
        return isHostInArrayList(str, qosBizWhiteList);
    }

    public static void setQosHostWhiteList(String str) {
        qosHostWhiteList = setArrayList(str);
    }

    public static boolean isQosHostWhiteList(String str) {
        return isHostInArrayList(str, qosHostWhiteList);
    }

    public static boolean isHostInHttp3DefaultWhiteList(String str) {
        return isHostInArrayList(str, http3DefaultWhiteList);
    }

    public static void setHttp3OptWhiteList(String str) {
        http3DefaultWhiteList = setArrayList(str);
    }

    public static void setExceptionDetectUrl(String str) {
        exceptionDetectUrlList = setArrayList(str);
    }

    public static boolean isAllowHttpDetect(String str) {
        return isHostInArrayList(str, httpDetectWhiteList);
    }

    public static void setHttpDetectWhiteList(String str) {
        httpDetectWhiteList = setArrayList(str);
    }

    public static boolean isHttpDetectEnable() {
        return isHttpDetectEnable;
    }

    public static void setDetectCenterEnable(boolean z) {
        isDetectCenterEnable = z;
    }

    public static boolean isDetectCenterEnable() {
        return isDetectCenterEnable;
    }

    public static void setMultiNetworkMonitorEnable(boolean z) {
        isMultiPathMonitorEnable = z;
    }

    public static boolean isMultiPathMonitorEnable() {
        return isMultiPathMonitorEnable;
    }

    public static void setHarmonyWhiteList(String str) {
        multiPathHarmonyWhiteList = setArrayList(str);
    }

    public static boolean isInHarmonyWhiteList(String str) {
        return isHostInArrayListAllMatch(str, multiPathHarmonyWhiteList);
    }

    public static boolean isComplexConnectEnable() {
        return isComplexConnectEnable;
    }

    public static void setComplexConnectEnable(boolean z) {
        isComplexConnectEnable = z;
    }

    public static void setComplexConnectWhiteList(String str) {
        complexConnectWhiteList = setArrayList(str);
    }

    public static boolean isAllowComplexConnect(String str) {
        return isHostInArrayListAllMatch(str, complexConnectWhiteList);
    }

    public static void setComplexConnectDelayTime(long j) {
        complexConnectDelayTime = j;
    }

    public static long getComplexConnectDelayTime() {
        return complexConnectDelayTime;
    }

    public static void setChannelAmdcTtl(long j) {
        channelAmdcTtl = j;
    }

    public static long getChannelAmdcTtl() {
        return channelAmdcTtl;
    }

    public static boolean isIpv6DetectEnable() {
        return isIpv6DetectEnable;
    }

    public static void setIpv6DetectEnable(boolean z) {
        isIpv6DetectEnable = z;
    }

    public static boolean isTicketStoreUpgrade() {
        return isTicketStoreUpgrade;
    }

    public static void setMTUDetectEnable(boolean z) {
        isMTUDetectEnable = z;
    }

    public static boolean isMTUDetectEnable() {
        return isMTUDetectEnable;
    }

    public static void setMTUConnectOptimize(boolean z) {
        isMTUConnectOptimize = z;
    }

    public static boolean isMTUConnectOptimize() {
        return isMTUConnectOptimize;
    }

    public static boolean isTunnelEnable() {
        return isTunnelEnable;
    }

    public static void setTunnelEnable(boolean z) {
        isTunnelEnable = z;
    }

    public static void setIpv6RectificationEnable(boolean z) {
        isIpv6RectificationEnable = z;
    }

    public static boolean isIpv6RectificationEnable() {
        return isIpv6RectificationEnable;
    }

    public static boolean isOkHttpEnable() {
        return isOkHttpEnable;
    }

    public static void setOkHttpEnable(boolean z) {
        isOkHttpEnable = z;
    }

    public static void setOkhttpHostWhiteList(String str) {
        okhttpHostWhiteList = setArrayList(str);
    }

    public static boolean isInOkhttpWhiteList(String str) {
        return isHostInArrayListAllMatch(str, okhttpHostWhiteList);
    }

    public static void setOkhttpPreBuildList(String str) {
        okhttpPreBuildList = setArrayList(str);
    }

    public static List<String> getOkhttpPreBuildList() {
        return okhttpPreBuildList;
    }

    public static boolean isRTTDetectEnable() {
        return isRTTDetectEnable;
    }

    public static void setRTTDetectEnable(boolean z) {
        isRTTDetectEnable = z;
    }

    public static boolean isSmoothReconnectEnable() {
        return isSmoothReconnectEnable;
    }

    public static void setSmoothReconnectEnable(boolean z) {
        isSmoothReconnectEnable = setConfigSpOpenBool(z, "NETWORK_SMOOTH_RECONNECT_ENABLE");
    }

    public static boolean isSmoothReconnectOptOpened() {
        return isSmoothReconnectOptOpened;
    }

    public static void setSmoothReconnectOptOpened(boolean z) {
        isSmoothReconnectOptOpened = setConfigSpOpenBool(z, "NETWORK_SMOOTH_RECONNECT_OPT_OPENED");
    }

    public static boolean isSessionReuseOptimized() {
        return isSessionReuseOptimized;
    }

    public static void setSessionReuseOptimized(boolean z) {
        isSessionReuseOptimized = z;
    }

    public static void setSocketBoostHost(String str) {
        socketBoostHostWhiteList = setArrayList(str);
    }

    public static boolean isSocketBoostHost(String str) {
        return isHostInArrayList(str, socketBoostHostWhiteList);
    }

    public static void setMPQuicConfigSwitch(boolean z) {
        isMPQuicConfigSwitch = z;
    }

    public static void setMPQuicUserSwitch(boolean z) {
        isMPQuicUserSwitch = z;
    }

    public static boolean isMPQuicUserSwitch() {
        return isMPQuicUserSwitch;
    }

    public static boolean isMPQuicEnable() {
        return isMPQuicConfigSwitch && isMPQuicUserSwitch;
    }

    public static boolean isEagainOptimizeEnable() {
        return isEagainOptimizeEnable;
    }

    public static void setEagainOptimizeEnable(boolean z) {
        isEagainOptimizeEnable = z;
    }
}
