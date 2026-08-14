package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.col.p094s.C4125ai;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.poisearch.PoiSearch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.z */
/* JADX INFO: compiled from: PoiSearchIdHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4265z extends AbstractC4264y<String, PoiItem> {

    /* JADX INFO: renamed from: g */
    public PoiSearch.Query f9028g;

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m6773e(str);
    }

    public C4265z(Context context, String str, PoiSearch.Query query) {
        super(context, str);
        this.f9028g = query;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6604a() + "/place/detail?";
    }

    /* JADX INFO: renamed from: e */
    public static PoiItem m6773e(String str) throws AMapException {
        try {
            return m6772a(new JSONObject(str));
        } catch (JSONException e) {
            C4249j.m6618a(e, "PoiSearchIdHandler", "paseJSONJSONException");
            return null;
        } catch (Exception e2) {
            C4249j.m6618a(e2, "PoiSearchIdHandler", "paseJSONException");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static PoiItem m6772a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return C4257r.m6687e(jSONObjectOptJSONObject);
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        return m6774j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    private String m6774j() {
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append((String) ((AbstractC4116a) this).f8082b);
        sb.append("&output=json");
        PoiSearch.Query query = this.f9028g;
        if (query != null && !AbstractC4264y.m6771c(query.getExtensions())) {
            sb.append("&extensions=");
            sb.append(this.f9028g.getExtensions());
        } else {
            sb.append("&extensions=base");
        }
        sb.append("&children=1");
        sb.append("&key=" + C4161br.m5925f(((AbstractC4116a) this).f8085e));
        return sb.toString();
    }

    @Override // com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: d */
    public final C4125ai.b mo5705d() {
        C4125ai.b bVar = new C4125ai.b();
        bVar.f8111a = mo5711h() + mo5710a_() + "language=" + ServiceSettings.getInstance().getLanguage();
        return bVar;
    }
}
