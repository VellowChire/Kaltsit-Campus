package p007cj.mobile.p013jt.core.modle;

import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2466f0 {

    /* JADX INFO: renamed from: a */
    public boolean f3674a;

    /* JADX INFO: renamed from: b */
    public C2464e0 f3675b;

    /* JADX INFO: renamed from: c */
    public String f3676c;

    /* JADX INFO: renamed from: d */
    public String f3677d;

    public static C2466f0 fromJsonNew(String str) {
        JSONObject jSONObject;
        try {
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception e) {
                e.printStackTrace();
                jSONObject = null;
            }
            if (jSONObject == null) {
                return null;
            }
            C2466f0 c2466f0 = new C2466f0();
            c2466f0.f3676c = jSONObject.optString("code");
            c2466f0.f3677d = jSONObject.optString("desc");
            c2466f0.f3674a = jSONObject.optBoolean("success");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                return c2466f0;
            }
            C2464e0 c2464e0 = new C2464e0();
            c2464e0.f3673b = jSONObjectOptJSONObject.optLong("installChkDelay");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("schemeList");
            if (jSONArrayOptJSONArray != null) {
                String[] strArr = new String[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    strArr[i] = jSONArrayOptJSONArray.optString(i);
                }
                c2464e0.f3672a = strArr;
            } else {
                c2464e0.f3672a = new String[0];
            }
            c2466f0.f3675b = c2464e0;
            return c2466f0;
        } catch (Exception e2) {
            e2.printStackTrace();
            C2168a.m1338b("fromJsonNew error");
            return null;
        }
    }
}
