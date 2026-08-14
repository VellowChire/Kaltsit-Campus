package mtopsdk.ssrcore.framework.impl;

import androidx.annotation.NonNull;
import com.taobao.mtop.SsrResponse;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.network.domain.Request;
import mtopsdk.ssrcore.MtopSsrStatistics;
import mtopsdk.ssrcore.SsrContext;
import mtopsdk.ssrcore.framework.inter.ISsrBeforeFilter;
import mtopsdk.ssrcore.network.inter.ISsrNetworkConverter;
import mtopsdk.ssrcore.util.SsrErrorConstant;
import mtopsdk.ssrcore.util.SsrFilterUtils;

/* JADX INFO: loaded from: classes8.dex */
public class SsrNetworkConvertBeforeFilter implements ISsrBeforeFilter {
    private static final String TAG = "ssr.SsrNetworkConvertBeforeFilter";
    private ISsrNetworkConverter networkConverter;

    public SsrNetworkConvertBeforeFilter(ISsrNetworkConverter iSsrNetworkConverter) {
        this.networkConverter = iSsrNetworkConverter;
    }

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NonNull
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.ssrcore.framework.inter.ISsrBeforeFilter
    public String doBefore(SsrContext ssrContext) {
        Request requestConvert = this.networkConverter.convert(ssrContext);
        if (requestConvert == null) {
            ssrContext.ssrResponse = new SsrResponse.Builder().code(417).retCode(SsrErrorConstant.SSER_NETWORK_REQUEST_CONVERT_ERROR).message("网络Request转换失败").build();
            SsrFilterUtils.handleExceptionCallBack(ssrContext);
            return "STOP";
        }
        ssrContext.networkRequest = requestConvert;
        MtopSsrStatistics mtopSsrStatistics = ssrContext.stats;
        mtopSsrStatistics.url = requestConvert.url;
        requestConvert.fullTraceId = mtopSsrStatistics.falcoId;
        return FilterResult.CONTINUE;
    }
}
