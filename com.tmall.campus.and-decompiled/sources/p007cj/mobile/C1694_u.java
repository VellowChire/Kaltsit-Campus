package p007cj.mobile;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: cj.mobile._u */
/* JADX INFO: loaded from: classes.dex */
public final class C1694_u {

    /* JADX INFO: renamed from: _a */
    public String f2376_a;

    /* JADX INFO: renamed from: _b */
    public String f2377_b;

    /* JADX INFO: renamed from: _c */
    public String f2378_c;

    /* JADX INFO: renamed from: _d */
    public long f2379_d;

    /* JADX INFO: renamed from: _e */
    public boolean f2380_e;

    /* JADX INFO: renamed from: _f */
    public boolean f2381_f;

    /* JADX INFO: renamed from: _g */
    public boolean f2382_g;

    /* JADX INFO: renamed from: _h */
    public boolean f2383_h;

    /* JADX INFO: renamed from: _i */
    public long f2384_i;

    /* JADX INFO: renamed from: _j */
    public boolean f2385_j;

    /* JADX INFO: renamed from: _k */
    public boolean f2386_k;

    /* JADX INFO: renamed from: _l */
    public boolean f2387_l;

    /* JADX INFO: renamed from: _m */
    public String f2388_m;

    public C1694_u(String str, String str2, String str3, long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, boolean z5, boolean z6, boolean z7) {
        this.f2376_a = str;
        this.f2377_b = str2;
        this.f2378_c = str3;
        this.f2379_d = j;
        this.f2380_e = z;
        this.f2381_f = z2;
        this.f2382_g = z3;
        this.f2383_h = z4;
        this.f2384_i = j2;
        this.f2385_j = z5;
        this.f2386_k = z6;
        this.f2387_l = z7;
    }

    /* JADX INFO: renamed from: _a */
    public static C1694_u m1103_a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("id");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        String strOptString2 = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        C1694_u c1694_u = new C1694_u(strOptString, strOptString2, jSONObject.optString("par"), jSONObject.optLong("itv", 0L), jSONObject.optBoolean("cnp", false), jSONObject.optBoolean("ibi", false), jSONObject.optBoolean("ibl", false), jSONObject.optBoolean("nce", false), jSONObject.optLong("et", 0L), jSONObject.optBoolean("sap", false), jSONObject.optBoolean("ras", false), jSONObject.optBoolean("rsd", false));
        c1694_u.f2388_m = jSONObject.toString();
        return c1694_u;
    }
}
