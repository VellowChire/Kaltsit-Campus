package mtopsdk.ssrcore.framework.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.mtop.SsrResponse;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.mtop.common.MtopListener;
import mtopsdk.ssrcore.MtopSsrStatistics;
import mtopsdk.ssrcore.SsrContext;
import mtopsdk.ssrcore.SsrFullTraceHelper;
import mtopsdk.ssrcore.callback.SsrCallbackListener;
import mtopsdk.ssrcore.callback.SsrFinishEvent;
import mtopsdk.ssrcore.framework.inter.ISsrAfterFilter;
import mtopsdk.ssrcore.util.SsrErrorConstant;

/* JADX INFO: loaded from: classes8.dex */
public class SsrExecuteCallbackAfterFilter implements ISsrAfterFilter {
    private static final String TAG = "ssr.SsrExecuteCallbackAfterFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NonNull
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.ssrcore.framework.inter.ISsrAfterFilter
    public String doAfter(SsrContext ssrContext) {
        MtopSsrStatistics mtopSsrStatistics = ssrContext.stats;
        SsrResponse ssrResponse = ssrContext.ssrResponse;
        SsrFullTraceHelper.recordRspCbDispatch(mtopSsrStatistics);
        String str = ssrContext.seqNo;
        SsrFinishEvent ssrFinishEvent = new SsrFinishEvent(ssrResponse);
        ssrFinishEvent.seqNo = str;
        ssrFinishEvent.statistics = mtopSsrStatistics;
        mtopSsrStatistics.serverTraceId = HeaderHandlerUtil.getSingleHeaderFieldByKey(ssrResponse.headers, HttpHeaderConstant.SERVER_TRACE_ID);
        mtopSsrStatistics.eagleEyeTraceId = HeaderHandlerUtil.getSingleHeaderFieldByKey(ssrResponse.headers, HttpHeaderConstant.EAGLE_TRACE_ID);
        if (TextUtils.isEmpty(ssrResponse.retCode)) {
            String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(ssrResponse.headers, SsrErrorConstant.X_SEC_REASON);
            if (!TextUtils.isEmpty(singleHeaderFieldByKey)) {
                mtopSsrStatistics.retCode = singleHeaderFieldByKey;
            }
        } else {
            mtopSsrStatistics.retCode = ssrResponse.retCode;
        }
        mtopSsrStatistics.statusCode = ssrResponse.code;
        mtopSsrStatistics.onEndAndCommit();
        MtopListener mtopListener = ssrContext.listener;
        if (mtopListener instanceof SsrCallbackListener) {
            ((SsrCallbackListener) mtopListener).onFinish(ssrFinishEvent);
            return FilterResult.CONTINUE;
        }
        return FilterResult.CONTINUE;
    }
}
