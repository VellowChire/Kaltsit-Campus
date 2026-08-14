package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.nearby.NearbyInfo;
import com.amap.api.services.nearby.NearbySearch;
import com.amap.api.services.nearby.NearbySearchResult;
import java.util.ArrayList;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.w */
/* JADX INFO: compiled from: NearbySearchHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4262w extends AbstractC4143b<NearbySearch.NearbyQuery, NearbySearchResult> {

    /* JADX INFO: renamed from: g */
    public Context f9024g;

    /* JADX INFO: renamed from: h */
    public NearbySearch.NearbyQuery f9025h;

    public C4262w(Context context, NearbySearch.NearbyQuery nearbyQuery) {
        super(context, nearbyQuery);
        this.f9024g = context;
        this.f9025h = nearbyQuery;
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("key=");
        stringBuffer.append(C4161br.m5925f(this.f9024g));
        LatLonPoint centerPoint = this.f9025h.getCenterPoint();
        if (centerPoint != null) {
            stringBuffer.append("&center=");
            stringBuffer.append(centerPoint.getLongitude());
            stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
            stringBuffer.append(centerPoint.getLatitude());
        }
        stringBuffer.append("&radius=");
        stringBuffer.append(this.f9025h.getRadius());
        stringBuffer.append("&limit=30");
        stringBuffer.append("&searchtype=");
        stringBuffer.append(this.f9025h.getType());
        stringBuffer.append("&timerange=");
        stringBuffer.append(this.f9025h.getTimeRange());
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final NearbySearchResult mo5698a(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            boolean z = true;
            if (this.f9025h.getType() != 1) {
                z = false;
            }
            ArrayList<NearbyInfo> arrayListM6655a = C4257r.m6655a(jSONObject, z);
            NearbySearchResult nearbySearchResult = new NearbySearchResult();
            nearbySearchResult.setNearbyInfoList(arrayListM6655a);
            return nearbySearchResult;
        } catch (JSONException e) {
            C4249j.m6618a(e, "NearbySearchHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6607d() + "/nearby/around";
    }
}
