package mtopsdk.framework.filter.after;

import androidx.annotation.NonNull;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.framework.filter.before.ProtocolParamBuilderBeforeFilter;
import mtopsdk.framework.manager.FilterManager;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.mtop.util.MtopStatistics;

/* JADX INFO: loaded from: classes8.dex */
public class SignDegradedErrorAfterFilter implements IAfterFilter {
    private static final String TAG = "mtopsdk.SignDegradedErrorAfterFilter";

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NonNull
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.framework.filter.IAfterFilter
    public String doAfter(MtopContext mtopContext) {
        if (!ErrorConstant.isIllegelSign(mtopContext.mtopResponse.getRetCode())) {
            return FilterResult.CONTINUE;
        }
        MtopStatistics mtopStatistics = mtopContext.stats;
        if (mtopStatistics.isSignDegraded) {
            mtopStatistics.isSignDegradedRetry = true;
            FilterManager filterManager = mtopContext.mtopInstance.getMtopConfig().filterManager;
            if (filterManager != null) {
                filterManager.start(new ProtocolParamBuilderBeforeFilter(null).getName(), mtopContext);
                return "STOP";
            }
            return FilterResult.CONTINUE;
        }
        return FilterResult.CONTINUE;
    }
}
