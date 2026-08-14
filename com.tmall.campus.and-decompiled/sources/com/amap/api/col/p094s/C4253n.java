package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RouteSearch;

/* JADX INFO: renamed from: com.amap.api.col.s.n */
/* JADX INFO: compiled from: DriveRouteSearchHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4253n extends AbstractC4143b<RouteSearch.DriveRouteQuery, DriveRouteResult> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6628c(str);
    }

    public C4253n(Context context, RouteSearch.DriveRouteQuery driveRouteQuery) {
        super(context, driveRouteQuery);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        if (((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(C4249j.m6613a(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getFrom()));
            if (!C4257r.m6702i(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(C4249j.m6613a(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getTo()));
            if (!C4257r.m6702i(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationPoiID());
            }
            if (!C4257r.m6702i(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getOriginType());
            }
            if (!C4257r.m6702i(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationType())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationType());
            }
            if (!C4257r.m6702i(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateProvince())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateProvince());
            }
            if (!C4257r.m6702i(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateNumber());
            }
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getMode());
        stringBuffer.append(sb.toString());
        if (!TextUtils.isEmpty(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getExtensions())) {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getExtensions());
        } else {
            stringBuffer.append("&extensions=base");
        }
        stringBuffer.append("&ferry=");
        stringBuffer.append(!((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).isUseFerry() ? 1 : 0);
        stringBuffer.append("&cartype=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getCarType());
        stringBuffer.append(sb2.toString());
        if (((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).hasPassPoint()) {
            stringBuffer.append("&waypoints=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getPassedPointStr());
        }
        if (((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).hasAvoidpolygons()) {
            stringBuffer.append("&avoidpolygons=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getAvoidpolygonsStr());
        }
        if (((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).hasAvoidRoad()) {
            stringBuffer.append("&avoidroad=");
            stringBuffer.append(AbstractC4143b.m5807b(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getAvoidRoad()));
        }
        stringBuffer.append("&output=json");
        stringBuffer.append("&geometry=false");
        if (((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getExclude() != null) {
            stringBuffer.append("&exclude=");
            stringBuffer.append(((RouteSearch.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getExclude());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static DriveRouteResult m6628c(String str) throws AMapException {
        return C4257r.m6677c(str);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6604a() + "/direction/driving?";
    }
}
