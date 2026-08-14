package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResultV2;
import com.amap.api.services.route.RouteSearchV2;

/* JADX INFO: renamed from: com.amap.api.col.s.d */
/* JADX INFO: compiled from: BusRouteSearchHandlerV2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4197d extends AbstractC4143b<RouteSearchV2.BusRouteQuery, BusRouteResultV2> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6312c(str);
    }

    public C4197d(Context context, RouteSearchV2.BusRouteQuery busRouteQuery) {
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
        stringBuffer.append(C4249j.m6613a(((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(C4249j.m6613a(((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getTo()));
        String city = ((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getCity();
        if (!C4257r.m6702i(city)) {
            city = AbstractC4143b.m5807b(city);
            stringBuffer.append("&city1=");
            stringBuffer.append(city);
        }
        if (!C4257r.m6702i(((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getCity())) {
            String strM5807b = AbstractC4143b.m5807b(city);
            stringBuffer.append("&city2=");
            stringBuffer.append(strM5807b);
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getMode());
        stringBuffer.append(sb.toString());
        stringBuffer.append("&nightflag=");
        stringBuffer.append(((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getNightFlag());
        stringBuffer.append("&show_fields=");
        stringBuffer.append(C4249j.m6612a(((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getShowFields()));
        String originPoiId = ((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getOriginPoiId();
        if (!TextUtils.isEmpty(originPoiId)) {
            stringBuffer.append("&originpoi=");
            stringBuffer.append(originPoiId);
        }
        String destinationPoiId = ((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getDestinationPoiId();
        if (!TextUtils.isEmpty(destinationPoiId)) {
            stringBuffer.append("&destinationpoi=");
            stringBuffer.append(destinationPoiId);
        }
        String ad1 = ((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getAd1();
        if (!TextUtils.isEmpty(ad1)) {
            stringBuffer.append("&ad1=");
            stringBuffer.append(ad1);
        }
        String ad2 = ((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getAd2();
        if (!TextUtils.isEmpty(ad2)) {
            stringBuffer.append("&ad2=");
            stringBuffer.append(ad2);
        }
        String date = ((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getDate();
        if (!TextUtils.isEmpty(date)) {
            stringBuffer.append("&date=");
            stringBuffer.append(date);
        }
        String time = ((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getTime();
        if (!TextUtils.isEmpty(time)) {
            stringBuffer.append("&time=");
            stringBuffer.append(time);
        }
        stringBuffer.append("&AlternativeRoute=");
        stringBuffer.append(((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getAlternativeRoute());
        stringBuffer.append("&multiexport=");
        stringBuffer.append(((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getMultiExport());
        stringBuffer.append("&max_trans=");
        stringBuffer.append(((RouteSearchV2.BusRouteQuery) ((AbstractC4116a) this).f8082b).getMaxTrans());
        stringBuffer.append("&output=json");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static BusRouteResultV2 m6312c(String str) throws AMapException {
        return C4257r.m6669b(str);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6606c() + "/direction/transit/integrated?";
    }
}
