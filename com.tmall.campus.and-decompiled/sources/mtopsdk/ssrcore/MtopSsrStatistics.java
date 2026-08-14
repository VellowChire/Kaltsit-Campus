package mtopsdk.ssrcore;

import com.ali.user.mobile.eventbus.EventBusEnum;
import com.ali.user.open.core.util.ParamsConstants;
import com.anythink.core.p215e.C5263b;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.RequestInfo;
import com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan;
import com.taobao.analysis.p1452v3.FalcoSpan;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.stat.IUploadStats;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.network.domain.NetworkStats;

/* JADX INFO: loaded from: classes8.dex */
public class MtopSsrStatistics implements Cloneable {
    private static final String SSR_STATS_MODULE = "mtopsdk_ssr";
    private static final String SSR_STATS_MONITOR_POINT = "ssrStats";
    private static final String TAG = "ssr.MtopSsrStatistics";
    private static volatile AtomicBoolean isRegistered = new AtomicBoolean(false);
    public long allTime;
    public long bizReqProcessStart;
    public long bizReqStart;
    public long bizRspProcessStart;
    public long buildParams2NetworkTime;
    public long buildParamsEndTime;
    public long buildParamsStartTime;
    public long buildParamsTime;
    public long callbackPocTime;
    public boolean cancelRequest;
    public long computeSignTime;
    public String deviceLevel;
    public String domain;
    public String eagleEyeTraceId;
    protected long endTime;
    public String falcoId;
    public long firstChunkDuration;
    public long firstChunkSize;
    public long firstChunkStart;
    public long firstChunkTime;
    public long firstResponseStart;
    public long firstResponseTime;
    public long netSendEndTime;
    public long netSendStartTime;
    public NetworkStats netStats;
    public long netTotalTime;
    public Object openTraceSpan;
    private RbStatisticData rbStatData;
    public long requestPocTime;
    public String retCode;
    public long rspCbDispatch;
    public long rspCbEnd;
    public long rspCbStart;
    public String serverTraceId;
    public String serviceDomain;
    public String serviceERCorrection;
    public String serviceIps;
    public String serviceUnit;
    public long signEndTime;
    public long signStartTime;
    public long startCallBack2EndTime;
    public long startCallbackTime;
    public long startExecuteTime;
    public long startTime;
    public int statusCode;
    public String tokenValid;
    public long totalTime;
    private IUploadStats uploadStats;
    public String url;
    public long waitCallbackTime;
    public long waitExecute2BuildParamTime;
    public long waitExecuteTime;
    public boolean commitStat = true;
    public int retType = 0;
    protected String statSum = "";
    public int intSeqNo = MtopUtils.createSsrIntSeqNo();
    public final String seqNo = Mtop.InterfaceC25476Id.SSR + this.intSeqNo;

    public interface RetType {
        public static final int NETWORK_ERROR = 1;
        public static final int SUCCESS = 0;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    public MtopSsrStatistics(IUploadStats iUploadStats) {
        this.uploadStats = iUploadStats;
    }

    public long currentTimeMillis() {
        return System.nanoTime() / C11367C.MICROS_PER_SECOND;
    }

    public void onEndAndCommit() {
        long jCurrentTimeMillis = currentTimeMillis();
        this.endTime = jCurrentTimeMillis;
        long j = this.startTime;
        this.totalTime = jCurrentTimeMillis - j;
        long j2 = this.startExecuteTime;
        this.waitExecuteTime = j2 > j ? j2 - j : 0L;
        if (this.netSendEndTime == 0) {
            this.netSendEndTime = currentTimeMillis();
        }
        if (this.firstResponseStart == 0) {
            this.firstResponseStart = currentTimeMillis();
        }
        long j3 = this.firstResponseStart;
        long j4 = this.startTime;
        this.firstResponseTime = j3 - j4;
        this.firstChunkDuration = this.firstChunkStart - j4;
        long j5 = this.netSendEndTime;
        long j6 = this.netSendStartTime;
        this.netTotalTime = j5 - j6;
        long j7 = this.startCallbackTime;
        this.waitCallbackTime = j7 > j5 ? j7 - j5 : 0L;
        this.waitExecute2BuildParamTime = this.buildParamsStartTime - this.startExecuteTime;
        this.buildParams2NetworkTime = j6 - this.buildParamsEndTime;
        this.startCallBack2EndTime = this.endTime - j7;
        this.requestPocTime = j6 - j4;
        StringBuilder sb = new StringBuilder(128);
        sb.append("url=");
        sb.append(this.url);
        sb.append(",httpResponseStatus=");
        sb.append(this.statusCode);
        sb.append(",retCode=");
        sb.append(this.retCode);
        sb.append(",retType=");
        sb.append(this.retType);
        sb.append(",eagleEyeTraceId=");
        sb.append(this.eagleEyeTraceId);
        sb.append(",ssrTotalTime=");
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
        sb.append(",firstResponseTime=");
        sb.append(this.firstResponseTime);
        sb.append(",firstChunkDuration=");
        sb.append(this.firstChunkDuration);
        sb.append(",firstChunkSize=");
        sb.append("firstChunkSize");
        sb.append(",tokenValid=");
        sb.append(this.tokenValid);
        sb.append(",serviceDomain=");
        sb.append(this.serviceDomain);
        sb.append(",serviceIps=");
        sb.append(this.serviceIps);
        sb.append(",serviceUnit=");
        sb.append(this.serviceUnit);
        sb.append(",serviceERCorrection=");
        sb.append(this.serviceERCorrection);
        sb.append(",deviceLevel=");
        sb.append(this.deviceLevel);
        if (this.netStats != null) {
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            if (StringUtils.isBlank(this.netStats.netStatSum)) {
                sb.append(this.netStats.sumNetStat());
            } else {
                sb.append(this.netStats.netStatSum);
            }
        }
        this.statSum = sb.toString();
        if (this.commitStat) {
            if (MtopUtils.isMainThread()) {
                MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.ssrcore.MtopSsrStatistics.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MtopSsrStatistics.this.doCommitStatsTask();
                    }
                });
            } else {
                doCommitStatsTask();
            }
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i(TAG, this.seqNo, toString());
        }
    }

    public NetworkStats getNetworkStats() {
        return this.netStats;
    }

    public void commitStatData(boolean z) {
        this.commitStat = z;
        if (z) {
            if (MtopUtils.isMainThread()) {
                MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: mtopsdk.ssrcore.MtopSsrStatistics.2
                    @Override // java.lang.Runnable
                    public void run() {
                        MtopSsrStatistics.this.doCommitStatsTask();
                    }
                });
            } else {
                doCommitStatsTask();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doCommitStatsTask() {
        if (this.uploadStats == null) {
            return;
        }
        if (isRegistered.compareAndSet(false, true)) {
            registerMtopStats();
        }
        try {
            HashMap map = new HashMap();
            map.put("ret", this.retCode);
            map.put("retType", String.valueOf(this.retType));
            map.put("httpResponseStatus", String.valueOf(this.statusCode));
            map.put(ParamsConstants.Key.PARAM_TRACE_ID, this.falcoId);
            map.put("serverTraceId", this.serverTraceId);
            map.put("eagleEyeTraceId", this.eagleEyeTraceId);
            map.put("url", this.url);
            map.put(C5263b.a.f18272H, this.domain);
            map.put("tokenValid", this.tokenValid);
            map.put("serviceDomain", this.serviceDomain);
            map.put("serviceIps", this.serviceIps);
            map.put("serviceUnit", this.serviceUnit);
            map.put("serviceERCorrection", this.serviceERCorrection);
            map.put("deviceLevel", this.deviceLevel);
            NetworkStats networkStats = getNetworkStats();
            if (networkStats != null) {
                map.put("connType", networkStats.connectionType);
                map.put("isSSL", networkStats.isSSL ? "1" : "0");
                map.put("retryTimes", String.valueOf(networkStats.retryTimes));
                map.put("ip_port", networkStats.ip_port);
            }
            HashMap map2 = new HashMap();
            map2.put("totalTime", Double.valueOf(this.totalTime));
            map2.put("networkExeTime", Double.valueOf(this.netTotalTime));
            map2.put("waitExecuteTime", Double.valueOf(this.waitExecuteTime));
            map2.put("waitCallbackTime", Double.valueOf(this.waitCallbackTime));
            map2.put("waitExecute2BuildParamTime", Double.valueOf(this.waitExecute2BuildParamTime));
            map2.put("buildParamsTime", Double.valueOf(this.buildParamsTime));
            map2.put("buildParams2NetworkTime", Double.valueOf(this.buildParams2NetworkTime));
            map2.put("startCallBack2EndTime", Double.valueOf(this.startCallBack2EndTime));
            map2.put("signTime", Double.valueOf(this.computeSignTime));
            map2.put("callbackPocTime", Double.valueOf(this.callbackPocTime));
            map2.put("allTime", Double.valueOf(this.allTime));
            map2.put("requestPocTime", Double.valueOf(this.requestPocTime));
            map2.put("firstResponseTime", Double.valueOf(this.firstResponseTime));
            map2.put("firstChunkDuration", Double.valueOf(this.firstChunkDuration));
            map2.put("firstChunkSize", Double.valueOf(this.firstChunkSize));
            if (networkStats != null) {
                map2.put("processTime", Double.valueOf(networkStats.processTime));
                map2.put("firstDataTime", Double.valueOf(networkStats.firstDataTime));
                map2.put("recDataTime", Double.valueOf(networkStats.recDataTime));
                map2.put("oneWayTime_ANet", Double.valueOf(networkStats.oneWayTime_ANet));
                map2.put("serverRT", Double.valueOf(networkStats.serverRT));
                map2.put("sendSize", Double.valueOf(networkStats.sendSize));
                map2.put("revSize", Double.valueOf(networkStats.recvSize));
                map2.put("dataSpeed", Double.valueOf(networkStats.dataSpeed));
            }
            if (this.rbStatData != null) {
                map2.put("mtopDispatchTime", Double.valueOf(r1.mtopDispatchTime));
                map2.put("bizCallbackTime", Double.valueOf(this.rbStatData.bizCallbackTime));
                map2.put("mtopReqTime", Double.valueOf(this.rbStatData.mtopReqTime));
            }
            IUploadStats iUploadStats = this.uploadStats;
            if (iUploadStats != null) {
                iUploadStats.onCommit(SSR_STATS_MODULE, SSR_STATS_MONITOR_POINT, map, map2);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("MtopSsrStatistics ");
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
        try {
            if (this.uploadStats == null) {
                TBSdkLog.m86611e(TAG, this.seqNo, "[registerMtopStats]register MtopStats error, uploadStats=null");
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add("url");
            hashSet.add(C5263b.a.f18272H);
            hashSet.add("httpResponseStatus");
            hashSet.add("ret");
            hashSet.add("retType");
            hashSet.add(ParamsConstants.Key.PARAM_TRACE_ID);
            hashSet.add("serverTraceId");
            hashSet.add("eagleEyeTraceId");
            hashSet.add("connType");
            hashSet.add("isSSL");
            hashSet.add("retryTimes");
            hashSet.add("ip_port");
            hashSet.add("tokenValid");
            hashSet.add("serviceDomain");
            hashSet.add("serviceIps");
            hashSet.add("serviceUnit");
            hashSet.add("serviceERCorrection");
            hashSet.add("deviceLevel");
            HashSet hashSet2 = new HashSet();
            hashSet2.add("totalTime");
            hashSet2.add("waitExecuteTime");
            hashSet2.add("waitExecute2BuildParamTime");
            hashSet2.add("buildParamsTime");
            hashSet2.add("buildParams2NetworkTime");
            hashSet2.add("networkExeTime");
            hashSet2.add("waitCallbackTime");
            hashSet2.add("startCallBack2EndTime");
            hashSet2.add("signTime");
            hashSet2.add("requestPocTime");
            hashSet2.add("callbackPocTime");
            hashSet2.add("allTime");
            hashSet2.add("firstResponseTime");
            hashSet2.add("firstChunkDuration");
            hashSet2.add("firstChunkSize");
            hashSet2.add("toMainThTime");
            hashSet2.add("mtopDispatchTime");
            hashSet2.add("bizCallbackTime");
            hashSet2.add("mtopReqTime");
            hashSet2.add("processTime");
            hashSet2.add("firstDataTime");
            hashSet2.add("recDataTime");
            hashSet2.add("revSize");
            hashSet2.add("sendSize");
            hashSet2.add("dataSpeed");
            hashSet2.add("oneWayTime_ANet");
            hashSet2.add("serverRT");
            IUploadStats iUploadStats = this.uploadStats;
            if (iUploadStats != null) {
                iUploadStats.onRegister(SSR_STATS_MODULE, SSR_STATS_MONITOR_POINT, hashSet, hashSet2, false);
            }
            TBSdkLog.m86615i(TAG, this.seqNo, "[registerMtopStats]register MtopStats executed.uploadStats=" + this.uploadStats);
        } catch (Throwable th) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[registerMtopStats] register MtopStats error ---" + th.toString());
        }
    }

    public class RbStatisticData implements Cloneable {
        public long bizCallbackTime;
        public long mtopDispatchTime;
        public long mtopReqTime;

        private RbStatisticData() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append(",mtopReqTime=");
            sb.append(this.mtopReqTime);
            sb.append(",mtopDispatchTime=");
            sb.append(this.mtopDispatchTime);
            sb.append(",bizCallbackTime=");
            sb.append(this.bizCallbackTime);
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
        TBSdkLog.m86611e(SSR_STATS_MODULE, this.seqNo, "[falcoId:" + this.falcoId + "] |start");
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
        sb.append("MtopSsrStatistics,");
        sb.append(this.statSum);
        TBSdkLog.m86611e(SSR_STATS_MODULE, this.seqNo, sb.toString());
        SsrFullTraceHelper.recordFinish(this.openTraceSpan, sb.toString());
    }

    public void commitFullTrace() {
        String str;
        if (Mtop.mIsFullTrackValid) {
            formatEndLog();
            try {
                RequestInfo requestInfo = new RequestInfo();
                requestInfo.url = this.url;
                requestInfo.host = this.domain;
                if (this.statusCode == -8 || this.cancelRequest) {
                    requestInfo.ret = 2;
                } else {
                    requestInfo.ret = this.retType == 0 ? 1 : 0;
                }
                requestInfo.bizReqStart = this.bizReqStart;
                requestInfo.bizReqProcessStart = this.bizReqProcessStart;
                requestInfo.bizRspProcessStart = this.bizRspProcessStart;
                requestInfo.bizRspCbDispatch = this.rspCbDispatch;
                requestInfo.bizRspCbStart = this.rspCbStart;
                requestInfo.bizRspCbEnd = this.rspCbEnd;
                requestInfo.serverTraceId = this.eagleEyeTraceId;
                requestInfo.bizErrorCode = this.retCode;
                requestInfo.signTime = this.computeSignTime;
                requestInfo.bizFirstChunkTime = this.firstChunkTime;
                requestInfo.bizFirstChunkInflateSize = this.firstChunkSize;
                requestInfo.isStreamMode = true;
                FullTraceAnalysis.getInstance().commitRequest(this.falcoId, SsrFullTraceHelper.MODULE_SSR, requestInfo);
                Object obj = this.openTraceSpan;
                if (obj == null || !(obj instanceof FalcoNetworkAbilitySpan)) {
                    return;
                }
                FalcoNetworkAbilitySpan falcoNetworkAbilitySpan = (FalcoNetworkAbilitySpan) obj;
                falcoNetworkAbilitySpan.requestStart(Long.valueOf(this.bizReqStart));
                falcoNetworkAbilitySpan.requestProcessStart(Long.valueOf(this.bizReqProcessStart));
                NetworkStats networkStats = this.netStats;
                if (networkStats != null) {
                    falcoNetworkAbilitySpan.serverRT(networkStats.serverRT);
                }
                falcoNetworkAbilitySpan.responseProcessStart(Long.valueOf(this.bizRspProcessStart));
                falcoNetworkAbilitySpan.callbackDispatch(Long.valueOf(this.rspCbDispatch));
                falcoNetworkAbilitySpan.callbackStart(Long.valueOf(this.rspCbStart));
                falcoNetworkAbilitySpan.callbackEnd(Long.valueOf(this.rspCbEnd));
                falcoNetworkAbilitySpan.setTag("falcoId", this.falcoId);
                NetworkStats networkStats2 = this.netStats;
                if (networkStats2 != null) {
                    FalcoNetworkAbilitySpan.HOST.set(falcoNetworkAbilitySpan, networkStats2.host);
                    FalcoNetworkAbilitySpan.PROTOCOL_TYPE.set(falcoNetworkAbilitySpan, this.netStats.connectionType);
                    FalcoNetworkAbilitySpan.RETRY_TIMES.set(falcoNetworkAbilitySpan, Integer.valueOf(this.netStats.retryTimes));
                }
                FalcoNetworkAbilitySpan.RET.set(falcoNetworkAbilitySpan, Integer.valueOf(requestInfo.ret));
                FalcoNetworkAbilitySpan.BIZ_ID.set(falcoNetworkAbilitySpan, requestInfo.bizId);
                FalcoNetworkAbilitySpan.SERVER_TRACE_ID.set(falcoNetworkAbilitySpan, this.eagleEyeTraceId);
                FalcoSpan.ERROR_CODE.set(falcoNetworkAbilitySpan, this.retCode);
                FalcoNetworkAbilitySpan.MTOP_SIGN_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(this.computeSignTime));
                FalcoNetworkAbilitySpan.MTOP_BIZ_FIRST_CHUNK_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(this.firstChunkTime));
                FalcoNetworkAbilitySpan.MTOP_BIZ_FIRST_CHUNK_INFLATE_SIZE.set(falcoNetworkAbilitySpan, Long.valueOf(this.firstChunkSize));
                if (this.statusCode == -8 || this.cancelRequest) {
                    str = EventBusEnum.ResultType.RESULT_CANCEL;
                } else {
                    str = this.retType == 0 ? "succeed" : "failed";
                }
                falcoNetworkAbilitySpan.finish(str);
            } catch (Throwable unused) {
                TBSdkLog.m86611e(SSR_STATS_MODULE, this.seqNo, "FullTrack sdk version not compatible");
            }
        }
    }
}
