package p007cj.mobile;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class _aw {

    /* JADX INFO: renamed from: _a */
    public ArrayList f321_a = new ArrayList();

    /* JADX INFO: renamed from: _b */
    public String f322_b;

    /* JADX INFO: renamed from: _c */
    public String f323_c;

    /* JADX INFO: renamed from: _a */
    public final _aw m424_a(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("target");
            this.f321_a.clear();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string = jSONArrayOptJSONArray.getString(i);
                    if (string != null) {
                        this.f321_a.add(string);
                    }
                }
            }
            this.f322_b = jSONObject.optString("targetHash");
            this.f323_c = jSONObject.optString("rule");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this;
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m425_a() {
        return (this.f321_a.isEmpty() || this.f323_c.isEmpty()) ? false : true;
    }
}
