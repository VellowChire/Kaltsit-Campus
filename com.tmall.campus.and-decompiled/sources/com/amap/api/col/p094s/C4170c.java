package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.RouteSearch;

/* JADX INFO: renamed from: com.amap.api.col.s.c */
/* JADX INFO: compiled from: BusRouteSearchHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4170c extends AbstractC4143b<RouteSearch.BusRouteQuery, BusRouteResult> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6098c(str);
    }

    public C4170c(Context context, RouteSearch.BusRouteQuery busRouteQuery) {
        super(context, busRouteQuery);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        stringBuffer.append("&origin=");
        stringBuffer.append(C4249j.m6613a(((RouteSearch.BusRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(C4249j.m6613a(((RouteSearch.BusRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getTo()));
        String city = ((RouteSearch.BusRouteQuery) ((AbstractC4116a) this).f8082b).getCity();
        if (!C4257r.m6702i(city)) {
            city = AbstractC4143b.m5807b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(city);
        }
        if (!C4257r.m6702i(((RouteSearch.BusRouteQuery) ((AbstractC4116a) this).f8082b).getCity())) {
            String strM5807b = AbstractC4143b.m5807b(city);
            stringBuffer.append("&cityd=");
            stringBuffer.append(strM5807b);
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearch.BusRouteQuery) ((AbstractC4116a) this).f8082b).getMode());
        stringBuffer.append(sb.toString());
        stringBuffer.append("&nightflag=");
        stringBuffer.append(((RouteSearch.BusRouteQuery) ((AbstractC4116a) this).f8082b).getNightFlag());
        if (!TextUtils.isEmpty(((RouteSearch.BusRouteQuery) ((AbstractC4116a) this).f8082b).getExtensions())) {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch.BusRouteQuery) ((AbstractC4116a) this).f8082b).getExtensions());
        } else {
            stringBuffer.append("&extensions=base");
        }
        stringBuffer.append("&output=json");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static BusRouteResult m6098c(String str) throws AMapException {
        return C4257r.m6652a(str);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6604a() + "/direction/transit/integrated?";
    }
}
