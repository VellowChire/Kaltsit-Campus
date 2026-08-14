package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.col.p094s.C4125ai;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.p */
/* JADX INFO: compiled from: GeocodingHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4255p extends AbstractC4143b<GeocodeQuery, ArrayList<GeocodeAddress>> {
    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6630c(str);
    }

    public C4255p(Context context, GeocodeQuery geocodeQuery) {
        super(context, geocodeQuery);
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList<GeocodeAddress> m6630c(String str) throws AMapException {
        ArrayList<GeocodeAddress> arrayList = new ArrayList<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            return (jSONObject.has(MUSMonitor.MODULE_MEASURE_KEY_COUNT) && jSONObject.getInt(MUSMonitor.MODULE_MEASURE_KEY_COUNT) > 0) ? C4257r.m6701i(jSONObject) : arrayList;
        } catch (JSONException e) {
            C4249j.m6618a(e, "GeocodingHandler", "paseJSONJSONException");
            return arrayList;
        } catch (Exception e2) {
            C4249j.m6618a(e2, "GeocodingHandler", "paseJSONException");
            return arrayList;
        }
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6604a() + "/geocode/geo?";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("output=json&address=");
        stringBuffer.append(AbstractC4143b.m5807b(((GeocodeQuery) ((AbstractC4116a) this).f8082b).getLocationName()));
        String city = ((GeocodeQuery) ((AbstractC4116a) this).f8082b).getCity();
        if (!C4257r.m6702i(city)) {
            String strM5807b = AbstractC4143b.m5807b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(strM5807b);
        }
        if (!C4257r.m6702i(((GeocodeQuery) ((AbstractC4116a) this).f8082b).getCountry())) {
            stringBuffer.append("&country=");
            stringBuffer.append(AbstractC4143b.m5807b(((GeocodeQuery) ((AbstractC4116a) this).f8082b).getCountry()));
        }
        stringBuffer.append("&key=" + C4161br.m5925f(((AbstractC4116a) this).f8085e));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: d */
    public final C4125ai.b mo5705d() {
        C4125ai.b bVar = new C4125ai.b();
        bVar.f8111a = mo5711h() + mo5710a_() + "language=" + ServiceSettings.getInstance().getLanguage();
        return bVar;
    }
}
