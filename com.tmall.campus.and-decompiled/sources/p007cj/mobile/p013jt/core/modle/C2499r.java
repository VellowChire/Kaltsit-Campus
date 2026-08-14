package p007cj.mobile.p013jt.core.modle;

import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.core.modle.r */
/* JADX INFO: loaded from: classes.dex */
public final class C2499r {

    /* JADX INFO: renamed from: a */
    public C2496o f3749a;

    /* JADX INFO: renamed from: b */
    public int f3750b;

    /* JADX INFO: renamed from: c */
    public String f3751c;

    public static C2499r fromJson(JSONObject jSONObject) {
        try {
            C2499r c2499r = new C2499r();
            c2499r.f3750b = jSONObject.optInt("code");
            c2499r.f3751c = jSONObject.optString("message");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AgooConstants.MESSAGE_BODY);
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            c2499r.f3749a = C2496o.m1698a(jSONObjectOptJSONObject);
            return c2499r;
        } catch (Exception e) {
            e.printStackTrace();
            C2168a.m1338b("fromJsonNew error ");
            return null;
        }
    }
}
