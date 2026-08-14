package com.anythink.core.common.p121h;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.aa */
/* JADX INFO: loaded from: classes2.dex */
public final class C4602aa {

    /* JADX INFO: renamed from: a */
    public static final int f12380a = 1;

    /* JADX INFO: renamed from: b */
    public static final int f12381b = 2;

    /* JADX INFO: renamed from: c */
    public static final int f12382c = 3;

    /* JADX INFO: renamed from: d */
    public int f12383d = 1;

    /* JADX INFO: renamed from: e */
    public int f12384e = 1;

    /* JADX INFO: renamed from: f */
    public int f12385f = 1;

    /* JADX INFO: renamed from: g */
    public int f12386g = 1;

    /* JADX INFO: renamed from: h */
    public int f12387h = 1;

    private C4602aa() {
    }

    /* JADX INFO: renamed from: a */
    public static C4602aa m8820a() {
        C4602aa c4602aa = new C4602aa();
        c4602aa.f12383d = 3;
        c4602aa.f12384e = 3;
        c4602aa.f12385f = 3;
        c4602aa.f12386g = 3;
        c4602aa.f12387h = 1;
        return c4602aa;
    }

    /* JADX INFO: renamed from: a */
    public static C4602aa m8821a(String str) {
        C4602aa c4602aa = new C4602aa();
        try {
            JSONObject jSONObject = new JSONObject(str);
            c4602aa.f12383d = jSONObject.optInt("b_e", 1);
            c4602aa.f12384e = jSONObject.optInt("r_s", 1);
            c4602aa.f12385f = jSONObject.optInt("r_f", 1);
            c4602aa.f12386g = jSONObject.optInt("g_ad", 1);
            c4602aa.f12387h = jSONObject.optInt("ip_af", 1);
        } catch (Throwable unused) {
        }
        return c4602aa;
    }

    public final String toString() {
        return super.toString();
    }
}
