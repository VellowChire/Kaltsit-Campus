package com.amap.api.col.p094s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p094s.C4125ai;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.poisearch.PoiSearchV2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.aa */
/* JADX INFO: compiled from: PoiSearchIdHandlerV2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4117aa extends AbstractC4264y<String, PoiItemV2> {

    /* JADX INFO: renamed from: g */
    public PoiSearchV2.Query f8088g;

    @Override // com.amap.api.col.p094s.AbstractC4143b, com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo5698a(String str) throws AMapException {
        return m5708e(str);
    }

    public C4117aa(Context context, String str, PoiSearchV2.Query query) {
        super(context, str);
        this.f8088g = query;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return C4248i.m6606c() + "/place/detail?";
    }

    /* JADX INFO: renamed from: e */
    public static PoiItemV2 m5708e(String str) throws AMapException {
        try {
            return m5707a(new JSONObject(str));
        } catch (JSONException e) {
            C4249j.m6618a(e, "PoiSearchIdHandlerV2", "paseJSONJSONException");
            return null;
        } catch (Exception e2) {
            C4249j.m6618a(e2, "PoiSearchIdHandlerV2", "paseJSONException");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static PoiItemV2 m5707a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return C4257r.m6691f(jSONObjectOptJSONObject);
    }

    @Override // com.amap.api.col.p094s.AbstractC4143b
    /* JADX INFO: renamed from: a_ */
    public final String mo5710a_() {
        return m5709j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    private String m5709j() {
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append((String) ((AbstractC4116a) this).f8082b);
        sb.append("&output=json");
        PoiSearchV2.Query query = this.f8088g;
        String strM6770a = (query == null || query.getShowFields() == null) ? null : AbstractC4264y.m6770a(this.f8088g.getShowFields());
        if (strM6770a != null) {
            sb.append("&show_fields=");
            sb.append(strM6770a);
        }
        sb.append("&key=" + C4161br.m5925f(((AbstractC4116a) this).f8085e));
        String channel = this.f8088g.getChannel();
        if (!TextUtils.isEmpty(channel)) {
            sb.append("&channel=");
            sb.append(channel);
        }
        String premium = this.f8088g.getPremium();
        if (!TextUtils.isEmpty(premium)) {
            sb.append("&permium=");
            sb.append(premium);
        }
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
