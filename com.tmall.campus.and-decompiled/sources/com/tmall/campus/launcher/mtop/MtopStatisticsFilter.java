package com.tmall.campus.launcher.mtop;

import com.anythink.core.p215e.C5263b;
import com.tmall.campus.baseapi.mtop.MTOPApiOnceFetcher;
import com.tmall.campus.logger.Logger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.Charsets;
import mtopsdk.framework.domain.FilterResult;
import mtopsdk.framework.domain.MtopContext;
import mtopsdk.framework.filter.IAfterFilter;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.network.domain.NetworkStats;
import mtopsdk.network.domain.Request;
import mtopsdk.network.domain.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MtopStatisticsFilter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J \u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/launcher/mtop/MtopStatisticsFilter;", "Lmtopsdk/framework/filter/IAfterFilter;", "()V", "doAfter", "", "mtopContext", "Lmtopsdk/framework/domain/MtopContext;", "getName", "transferStatData", "", "", "statistics", "Lmtopsdk/mtop/util/MtopStatistics;", "Companion", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MtopStatisticsFilter implements IAfterFilter {
    @Override // mtopsdk.framework.filter.IAfterFilter
    @NotNull
    public String doAfter(@Nullable MtopContext mtopContext) {
        MtopRequest mtopRequest;
        MtopRequest mtopRequest2;
        MtopResponse mtopResponse;
        MtopResponse mtopResponse2;
        Response response;
        MtopRequest mtopRequest3;
        Request request;
        MtopRequest mtopRequest4;
        Logger logger = Logger.INSTANCE;
        String apiName = null;
        Logger.d$default(logger, "MtopStatisticsFilter", String.valueOf((mtopContext == null || (mtopRequest4 = mtopContext.mtopRequest) == null) ? null : mtopRequest4.getApiName()), null, 4, null);
        Map<String, String> map = (mtopContext == null || (request = mtopContext.networkRequest) == null) ? null : request.headers;
        String data = (mtopContext == null || (mtopRequest3 = mtopContext.mtopRequest) == null) ? null : mtopRequest3.getData();
        Map<String, List<String>> map2 = (mtopContext == null || (response = mtopContext.networkResponse) == null) ? null : response.headers;
        byte[] bytedata = (mtopContext == null || (mtopResponse2 = mtopContext.mtopResponse) == null) ? null : mtopResponse2.getBytedata();
        if (bytedata == null) {
            bytedata = new byte[0];
        }
        String str = new String(bytedata, Charsets.UTF_8);
        boolean z = (mtopContext == null || (mtopResponse = mtopContext.mtopResponse) == null || !mtopResponse.isApiSuccess()) ? false : true;
        String[] strArr = new String[6];
        strArr[0] = String.valueOf((mtopContext == null || (mtopRequest2 = mtopContext.mtopRequest) == null) ? null : mtopRequest2.getApiName());
        strArr[1] = String.valueOf(map);
        strArr[2] = String.valueOf(data);
        strArr[3] = String.valueOf(map2);
        strArr[4] = str;
        strArr[5] = String.valueOf(transferStatData(mtopContext != null ? mtopContext.stats : null));
        logger.info("Mtop", "Statistics", z, strArr);
        MTOPApiOnceFetcher mTOPApiOnceFetcher = MTOPApiOnceFetcher.INSTANCE;
        if (mtopContext != null && (mtopRequest = mtopContext.mtopRequest) != null) {
            apiName = mtopRequest.getApiName();
        }
        mTOPApiOnceFetcher.process(apiName, map, data, map2, str);
        return FilterResult.CONTINUE;
    }

    @Override // mtopsdk.framework.filter.IMtopFilter
    @NotNull
    public String getName() {
        return "MTOP_STATS";
    }

    public final Map<String, Object> transferStatData(MtopStatistics statistics) {
        HashMap map = new HashMap();
        if (statistics == null) {
            return map;
        }
        map.put("api", statistics.apiKey);
        map.put("ret", statistics.retCode);
        map.put("statusCode", Integer.valueOf(statistics.statusCode));
        map.put(C5263b.a.f18272H, statistics.domain);
        map.put("serverTraceId", statistics.eagleEyeTraceId);
        map.put("totalTime", Long.valueOf(statistics.totalTime));
        NetworkStats networkStats = statistics.getNetworkStats();
        if (networkStats != null) {
            map.put("serverRT", Long.valueOf(networkStats.serverRT));
        }
        map.put("networkExeTime", Long.valueOf(statistics.netTotalTime));
        map.put("signTime", Long.valueOf(statistics.computeSignTime));
        if (networkStats != null) {
            map.put("ip_port", networkStats.ip_port);
        }
        return map;
    }
}
