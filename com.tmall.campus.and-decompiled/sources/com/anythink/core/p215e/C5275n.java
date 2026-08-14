package com.anythink.core.p215e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.C5077r;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p121h.C4642bn;
import com.anythink.core.common.p190t.C5129d;
import com.anythink.core.common.p190t.InterfaceC5126a;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p212d.C5250b;
import com.anythink.core.p215e.C5273l;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.n */
/* JADX INFO: loaded from: classes2.dex */
public class C5275n {

    /* JADX INFO: renamed from: a */
    public static final String f18791a = "n";

    /* JADX INFO: renamed from: b */
    private static volatile C5275n f18792b;

    /* JADX INFO: renamed from: c */
    private Context f18793c;

    /* JADX INFO: renamed from: e */
    private final C5277p f18795e;

    /* JADX INFO: renamed from: d */
    private final C5280s f18794d = new C5280s();

    /* JADX INFO: renamed from: f */
    private final C5276o f18796f = new C5276o(this);

    /* JADX INFO: renamed from: com.anythink.core.e.n$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo8461a();

        /* JADX INFO: renamed from: a */
        void mo8462a(AdError adError);

        /* JADX INFO: renamed from: a */
        void mo8463a(C5273l c5273l);

        /* JADX INFO: renamed from: b */
        void mo8464b();

        /* JADX INFO: renamed from: b */
        void mo8465b(C5273l c5273l);
    }

    private C5275n(Context context) {
        this.f18793c = context;
        this.f18795e = new C5277p(context);
    }

    /* JADX INFO: renamed from: a */
    public static C5275n m15745a(Context context) {
        if (f18792b == null) {
            synchronized (C5275n.class) {
                try {
                    if (f18792b == null) {
                        f18792b = new C5275n(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18792b;
    }

    /* JADX INFO: renamed from: a */
    public final void m15751a() {
        C5173ad.m14305a(this.f18793c, C4570t.b.f11865k);
    }

    /* JADX INFO: renamed from: a */
    public final void m15754a(String str, C5273l c5273l, JSONObject jSONObject, int i) {
        this.f18795e.m15782a(C4569s.m8182b().m8334p(), str, c5273l, jSONObject, i);
    }

    /* JADX INFO: renamed from: a */
    public final C5273l m15749a(String str) {
        return this.f18795e.m15785c(C4569s.m8182b().m8334p(), str);
    }

    /* JADX INFO: renamed from: b */
    public final C5273l m15756b(String str) {
        return m15749a(str);
    }

    /* JADX INFO: renamed from: c */
    public final C5273l m15758c(String str) {
        return this.f18795e.m15779a(C4569s.m8182b().m8334p(), str);
    }

    /* JADX INFO: renamed from: a */
    public final C5273l m15750a(String str, int i) {
        return this.f18795e.m15780a(C4569s.m8182b().m8334p(), str, i);
    }

    /* JADX INFO: renamed from: d */
    public final C5273l m15759d(String str) {
        return this.f18795e.m15780a(C4569s.m8182b().m8334p(), str, 2);
    }

    /* JADX INFO: renamed from: e */
    public final C5273l m15760e(String str) {
        return this.f18795e.m15780a(C4569s.m8182b().m8334p(), str, 0);
    }

    /* JADX INFO: renamed from: f */
    public final C5273l m15761f(String str) {
        String strM8334p = C4569s.m8182b().m8334p();
        if (this.f18795e.m15780a(C4569s.m8182b().m8334p(), str, 0) != null) {
            this.f18795e.m15783b(strM8334p, str, 1);
            return null;
        }
        C5273l c5273lM15780a = this.f18795e.m15780a(strM8334p, str, 1);
        if (c5273lM15780a == null) {
            c5273lM15780a = this.f18794d.m15793b(str);
        }
        if (c5273lM15780a != null) {
            m15754a(str, c5273lM15780a, null, 1);
        }
        return c5273lM15780a;
    }

    /* JADX INFO: renamed from: g */
    public final void m15762g(String str) {
        this.f18795e.m15786d(C4569s.m8182b().m8334p(), str);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m15763h(String str) {
        return this.f18795e.m15784b(C4569s.m8182b().m8334p(), str);
    }

    /* JADX INFO: renamed from: i */
    public final void m15764i(String str) {
        this.f18794d.m15792a(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m15757b(String str, int i) {
        this.f18795e.m15781a(str, i);
    }

    /* JADX INFO: renamed from: a */
    public final void m15753a(final C5273l c5273l, String str, String str2, final String str3, Map<String, Object> map, b bVar, int i, boolean z, ATAdRequest aTAdRequest, boolean z2, String str4) {
        long jM15670aq;
        int i2;
        InterfaceRunnableC5127b interfaceRunnableC5127b;
        final C4642bn c4642bn;
        a aVar;
        final a aVar2 = new a(str3, bVar);
        String strM15661ah = c5273l != null ? c5273l.m15661ah() : "";
        Map<String, Object> mapM8305d = C4569s.m8182b().m8305d(str3);
        C4642bn c4642bn2 = new C4642bn(str, str2, str3, strM15661ah, mapM8305d, map, C5125t.m13864a().m13886g(str3), aTAdRequest);
        c4642bn2.m9421a(z2);
        c4642bn2.m9417a(i);
        if (c5273l == null) {
            c4642bn2.m9418a("1");
            this.f18796f.m15772a(this.f18793c, c4642bn2, new C5274m(this, c4642bn2, aVar2, null));
            return;
        }
        if (c5273l.m15709bq()) {
            c5273l.m15682b(4);
            aVar2.mo8463a(c5273l);
            return;
        }
        c5273l.m15682b(3);
        c4642bn2.m9419a(c5273l.m15384aZ());
        if (z) {
            if (!TextUtils.isEmpty(str4)) {
                c4642bn2.m9418a(str4);
            }
            this.f18796f.m15772a(this.f18793c, c4642bn2, new C5274m(this, c4642bn2, aVar2, c5273l));
            return;
        }
        boolean zM15704bl = c5273l.m15704bl();
        if (c5273l.m15644aN()) {
            aVar2.mo8463a(c5273l);
            c4642bn2.m9419a((Map<String, String>) null);
            c4642bn2.m9418a("1");
            this.f18796f.m15772a(this.f18793c, c4642bn2, new C5274m(this, c4642bn2, aVar2, c5273l));
            return;
        }
        if (!zM15704bl && c5273l.m15646aP()) {
            aVar2.mo8463a(c5273l);
            aVar2.f18809b = null;
        }
        C5273l c5273lM15760e = m15760e(str3);
        if (c5273lM15760e == null) {
            c4642bn2.m9419a((Map<String, String>) null);
            c4642bn2.m9418a("1");
            this.f18796f.m15772a(this.f18793c, c4642bn2, new C5274m(this, c4642bn2, aVar2, c5273l));
            return;
        }
        c4642bn2.m9419a(c5273lM15760e.m15384aZ());
        boolean z3 = !mapM8305d.equals(c5273lM15760e.m15658ae());
        boolean zM15386ba = c5273lM15760e.m15386ba();
        boolean zM13371b = C5077r.m13367a().m13371b(this.f18793c, str3);
        if (!z3 && !c5273lM15760e.m15703bk() && !zM13371b && !zM15704bl && !zM15386ba) {
            aVar2.mo8463a(c5273l);
            return;
        }
        if (zM15704bl) {
            c4642bn2.m9418a(C4559i.ac.f11313d);
        } else if (z3) {
            c4642bn2.m9418a("3");
        } else if (zM13371b) {
            c4642bn2.m9418a(C4559i.ac.f11318i);
        } else if (c5273lM15760e.m15703bk()) {
            c4642bn2.m9418a("2");
        } else if (zM15386ba) {
            c4642bn2.m9418a(C4559i.ac.f11323n);
        }
        c5273lM15760e.m15390e(0);
        final boolean[] zArr = new boolean[1];
        if (zM15704bl) {
            jM15670aq = c5273lM15760e.m15692bJ();
            i2 = 3;
        } else if (z3) {
            jM15670aq = c5273lM15760e.m15715bw();
            i2 = 2;
        } else {
            jM15670aq = c5273lM15760e.m15670aq();
            i2 = 1;
        }
        InterfaceC5126a interfaceC5126aM13894a = C5129d.m13894a();
        if (jM15670aq == 0) {
            zArr[0] = true;
            aVar2.mo8463a(c5273l);
            interfaceRunnableC5127b = null;
            c4642bn = c4642bn2;
            aVar = aVar2;
        } else {
            interfaceRunnableC5127b = interfaceRunnableC5127b;
            c4642bn = c4642bn2;
            aVar = aVar2;
            final int i3 = i2;
            InterfaceRunnableC5127b interfaceRunnableC5127b2 = new InterfaceRunnableC5127b() { // from class: com.anythink.core.e.n.1
                @Override // java.lang.Runnable
                public final void run() {
                    zArr[0] = true;
                    c5273l.m15682b(1);
                    aVar2.mo8463a(c5273l);
                    C5160f.m14163a("placement", "", "strategy timeout", "", str3, "", "", (ATAdRequest) null, c4642bn.m9432k(), i3);
                }
            };
            interfaceC5126aM13894a.mo13889a(interfaceRunnableC5127b, jM15670aq, false);
        }
        C5250b.m15010a().m15016b(str3);
        this.f18796f.m15772a(this.f18793c, c4642bn, new C5274m(this, c4642bn, aVar, c5273l, interfaceC5126aM13894a, interfaceRunnableC5127b, zArr));
    }

    /* JADX INFO: renamed from: a */
    private void m15746a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        C5273l c5273lM15749a;
        JSONObject jSONObjectM15643aM;
        if (jSONObject != null) {
            if (jSONObject2 == null && TextUtils.isEmpty(str)) {
                return;
            }
            try {
                if (jSONObject2 != null) {
                    jSONObject.put(C5273l.a.f18685aa, jSONObject2);
                } else {
                    if (TextUtils.isEmpty(str) || (c5273lM15749a = m15749a(str)) == null || (jSONObjectM15643aM = c5273lM15749a.m15643aM()) == null) {
                        return;
                    }
                    jSONObject.put(C5273l.a.f18685aa, jSONObjectM15643aM);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m15752a(int i, Object obj, final C4642bn c4642bn, b bVar, boolean[] zArr, C5273l c5273l) {
        if (!(obj instanceof JSONObject) || c4642bn == null) {
            if (bVar != null) {
                if (c5273l == null) {
                    bVar.mo8462a(ErrorCode.getErrorCode(ErrorCode.placeStrategyError, "", "Placement LoadParams error."));
                    return;
                } else {
                    bVar.mo8463a(c5273l);
                    return;
                }
            }
            return;
        }
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put(C5273l.a.f18687ac, System.currentTimeMillis());
            jSONObject.put("strategy_domain_type_key", i == 1 ? 1 : 0);
            C5273l c5273lM15750a = m15750a(c4642bn.m9425d(), jSONObject.optInt(C5273l.a.f18706av, 0));
            if (c5273lM15750a != null) {
                c5273lM15750a.m15381a(jSONObject, c4642bn.m9425d());
            }
        } catch (Throwable th) {
            Log.e(f18791a, "parse place strategy error:" + th.getMessage());
        }
        final C5273l c5273lM15459a = C5273l.m15459a(c4642bn.m9425d(), jSONObject);
        final String strM9425d = c4642bn.m9425d();
        if (c5273lM15459a != null) {
            c5273lM15459a.m15682b(c4642bn.m9436o() ? 5 : 2);
            if (c5273lM15459a.m15671ar() != 1) {
                jSONObject = null;
            }
            m15754a(strM9425d, c5273lM15459a, jSONObject, c5273lM15459a.m15652aV());
            if (c4642bn.m9429h() == 3 && c5273lM15459a.m15646aP()) {
                c4642bn.m9417a(2);
                c4642bn.m9419a((Map<String, String>) null);
                c4642bn.m9418a(C4559i.ac.f11314e);
                this.f18796f.m15771a(this.f18793c, c4642bn);
            } else if (c5273lM15459a.m15647aQ()) {
                C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.e.n.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (c5273lM15459a.m15659af() == 1) {
                            C5077r.m13367a().m13370a(C5275n.this.f18793c, strM9425d, c5273lM15459a.m15382aX());
                        }
                        if (!c5273lM15459a.m15645aO()) {
                            C5275n.this.f18795e.m15783b(c4642bn.m9422b(), strM9425d, 2);
                            return;
                        }
                        c4642bn.m9417a(1);
                        C5273l c5273lM15759d = C5275n.this.m15759d(strM9425d);
                        if (c5273lM15759d != null) {
                            c4642bn.m9419a(c5273lM15759d.m15384aZ());
                        } else {
                            c4642bn.m9419a((Map<String, String>) null);
                        }
                        c4642bn.m9418a(C4559i.ac.f11315f);
                        C5275n.this.f18796f.m15771a(C5275n.this.f18793c, c4642bn);
                    }
                });
            }
        }
        if (zArr != null && zArr.length > 0 && zArr[0]) {
            if (bVar == null || c5273lM15459a == null) {
                return;
            }
            bVar.mo8465b(c5273lM15459a);
            return;
        }
        if (bVar != null) {
            if (c5273lM15459a != null) {
                bVar.mo8463a(c5273lM15459a);
            } else {
                bVar.mo8462a(ErrorCode.getErrorCode(ErrorCode.placeStrategyError, "", "Placement Service error."));
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.e.n$a */
    public static class a implements b {

        /* JADX INFO: renamed from: a */
        private final String f18808a;

        /* JADX INFO: renamed from: b */
        private b f18809b;

        /* JADX INFO: renamed from: c */
        private volatile boolean f18810c = false;

        public a(String str, b bVar) {
            this.f18808a = str;
            this.f18809b = bVar;
        }

        @Override // com.anythink.core.p215e.C5275n.b
        /* JADX INFO: renamed from: a */
        public final void mo8461a() {
            b bVar = this.f18809b;
            if (bVar != null) {
                bVar.mo8461a();
            }
        }

        @Override // com.anythink.core.p215e.C5275n.b
        /* JADX INFO: renamed from: b */
        public final void mo8464b() {
            b bVar = this.f18809b;
            if (bVar != null) {
                bVar.mo8464b();
            }
        }

        @Override // com.anythink.core.p215e.C5275n.b
        /* JADX INFO: renamed from: a */
        public final void mo8463a(C5273l c5273l) {
            if (this.f18809b == null || this.f18810c) {
                return;
            }
            C5275n.m15745a(C4569s.m8182b().m8317g()).m15757b(this.f18808a, c5273l.m15652aV());
            this.f18810c = true;
            this.f18809b.mo8463a(c5273l);
        }

        @Override // com.anythink.core.p215e.C5275n.b
        /* JADX INFO: renamed from: a */
        public final void mo8462a(AdError adError) {
            if (this.f18809b == null || this.f18810c) {
                return;
            }
            this.f18810c = true;
            this.f18809b.mo8462a(adError);
        }

        @Override // com.anythink.core.p215e.C5275n.b
        /* JADX INFO: renamed from: b */
        public final void mo8465b(C5273l c5273l) {
            b bVar = this.f18809b;
            if (bVar != null) {
                bVar.mo8465b(c5273l);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m15755a(String str, String str2, C5273l c5273l) {
        if (c5273l == null) {
            return;
        }
        this.f18795e.m15783b(str, str2, c5273l.m15652aV());
    }

    /* JADX INFO: renamed from: j */
    public final int m15765j(String str) {
        return this.f18795e.m15787e(C4569s.m8182b().m8334p(), str);
    }
}
