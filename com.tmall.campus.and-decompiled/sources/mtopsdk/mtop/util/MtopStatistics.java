package mtopsdk.mtop.util;

import android.text.TextUtils;
import anetwork.channel.statist.StatisticData;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.anythink.core.p215e.C5263b;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.RequestInfo;
import com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.RemoteConfig;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.common.MtopStatsListener;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.stat.IUploadStats;
import mtopsdk.network.domain.NetworkStats;
import mtopsdk.xstate.XState;

/* JADX INFO: loaded from: classes8.dex */
public class MtopStatistics implements Cloneable {
    private static final String MTOP_BX_ACTION_POINT = "baxiaAction";
    private static final String MTOP_EXCEPTIONS_MONITOR_POINT = "mtopExceptions";
    private static final String MTOP_H5_SITE_MONITOR_POINT = "mtopH5Site";
    private static final String MTOP_JSON_MONITOR_POINT = "mtopJsonStat";
    private static final String MTOP_SITE_MONITOR_POINT = "mtopSiteType";
    private static final String MTOP_STATS_MODULE = "mtopsdk";
    private static final String MTOP_STATS_MONITOR_POINT = "mtopStats";
    private static final String TAG = "mtopsdk.MtopStatistics";
    public String accountSite;
    public long allTime;
    public String apiKey;
    public boolean backGround;
    public long bizFirstChunkTime;

    @Deprecated
    public int bizId;
    public String bizIdStr;
    public long bizReqProcessStart;
    public long bizReqStart;
    public long bizRspProcessStart;
    public String bizTopic;
    public long buildParams2NetworkTime;
    public long buildParamsEndTime;
    public long buildParamsStartTime;
    public long buildParamsTime;
    public String bxAction;
    public int bxMainAction;
    public int bxRetry;
    public String bxSessionId;
    public long bxSleep;
    public long bxSubAction;
    public boolean bxUI;
    public long cacheCostTime;
    public int cacheHitType;
    public long cacheResponseParseEndTime;
    public long cacheResponseParseStartTime;
    public long cacheResponseParseTime;
    public long cacheReturnTime;
    public int cacheSwitch;
    public long callbackPocTime;
    public boolean cancelRequest;
    public String clientTraceId;
    public boolean commitStat;
    public long computeMiniWuaTime;
    public long computeSignTime;
    public long computeWuaTime;
    public String configReqDomain;
    public long configReqFinishTime;
    public long configReqStartTime;
    public int configRequestType;
    public int configReturnType;
    public boolean cookieDisable;
    public long copyDataDuration;
    public String domain;
    public String eagleEyeTraceId;
    protected long endTime;
    public int expansionCount;
    public String falcoId;
    public long fcProcessCallbackTime;
    public long fcProcessCheckEndTime;
    public long fcProcessCheckStartTime;
    public long fcProcessStartTime;
    public long findEndDuration;

    @Deprecated
    public String fullTraceId;
    public long h5LoginTime;
    public boolean h5LoginTimeout;
    public boolean handler;
    public boolean hasSwitchToPost;
    public String instanceId;
    public int intSeqNo;
    public boolean isJsTimeoutEnable;
    public boolean isLoginRedo;
    public boolean isMain;
    public boolean isNoNetwork;
    public boolean isPrefetch;
    public boolean isReqMain;
    public boolean isReqSync;
    public boolean isSignDegraded;
    public boolean isSignDegradedRetry;
    public String location;
    public String mappingCode;
    private MtopStatsListener mtopStatsListener;
    public long netSendEndTime;
    public long netSendStartTime;
    public NetworkStats netStats;
    public long netTotalTime;
    public int oldFCType;
    public Map<String, String> openTraceContext;
    public Object openTraceSpan;
    public String pTraceId;
    public int pageIndex;
    public String pageName;
    public String pageUrl;
    public long parseSSEDataDuration;
    public long parseStreamFirstDataDuration;
    public boolean prefetchLocalMode;
    private RbStatisticData rbStatData;
    public int receivedCount;
    public long receivedNetDuration;
    public long receivedResponseCodeTime;
    public int reqSource;
    public long requestPocTime;
    public int responseCount;
    public int responseValidCount;
    public String retCode;
    public int retType;
    public long rspCbDispatch;
    public long rspCbEnd;
    public long rspCbStart;
    public final String seqNo;
    private long serverBizRT;
    private int serverCrossUnit;
    private long serverRT;
    public String serverTraceId;
    public long startCallBack2EndTime;
    public long startCallbackDuration;
    public long startCallbackTime;
    public long startExecuteTime;
    public long startResponseCodeDuration;
    public long startTime;
    protected String statSum;
    public int statusCode;
    public long streamFirstDataCallbackDuration;
    public long streamFirstDataCallbackTime;
    public long streamFirstResCallbackDuration;
    public long streamFirstResponseSize;
    public boolean streamRequest;
    public boolean streamResponse;
    public boolean supportStreamJson;
    public boolean supportZstdDictionary;
    public long totalTime;
    public String ttid;
    public boolean unitCalibration;
    private IUploadStats uploadStats;
    public boolean upstreamCompress;
    public String url;
    public long waitCallbackTime;
    public long waitExecute2BuildParamTime;
    public long waitExecuteTime;
    public boolean xStateStatus;
    private static volatile AtomicBoolean isRegistered = new AtomicBoolean(false);
    private static volatile AtomicBoolean isH5SiteRegistered = new AtomicBoolean(false);
    private static volatile AtomicBoolean isSiteTypeRegistered = new AtomicBoolean(false);
    private static volatile AtomicBoolean isJsonRegistered = new AtomicBoolean(false);

    public interface CustomType {
        public static final int H5_SITE = 0;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    public interface RetType {
        public static final int BIZ_ERROR = 3;
        public static final int NETWORK_ERROR = 1;
        public static final int SUCCESS = 0;
        public static final int SYSTEM_ERROR = 2;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    public MtopStatistics(IUploadStats iUploadStats, MtopStatsListener mtopStatsListener) {
        this.commitStat = true;
        this.cacheHitType = 0;
        this.retType = 0;
        this.statSum = "";
        this.streamFirstResponseSize = 0L;
        this.apiKey = "";
        this.instanceId = "";
        this.ttid = "";
        this.isMain = true;
        this.xStateStatus = false;
        this.bizTopic = "";
        this.pTraceId = "";
        this.bxSessionId = "";
        this.bxUI = false;
        this.bxRetry = 0;
        this.bxSleep = -1L;
        this.isPrefetch = false;
        this.prefetchLocalMode = false;
        this.hasSwitchToPost = false;
        this.isSignDegraded = false;
        this.isSignDegradedRetry = false;
        this.cookieDisable = false;
        this.isJsTimeoutEnable = false;
        this.h5LoginTimeout = false;
        this.supportStreamJson = false;
        this.upstreamCompress = false;
        this.supportZstdDictionary = false;
        this.h5LoginTime = 0L;
        this.isLoginRedo = false;
        this.oldFCType = 0;
        this.serverRT = -1L;
        this.serverBizRT = -1L;
        this.serverCrossUnit = -1;
        this.unitCalibration = false;
        this.uploadStats = iUploadStats;
        this.mtopStatsListener = mtopStatsListener;
        this.intSeqNo = MtopUtils.createIntSeqNo();
        this.seqNo = WXExceptionConfig.KEY_MTOP + this.intSeqNo;
    }

    public MtopStatistics(IUploadStats iUploadStats, MtopStatsListener mtopStatsListener, MtopNetworkProp mtopNetworkProp) {
        this(iUploadStats, mtopStatsListener);
        if (mtopNetworkProp != null) {
            this.pageName = mtopNetworkProp.pageName;
            this.pageUrl = MtopUtils.convertUrl(mtopNetworkProp.pageUrl);
            this.backGround = mtopNetworkProp.backGround;
            this.xStateStatus = XState.isInited();
        }
    }

    public long currentTimeMillis() {
        return System.nanoTime() / C11367C.MICROS_PER_SECOND;
    }

    public String launchInfoValue() {
        if (!Mtop.mIsFullTrackValid) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(SceneIdentifier.getStartType());
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(SceneIdentifier.isUrlLaunch() ? "1" : "0");
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(this.bizReqStart);
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(SceneIdentifier.getAppLaunchTime());
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append(SceneIdentifier.getDeviceLevel());
        return sb.toString();
    }

    public void onEndAndCommit() {
        long jCurrentTimeMillis = currentTimeMillis();
        this.endTime = jCurrentTimeMillis;
        long j = this.startTime;
        this.totalTime = jCurrentTimeMillis - j;
        long j2 = this.startExecuteTime;
        this.waitExecuteTime = j2 > j ? j2 - j : 0L;
        long j3 = this.cacheReturnTime;
        this.cacheCostTime = j3 > 0 ? j3 - j : 0L;
        this.cacheResponseParseTime = this.cacheResponseParseEndTime - this.cacheResponseParseStartTime;
        if (this.netSendEndTime == 0) {
            this.netSendEndTime = currentTimeMillis();
        }
        long j4 = this.netSendEndTime;
        long j5 = this.netSendStartTime;
        this.netTotalTime = j4 - j5;
        long j6 = this.startCallbackTime;
        this.waitCallbackTime = j6 > j4 ? j6 - j4 : 0L;
        this.waitExecute2BuildParamTime = this.buildParamsStartTime - this.startExecuteTime;
        this.buildParams2NetworkTime = j5 - this.buildParamsEndTime;
        this.startCallBack2EndTime = this.endTime - j6;
        long j7 = this.startTime;
        this.requestPocTime = j5 - j7;
        if (j6 > 0) {
            this.startCallbackDuration = j6 - j7;
        }
        long j8 = this.receivedResponseCodeTime;
        if (j8 > 0) {
            this.startResponseCodeDuration = j8 - j7;
        }
        long j9 = this.streamFirstDataCallbackTime;
        if (j9 > 0) {
            this.streamFirstDataCallbackDuration = j9 - j7;
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("apiKey=");
        sb.append(this.apiKey);
        sb.append(",httpResponseStatus=");
        sb.append(this.statusCode);
        sb.append(",retCode=");
        sb.append(this.retCode);
        sb.append(",retType=");
        sb.append(this.retType);
        sb.append(",reqSource=");
        sb.append(this.reqSource);
        sb.append(",mappingCode=");
        sb.append(this.mappingCode);
        sb.append(",eagleEyeTraceId=");
        sb.append(this.eagleEyeTraceId);
        sb.append(",isCbMain=");
        sb.append(this.isMain);
        sb.append(",isReqMain=");
        sb.append(this.isReqMain);
        sb.append(",isReqSync=");
        sb.append(this.isReqSync);
        sb.append(",mtopTotalTime=");
        sb.append(this.totalTime);
        sb.append(",waitExecuteTime=");
        sb.append(this.waitExecuteTime);
        sb.append(",waitExecute2BuildParamTime=");
        sb.append(this.waitExecute2BuildParamTime);
        sb.append(",buildParamsTime=");
        sb.append(this.buildParamsTime);
        sb.append(",buildParams2NetworkTime=");
        sb.append(this.buildParams2NetworkTime);
        sb.append(",networkTotalTime=");
        sb.append(this.netTotalTime);
        sb.append(",waitCallbackTime=");
        sb.append(this.waitCallbackTime);
        sb.append(",startCallBack2EndTime=");
        sb.append(this.startCallBack2EndTime);
        sb.append(",computeSignTime=");
        sb.append(this.computeSignTime);
        sb.append(",computeMiniWuaTime=");
        sb.append(this.computeMiniWuaTime);
        sb.append(",computeWuaTime=");
        sb.append(this.computeWuaTime);
        sb.append(",cacheSwitch=");
        sb.append(this.cacheSwitch);
        sb.append(",cacheHitType=");
        sb.append(this.cacheHitType);
        sb.append(",cacheCostTime=");
        sb.append(this.cacheCostTime);
        sb.append(",cacheResponseParseTime=");
        sb.append(this.cacheResponseParseTime);
        sb.append(",useSecurityAdapter=");
        sb.append(SwitchConfig.getInstance().getUseSecurityAdapter());
        sb.append(",isPrefetch=");
        sb.append(this.isPrefetch);
        sb.append(",prefetchLocalMode=");
        sb.append(this.prefetchLocalMode);
        sb.append(",pTraceId=");
        sb.append(this.pTraceId);
        sb.append(",isSignDegraded=");
        sb.append(this.isSignDegraded);
        sb.append(",supportStreamJson=");
        sb.append(this.supportStreamJson);
        sb.append(",upstreamCompress=");
        sb.append(this.upstreamCompress);
        sb.append(",supportZstdDictionary=");
        sb.append(this.supportZstdDictionary);
        sb.append(",streamJsonEnable=");
        sb.append(SwitchConfig.getInstance().isStreamJsonEnable());
        sb.append(",streamJsonParseObjectEnable=");
        sb.append(SwitchConfig.getInstance().isStreamJsonParseObjectEnable());
        sb.append(",isJsTimeoutEnable=");
        sb.append(this.isJsTimeoutEnable);
        sb.append(",streamRequest=");
        sb.append(this.streamRequest);
        sb.append(",streamResponse=");
        sb.append(this.streamResponse);
        sb.append(",streamFirstResponseSize=");
        sb.append(this.streamFirstResponseSize);
        sb.append(",responseCount=");
        sb.append(this.responseCount);
        sb.append(",responseValidCount=");
        sb.append(this.responseValidCount);
        sb.append(",ttid=");
        sb.append(this.ttid);
        sb.append(",startResponseCodeDuration=");
        sb.append(this.startResponseCodeDuration);
        sb.append(",startCallbackDuration=");
        sb.append(this.startCallbackDuration);
        sb.append(",streamFirstDataCallbackDuration=");
        sb.append(this.streamFirstDataCallbackDuration);
        sb.append(",streamFirstResCallbackDuration=");
        sb.append(this.streamFirstResCallbackDuration);
        sb.append(",parseStreamFirstDataDuration=");
        sb.append(this.parseStreamFirstDataDuration);
        sb.append(",parseSSEDataDuration=");
        sb.append(this.parseSSEDataDuration);
        sb.append(",copyDataDuration=");
        sb.append(this.copyDataDuration);
        sb.append(",expansionCount=");
        sb.append(this.expansionCount);
        sb.append(",receivedCount=");
        sb.append(this.receivedCount);
        sb.append(",findEndDuration=");
        sb.append(this.findEndDuration);
        sb.append(",receivedNetDuration=");
        sb.append(this.receivedNetDuration);
        sb.append(",h5LoginTimeout=");
        sb.append(this.h5LoginTimeout);
        sb.append(",h5LoginTime=");
        sb.append(this.h5LoginTime);
        sb.append(",unitCalibration=");
        sb.append(this.unitCalibration);
        sb.append(",isLoginRedo=");
        sb.append(this.isLoginRedo);
        if (this.netStats != null) {
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            if (StringUtils.isBlank(this.netStats.netStatSum)) {
                sb.append(this.netStats.sumNetStat());
            } else {
                sb.append(this.netStats.netStatSum);
            }
        }
        this.statSum = sb.toString();
        if (this.commitStat && !this.isNoNetwork) {
            if (MtopUtils.isMainThread()) {
                MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.mtop.util.MtopStatistics.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MtopStatistics.this.doCommitStatsTask();
                    }
                });
            } else {
                doCommitStatsTask();
            }
        }
        TBSdkLog.logTraceId(this.clientTraceId, this.serverTraceId);
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i(TAG, this.seqNo, toString());
        }
    }

    public NetworkStats getNetworkStats() {
        return this.netStats;
    }

    @Deprecated
    public StatisticData getNetStat() {
        if (this.netStats == null) {
            return null;
        }
        StatisticData statisticData = new StatisticData();
        NetworkStats networkStats = this.netStats;
        statisticData.isRequestSuccess = networkStats.isRequestSuccess;
        statisticData.connectionType = networkStats.connectionType;
        statisticData.oneWayTime_ANet = networkStats.oneWayTime_ANet;
        statisticData.serverRT = networkStats.serverRT;
        statisticData.totalSize = networkStats.recvSize;
        return statisticData;
    }

    public long getTotalTime() {
        return this.totalTime;
    }

    public String getStatSum() {
        if (this.rbStatData != null) {
            if ("".equals(this.statSum)) {
                return this.rbStatData.getStatSum();
            }
            return this.statSum + SymbolExpUtil.SYMBOL_COMMA + this.rbStatData.getStatSum();
        }
        return this.statSum;
    }

    public void commitStatData(boolean z) {
        this.commitStat = z;
        if (!z || this.isNoNetwork) {
            return;
        }
        if (MtopUtils.isMainThread()) {
            MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.mtop.util.MtopStatistics.2
                @Override // java.lang.Runnable
                public void run() {
                    MtopStatistics.this.doCommitStatsTask();
                }
            });
        } else {
            doCommitStatsTask();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doCommitStatsTask() {
        boolean z;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        if (this.uploadStats == null) {
            return;
        }
        if (isRegistered.compareAndSet(false, true)) {
            registerMtopStats();
        }
        try {
            HashMap map = new HashMap();
            map.put("api", this.apiKey);
            map.put("ret", this.retCode);
            map.put("retType", String.valueOf(this.retType));
            map.put("httpResponseStatus", String.valueOf(this.statusCode));
            map.put(C5263b.a.f18272H, this.domain);
            map.put("reqSource", String.valueOf(this.reqSource));
            map.put("cacheSwitch", String.valueOf(this.cacheSwitch));
            map.put("cacheHitType", String.valueOf(this.cacheHitType));
            map.put("clientTraceId", this.clientTraceId);
            map.put("serverTraceId", this.serverTraceId);
            map.put("pageName", this.pageName);
            map.put("pageUrl", this.pageUrl);
            map.put("backGround", String.valueOf(this.backGround ? 1 : 0));
            map.put("isMain", String.valueOf(this.isMain ? 1 : 0));
            map.put("securityFeature", String.valueOf(RemoteConfig.getInstance().useSecurityAdapter));
            map.put("isPrefetch", String.valueOf(this.isPrefetch ? 1 : 0));
            map.put("prefetchLocalMode", String.valueOf(this.prefetchLocalMode ? 1 : 0));
            map.put("handler", String.valueOf(this.handler ? 1 : 0));
            map.put("instanceId", this.instanceId);
            map.put("switchToPost", String.valueOf(this.hasSwitchToPost ? 1 : 0));
            map.put("isSignDegraded", String.valueOf(this.isSignDegraded ? 1 : 0));
            map.put("cookieDisable", String.valueOf(this.cookieDisable ? 1 : 0));
            map.put("bizTopic", this.bizTopic);
            map.put("pageIndex", String.valueOf(this.pageIndex));
            map.put("isJsTimeoutEnable", String.valueOf(this.isJsTimeoutEnable ? 1 : 0));
            map.put("bizId", !TextUtils.isEmpty(this.bizIdStr) ? this.bizIdStr : String.valueOf(this.bizId));
            map.put("streamRequest", this.streamRequest ? "1" : "0");
            map.put("streamResponse", this.streamResponse ? "1" : "0");
            map.put("supportStreamJson", this.supportStreamJson ? "1" : "0");
            map.put("upstreamCompress", this.upstreamCompress ? "1" : "0");
            map.put("supportZstdDictionary", this.supportZstdDictionary ? "1" : "0");
            map.put("streamJsonEnable", SwitchConfig.getInstance().isStreamJsonEnable() ? "1" : "0");
            map.put("streamJsonParseObjectEnable", SwitchConfig.getInstance().isStreamJsonParseObjectEnable() ? "1" : "0");
            map.put("ttid", this.ttid);
            map.put("eagleEyeTraceId", this.eagleEyeTraceId);
            map.put("h5LoginTimeout", String.valueOf(this.h5LoginTimeout));
            map.put("oldFCType", String.valueOf(this.oldFCType));
            map.put("bxAction", this.bxAction);
            map.put("location", this.location);
            map.put("unitCalibration", this.unitCalibration ? "1" : "0");
            map.put("isLoginRedo", this.isLoginRedo ? "1" : "0");
            if (!this.xStateStatus) {
                map.put("xStateStatus", "0");
            }
            NetworkStats networkStats = getNetworkStats();
            if (networkStats != null) {
                str = "0";
                map.put("connType", networkStats.connectionType);
                map.put("isSSL", networkStats.isSSL ? "1" : str);
                map.put("retryTimes", String.valueOf(networkStats.retryTimes));
                map.put("ip_port", networkStats.ip_port);
                map.put("streamParseException", networkStats.streamParseException ? "1" : str);
            } else {
                str = "0";
            }
            if (Mtop.mIsFullTrackValid) {
                obj = "pageUrl";
                map.put("launchType", String.valueOf(SceneIdentifier.getStartType()));
                map.put("appLaunchExternal", SceneIdentifier.isUrlLaunch() ? "1" : str);
                obj2 = "pageName";
                map.put("sinceAppLaunchInterval", String.valueOf(this.bizReqStart - SceneIdentifier.getAppLaunchTime()));
                map.put("deviceLevel", String.valueOf(SceneIdentifier.getDeviceLevel()));
                if (SceneIdentifier.getStartType() != 1) {
                    map.put("sinceLastLaunchInternal", String.valueOf((int) (SceneIdentifier.getAppLaunchTime() - SceneIdentifier.getLastLaunchTime())));
                }
                String tBSpeedBucket = ABTestCenter.getTBSpeedBucket();
                if (TextUtils.isEmpty(tBSpeedBucket)) {
                    tBSpeedBucket = str;
                }
                map.put("speedBucket", tBSpeedBucket);
                String uTABTestBucketId = ABTestCenter.getUTABTestBucketId(MTOP_STATS_MODULE);
                if (TextUtils.isEmpty(uTABTestBucketId)) {
                    uTABTestBucketId = str;
                }
                map.put("speedBucketId", uTABTestBucketId);
            } else {
                obj = "pageUrl";
                obj2 = "pageName";
            }
            HashMap map2 = new HashMap();
            map2.put("totalTime", Double.valueOf(this.totalTime));
            map2.put("networkExeTime", Double.valueOf(this.netTotalTime));
            map2.put("cacheCostTime", Double.valueOf(this.cacheCostTime));
            map2.put("cacheResponseParseTime", Double.valueOf(this.cacheResponseParseTime));
            map2.put("waitExecuteTime", Double.valueOf(this.waitExecuteTime));
            map2.put("waitCallbackTime", Double.valueOf(this.waitCallbackTime));
            map2.put("waitExecute2BuildParamTime", Double.valueOf(this.waitExecute2BuildParamTime));
            map2.put("buildParamsTime", Double.valueOf(this.buildParamsTime));
            map2.put("buildParams2NetworkTime", Double.valueOf(this.buildParams2NetworkTime));
            map2.put("startCallBack2EndTime", Double.valueOf(this.startCallBack2EndTime));
            map2.put("signTime", Double.valueOf(this.computeSignTime));
            map2.put("wuaTime", Double.valueOf(this.computeWuaTime));
            map2.put("miniWuaTime", Double.valueOf(this.computeMiniWuaTime));
            map2.put("callbackPocTime", Double.valueOf(this.callbackPocTime));
            map2.put("allTime", Double.valueOf(this.allTime));
            map2.put("requestPocTime", Double.valueOf(this.requestPocTime));
            map2.put("responseCount", Double.valueOf(this.responseCount));
            map2.put("responseValidCount", Double.valueOf(this.responseValidCount));
            map2.put("streamFirstResponseSize", Double.valueOf(this.streamFirstResponseSize));
            map2.put("startCallbackDuration", Double.valueOf(this.startCallbackDuration));
            map2.put("streamFirstDataCallbackDuration", Double.valueOf(this.streamFirstDataCallbackDuration));
            map2.put("startResponseCodeDuration", Double.valueOf(this.startResponseCodeDuration));
            map2.put("streamFirstResCallbackDuration", Double.valueOf(this.streamFirstResCallbackDuration));
            map2.put("parseStreamFirstDataDuration", Double.valueOf(this.parseStreamFirstDataDuration));
            map2.put("parseSSEDataDuration", Double.valueOf(this.parseSSEDataDuration));
            map2.put("copyDataDuration", Double.valueOf(this.copyDataDuration));
            map2.put("expansionCount", Double.valueOf(this.expansionCount));
            map2.put("receivedCount", Double.valueOf(this.receivedCount));
            map2.put("findEndDuration", Double.valueOf(this.findEndDuration));
            map2.put("receivedNetDuration", Double.valueOf(this.receivedNetDuration));
            map2.put("h5LoginTime", Double.valueOf(this.h5LoginTime));
            if (networkStats != null) {
                map2.put("processTime", Double.valueOf(networkStats.processTime));
                map2.put("firstDataTime", Double.valueOf(networkStats.firstDataTime));
                map2.put("recDataTime", Double.valueOf(networkStats.recDataTime));
                map2.put("oneWayTime_ANet", Double.valueOf(networkStats.oneWayTime_ANet));
                map2.put("serverRT", Double.valueOf(networkStats.serverRT));
                map2.put("revSize", Double.valueOf(networkStats.recvSize));
                map2.put("dataSpeed", Double.valueOf(networkStats.dataSpeed));
                map2.put("streamParseTime", Double.valueOf(networkStats.streamParseTime));
                map2.put("streamParseSize", Double.valueOf(networkStats.streamParseSize));
            }
            if (this.rbStatData != null) {
                map2.put("rbReqTime", Double.valueOf(r5.rbReqTime));
                map2.put("toMainThTime", Double.valueOf(this.rbStatData.toMainThTime));
                map2.put("mtopDispatchTime", Double.valueOf(this.rbStatData.mtopDispatchTime));
                map2.put("bizCallbackTime", Double.valueOf(this.rbStatData.bizCallbackTime));
                map2.put("mtopJsonParseTime", Double.valueOf(this.rbStatData.jsonParseTime));
                map2.put("mtopReqTime", Double.valueOf(this.rbStatData.mtopReqTime));
                map2.put("streamFirstResToMainThTime", Double.valueOf(this.rbStatData.streamFirstResToMainThTime));
            }
            IUploadStats iUploadStats = this.uploadStats;
            if (iUploadStats != null) {
                iUploadStats.onCommit(MTOP_STATS_MODULE, MTOP_STATS_MONITOR_POINT, map, map2);
            }
            if (ErrorConstant.isSuccess(this.retCode)) {
                obj3 = "instanceId";
                obj4 = obj2;
                obj5 = obj;
            } else {
                HashMap map3 = new HashMap();
                map3.put("api", this.apiKey);
                map3.put("ret", this.retCode);
                map3.put("retType", String.valueOf(this.retType));
                map3.put("reqSource", String.valueOf(this.reqSource));
                map3.put("mappingCode", this.mappingCode);
                map3.put("httpResponseStatus", String.valueOf(this.statusCode));
                map3.put(C5263b.a.f18272H, this.domain);
                map3.put("refer", this.pageUrl);
                map3.put("clientTraceId", this.clientTraceId);
                map3.put("serverTraceId", this.serverTraceId);
                Object obj6 = obj2;
                map3.put(obj6, this.pageName);
                Object obj7 = obj;
                map3.put(obj7, this.pageUrl);
                map3.put("backGround", String.valueOf(this.backGround ? 1 : 0));
                map3.put("isMain", String.valueOf(this.isMain ? 1 : 0));
                map3.put("securityFeature", String.valueOf(RemoteConfig.getInstance().useSecurityAdapter));
                map3.put("isPrefetch", String.valueOf(this.isPrefetch ? 1 : 0));
                map3.put("prefetchLocalMode", String.valueOf(this.prefetchLocalMode ? 1 : 0));
                Object obj8 = "instanceId";
                map3.put(obj8, this.instanceId);
                map3.put("switchToPost", String.valueOf(this.hasSwitchToPost ? 1 : 0));
                map3.put("isSignDegraded", String.valueOf(this.isSignDegraded ? 1 : 0));
                map3.put("isJsTimeoutEnable", String.valueOf(this.isJsTimeoutEnable ? 1 : 0));
                IUploadStats iUploadStats2 = this.uploadStats;
                if (iUploadStats2 != null) {
                    iUploadStats2.onCommit(MTOP_STATS_MODULE, MTOP_EXCEPTIONS_MONITOR_POINT, map3, null);
                }
                obj4 = obj6;
                obj5 = obj7;
                obj3 = obj8;
                if (this.retType != 0) {
                    obj4 = obj6;
                    obj5 = obj7;
                    obj3 = obj8;
                    if (this.mtopStatsListener != null) {
                        map3.put("seqNo", this.seqNo);
                        try {
                            this.mtopStatsListener.onStats(map3);
                            obj4 = obj6;
                            obj5 = obj7;
                            obj3 = obj8;
                        } catch (Exception e) {
                            e.printStackTrace();
                            obj4 = obj6;
                            obj5 = obj7;
                            obj3 = obj8;
                        }
                    }
                }
            }
            int i = this.statusCode;
            if (i == 419 || i == 420) {
                HashMap map4 = new HashMap();
                map4.put("bizId", !TextUtils.isEmpty(this.bizIdStr) ? this.bizIdStr : String.valueOf(this.bizId));
                map4.put("pTraceId", this.pTraceId);
                map4.put("api", this.apiKey);
                map4.put("version", this.apiKey);
                map4.put(C5263b.a.f18272H, this.domain);
                map4.put("httpResponseStatus", String.valueOf(this.statusCode));
                map4.put("ret", this.retCode);
                map4.put("bxSessionId", this.bxSessionId);
                map4.put("bxUI", String.valueOf(this.bxUI));
                map4.put("bxMainAction", String.valueOf(this.bxMainAction));
                map4.put("bxSubAction", String.valueOf(this.bxSubAction));
                map4.put("bxRetry", String.valueOf(this.bxRetry));
                map4.put(obj3, this.instanceId);
                map4.put(obj4, this.pageName);
                map4.put(obj5, this.pageUrl);
                HashMap map5 = new HashMap();
                map5.put("bxSleep", Double.valueOf(this.bxSleep));
                map5.put("checkTime", Double.valueOf(this.fcProcessCheckEndTime - this.fcProcessCheckStartTime));
                map5.put("processTime", Double.valueOf(this.fcProcessCallbackTime - this.fcProcessStartTime));
                IUploadStats iUploadStats3 = this.uploadStats;
                if (iUploadStats3 != null) {
                    iUploadStats3.onCommit(MTOP_STATS_MODULE, MTOP_BX_ACTION_POINT, map4, map5);
                }
            }
            commitJsonStat();
            z = false;
        } catch (Throwable th) {
            try {
                TBSdkLog.m86611e(TAG, this.seqNo, "[commitStatData] commit mtopStats error ---" + th.toString());
                z = false;
            } catch (Throwable th2) {
                this.commitStat = false;
                throw th2;
            }
        }
        this.commitStat = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("MtopStatistics ");
        sb.append(hashCode());
        sb.append("[SumStat(ms)]:");
        sb.append(this.statSum);
        if (this.rbStatData != null) {
            sb.append(" [rbStatData]:");
            sb.append(this.rbStatData);
        }
        return sb.toString();
    }

    public synchronized RbStatisticData getRbStatData() {
        try {
            if (this.rbStatData == null) {
                this.rbStatData = new RbStatisticData();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.rbStatData;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    private void registerMtopStats() {
        String str;
        String str2;
        String str3;
        try {
            if (this.uploadStats == null) {
                TBSdkLog.m86611e(TAG, this.seqNo, "[registerMtopStats]register MtopStats error, uploadStats=null");
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add("api");
            hashSet.add(C5263b.a.f18272H);
            hashSet.add("httpResponseStatus");
            hashSet.add("ret");
            hashSet.add("retType");
            hashSet.add("reqSource");
            try {
                hashSet.add("cacheSwitch");
                hashSet.add("cacheHitType");
                hashSet.add("clientTraceId");
                hashSet.add("serverTraceId");
                hashSet.add("connType");
                hashSet.add("isSSL");
                hashSet.add("retryTimes");
                hashSet.add("ip_port");
                hashSet.add("pageName");
                hashSet.add("pageUrl");
                hashSet.add("backGround");
                hashSet.add("isMain");
                hashSet.add("isPrefetch");
                hashSet.add("prefetchLocalMode");
                hashSet.add("handler");
                hashSet.add("instanceId");
                hashSet.add("switchToPost");
                hashSet.add("isSignDegraded");
                hashSet.add("cookieDisable");
                hashSet.add("bizTopic");
                hashSet.add("pageIndex");
                hashSet.add("isJsTimeoutEnable");
                hashSet.add("bizId");
                hashSet.add("streamRequest");
                hashSet.add("streamResponse");
                hashSet.add("supportStreamJson");
                hashSet.add("upstreamCompress");
                hashSet.add("supportZstdDictionary");
                hashSet.add("streamJsonEnable");
                hashSet.add("streamJsonParseObjectEnable");
                hashSet.add("streamParseException");
                hashSet.add("ttid");
                hashSet.add("eagleEyeTraceId");
                hashSet.add("h5LoginTimeout");
                hashSet.add("oldFCType");
                hashSet.add("bxAction");
                hashSet.add("location");
                hashSet.add("unitCalibration");
                hashSet.add("isLoginRedo");
                hashSet.add("xStateStatus");
                hashSet.add("launchType");
                hashSet.add("appLaunchExternal");
                hashSet.add("sinceAppLaunchInterval");
                hashSet.add("deviceLevel");
                hashSet.add("sinceLastLaunchInternal");
                hashSet.add("securityFeature");
                hashSet.add("speedBucket");
                hashSet.add("speedBucketId");
                HashSet hashSet2 = new HashSet();
                hashSet2.add("totalTime");
                hashSet2.add("waitExecuteTime");
                hashSet2.add("waitExecute2BuildParamTime");
                hashSet2.add("buildParamsTime");
                hashSet2.add("buildParams2NetworkTime");
                hashSet2.add("networkExeTime");
                hashSet2.add("waitCallbackTime");
                hashSet2.add("startCallBack2EndTime");
                hashSet2.add("cacheCostTime");
                hashSet2.add("cacheResponseParseTime");
                hashSet2.add("signTime");
                hashSet2.add("wuaTime");
                hashSet2.add("miniWuaTime");
                hashSet2.add("requestPocTime");
                hashSet2.add("callbackPocTime");
                hashSet2.add("allTime");
                hashSet2.add("responseCount");
                hashSet2.add("responseValidCount");
                hashSet2.add("streamFirstResponseSize");
                hashSet2.add("startCallbackDuration");
                hashSet2.add("streamFirstDataCallbackDuration");
                hashSet2.add("startResponseCodeDuration");
                hashSet2.add("streamFirstResCallbackDuration");
                hashSet2.add("parseStreamFirstDataDuration");
                hashSet2.add("parseSSEDataDuration");
                hashSet2.add("copyDataDuration");
                hashSet2.add("expansionCount");
                hashSet2.add("receivedCount");
                hashSet2.add("findEndDuration");
                hashSet2.add("receivedNetDuration");
                hashSet2.add("h5LoginTime");
                hashSet2.add("rbReqTime");
                hashSet2.add("toMainThTime");
                hashSet2.add("mtopDispatchTime");
                hashSet2.add("bizCallbackTime");
                hashSet2.add("mtopJsonParseTime");
                hashSet2.add("mtopReqTime");
                hashSet2.add("streamFirstResToMainThTime");
                hashSet2.add("processTime");
                hashSet2.add("firstDataTime");
                hashSet2.add("recDataTime");
                hashSet2.add("revSize");
                hashSet2.add("dataSpeed");
                hashSet2.add("oneWayTime_ANet");
                hashSet2.add("serverRT");
                hashSet2.add("streamParseTime");
                hashSet2.add("streamParseSize");
                IUploadStats iUploadStats = this.uploadStats;
                if (iUploadStats != null) {
                    iUploadStats.onRegister(MTOP_STATS_MODULE, MTOP_STATS_MONITOR_POINT, hashSet, hashSet2, false);
                }
                HashSet hashSet3 = new HashSet();
                hashSet3.add("api");
                hashSet3.add(C5263b.a.f18272H);
                hashSet3.add("ret");
                hashSet3.add("retType");
                hashSet3.add("reqSource");
                hashSet3.add("mappingCode");
                hashSet3.add("httpResponseStatus");
                hashSet3.add("refer");
                hashSet3.add("clientTraceId");
                hashSet3.add("serverTraceId");
                hashSet3.add("pageName");
                hashSet3.add("pageUrl");
                hashSet3.add("backGround");
                hashSet3.add("securityFeature");
                hashSet3.add("instanceId");
                hashSet3.add("switchToPost");
                IUploadStats iUploadStats2 = this.uploadStats;
                if (iUploadStats2 != null) {
                    iUploadStats2.onRegister(MTOP_STATS_MODULE, MTOP_EXCEPTIONS_MONITOR_POINT, hashSet3, null, false);
                }
                HashSet hashSet4 = new HashSet();
                hashSet4.add("bizId");
                hashSet4.add("pTraceId");
                hashSet4.add("api");
                hashSet4.add("version");
                hashSet4.add(C5263b.a.f18272H);
                hashSet4.add("httpResponseStatus");
                hashSet4.add("ret");
                hashSet4.add("bxSessionId");
                hashSet4.add("bxUI");
                hashSet4.add("bxMainAction");
                hashSet4.add("bxSubAction");
                hashSet4.add("bxRetry");
                hashSet4.add("instanceId");
                hashSet4.add("pageName");
                hashSet4.add("pageUrl");
                HashSet hashSet5 = new HashSet();
                hashSet5.add("bxSleep");
                hashSet5.add("checkTime");
                hashSet5.add("processTime");
                IUploadStats iUploadStats3 = this.uploadStats;
                if (iUploadStats3 != null) {
                    iUploadStats3.onRegister(MTOP_STATS_MODULE, MTOP_BX_ACTION_POINT, hashSet4, hashSet5, false);
                }
                str2 = this.seqNo;
                str3 = "[registerMtopStats]register MtopStats executed.uploadStats=" + this.uploadStats;
                str = TAG;
            } catch (Throwable th) {
                th = th;
                str = TAG;
            }
            try {
                TBSdkLog.m86615i(str, str2, str3);
            } catch (Throwable th2) {
                th = th2;
                TBSdkLog.m86611e(str, this.seqNo, "[registerMtopStats] register MtopStats error ---" + th.toString());
            }
        } catch (Throwable th3) {
            th = th3;
            str = TAG;
        }
    }

    public class RbStatisticData implements Cloneable {
        public long afterReqTime;
        public long beforeReqTime;
        public long bizCallbackTime;
        public int isCache;
        public long jsonParseTime;

        @Deprecated
        public long jsonTime;
        public long mtopDispatchTime;
        public long mtopReqTime;
        public long parseTime;
        public long rbReqTime;
        public long streamFirstResToMainThTime;
        public long toMainThTime;

        @Deprecated
        public long totalTime;

        private RbStatisticData() {
            this.isCache = 0;
        }

        public String getStatSum() {
            StringBuilder sb = new StringBuilder(32);
            sb.append("rbReqTime=");
            sb.append(this.rbReqTime);
            sb.append(",mtopReqTime=");
            sb.append(this.mtopReqTime);
            sb.append(",mtopJsonParseTime=");
            sb.append(this.jsonParseTime);
            sb.append(",toMainThTime=");
            sb.append(this.toMainThTime);
            sb.append(",mtopDispatchTime=");
            sb.append(this.mtopDispatchTime);
            sb.append(",bizCallbackTime=");
            sb.append(this.bizCallbackTime);
            sb.append(",isCache=");
            sb.append(this.isCache);
            sb.append(",streamFirstResToMainThTime=");
            sb.append(this.streamFirstResToMainThTime);
            return sb.toString();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("rbReqTime=");
            sb.append(this.rbReqTime);
            sb.append(",mtopReqTime=");
            sb.append(this.mtopReqTime);
            sb.append(",mtopJsonParseTime=");
            sb.append(this.jsonParseTime);
            sb.append(",toMainThTime=");
            sb.append(this.toMainThTime);
            sb.append(",mtopDispatchTime=");
            sb.append(this.mtopDispatchTime);
            sb.append(",bizCallbackTime=");
            sb.append(this.bizCallbackTime);
            sb.append(",isCache=");
            sb.append(this.isCache);
            sb.append(",beforeReqTime=");
            sb.append(this.beforeReqTime);
            sb.append(",afterReqTime=");
            sb.append(this.afterReqTime);
            sb.append(",parseTime=");
            sb.append(this.parseTime);
            sb.append(",streamFirstResToMainThTime=");
            sb.append(this.streamFirstResToMainThTime);
            return sb.toString();
        }

        public Object clone() throws CloneNotSupportedException {
            return super.clone();
        }
    }

    public void formatStartLog() {
        if (this.seqNo == null) {
            return;
        }
        TBSdkLog.m86611e(MTOP_STATS_MODULE, this.seqNo, "[falcoId:" + this.falcoId + "] |start");
        FullTraceHelper.beginAsyncSection("mtop", this.apiKey, this.intSeqNo);
    }

    public void formatEndLog() {
        if (this.seqNo == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[falcoId:");
        sb.append(this.falcoId);
        sb.append("] ");
        sb.append("|");
        sb.append("MtopStatistics,");
        sb.append(this.statSum);
        TBSdkLog.m86611e(MTOP_STATS_MODULE, this.seqNo, sb.toString());
        FullTraceHelper.recordFinish(this.openTraceSpan, sb.toString());
        FullTraceHelper.endAsyncSection("mtop", this.apiKey, this.intSeqNo);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5 A[Catch: all -> 0x021d, TryCatch #0 {all -> 0x021d, blocks: (B:6:0x0008, B:8:0x0018, B:11:0x001d, B:15:0x0024, B:17:0x002a, B:19:0x0032, B:21:0x003b, B:23:0x0079, B:27:0x0080, B:30:0x0088, B:31:0x008a, B:33:0x0090, B:34:0x0098, B:36:0x009c, B:40:0x00a7, B:43:0x00b6, B:45:0x00c0, B:47:0x00c4, B:48:0x00cc, B:50:0x00df, B:52:0x00e3, B:54:0x00fb, B:55:0x0100, B:57:0x012f, B:58:0x014c, B:60:0x01cb, B:62:0x01cf, B:63:0x01e5, B:65:0x01e9, B:66:0x01ee, B:68:0x01f4, B:69:0x0203, B:71:0x0207, B:74:0x020c, B:79:0x0219, B:39:0x00a5, B:20:0x0035, B:16:0x0027), top: B:83:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void commitFullTrace() {
        long j;
        String str;
        if (Mtop.mIsFullTrackValid) {
            formatEndLog();
            try {
                RequestInfo requestInfo = new RequestInfo();
                requestInfo.url = this.url;
                if (this.statusCode == -8 || this.cancelRequest) {
                    requestInfo.ret = 2;
                } else {
                    requestInfo.ret = this.retType == 0 ? 1 : 0;
                }
                requestInfo.bizId = !TextUtils.isEmpty(this.bizIdStr) ? this.bizIdStr : String.valueOf(this.bizId);
                requestInfo.pageIndex = this.pageIndex;
                requestInfo.topic = this.bizTopic;
                requestInfo.pTraceId = this.pTraceId;
                requestInfo.bizReqStart = this.bizReqStart;
                requestInfo.bizReqProcessStart = this.bizReqProcessStart;
                requestInfo.bizRspProcessStart = this.bizRspProcessStart;
                requestInfo.bizRspCbDispatch = this.rspCbDispatch;
                requestInfo.bizRspCbStart = this.rspCbStart;
                requestInfo.bizRspCbEnd = this.rspCbEnd;
                requestInfo.serverTraceId = this.eagleEyeTraceId;
                requestInfo.isCbMain = this.isMain;
                requestInfo.isReqMain = this.isReqMain;
                requestInfo.isReqSync = this.isReqSync;
                requestInfo.bizErrorCode = this.retCode;
                requestInfo.isStreamMode = this.streamRequest && this.streamResponse;
                if (this.cacheHitType == 1) {
                    requestInfo.protocolType = "cache";
                }
                if (getRbStatData() != null) {
                    requestInfo.deserializeTime = getRbStatData().jsonParseTime;
                }
                NetworkStats networkStats = this.netStats;
                if (networkStats != null) {
                    j = networkStats.serverRT;
                    if (j <= 0) {
                        j = this.serverRT;
                    }
                }
                requestInfo.serverRT = j;
                requestInfo.serverBizRT = this.serverBizRT;
                requestInfo.serverCrossUnit = this.serverCrossUnit;
                requestInfo.isFromH5 = this.reqSource == 1;
                requestInfo.signTime = this.computeSignTime;
                if (this.streamRequest && this.streamResponse) {
                    requestInfo.bizFirstChunkTime = this.bizFirstChunkTime;
                    requestInfo.bizFirstChunkInflateSize = this.streamFirstResponseSize;
                }
                requestInfo.isLoginRedo = this.isLoginRedo;
                FullTraceAnalysis.getInstance().commitRequest(this.falcoId, "mtop", requestInfo);
                Object obj = this.openTraceSpan;
                if (obj == null || !(obj instanceof FalcoNetworkAbilitySpan)) {
                    return;
                }
                FalcoNetworkAbilitySpan falcoNetworkAbilitySpan = (FalcoNetworkAbilitySpan) obj;
                falcoNetworkAbilitySpan.requestStart(Long.valueOf(this.bizReqStart));
                falcoNetworkAbilitySpan.requestProcessStart(Long.valueOf(this.bizReqProcessStart));
                NetworkStats networkStats2 = this.netStats;
                if (networkStats2 != null) {
                    falcoNetworkAbilitySpan.serverRT(networkStats2.serverRT);
                }
                falcoNetworkAbilitySpan.responseProcessStart(Long.valueOf(this.bizRspProcessStart));
                falcoNetworkAbilitySpan.callbackDispatch(Long.valueOf(this.rspCbDispatch));
                falcoNetworkAbilitySpan.callbackStart(Long.valueOf(this.rspCbStart));
                falcoNetworkAbilitySpan.callbackEnd(Long.valueOf(this.rspCbEnd));
                falcoNetworkAbilitySpan.setTag("falcoId", this.falcoId);
                NetworkStats networkStats3 = this.netStats;
                if (networkStats3 != null) {
                    FalcoNetworkAbilitySpan.HOST.set(falcoNetworkAbilitySpan, networkStats3.host);
                    FalcoNetworkAbilitySpan.PROTOCOL_TYPE.set(falcoNetworkAbilitySpan, this.netStats.connectionType);
                    FalcoNetworkAbilitySpan.RETRY_TIMES.set(falcoNetworkAbilitySpan, Integer.valueOf(this.netStats.retryTimes));
                }
                FalcoNetworkAbilitySpan.API_NAME.set(falcoNetworkAbilitySpan, this.apiKey);
                FalcoNetworkAbilitySpan.RET.set(falcoNetworkAbilitySpan, Integer.valueOf(requestInfo.ret));
                FalcoNetworkAbilitySpan.BIZ_ID.set(falcoNetworkAbilitySpan, requestInfo.bizId);
                FalcoNetworkAbilitySpan.SERVER_TRACE_ID.set(falcoNetworkAbilitySpan, this.eagleEyeTraceId);
                FalcoNetworkAbilitySpan.IS_CB_MAIN.set(falcoNetworkAbilitySpan, Integer.valueOf(this.isMain ? 1 : 0));
                FalcoNetworkAbilitySpan.IS_REQ_MAIN.set(falcoNetworkAbilitySpan, Integer.valueOf(this.isReqMain ? 1 : 0));
                FalcoNetworkAbilitySpan.IS_REQ_SYNC.set(falcoNetworkAbilitySpan, Integer.valueOf(this.isReqSync ? 1 : 0));
                FalcoSpan.ERROR_CODE.set(falcoNetworkAbilitySpan, this.retCode);
                FalcoNetworkAbilitySpan.MTOP_SIGN_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(this.computeSignTime));
                FalcoNetworkAbilitySpan.PAGE_INDEX.set(falcoNetworkAbilitySpan, Integer.valueOf(this.pageIndex));
                FalcoNetworkAbilitySpan.TOPIC.set(falcoNetworkAbilitySpan, this.bizTopic);
                FalcoNetworkAbilitySpan.SERVER_CROSS_UNIT.set(falcoNetworkAbilitySpan, Integer.valueOf(this.serverCrossUnit));
                FalcoNetworkAbilitySpan.SERVER_BIZ_RT.set(falcoNetworkAbilitySpan, Long.valueOf(this.serverBizRT));
                if (this.streamRequest && this.streamResponse) {
                    FalcoNetworkAbilitySpan.MTOP_BIZ_FIRST_CHUNK_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(this.bizFirstChunkTime));
                    FalcoNetworkAbilitySpan.MTOP_BIZ_FIRST_CHUNK_INFLATE_SIZE.set(falcoNetworkAbilitySpan, Long.valueOf(this.streamFirstResponseSize));
                }
                if (this.cacheHitType == 1) {
                    FalcoNetworkAbilitySpan.PROTOCOL_TYPE.set(falcoNetworkAbilitySpan, "cache");
                }
                if (getRbStatData() != null) {
                    FalcoNetworkAbilitySpan.DESERIALIZE_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(getRbStatData().jsonParseTime));
                }
                if (this.statusCode == -8 || this.cancelRequest) {
                    str = EventBusEnum.ResultType.RESULT_CANCEL;
                } else {
                    str = this.retType == 0 ? "succeed" : "failed";
                }
                falcoNetworkAbilitySpan.finish(str);
            } catch (Throwable unused) {
                TBSdkLog.m86611e(MTOP_STATS_MODULE, this.seqNo, "FullTrack sdk version not compatible");
            }
        }
    }

    private void registerH5SiteStats() {
        HashSet hashSet = new HashSet();
        hashSet.add("instanceId");
        hashSet.add("accountSite");
        hashSet.add("requestDomain");
        hashSet.add("requestType");
        hashSet.add("returnType");
        hashSet.add("allTime");
        IUploadStats iUploadStats = this.uploadStats;
        if (iUploadStats != null) {
            iUploadStats.onRegister(MTOP_STATS_MODULE, MTOP_H5_SITE_MONITOR_POINT, hashSet, null, false);
        }
    }

    private void commitH5SiteStats(MtopStatistics mtopStatistics) {
        HashMap map = new HashMap();
        map.put("instanceId", mtopStatistics.instanceId);
        map.put("accountSite", mtopStatistics.accountSite);
        map.put("requestDomain", mtopStatistics.configReqDomain);
        map.put("requestType", String.valueOf(mtopStatistics.configRequestType));
        map.put("returnType", String.valueOf(mtopStatistics.configReturnType));
        map.put("allTime", String.valueOf(mtopStatistics.configReqFinishTime - mtopStatistics.configReqStartTime));
        IUploadStats iUploadStats = this.uploadStats;
        if (iUploadStats != null) {
            iUploadStats.onCommit(MTOP_STATS_MODULE, MTOP_H5_SITE_MONITOR_POINT, map, null);
        }
    }

    private void registerJsonStat() {
        HashSet hashSet = new HashSet();
        hashSet.add("api");
        hashSet.add("topic");
        hashSet.add("parseType");
        hashSet.add("deviceLevel");
        HashSet hashSet2 = new HashSet();
        hashSet2.add("parseTime");
        hashSet2.add("parseSize");
        hashSet2.add("recDataTime");
        IUploadStats iUploadStats = this.uploadStats;
        if (iUploadStats != null) {
            iUploadStats.onRegister(MTOP_STATS_MODULE, MTOP_JSON_MONITOR_POINT, hashSet, hashSet2, false);
        }
    }

    private void commitJsonStat() {
        long j;
        long j2;
        long j3;
        String str;
        if (isJsonRegistered.compareAndSet(false, true)) {
            registerJsonStat();
        }
        if (this.supportStreamJson) {
            NetworkStats networkStats = this.netStats;
            if (networkStats != null) {
                j = networkStats.streamParseTime;
                if (j < 0) {
                    return;
                }
                j2 = networkStats.streamParseSize;
                j3 = networkStats.recDataTime;
            } else {
                j = -1;
                j2 = -1;
                j3 = -1;
            }
            if (SwitchConfig.getInstance().isStreamJsonEnable()) {
                str = "stream-json";
            } else if (SwitchConfig.getInstance().isFastJson2Enable()) {
                str = "fast-json2";
            } else if (!SwitchConfig.getInstance().isFastJson1Enable()) {
                return;
            } else {
                str = "fast-json1";
            }
            HashMap map = new HashMap();
            map.put("api", this.apiKey);
            map.put("topic", this.bizTopic);
            map.put("parseType", str);
            map.put("deviceLevel", String.valueOf(SceneIdentifier.getDeviceLevel()));
            HashMap map2 = new HashMap();
            if (this.netStats != null) {
                map2.put("parseTime", Double.valueOf(j));
                map2.put("parseSize", Double.valueOf(j2));
                map2.put("recDataTime", Double.valueOf(j3));
            }
            IUploadStats iUploadStats = this.uploadStats;
            if (iUploadStats != null) {
                iUploadStats.onCommit(MTOP_STATS_MODULE, MTOP_JSON_MONITOR_POINT, map, map2);
            }
        }
    }

    public void commitCustomStatData(int i, MtopStatistics mtopStatistics) {
        if (i == 0) {
            if (isH5SiteRegistered.compareAndSet(false, true)) {
                registerH5SiteStats();
            }
            commitH5SiteStats(mtopStatistics);
        }
    }

    public void commitSiteTypeMonitorPoint(Map<String, String> map, Set<String> set) {
        if (isSiteTypeRegistered.compareAndSet(false, true)) {
            registerMtopSiteType(set);
        }
        IUploadStats iUploadStats = this.uploadStats;
        if (iUploadStats != null) {
            iUploadStats.onCommit(MTOP_STATS_MODULE, MTOP_SITE_MONITOR_POINT, map, null);
        }
    }

    private void registerMtopSiteType(Set<String> set) {
        try {
            IUploadStats iUploadStats = this.uploadStats;
            if (iUploadStats == null) {
                TBSdkLog.m86611e(TAG, this.seqNo, "[registerMtopSite]register MtopSite error, uploadStats=null");
            } else if (iUploadStats != null) {
                iUploadStats.onRegister(MTOP_STATS_MODULE, MTOP_SITE_MONITOR_POINT, set, null, false);
            }
        } catch (Throwable th) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[registerMtopSite] register MtopSite error ---" + th.toString());
        }
    }

    public void parseServerStat(Map<String, List<String>> map) {
        try {
            String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.SERVER_RT);
            if (!StringUtils.isBlank(singleHeaderFieldByKey)) {
                this.serverRT = Long.parseLong(singleHeaderFieldByKey);
            }
            String singleHeaderFieldByKey2 = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.SERVER_BRT);
            if (!StringUtils.isBlank(singleHeaderFieldByKey2)) {
                this.serverBizRT = Long.parseLong(singleHeaderFieldByKey2);
            }
            String singleHeaderFieldByKey3 = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.SERVER_CUNIT);
            if (StringUtils.isBlank(singleHeaderFieldByKey3)) {
                return;
            }
            this.serverCrossUnit = Integer.parseInt(singleHeaderFieldByKey3);
        } catch (Exception e) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[parseServerStat]error ---" + e.toString());
        }
    }
}
