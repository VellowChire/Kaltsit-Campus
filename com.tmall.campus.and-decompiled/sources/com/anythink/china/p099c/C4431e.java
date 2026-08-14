package com.anythink.china.p099c;

import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.china.p099c.C4430d;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.china.c.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4431e {

    /* JADX INFO: renamed from: a */
    public static long f10250a = 1800000;

    /* JADX INFO: renamed from: b */
    private static volatile C4431e f10251b = null;

    /* JADX INFO: renamed from: c */
    private static long f10252c = 1800000;

    /* JADX INFO: renamed from: d */
    private Long f10253d = 0L;

    /* JADX INFO: renamed from: e */
    private boolean f10254e = false;

    /* JADX INFO: renamed from: a */
    public static C4431e m7229a() {
        if (f10251b == null) {
            synchronized (C4431e.class) {
                try {
                    if (f10251b == null) {
                        f10251b = new C4431e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10251b;
    }

    private C4431e() {
    }

    /* JADX INFO: renamed from: b */
    public final void m7238b() {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null) {
                long jM15200a = c5263bM15374b.m15200a();
                f10252c = jM15200a;
                if (jM15200a > 0) {
                    m7234b(jM15200a);
                    C5160f.m14160a("1", "0", "", "", "", String.valueOf(f10252c), jElapsedRealtime);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7237a(long j) {
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            f10252c = j;
            if (j > 0) {
                m7234b(j);
                C5160f.m14160a("1", "1", "", "", "", String.valueOf(f10252c), jElapsedRealtime);
            } else {
                C5160f.m14160a("1", "2", "", "", "", String.valueOf(j), jElapsedRealtime);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7234b(long j) {
        try {
            if (this.f10253d.longValue() == 0) {
                this.f10253d = Long.valueOf(C5173ad.m14312b(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4570t.a.f11820H, 0L));
            }
            if (System.currentTimeMillis() - this.f10253d.longValue() > j) {
                m7236d();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m7236d() {
        try {
            if (C4432f.m7248a().m7257b().isEmpty()) {
                return;
            }
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f10254e) {
                return;
            }
            this.f10254e = true;
            new C4428b(C4569s.m8182b().m8317g(), C4569s.m8182b().m8334p(), C4569s.m8182b().m8337q(), null).mo7194a(0, new InterfaceC4915s() { // from class: com.anythink.china.c.e.1
                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadStart(int i) {
                    C4431e.this.f10254e = true;
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadFinish(int i, Object obj) {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    try {
                        C4431e.this.f10254e = false;
                        C4431e.this.f10253d = Long.valueOf(System.currentTimeMillis());
                        C5173ad.m14308a(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4570t.a.f11820H, System.currentTimeMillis());
                        C5160f.m14160a("1", "", "", "1", "", String.valueOf(C4431e.f10252c), jElapsedRealtime);
                        if (obj == null || (jSONObjectOptJSONObject = ((JSONObject) obj).optJSONObject("items")) == null) {
                            return;
                        }
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!TextUtils.isEmpty(next) && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next)) != null) {
                                C4431e.m7232a(next, jSONObjectOptJSONObject2);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadError(int i, String str, AdError adError) {
                    C4431e.this.f10254e = false;
                    if (adError != null) {
                        str = adError.getFullErrorInfo();
                    }
                    C5160f.m14160a("1", "", "", "2", str, String.valueOf(C4431e.f10252c), jElapsedRealtime);
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadCanceled(int i) {
                    C4431e.this.f10254e = false;
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7232a(String str, JSONObject jSONObject) {
        a aVarM7239a;
        File fileM7185a;
        try {
            aVarM7239a = a.m7239a(str, jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (aVarM7239a == null || (fileM7185a = C4427a.m7185a(C4569s.m8182b().m8317g(), String.valueOf(aVarM7239a.m7247f()))) == null) {
            return;
        }
        if (new File(fileM7185a.getAbsolutePath(), aVarM7239a.m7243b() + ".jar").exists()) {
            return;
        }
        File file = new File(fileM7185a.getAbsolutePath(), aVarM7239a.m7243b() + ".tmp");
        if (file.exists()) {
            file.delete();
        }
        try {
            if (TextUtils.isEmpty(aVarM7239a.m7244c())) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C4430d c4430d = new C4430d(aVarM7239a.m7244c(), file, aVarM7239a);
            c4430d.m7221a(new AnonymousClass2(jElapsedRealtime));
            c4430d.m13589d();
            return;
        } catch (Exception e2) {
            e2.printStackTrace();
            return;
        }
        e.printStackTrace();
    }

    /* JADX INFO: renamed from: a */
    private static void m7231a(a aVar, File file) {
        try {
            if (TextUtils.isEmpty(aVar.m7244c())) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C4430d c4430d = new C4430d(aVar.m7244c(), file, aVar);
            c4430d.m7221a(new AnonymousClass2(jElapsedRealtime));
            c4430d.m13589d();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.anythink.china.c.e$2, reason: invalid class name */
    public class AnonymousClass2 implements C4430d.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f10257a;

        public AnonymousClass2(long j) {
            this.f10257a = j;
        }

        @Override // com.anythink.china.p099c.C4430d.a
        /* JADX INFO: renamed from: a */
        public final void mo7227a(File file, a aVar) {
            if (file == null || aVar == null) {
                return;
            }
            if (file.exists() && aVar.m7246e() == file.length() && aVar.m7245d().equals(C4427a.m7187a(file.getAbsolutePath()))) {
                file.renameTo(new File(file.getAbsolutePath().replace(".tmp", ".jar")));
            }
            C5160f.m14160a("2", "", aVar.m7242a(), "1", "", String.valueOf(C4431e.f10252c), this.f10257a);
        }

        @Override // com.anythink.china.p099c.C4430d.a
        /* JADX INFO: renamed from: a */
        public final void mo7228a(File file, a aVar, String str) {
            if (file == null || aVar == null) {
                return;
            }
            if (file.exists()) {
                file.delete();
            }
            C5160f.m14160a("2", "", aVar.m7242a(), "2", str, String.valueOf(C4431e.f10252c), this.f10257a);
        }
    }

    /* JADX INFO: renamed from: com.anythink.china.c.e$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f10258a;

        /* JADX INFO: renamed from: b */
        private String f10259b;

        /* JADX INFO: renamed from: c */
        private String f10260c;

        /* JADX INFO: renamed from: d */
        private long f10261d;

        /* JADX INFO: renamed from: e */
        private long f10262e;

        /* JADX INFO: renamed from: f */
        private int f10263f;

        /* JADX INFO: renamed from: g */
        private int f10264g;

        /* JADX INFO: renamed from: h */
        private JSONObject f10265h;

        /* JADX INFO: renamed from: a */
        public final String m7242a() {
            JSONObject jSONObject = this.f10265h;
            if (jSONObject != null) {
                return jSONObject.toString();
            }
            return "";
        }

        /* JADX INFO: renamed from: a */
        public static a m7239a(String str, JSONObject jSONObject) {
            Integer numValueOf;
            try {
                numValueOf = Integer.valueOf(Integer.parseInt(str));
            } catch (Exception e) {
                e.printStackTrace();
                numValueOf = null;
            }
            if (numValueOf == null) {
                return null;
            }
            a aVar = new a(numValueOf, jSONObject);
            C5173ad.m14307a(C4569s.m8182b().m8317g(), C4570t.b.f11855a, C4570t.a.f11819G + aVar.f10263f, aVar.f10264g);
            if (TextUtils.isEmpty(aVar.f10259b) || TextUtils.isEmpty(aVar.f10258a) || TextUtils.isEmpty(aVar.f10260c)) {
                return null;
            }
            return aVar;
        }

        private a(Integer num, JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f10265h = jSONObject;
                this.f10263f = num.intValue();
                this.f10264g = jSONObject.optInt("forbid", 2);
                this.f10258a = jSONObject.optString("update_ver");
                this.f10259b = jSONObject.optString("dl_url");
                this.f10260c = jSONObject.optString("md5");
                this.f10261d = jSONObject.optLong("update_ts");
                this.f10262e = jSONObject.optLong(C4582g.a.f12037D, 0L);
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m7243b() {
            return this.f10258a;
        }

        /* JADX INFO: renamed from: c */
        public final String m7244c() {
            return this.f10259b;
        }

        /* JADX INFO: renamed from: d */
        public final String m7245d() {
            return this.f10260c;
        }

        /* JADX INFO: renamed from: g */
        private long m7240g() {
            return this.f10261d;
        }

        /* JADX INFO: renamed from: e */
        public final long m7246e() {
            return this.f10262e;
        }

        /* JADX INFO: renamed from: f */
        public final int m7247f() {
            return this.f10263f;
        }

        /* JADX INFO: renamed from: h */
        private int m7241h() {
            return this.f10264g;
        }

        public final String toString() {
            return "{pl_update_ver='" + this.f10258a + DinamicTokenizer.TokenSQ + ", pl_url='" + this.f10259b + DinamicTokenizer.TokenSQ + ", pl_md5='" + this.f10260c + DinamicTokenizer.TokenSQ + ", pl_update_time=" + this.f10261d + ", pl_file_size=" + this.f10262e + ", pl_id=" + this.f10263f + ", pl_forbid=" + this.f10264g + DinamicTokenizer.TokenRBR;
        }
    }
}
