package mtopsdk.ssrcore.framework.impl;

import mtopsdk.common.util.TBSdkLog;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.network.Call;
import mtopsdk.ssrcore.MtopSsrStatistics;
import mtopsdk.ssrcore.SsrContext;
import mtopsdk.ssrcore.framework.inter.ISsrBeforeFilter;
import mtopsdk.ssrcore.network.SsrApiID;
import mtopsdk.ssrcore.network.impl.SsrNetworkCallbackAdapter;

/* JADX INFO: loaded from: classes8.dex */
public class SsrExecuteCallBeforeFilter implements ISsrBeforeFilter {
    private static final String TAG = "ssr.SsrExecuteCallBeforeFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.ssrcore.framework.inter.ISsrBeforeFilter
    public String doBefore(SsrContext ssrContext) {
        try {
            MtopSsrStatistics mtopSsrStatistics = ssrContext.stats;
            mtopSsrStatistics.netSendStartTime = mtopSsrStatistics.currentTimeMillis();
            Call callNewCall = ssrContext.mtopInstance.getMtopConfig().callFactory.newCall(ssrContext.networkRequest);
            callNewCall.enqueue(new SsrNetworkCallbackAdapter(ssrContext));
            SsrApiID ssrApiID = ssrContext.ssrApiID;
            if (ssrApiID != null) {
                ssrApiID.setCall(callNewCall);
                return FilterResult.CONTINUE;
            }
            return FilterResult.CONTINUE;
        } catch (Exception e) {
            TBSdkLog.m86612e(TAG, ssrContext.seqNo, "invoke call.enqueue of mtopInstance error,apiKey=" + ssrContext.ssrRequest.url, e);
            return "STOP";
        }
    }
}
