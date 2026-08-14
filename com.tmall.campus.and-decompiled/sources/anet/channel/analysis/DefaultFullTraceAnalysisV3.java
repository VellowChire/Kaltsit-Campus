package anet.channel.analysis;

import anet.channel.fulltrace.IFullTraceAnalysisV3;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoNetworkAbilitySpan;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.opentracing.api.SpanContext;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DefaultFullTraceAnalysisV3 implements IFullTraceAnalysisV3 {
    public FalcoSpan appStatusSpan;
    public boolean isAnalysisValid;
    public boolean isFalcoValid = false;
    public FalcoTracer falcoTracer = null;

    public DefaultFullTraceAnalysisV3() {
        try {
            this.isAnalysisValid = true;
            tryGetFalcoTracer();
            ALog.m356e("awcn.DefaultFullTraceAnalysisV3", "[AnalysisV3] DefaultFullTraceAnalysisV3", null, "isAnalysisValid", Boolean.valueOf(this.isAnalysisValid), "isFalcoValid", Boolean.valueOf(this.isFalcoValid));
        } catch (Throwable th) {
            ALog.m356e("awcn.DefaultFullTraceAnalysisV3", "[AnalysisV3] not support FullTraceAnalysis v3", null, "isAnalysisValid", Boolean.valueOf(this.isAnalysisValid), "error", th);
        }
    }

    public final void tryGetFalcoTracer() {
        try {
            if (this.isFalcoValid) {
                return;
            }
            FalcoTracer falcoTracer = FalcoGlobalTracer.get();
            this.falcoTracer = falcoTracer;
            if (falcoTracer != null) {
                this.isFalcoValid = true;
            }
            ALog.m356e("awcn.DefaultFullTraceAnalysisV3", "[AnalysisV3] tryGetFalcoTracer", null, "isAnalysisValid", Boolean.valueOf(this.isAnalysisValid), "isFalcoValid", Boolean.valueOf(this.isFalcoValid));
        } catch (Throwable th) {
            ALog.m356e("awcn.DefaultFullTraceAnalysisV3", "[AnalysisV3] tryGetFalcoTracer error", null, "isAnalysisValid", Boolean.valueOf(this.isAnalysisValid), "error", th);
        }
    }

    @Override // anet.channel.fulltrace.IFullTraceAnalysisV3
    public IFullTraceAnalysisV3.ISpan createRequest(Map<String, String> map) {
        SpanContext spanContextExtractMapToContext;
        if (!this.isAnalysisValid) {
            ALog.m356e("awcn.DefaultFullTraceAnalysisV3", "[AnalysisV3] createRequest, isAnalysisValid=false", null, new Object[0]);
            return null;
        }
        if (!this.isFalcoValid) {
            ALog.m356e("awcn.DefaultFullTraceAnalysisV3", "[AnalysisV3] createRequest, isFalcoValid=false", null, new Object[0]);
            return null;
        }
        FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = this.falcoTracer.buildSpan("network", "Network_UnknownScene");
        if (map != null && !map.isEmpty() && (spanContextExtractMapToContext = this.falcoTracer.extractMapToContext(map)) != null) {
            falcoSpanBuilderBuildSpan.m87155asChildOf(spanContextExtractMapToContext);
        }
        FalcoNetworkAbilitySpan falcoNetworkAbilitySpanStartNetworkAbilitySpan = falcoSpanBuilderBuildSpan.startNetworkAbilitySpan();
        if (falcoNetworkAbilitySpanStartNetworkAbilitySpan == null) {
            ALog.m356e("awcn.DefaultFullTraceAnalysisV3", "[AnalysisV3] createRequest, networkSpan=null", null, new Object[0]);
        }
        falcoNetworkAbilitySpanStartNetworkAbilitySpan.setOperationName("process_request");
        return new SpanProxy(falcoNetworkAbilitySpanStartNetworkAbilitySpan);
    }

    public void setRequestStage(IFullTraceAnalysisV3.ISpan iSpan, String str, long j) {
        if (this.isAnalysisValid && this.isFalcoValid && iSpan != null) {
            FalcoNetworkAbilitySpan falcoNetworkAbilitySpan = (FalcoNetworkAbilitySpan) iSpan.getSpan();
            if ("netReqStart".equals(str)) {
                falcoNetworkAbilitySpan.requestStart(Long.valueOf(j));
                return;
            }
            if ("netReqProcessStart".equals(str)) {
                falcoNetworkAbilitySpan.requestProcessStart(Long.valueOf(j));
                return;
            }
            if ("netReqSendStart".equals(str)) {
                falcoNetworkAbilitySpan.requestSendStart(Long.valueOf(j));
                return;
            }
            if ("netRspRecvStart".equals(str)) {
                falcoNetworkAbilitySpan.responseReceiveStart(Long.valueOf(j));
                return;
            }
            if ("netRspRecvEnd".equals(str)) {
                falcoNetworkAbilitySpan.responseReceiveEnd(Long.valueOf(j));
                return;
            }
            if ("netRspCbDispatch".equals(str)) {
                falcoNetworkAbilitySpan.callbackDispatch(Long.valueOf(j));
                return;
            }
            if ("netRspCbStart".equals(str)) {
                falcoNetworkAbilitySpan.callbackStart(Long.valueOf(j));
            } else if ("netRspCbEnd".equals(str)) {
                falcoNetworkAbilitySpan.callbackEnd(Long.valueOf(j));
            } else if ("serverRT".equals(str)) {
                falcoNetworkAbilitySpan.serverRT(j);
            }
        }
    }

    @Override // anet.channel.fulltrace.IFullTraceAnalysisV3
    public void finishRequest(IFullTraceAnalysisV3.ISpan iSpan, RequestStatistic requestStatistic) {
        String str;
        if (this.isAnalysisValid) {
            tryGetFalcoTracer();
            if (!this.isFalcoValid || requestStatistic == null || iSpan == null) {
                return;
            }
            setRequestStage(iSpan, "netReqStart", requestStatistic.netReqStart);
            setRequestStage(iSpan, "netReqProcessStart", requestStatistic.reqStart);
            setRequestStage(iSpan, "netReqSendStart", requestStatistic.sendStart);
            setRequestStage(iSpan, "serverRT", requestStatistic.serverRT);
            setRequestStage(iSpan, "netRspRecvStart", requestStatistic.rspStart);
            setRequestStage(iSpan, "netRspRecvEnd", requestStatistic.rspEnd);
            setRequestStage(iSpan, "netRspCbDispatch", requestStatistic.rspCbDispatch);
            setRequestStage(iSpan, "netRspCbStart", requestStatistic.rspCbStart);
            setRequestStage(iSpan, "netRspCbEnd", requestStatistic.rspCbEnd);
            FalcoNetworkAbilitySpan falcoNetworkAbilitySpan = (FalcoNetworkAbilitySpan) iSpan.getSpan();
            FalcoNetworkAbilitySpan.HOST.set(falcoNetworkAbilitySpan, requestStatistic.host);
            FalcoNetworkAbilitySpan.URL.set(falcoNetworkAbilitySpan, requestStatistic.url);
            FalcoNetworkAbilitySpan.f71179IP.set(falcoNetworkAbilitySpan, requestStatistic.f142ip);
            FalcoNetworkAbilitySpan.BIZ_ID.set(falcoNetworkAbilitySpan, requestStatistic.bizId);
            FalcoNetworkAbilitySpan.RETRY_TIMES.set(falcoNetworkAbilitySpan, Integer.valueOf(requestStatistic.retryTimes));
            FalcoNetworkAbilitySpan.PROTOCOL_TYPE.set(falcoNetworkAbilitySpan, requestStatistic.protocolType);
            FalcoSpan.ERROR_CODE.set(falcoNetworkAbilitySpan, String.valueOf(requestStatistic.statusCode));
            FalcoNetworkAbilitySpan.IS_CB_MAIN.set(falcoNetworkAbilitySpan, 0);
            FalcoNetworkAbilitySpan.IS_REQ_MAIN.set(falcoNetworkAbilitySpan, Integer.valueOf(requestStatistic.isReqMain ? 1 : 0));
            FalcoNetworkAbilitySpan.IS_REQ_SYNC.set(falcoNetworkAbilitySpan, Integer.valueOf(requestStatistic.isReqSync ? 1 : 0));
            FalcoNetworkAbilitySpan.RET.set(falcoNetworkAbilitySpan, Integer.valueOf(requestStatistic.ret));
            FalcoNetworkAbilitySpan.NET_TYPE.set(falcoNetworkAbilitySpan, requestStatistic.netType);
            FalcoNetworkAbilitySpan.SEND_DATA_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.sendDataTime));
            FalcoNetworkAbilitySpan.FIRST_DATA_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.firstDataTime));
            FalcoNetworkAbilitySpan.REQ_DEFLATE_SIZE.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.reqHeadDeflateSize + requestStatistic.reqBodyDeflateSize));
            FalcoNetworkAbilitySpan.REQ_INFLATE_SIZE.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.reqHeadInflateSize + requestStatistic.reqBodyInflateSize));
            FalcoNetworkAbilitySpan.RSP_DEFLATE_SIZE.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.rspHeadDeflateSize + requestStatistic.rspBodyDeflateSize));
            FalcoNetworkAbilitySpan.RSP_INFLATE_SIZE.set(falcoNetworkAbilitySpan, Long.valueOf(requestStatistic.rspHeadInflateSize + requestStatistic.rspBodyInflateSize));
            JSONObject jSONObject = requestStatistic.extra;
            if (jSONObject != null) {
                falcoNetworkAbilitySpan.setTag("firstIp", jSONObject.optString("firstIp"));
            } else {
                falcoNetworkAbilitySpan.setTag("firstIp", requestStatistic.f142ip);
            }
            if (requestStatistic.retryTimes > 0) {
                falcoNetworkAbilitySpan.setTag("firstProtocol", requestStatistic.firstProtocol);
                falcoNetworkAbilitySpan.setTag("firstErrorCode", Integer.valueOf(requestStatistic.firstErrorCode));
            } else {
                falcoNetworkAbilitySpan.setTag("firstProtocol", requestStatistic.protocolType);
                falcoNetworkAbilitySpan.setTag("firstErrorCode", Integer.valueOf(requestStatistic.statusCode));
            }
            falcoNetworkAbilitySpan.setTag("isTunnel", Integer.valueOf(requestStatistic.isTunnel ? 1 : 0));
            falcoNetworkAbilitySpan.setTag("tunnelInfo", requestStatistic.tunnelInfo);
            falcoNetworkAbilitySpan.setTag(InnoMain.INNO_KEY_CID, requestStatistic.cid);
            falcoNetworkAbilitySpan.setTag("ipStackType", Integer.valueOf(requestStatistic.ipStackType));
            falcoNetworkAbilitySpan.setTag("isBg", Integer.valueOf(!"fg".equalsIgnoreCase(requestStatistic.isBg) ? 1 : 0));
            falcoNetworkAbilitySpan.setTag("falcoId", requestStatistic.falcoId);
            falcoNetworkAbilitySpan.setTag("httpMethod", requestStatistic.httpMethod);
            falcoNetworkAbilitySpan.setTag("connTimeoutInterval", Long.valueOf(requestStatistic.connTimeoutInterval));
            falcoNetworkAbilitySpan.setTag("socketTimeoutInterval", Long.valueOf(requestStatistic.socketTimeoutInterval));
            if (requestStatistic.ret == 0) {
                str = "failed";
            } else if (requestStatistic.ret == 1) {
                str = "succeed";
            } else {
                str = EventBusEnum.ResultType.RESULT_CANCEL;
            }
            falcoNetworkAbilitySpan.finish(str);
        }
    }

    @Override // anet.channel.fulltrace.IFullTraceAnalysisV3
    public void log(IFullTraceAnalysisV3.ISpan iSpan, String str, String str2) {
        if (!this.isAnalysisValid) {
            ALog.m356e("awcn.DefaultFullTraceAnalysisV3", "[AnalysisV3] log, isAnalysisValid=false", null, new Object[0]);
            return;
        }
        if (!this.isFalcoValid) {
            ALog.m356e("awcn.DefaultFullTraceAnalysisV3", "[AnalysisV3] log, isFalcoValid=false", null, new Object[0]);
            return;
        }
        if (iSpan == null) {
            ALog.m356e("awcn.DefaultFullTraceAnalysisV3", "[AnalysisV3] log, span=null", null, new Object[0]);
            return;
        }
        ((FalcoNetworkAbilitySpan) iSpan.getSpan()).releaseLog("module=network" + SymbolExpUtil.SYMBOL_COMMA + "stage=" + str + SymbolExpUtil.SYMBOL_COMMA + "content=" + str2);
    }

    @Override // anet.channel.fulltrace.IFullTraceAnalysisV3
    public void recordAppStatus(String str, String str2) {
        if (this.isAnalysisValid && this.isFalcoValid) {
            if (this.appStatusSpan == null) {
                this.appStatusSpan = this.falcoTracer.buildSpan("network", "Network_App_Status").startNetworkAbilitySpan();
            }
            this.appStatusSpan.log(str + "|" + str2);
        }
    }

    public class SpanProxy implements IFullTraceAnalysisV3.ISpan<FalcoNetworkAbilitySpan> {
        public final FalcoNetworkAbilitySpan span;

        public SpanProxy(FalcoNetworkAbilitySpan falcoNetworkAbilitySpan) {
            this.span = falcoNetworkAbilitySpan;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // anet.channel.fulltrace.IFullTraceAnalysisV3.ISpan
        public FalcoNetworkAbilitySpan getSpan() {
            return this.span;
        }
    }
}
