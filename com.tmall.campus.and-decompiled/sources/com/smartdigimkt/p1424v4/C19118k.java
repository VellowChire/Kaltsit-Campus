package com.smartdigimkt.p1424v4;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.v4.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C19118k {

    /* JADX INFO: renamed from: a */
    public C19115h f70424a;

    /* JADX INFO: renamed from: b */
    public ArrayList f70425b;

    /* JADX INFO: renamed from: a */
    public static C19118k m78069a(JSONObject jSONObject) {
        C19115h c19115h = null;
        if (jSONObject == null) {
            return null;
        }
        C19118k c19118k = new C19118k();
        if (jSONObject.has("interaction_global")) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("interaction_global");
                if (jSONObject2 != null) {
                    c19115h = new C19115h();
                    c19115h.f70405a = jSONObject2.optInt("sw", 2);
                    c19115h.f70406b = jSONObject2.optLong("triggers_time", 20L);
                    c19115h.f70407c = jSONObject2.optInt("daily_trigger_times", 200);
                }
                c19118k.f70424a = c19115h;
                Objects.toString(c19115h);
            } catch (JSONException unused) {
            }
        }
        if (jSONObject.has("interaction_list")) {
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("interaction_list");
                c19118k.f70425b = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        C19114g c19114g = new C19114g();
                        c19114g.f70401a = jSONObjectOptJSONObject.optInt("interaction_type", 1);
                        c19114g.f70402b = jSONObjectOptJSONObject.optInt("trigger_rate", 50);
                        c19114g.f70403c = jSONObjectOptJSONObject.optLong("triggers_time", 30L);
                        c19114g.f70404d = jSONObjectOptJSONObject.optInt("daily_trigger_times", 100);
                        c19118k.f70425b.add(c19114g);
                        Objects.toString(c19114g);
                    }
                }
                c19118k.f70425b.size();
            } catch (Exception unused2) {
            }
        }
        c19118k.toString();
        return c19118k;
    }

    public final String toString() {
        return "InteractionStrategyConfig{cross=" + this.f70424a + ", types=" + this.f70425b + DinamicTokenizer.TokenRBR;
    }
}
