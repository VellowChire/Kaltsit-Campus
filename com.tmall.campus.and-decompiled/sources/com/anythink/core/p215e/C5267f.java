package com.anythink.core.p215e;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5267f {

    /* JADX INFO: renamed from: a */
    private int f18435a = 1;

    /* JADX INFO: renamed from: b */
    private int f18436b = 0;

    /* JADX INFO: renamed from: c */
    private int f18437c = 3;

    /* JADX INFO: renamed from: d */
    private int f18438d = 1;

    /* JADX INFO: renamed from: e */
    private double f18439e = 2.0d;

    /* JADX INFO: renamed from: f */
    private int f18440f = 3;

    /* JADX INFO: renamed from: g */
    private int[] f18441g;

    /* JADX INFO: renamed from: h */
    private String f18442h;

    /* JADX INFO: renamed from: a */
    public final int m15393a() {
        return this.f18435a;
    }

    /* JADX INFO: renamed from: b */
    public final int m15394b() {
        return this.f18436b;
    }

    /* JADX INFO: renamed from: c */
    public final int m15395c() {
        return this.f18437c;
    }

    /* JADX INFO: renamed from: d */
    public final int m15396d() {
        return this.f18438d;
    }

    /* JADX INFO: renamed from: e */
    public final double m15397e() {
        return this.f18439e;
    }

    /* JADX INFO: renamed from: f */
    public final int m15398f() {
        return this.f18440f;
    }

    /* JADX INFO: renamed from: a */
    public static C5267f m15392a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C5267f c5267f = new C5267f();
            c5267f.f18435a = jSONObject.optInt("limit_sw", 1);
            c5267f.f18436b = jSONObject.optInt("latest_day", 0);
            c5267f.f18437c = jSONObject.optInt("max_n", 3);
            c5267f.f18438d = jSONObject.optInt("min_m", 1);
            c5267f.f18439e = jSONObject.optDouble("premium_rate", 2.0d);
            c5267f.f18440f = jSONObject.optInt("premium_level", 3);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("not_filter_list");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                c5267f.f18442h = jSONArrayOptJSONArray.toString();
                c5267f.f18441g = new int[jSONArrayOptJSONArray.length()];
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    c5267f.f18441g[i] = jSONArrayOptJSONArray.optInt(i);
                }
            }
            return c5267f;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public final int[] m15399g() {
        return this.f18441g;
    }

    /* JADX INFO: renamed from: h */
    public final String m15400h() {
        return this.f18442h;
    }

    public final String toString() {
        return "DynamicWaterfallStrategy{limitSegmentSwitch=" + this.f18435a + ", latestDay=" + this.f18436b + ", maxCollectCount=" + this.f18437c + ", minCollectCount=" + this.f18438d + ", premiumRate=" + this.f18439e + ", premiumLevel=" + this.f18440f + DinamicTokenizer.TokenRBR;
    }
}
