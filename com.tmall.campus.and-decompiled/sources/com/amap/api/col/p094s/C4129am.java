package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p094s.C4125ai;
import com.amap.api.col.p094s.C4127ak;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeQuery;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.am */
/* JADX INFO: compiled from: ReverseGeocodingHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4129am extends AbstractC4143b<RegeocodeQuery, RegeocodeAddress> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m5782c(str);
    }

    public C4129am(Context context, RegeocodeQuery regeocodeQuery) {
        super(context, regeocodeQuery);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6604a() + "/geocode/regeo?";
    }

    /* JADX INFO: renamed from: c */
    public static RegeocodeAddress m5782c(String str) throws AMapException {
        RegeocodeAddress regeocodeAddress = new RegeocodeAddress();
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("regeocode");
            if (jSONObjectOptJSONObject == null) {
                return regeocodeAddress;
            }
            regeocodeAddress.setFormatAddress(C4257r.m6653a(jSONObjectOptJSONObject, "formatted_address"));
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("addressComponent");
            if (jSONObjectOptJSONObject2 != null) {
                C4257r.m6667a(jSONObjectOptJSONObject2, regeocodeAddress);
            }
            regeocodeAddress.setPois(C4257r.m6678c(jSONObjectOptJSONObject));
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("roads");
            if (jSONArrayOptJSONArray != null) {
                C4257r.m6675b(jSONArrayOptJSONArray, regeocodeAddress);
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("roadinters");
            if (jSONArrayOptJSONArray2 != null) {
                C4257r.m6665a(jSONArrayOptJSONArray2, regeocodeAddress);
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("aois");
            if (jSONArrayOptJSONArray3 != null) {
                C4257r.m6681c(jSONArrayOptJSONArray3, regeocodeAddress);
            }
        } catch (JSONException e) {
            C4249j.m6618a(e, "ReverseGeocodingHandler", "paseJSON");
        }
        return regeocodeAddress;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final String m5784a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("output=json&location=");
        if (z) {
            sb.append(C4249j.m6610a(((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getPoint().getLongitude()));
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(C4249j.m6610a(((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getPoint().getLatitude()));
        }
        if (!TextUtils.isEmpty(((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getPoiType())) {
            sb.append("&poitype=");
            sb.append(((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getPoiType());
        }
        if (!TextUtils.isEmpty(((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getMode())) {
            sb.append("&mode=");
            sb.append(((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getMode());
        }
        if (!TextUtils.isEmpty(((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getExtensions())) {
            sb.append("&extensions=");
            sb.append(((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getExtensions());
        } else {
            sb.append("&extensions=base");
        }
        sb.append("&radius=");
        sb.append((int) ((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getRadius());
        sb.append("&coordsys=");
        sb.append(((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getLatLonType());
        sb.append("&key=");
        sb.append(C4161br.m5925f(((AbstractC4116a) this).f8085e));
        return sb.toString();
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        return m5784a(true);
    }

    /* JADX INFO: renamed from: j */
    public static C4127ak m5783j() {
        C4126aj c4126ajM5726a = C4125ai.m5724a().m5726a("regeo");
        if (c4126ajM5726a == null) {
            return null;
        }
        return (C4127ak) c4126ajM5726a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: d */
    public final C4125ai.b mo5705d() {
        C4127ak c4127akM5783j = m5783j();
        double dM5751a = c4127akM5783j != null ? c4127akM5783j.m5751a() : 0.0d;
        C4125ai.b bVar = new C4125ai.b();
        bVar.f8111a = mo5711h() + m5784a(false) + "language=" + ServiceSettings.getInstance().getLanguage();
        T t = ((AbstractC4116a) this).f8082b;
        if (t != 0 && ((RegeocodeQuery) t).getPoint() != null) {
            bVar.f8112b = new C4127ak.a(((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getPoint().getLatitude(), ((RegeocodeQuery) ((AbstractC4116a) this).f8082b).getPoint().getLongitude(), dM5751a);
        }
        return bVar;
    }
}
