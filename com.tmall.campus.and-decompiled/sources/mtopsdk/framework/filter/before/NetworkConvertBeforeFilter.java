package mtopsdk.framework.filter.before;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IBeforeFilter;
import mtopsdk.mtop.protocol.converter.INetworkConverter;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.network.domain.Request;

/* JADX INFO: loaded from: classes8.dex */
public class NetworkConvertBeforeFilter implements IBeforeFilter {
    private static final String TAG = "mtopsdk.NetworkConvertBeforeFilter";
    private INetworkConverter networkConverter;

    public NetworkConvertBeforeFilter(@NonNull INetworkConverter iNetworkConverter) {
        this.networkConverter = iNetworkConverter;
    }

    @Override // mtopsdk.framework.filter.IMtopFilter
    public String getName() {
        return TAG;
    }

    @Override // mtopsdk.framework.filter.IBeforeFilter
    public String doBefore(MtopContext mtopContext) {
        Request requestConvert = this.networkConverter.convert(mtopContext);
        MtopStatistics mtopStatistics = mtopContext.stats;
        requestConvert.fullTraceId = mtopStatistics.falcoId;
        requestConvert.openTraceContext = mtopStatistics.openTraceContext;
        String strLaunchInfoValue = mtopStatistics.launchInfoValue();
        if (!TextUtils.isEmpty(strLaunchInfoValue)) {
            requestConvert.headers.put(HttpHeaderConstant.LAUNCH_INFO_KEY, strLaunchInfoValue);
        }
        mtopContext.networkRequest = requestConvert;
        mtopContext.stats.url = requestConvert.url;
        return FilterResult.CONTINUE;
    }
}
