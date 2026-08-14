package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.RouteSearch;

/* JADX INFO: renamed from: com.amap.api.col.s.m */
/* JADX INFO: compiled from: DrivePlanSearchHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4252m extends AbstractC4143b<RouteSearch.DrivePlanQuery, DriveRoutePlanResult> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6627c(str);
    }

    public C4252m(Context context, RouteSearch.DrivePlanQuery drivePlanQuery) {
        super(context, drivePlanQuery);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        if (((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(C4249j.m6613a(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getFrom()));
            if (!C4257r.m6702i(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(C4249j.m6613a(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getTo()));
            if (!C4257r.m6702i(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationPoiID());
            }
            if (!C4257r.m6702i(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getOriginType());
            }
            if (!C4257r.m6702i(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationType())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getDestinationType());
            }
            if (!C4257r.m6702i(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateProvince())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateProvince());
            }
            if (!C4257r.m6702i(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getPlateNumber());
            }
        }
        if (((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getDestParentPoiID() != null) {
            stringBuffer.append("&parentid=");
            stringBuffer.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getDestParentPoiID());
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getMode());
        stringBuffer.append(sb.toString());
        stringBuffer.append("&cartype=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getCarType());
        stringBuffer.append(sb2.toString());
        stringBuffer.append("&firsttime=");
        StringBuilder sb3 = new StringBuilder();
        sb3.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getFirstTime());
        stringBuffer.append(sb3.toString());
        stringBuffer.append("&interval=");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getInterval());
        stringBuffer.append(sb4.toString());
        stringBuffer.append("&count=");
        StringBuilder sb5 = new StringBuilder();
        sb5.append(((RouteSearch.DrivePlanQuery) ((AbstractC4116a) this).f8082b).getCount());
        stringBuffer.append(sb5.toString());
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static DriveRoutePlanResult m6627c(String str) throws AMapException {
        return C4257r.m6712n(str);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6605b() + "/etd/driving?";
    }
}
