package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RideRouteResultV2;
import com.amap.api.services.route.RouteSearchV2;

/* JADX INFO: renamed from: com.amap.api.col.s.ao */
/* JADX INFO: compiled from: RideRouteSearchHandlerV2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4131ao extends AbstractC4143b<RouteSearchV2.RideRouteQuery, RideRouteResultV2> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m5786c(str);
    }

    public C4131ao(Context context, RouteSearchV2.RideRouteQuery rideRouteQuery) {
        super(context, rideRouteQuery);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        stringBuffer.append("&origin=");
        stringBuffer.append(C4249j.m6613a(((RouteSearchV2.RideRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(C4249j.m6613a(((RouteSearchV2.RideRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getTo()));
        stringBuffer.append("&output=json");
        stringBuffer.append("&show_fields=");
        stringBuffer.append(C4249j.m6612a(((RouteSearchV2.RideRouteQuery) ((AbstractC4116a) this).f8082b).getShowFields()));
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static RideRouteResultV2 m5786c(String str) throws AMapException {
        return C4257r.m6705k(str);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6606c() + "/direction/bicycling?";
    }
}
