package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.WalkRouteResult;

/* JADX INFO: renamed from: com.amap.api.col.s.av */
/* JADX INFO: compiled from: WalkRouteSearchHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4138av extends AbstractC4143b<RouteSearch.WalkRouteQuery, WalkRouteResult> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m5802c(str);
    }

    public C4138av(Context context, RouteSearch.WalkRouteQuery walkRouteQuery) {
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
        stringBuffer.append(C4249j.m6613a(((RouteSearch.WalkRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(C4249j.m6613a(((RouteSearch.WalkRouteQuery) ((AbstractC4116a) this).f8082b).getFromAndTo().getTo()));
        stringBuffer.append("&multipath=0");
        stringBuffer.append("&output=json");
        stringBuffer.append("&geometry=false");
        if (!TextUtils.isEmpty(((RouteSearch.WalkRouteQuery) ((AbstractC4116a) this).f8082b).getExtensions())) {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch.WalkRouteQuery) ((AbstractC4116a) this).f8082b).getExtensions());
        } else {
            stringBuffer.append("&extensions=base");
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static WalkRouteResult m5802c(String str) throws AMapException {
        return C4257r.m6689e(str);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6604a() + "/direction/walking?";
    }
}
