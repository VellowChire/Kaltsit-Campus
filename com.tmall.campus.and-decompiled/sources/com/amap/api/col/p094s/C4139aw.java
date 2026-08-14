package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RouteSearchV2;
import com.amap.api.services.route.WalkRouteResultV2;

/* JADX INFO: renamed from: com.amap.api.col.s.aw */
/* JADX INFO: compiled from: WalkRouteSearchHandlerV2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4139aw extends AbstractC4143b<RouteSearchV2.WalkRouteQuery, WalkRouteResultV2> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m5803c(str);
    }

    public C4139aw(Context context, RouteSearchV2.WalkRouteQuery walkRouteQuery) {
        super(context, walkRouteQuery);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        stringBuffer.append("&origin=");
        stringBuffer.append(C4249j.m6613a(((RouteSearchV2.WalkRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(C4249j.m6613a(((RouteSearchV2.WalkRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getTo()));
        stringBuffer.append("&output=json");
        stringBuffer.append("&isindoor=");
        stringBuffer.append(((RouteSearchV2.WalkRouteQuery) ((AbstractC4116a) this).f8082b).isIndoor() ? 1 : 0);
        stringBuffer.append("&alternative_route=");
        stringBuffer.append(((RouteSearchV2.WalkRouteQuery) ((AbstractC4116a) this).f8082b).getAlternativeRoute());
        stringBuffer.append("&show_fields=");
        stringBuffer.append(C4249j.m6612a(((RouteSearchV2.WalkRouteQuery) ((AbstractC4116a) this).f8082b).getShowFields()));
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static WalkRouteResultV2 m5803c(String str) throws AMapException {
        return C4257r.m6693f(str);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6606c() + "/direction/walking?";
    }
}
