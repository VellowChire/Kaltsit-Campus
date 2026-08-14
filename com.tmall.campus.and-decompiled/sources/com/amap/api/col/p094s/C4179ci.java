package com.amap.api.col.p094s;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.ci */
/* JADX INFO: compiled from: AAIDManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4179ci {

    /* JADX INFO: renamed from: a */
    public static C4179ci f8577a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f8578b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f8579c = false;

    /* JADX INFO: renamed from: d */
    public Context f8580d;

    public C4179ci(Context context) {
        this.f8580d = context;
    }

    /* JADX INFO: renamed from: a */
    public static C4179ci m6221a(Context context) {
        if (f8577a == null) {
            synchronized (C4179ci.class) {
                try {
                    if (f8577a == null) {
                        f8577a = new C4179ci(context);
                    }
                } finally {
                }
            }
        }
        return f8577a;
    }

    /* JADX INFO: renamed from: a */
    public final String m6226a() {
        String strM6184c = "";
        try {
            if (C4176cf.f8566d) {
                strM6184c = C4175ce.m6184c(this.f8580d);
                long jM6186d = C4175ce.m6186d(this.f8580d);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (TextUtils.isEmpty(strM6184c)) {
                    C4242es.m6581a().m6585b(new AbstractRunnableC4243et() { // from class: com.amap.api.col.s.ci.1
                        @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
                        /* JADX INFO: renamed from: a */
                        public final void mo5975a() {
                            try {
                                if (C4179ci.f8578b) {
                                    boolean unused = C4179ci.f8578b = false;
                                    return;
                                }
                                boolean unused2 = C4179ci.f8578b = true;
                                C4177cg c4177cg = new C4177cg(C4179ci.this.f8580d);
                                new C4212do();
                                C4219dv c4219dvM6415a = C4212do.m6415a(c4177cg);
                                if (c4219dvM6415a != null) {
                                    JSONObject jSONObject = new JSONObject(C4174cd.m6153a(C4178ch.m6210a(c4219dvM6415a.f8874a, C4174cd.m6167c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes())));
                                    if (jSONObject.optBoolean("suc")) {
                                        C4175ce.m6191f(C4179ci.this.f8580d, c4177cg.f8567a);
                                        C4175ce.m6193g(C4179ci.this.f8580d, c4177cg.f8568b);
                                        C4175ce.m6195h(C4179ci.this.f8580d, c4177cg.f8569c);
                                        C4175ce.m6197i(C4179ci.this.f8580d, c4177cg.f8570d);
                                        C4175ce.m6199j(C4179ci.this.f8580d, c4177cg.f8571e);
                                        C4175ce.m6201k(C4179ci.this.f8580d, c4177cg.f8572f);
                                        C4175ce.m6203l(C4179ci.this.f8580d, c4177cg.f8573g);
                                        C4175ce.m6183b(C4179ci.this.f8580d, c4177cg.f8575i);
                                        C4175ce.m6205m(C4179ci.this.f8580d, c4177cg.f8574h);
                                        C4175ce.m6180a(C4179ci.this.f8580d, SystemClock.elapsedRealtime());
                                        String strOptString = jSONObject.optString("aaid", "");
                                        String strOptString2 = jSONObject.optString("resetToken", "");
                                        String strOptString3 = jSONObject.optString("uabc", "");
                                        if (!TextUtils.isEmpty(strOptString)) {
                                            C4175ce.m6185c(C4179ci.this.f8580d, strOptString);
                                        }
                                        if (!TextUtils.isEmpty(strOptString2)) {
                                            C4175ce.m6189e(C4179ci.this.f8580d, strOptString2);
                                        }
                                        if (!TextUtils.isEmpty(strOptString3)) {
                                            C4175ce.m6187d(C4179ci.this.f8580d, strOptString3);
                                        }
                                    }
                                }
                                boolean unused3 = C4179ci.f8578b = false;
                            } catch (Throwable unused4) {
                                boolean unused5 = C4179ci.f8578b = false;
                            }
                        }
                    });
                } else if (jElapsedRealtime - jM6186d > C4176cf.f8564b) {
                    C4242es.m6581a().m6585b(new AbstractRunnableC4243et() { // from class: com.amap.api.col.s.ci.2
                        @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
                        /* JADX INFO: renamed from: a */
                        public final void mo5975a() {
                            try {
                                if (C4179ci.f8579c) {
                                    boolean unused = C4179ci.f8579c = false;
                                    return;
                                }
                                boolean unused2 = C4179ci.f8579c = true;
                                C4180cj c4180cj = new C4180cj(C4179ci.this.f8580d);
                                new C4212do();
                                C4219dv c4219dvM6415a = C4212do.m6415a(c4180cj);
                                if (c4219dvM6415a != null) {
                                    JSONObject jSONObject = new JSONObject(C4174cd.m6153a(C4178ch.m6210a(c4219dvM6415a.f8874a, C4174cd.m6167c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes())));
                                    if (jSONObject.optBoolean("suc")) {
                                        C4175ce.m6191f(C4179ci.this.f8580d, c4180cj.f8583a);
                                        C4175ce.m6193g(C4179ci.this.f8580d, c4180cj.f8584b);
                                        C4175ce.m6195h(C4179ci.this.f8580d, c4180cj.f8585c);
                                        C4175ce.m6197i(C4179ci.this.f8580d, c4180cj.f8586d);
                                        C4175ce.m6199j(C4179ci.this.f8580d, c4180cj.f8587e);
                                        C4175ce.m6201k(C4179ci.this.f8580d, c4180cj.f8588f);
                                        C4175ce.m6203l(C4179ci.this.f8580d, c4180cj.f8589g);
                                        C4175ce.m6183b(C4179ci.this.f8580d, c4180cj.f8591i);
                                        C4175ce.m6205m(C4179ci.this.f8580d, c4180cj.f8590h);
                                        C4175ce.m6180a(C4179ci.this.f8580d, SystemClock.elapsedRealtime());
                                        String strOptString = jSONObject.optString("aaid", "");
                                        String strOptString2 = jSONObject.optString("resetToken", "");
                                        String strOptString3 = jSONObject.optString("uabc", "");
                                        if (!TextUtils.isEmpty(strOptString)) {
                                            C4175ce.m6185c(C4179ci.this.f8580d, strOptString);
                                        }
                                        if (!TextUtils.isEmpty(strOptString2)) {
                                            C4175ce.m6189e(C4179ci.this.f8580d, strOptString2);
                                        }
                                        if (!TextUtils.isEmpty(strOptString3)) {
                                            C4175ce.m6187d(C4179ci.this.f8580d, strOptString3);
                                        }
                                    }
                                }
                                boolean unused3 = C4179ci.f8579c = false;
                            } catch (Throwable unused4) {
                                boolean unused5 = C4179ci.f8579c = false;
                            }
                        }
                    });
                }
            }
        } catch (Throwable unused) {
        }
        return strM6184c;
    }
}
