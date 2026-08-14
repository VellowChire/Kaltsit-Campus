package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RouteSearchV2;

/* JADX INFO: renamed from: com.amap.api.col.s.o */
/* JADX INFO: compiled from: DriveRouteSearchHandlerV2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4254o extends AbstractC4143b<RouteSearchV2.DriveRouteQuery, DriveRouteResultV2> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6629c(str);
    }

    public C4254o(Context context, RouteSearchV2.DriveRouteQuery driveRouteQuery) {
        super(context, driveRouteQuery);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        if (((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(C4249j.m6613a(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getFrom()));
            if (!C4257r.m6702i(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&origin_id=");
                stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(C4249j.m6613a(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getTo()));
            if (!C4257r.m6702i(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destination_id=");
                stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationPoiID());
            }
            if (!C4257r.m6702i(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origin_type=");
                stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getOriginType());
            }
            if (!C4257r.m6702i(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&plate=");
                stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateNumber());
            }
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getMode().getValue());
        stringBuffer.append(sb.toString());
        int showFields = ((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getShowFields();
        stringBuffer.append("&show_fields=");
        stringBuffer.append(C4249j.m6612a(showFields));
        RouteSearchV2.NewEnergy newEnergy = ((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getNewEnergy();
        if (newEnergy != null) {
            stringBuffer.append(newEnergy.buildParam());
            stringBuffer.append("&force_new_version=true");
        }
        stringBuffer.append("&ferry=");
        stringBuffer.append(!((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).isUseFerry() ? 1 : 0);
        stringBuffer.append("&cartype=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getCarType());
        stringBuffer.append(sb2.toString());
        if (((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).hasPassPoint()) {
            stringBuffer.append("&waypoints=");
            stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getPassedPointStr());
        }
        if (((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).hasAvoidpolygons()) {
            stringBuffer.append("&avoidpolygons=");
            stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getAvoidpolygonsStr());
        }
        if (((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).hasAvoidRoad()) {
            stringBuffer.append("&avoidroad=");
            stringBuffer.append(AbstractC4143b.m5807b(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getAvoidRoad()));
        }
        stringBuffer.append("&output=json");
        stringBuffer.append("&geometry=false");
        if (((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getExclude() != null) {
            stringBuffer.append("&exclude=");
            stringBuffer.append(((RouteSearchV2.DriveRouteQuery) ((AbstractC4116a) this).f8082b).getExclude());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static DriveRouteResultV2 m6629c(String str) throws AMapException {
        return C4257r.m6682d(str);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6606c() + "/direction/driving?";
    }
}
