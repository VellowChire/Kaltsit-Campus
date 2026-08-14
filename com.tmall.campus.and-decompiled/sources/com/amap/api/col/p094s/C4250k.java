package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.s.k */
/* JADX INFO: compiled from: DistanceSearchHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4250k extends AbstractC4143b<DistanceSearch.DistanceQuery, DistanceResult> {

    /* JADX INFO: renamed from: g */
    public final String f8978g;

    /* JADX INFO: renamed from: h */
    public final String f8979h;

    /* JADX INFO: renamed from: i */
    public final String f8980i;

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6625c(str);
    }

    public C4250k(Context context, DistanceSearch.DistanceQuery distanceQuery) {
        super(context, distanceQuery);
        this.f8978g = "/distance?";
        this.f8979h = "|";
        this.f8980i = SymbolExpUtil.SYMBOL_COMMA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        List<LatLonPoint> origins = ((DistanceSearch.DistanceQuery) ((AbstractC4116a) this).f8082b).getOrigins();
        if (origins != null && origins.size() > 0) {
            stringBuffer.append("&origins=");
            int size = origins.size();
            for (int i = 0; i < size; i++) {
                LatLonPoint latLonPoint = origins.get(i);
                if (latLonPoint != null) {
                    double dM6610a = C4249j.m6610a(latLonPoint.getLatitude());
                    stringBuffer.append(C4249j.m6610a(latLonPoint.getLongitude()));
                    stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                    stringBuffer.append(dM6610a);
                    if (i < size) {
                        stringBuffer.append("|");
                    }
                }
            }
        }
        LatLonPoint destination = ((DistanceSearch.DistanceQuery) ((AbstractC4116a) this).f8082b).getDestination();
        if (destination != null) {
            double dM6610a2 = C4249j.m6610a(destination.getLatitude());
            double dM6610a3 = C4249j.m6610a(destination.getLongitude());
            stringBuffer.append("&destination=");
            stringBuffer.append(dM6610a3);
            stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
            stringBuffer.append(dM6610a2);
        }
        stringBuffer.append("&type=");
        stringBuffer.append(((DistanceSearch.DistanceQuery) ((AbstractC4116a) this).f8082b).getType());
        if (!TextUtils.isEmpty(((DistanceSearch.DistanceQuery) ((AbstractC4116a) this).f8082b).getExtensions())) {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((DistanceSearch.DistanceQuery) ((AbstractC4116a) this).f8082b).getExtensions());
        } else {
            stringBuffer.append("&extensions=base");
        }
        stringBuffer.append("&output=json");
        if (((DistanceSearch.DistanceQuery) ((AbstractC4116a) this).f8082b).getType() == 1) {
            stringBuffer.append("&strategy=");
            stringBuffer.append(((DistanceSearch.DistanceQuery) ((AbstractC4116a) this).f8082b).getMode());
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static DistanceResult m6625c(String str) throws AMapException {
        return C4257r.m6708l(str);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6604a() + "/distance?";
    }
}
