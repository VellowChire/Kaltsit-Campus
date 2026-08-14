package com.alibaba.android.ultron.trade.utils;

import java.util.List;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes2.dex */
public class TraceInfoUtils {
    public static String getTraceIds(MtopResponse mtopResponse) {
        List<String> list;
        if (mtopResponse == null || mtopResponse.getHeaderFields() == null || (list = mtopResponse.getHeaderFields().get("mtop-buytraceid")) == null || list.isEmpty()) {
            return "";
        }
        return list.get(0);
    }
}
