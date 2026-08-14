package com.anythink.core.p215e;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.i */
/* JADX INFO: loaded from: classes2.dex */
public class C5270i extends C5266e {

    /* JADX INFO: renamed from: a */
    public static final int f18451a = 1;

    /* JADX INFO: renamed from: b */
    public static final int f18452b = 3;

    /* JADX INFO: renamed from: c */
    public static final int f18453c = 3;

    /* JADX INFO: renamed from: e */
    public static final int f18454e = 5;

    /* JADX INFO: renamed from: f */
    public static final long f18455f = 604800000;

    /* JADX INFO: renamed from: g */
    private int f18456g;

    /* JADX INFO: renamed from: h */
    private a f18457h;

    /* JADX INFO: renamed from: i */
    private JSONObject f18458i;

    /* JADX INFO: renamed from: j */
    private long f18459j;

    /* JADX INFO: renamed from: k */
    private long f18460k;

    /* JADX INFO: renamed from: com.anythink.core.e.i$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f18461a;

        /* JADX INFO: renamed from: b */
        public int f18462b;

        /* JADX INFO: renamed from: c */
        public int f18463c;
    }

    /* JADX INFO: renamed from: d */
    private long m15414d() {
        return this.f18460k;
    }

    /* JADX INFO: renamed from: a */
    private void m15411a(long j) {
        this.f18460k = j;
    }

    /* JADX INFO: renamed from: a */
    public final int m15418a() {
        return this.f18456g;
    }

    /* JADX INFO: renamed from: a */
    private void m15410a(int i) {
        this.f18456g = i;
    }

    /* JADX INFO: renamed from: b */
    public final a m15419b() {
        return this.f18457h;
    }

    /* JADX INFO: renamed from: a */
    private void m15412a(a aVar) {
        this.f18457h = aVar;
    }

    /* JADX INFO: renamed from: e */
    private JSONObject m15415e() {
        return this.f18458i;
    }

    /* JADX INFO: renamed from: e */
    private void m15416e(JSONObject jSONObject) {
        this.f18458i = jSONObject;
    }

    /* JADX INFO: renamed from: f */
    private long m15417f() {
        return this.f18459j;
    }

    /* JADX INFO: renamed from: b */
    private void m15413b(long j) {
        this.f18459j = j;
    }

    /* JADX INFO: renamed from: com.anythink.core.e.i$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static String f18464a = "adap_c";

        /* JADX INFO: renamed from: b */
        public static String f18465b = "updateTime";

        /* JADX INFO: renamed from: c */
        private static String f18466c = "rule";

        /* JADX INFO: renamed from: d */
        private static String f18467d = "group_st";

        /* JADX INFO: renamed from: e */
        private static String f18468e = "num";

        /* JADX INFO: renamed from: f */
        private static String f18469f = "value_times";

        /* JADX INFO: renamed from: g */
        private static String f18470g = "cold_times";

        /* JADX INFO: renamed from: h */
        private static String f18471h = "st_timeout";
    }

    /* JADX INFO: renamed from: a */
    public static C5270i m15409a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C5270i c5270i = new C5270i();
        try {
            c5270i.m15385b(jSONObject);
            c5270i.m15388c(jSONObject);
            c5270i.m15389d(jSONObject);
            c5270i.f18456g = jSONObject.optInt(b.f18466c, 1);
            String strOptString = jSONObject.optString(b.f18467d);
            if (!TextUtils.isEmpty(strOptString)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    a aVar = new a();
                    aVar.f18461a = jSONObject2.optInt(b.f18468e, 3);
                    aVar.f18462b = jSONObject2.optInt(b.f18469f, 3);
                    aVar.f18463c = jSONObject2.optInt(b.f18470g, 5);
                    c5270i.f18457h = aVar;
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            c5270i.f18458i = jSONObject.optJSONObject(b.f18464a);
            c5270i.f18460k = jSONObject.optLong(b.f18465b, 0L);
            c5270i.f18459j = jSONObject.optLong(b.f18471h, 604800000L);
        } catch (Throwable unused) {
        }
        return c5270i;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m15420c() {
        return System.currentTimeMillis() - this.f18460k > this.f18459j;
    }
}
