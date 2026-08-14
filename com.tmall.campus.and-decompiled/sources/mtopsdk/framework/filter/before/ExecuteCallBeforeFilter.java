package mtopsdk.framework.filter.before;

import java.util.HashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IBeforeFilter;
import mtopsdk.framework.util.FilterUtils;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.network.NetworkCallbackAdapter;
import mtopsdk.mtop.network.StreamNetworkCallbackAdapter;
import mtopsdk.mtop.stat.IMtopMonitor;
import mtopsdk.mtop.stat.MtopMonitor;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.network.Call;
import mtopsdk.network.domain.Request;

/* JADX INFO: loaded from: classes8.dex */
public class ExecuteCallBeforeFilter implements IBeforeFilter {
    private static final String TAG = "mtopsdk.ExecuteCallBeforeFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.framework.filter.IBeforeFilter
    public String doBefore(MtopContext mtopContext) throws Throwable {
        try {
            if (MtopMonitor.getInstance() != null) {
                HashMap<String, String> map = new HashMap<>();
                map.put(IMtopMonitor.DATA_REQUEST, mtopContext.mtopRequest.getRequestLog());
                map.put(IMtopMonitor.DATA_SEQ, mtopContext.seqNo);
                MtopMonitor.getInstance().onCommit(IMtopMonitor.MtopMonitorType.TYPE_REQUEST, map);
            }
            MtopStatistics mtopStatistics = mtopContext.stats;
            mtopStatistics.netSendStartTime = mtopStatistics.currentTimeMillis();
            Call.Factory factory = mtopContext.mtopInstance.getMtopConfig().callFactory;
            if (factory == null) {
                TBSdkLog.m86611e(TAG, mtopContext.seqNo, "call Factory of mtopInstance is null.instanceId=" + mtopContext.mtopInstance.getInstanceId());
                MtopResponse mtopResponse = new MtopResponse(ErrorConstant.ERRCODE_MTOP_MISS_CALL_FACTORY, ErrorConstant.ERRMSG_MTOP_MISS_CALL_FACTORY);
                mtopResponse.setApi(mtopContext.mtopRequest.getApiName());
                mtopResponse.setV(mtopContext.mtopRequest.getVersion());
                mtopContext.mtopResponse = mtopResponse;
                FilterUtils.handleExceptionCallBack(mtopContext);
                return "STOP";
            }
            Call callNewCall = factory.newCall(mtopContext.networkRequest);
            Request request = mtopContext.networkRequest;
            if (request != null && request.streamMode) {
                callNewCall.enqueue(new StreamNetworkCallbackAdapter(mtopContext));
            } else {
                callNewCall.enqueue(new NetworkCallbackAdapter(mtopContext));
            }
            ApiID apiID = mtopContext.apiId;
            if (apiID != null) {
                apiID.setCall(callNewCall);
                return FilterResult.CONTINUE;
            }
            return FilterResult.CONTINUE;
        } catch (Exception e) {
            TBSdkLog.m86612e(TAG, mtopContext.seqNo, "invoke call.enqueue of mtopInstance error,apiKey=" + mtopContext.mtopRequest.getKey(), e);
            return "STOP";
        }
    }
}
