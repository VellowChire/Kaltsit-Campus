package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.TruckRouteRestult;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.s.au */
/* JADX INFO: compiled from: TruckRouteSearchHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4137au extends AbstractC4143b<RouteSearch.TruckRouteQuery, TruckRouteRestult> {

    /* JADX INFO: renamed from: g */
    public final String f8151g;

    /* JADX INFO: renamed from: h */
    public final String f8152h;

    /* JADX INFO: renamed from: i */
    public final String f8153i;

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m5801c(str);
    }

    public C4137au(Context context, RouteSearch.TruckRouteQuery truckRouteQuery) {
        super(context, truckRouteQuery);
        this.f8151g = "/direction/truck?";
        this.f8152h = "|";
        this.f8153i = SymbolExpUtil.SYMBOL_COMMA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        if (((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(C4249j.m6613a(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getFrom()));
            if (!C4257r.m6702i(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(C4249j.m6613a(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getTo()));
            if (!C4257r.m6702i(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationPoiID());
            }
            if (!C4257r.m6702i(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getOriginType());
            }
            if (!C4257r.m6702i(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationType())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationType());
            }
            if (!C4257r.m6702i(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateProvince())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateProvince());
            }
            if (!C4257r.m6702i(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateNumber());
            }
        }
        stringBuffer.append("&strategy=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getMode());
        if (((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).hasPassPoint()) {
            stringBuffer.append("&waypoints=");
            stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getPassedPointStr());
        }
        stringBuffer.append("&size=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getTruckSize());
        stringBuffer.append("&height=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getTruckHeight());
        stringBuffer.append("&width=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getTruckWidth());
        stringBuffer.append("&load=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getTruckLoad());
        stringBuffer.append("&weight=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getTruckWeight());
        stringBuffer.append("&axis=");
        stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getTruckAxis());
        if (!TextUtils.isEmpty(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getExtensions())) {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch.TruckRouteQuery) ((AbstractC4116a) this).f8082b).getExtensions());
        } else {
            stringBuffer.append("&extensions=base");
        }
        stringBuffer.append("&output=json");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static TruckRouteRestult m5801c(String str) throws AMapException {
        return C4257r.m6710m(str);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6605b() + "/direction/truck?";
    }
}
