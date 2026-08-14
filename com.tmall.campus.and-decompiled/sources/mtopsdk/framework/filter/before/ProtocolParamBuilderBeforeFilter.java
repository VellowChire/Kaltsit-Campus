package mtopsdk.framework.filter.before;

import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IBeforeFilter;
import mtopsdk.framework.util.FilterUtils;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.intf.MtopPrefetch;
import mtopsdk.mtop.protocol.builder.ProtocolParamBuilder;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes8.dex */
public class ProtocolParamBuilderBeforeFilter implements IBeforeFilter {
    private static final String TAG = "mtopsdk.ProtocolParamBuilderBeforeFilter";
    private ProtocolParamBuilder paramBuilder;

    public ProtocolParamBuilderBeforeFilter(ProtocolParamBuilder protocolParamBuilder) {
        this.paramBuilder = protocolParamBuilder;
    }

    @Override // mtopsdk.framework.filter.IMtopFilter
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.framework.filter.IBeforeFilter
    public String doBefore(MtopContext mtopContext) throws Throwable {
        Map<String, String> mapBuildParams;
        Throwable th;
        MtopRequest mtopRequest = mtopContext.mtopRequest;
        if (hit(mtopContext)) {
            return FilterResult.CONTINUE;
        }
        MtopResponse mtopResponse = null;
        try {
            mapBuildParams = this.paramBuilder.buildParams(mtopContext);
            try {
                if (mapBuildParams == null) {
                    mtopResponse = new MtopResponse(mtopRequest.getApiName(), mtopRequest.getVersion(), ErrorConstant.ERRCODE_INIT_MTOP_ISIGN_ERROR, ErrorConstant.ERRMSG_INIT_MTOP_ISIGN_ERROR);
                } else if (mapBuildParams.get("sign") == null) {
                    String str = mapBuildParams.get(XStateConstants.KEY_SG_ERROR_CODE);
                    StringBuilder sb = new StringBuilder(48);
                    sb.append(ErrorConstant.ERRCODE_GENERATE_MTOP_SIGN_ERROR);
                    if (str != null) {
                        sb.append("(");
                        sb.append(str);
                        sb.append(")");
                    }
                    mtopResponse = new MtopResponse(mtopRequest.getApiName(), mtopRequest.getVersion(), sb.toString(), ErrorConstant.ERRMSG_GENERATE_MTOP_SIGN_ERROR);
                }
            } catch (Throwable th2) {
                th = th2;
                TBSdkLog.m86612e(TAG, mtopContext.seqNo, "[deBefore]execute ProtocolParamBuilder buildParams error.", th);
                mtopResponse = new MtopResponse(mtopRequest.getApiName(), mtopRequest.getVersion(), ErrorConstant.ERRCODE_BUILD_PROTOCOL_PARAMS_ERROR, ErrorConstant.ERRMSG_BUILD_PROTOCOL_PARAMS_ERROR);
            }
        } catch (Throwable th3) {
            mapBuildParams = null;
            th = th3;
        }
        if (mtopResponse != null) {
            mtopContext.mtopResponse = mtopResponse;
            FilterUtils.handleExceptionCallBack(mtopContext);
            return "STOP";
        }
        mtopContext.protocolParams = mapBuildParams;
        if (!SwitchConfig.getInstance().isPrefetchLocalModeEnable() || mtopContext.mtopBuilder.getMtopPrefetch() == null || !mtopContext.mtopBuilder.getMtopPrefetch().isLocalMode()) {
            return FilterResult.CONTINUE;
        }
        mtopContext.mtopBuilder.getMtopPrefetch().prefetchResponseTime = System.currentTimeMillis();
        TBSdkLog.m86611e(TAG, mtopContext.seqNo, "[prefetch]prefetch protocolParams finish, stop.");
        return "STOP";
    }

    private boolean hit(MtopContext mtopContext) {
        MtopBuilder mtopBuilder;
        if (SwitchConfig.getInstance().isPrefetchLocalModeEnable() && mtopContext.mtopBuilder.getMtopPrefetch() == null && (mtopBuilder = mtopContext.mtopInstance.getPrefetchBuilderMap().get(mtopContext.mtopRequest.getKey())) != null && mtopBuilder.getMtopPrefetch().isLocalMode()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            MtopPrefetch.CompareResult compareResultCompare = mtopBuilder.getMtopPrefetch().getComparator().compare(mtopContext.mtopBuilder, mtopBuilder);
            if (compareResultCompare == null || !compareResultCompare.isSame()) {
                MtopPrefetch.onPrefetchAndCommit(MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_MISS, mtopBuilder.getMtopPrefetch(), mtopContext, compareResultCompare != null ? compareResultCompare.getData() : null);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86607d(TAG, mtopContext.seqNo + "not hit, miss not the same request");
                }
            } else {
                if (jCurrentTimeMillis - mtopBuilder.getMtopPrefetch().prefetchResponseTime > mtopBuilder.getMtopPrefetch().getPrefetchExpireTime()) {
                    MtopPrefetch.onPrefetchAndCommit(MtopPrefetch.IPrefetchCallback.PrefetchCallbackType.TYPE_EXPIRE, mtopBuilder.getMtopPrefetch(), mtopContext, null);
                    mtopContext.mtopInstance.getPrefetchBuilderMap().remove(mtopContext.mtopRequest.getKey());
                    if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                        TBSdkLog.m86607d(TAG, mtopContext.seqNo + "not hit, time expired");
                    }
                    return false;
                }
                if (mtopBuilder.getMtopContext().protocolParams != null) {
                    mtopContext.protocolParams = mtopBuilder.getMtopContext().protocolParams;
                    MtopStatistics mtopStatistics = mtopContext.stats;
                    mtopStatistics.isPrefetch = true;
                    mtopStatistics.prefetchLocalMode = true;
                    TBSdkLog.m86611e(TAG, mtopContext.seqNo, "hit prefetch.");
                    mtopContext.mtopInstance.getPrefetchBuilderMap().remove(mtopContext.mtopRequest.getKey());
                    return true;
                }
            }
        }
        return false;
    }
}
