package com.anythink.core.p215e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.C4685i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p120g.InterfaceC4599d;
import com.anythink.core.common.p121h.C4642bn;
import com.anythink.core.common.p157m.C4912p;
import com.anythink.core.common.p157m.C4917u;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.p216a.AbstractC5262a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.o */
/* JADX INFO: loaded from: classes2.dex */
public class C5276o {

    /* JADX INFO: renamed from: a */
    private static final String f18811a = "o";

    /* JADX INFO: renamed from: b */
    private C5275n f18812b;

    public C5276o(C5275n c5275n) {
        this.f18812b = c5275n;
    }

    public C5276o() {
    }

    /* JADX INFO: renamed from: a */
    public final void m15771a(Context context, final C4642bn c4642bn) {
        if (c4642bn == null) {
            return;
        }
        m15772a(context, c4642bn, new InterfaceC4915s() { // from class: com.anythink.core.e.o.1
            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadCanceled(int i) {
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadError(int i, String str, AdError adError) {
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadStart(int i) {
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadFinish(int i, Object obj) {
                C5276o.m15768a(C5276o.this, i, obj, c4642bn);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m15767a(int i, Object obj, C4642bn c4642bn) {
        C5273l c5273lM15750a;
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            try {
                jSONObject.put(C5273l.a.f18687ac, System.currentTimeMillis());
                jSONObject.put("strategy_domain_type_key", i == 1 ? 1 : 0);
                int iOptInt = jSONObject.optInt(C5273l.a.f18706av, 0);
                C5275n c5275n = this.f18812b;
                if (c5275n != null && (c5273lM15750a = c5275n.m15750a(c4642bn.m9425d(), iOptInt)) != null) {
                    c5273lM15750a.m15381a(jSONObject, c4642bn.m9425d());
                }
            } catch (Throwable th) {
                Log.e(f18811a, "parse place strategy error:" + th.getMessage());
            }
            C5273l c5273lM15459a = C5273l.m15459a(c4642bn.m9425d(), jSONObject);
            C5275n c5275n2 = this.f18812b;
            if (c5275n2 == null || c5273lM15459a == null) {
                return;
            }
            String strM9425d = c4642bn.m9425d();
            if (c5273lM15459a.m15671ar() != 1) {
                jSONObject = null;
            }
            c5275n2.m15754a(strM9425d, c5273lM15459a, jSONObject, c5273lM15459a.m15652aV());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m15772a(Context context, C4642bn c4642bn, InterfaceC4915s interfaceC4915s) {
        if (c4642bn == null) {
            return;
        }
        C4569s.m8182b().m8244V();
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        byte b = 0;
        if (c5263bM15374b != null && !TextUtils.isEmpty(c5263bM15374b.m15247as())) {
            new C4917u(context, c4642bn).m11795b(c5263bM15374b.m15247as()).mo7194a(0, interfaceC4915s);
            return;
        }
        C4685i.m10824a();
        final String strM10832b = C4685i.m10832b(true);
        C4685i.m10824a();
        final String strM10832b2 = C4685i.m10832b(false);
        long jM15212aF = c5263bM15374b != null ? c5263bM15374b.m15212aF() : 10000L;
        long jM15214aH = c5263bM15374b != null ? c5263bM15374b.m15214aH() : 10000L;
        final a aVar = new a(b);
        aVar.f18827a = context;
        aVar.f18828b = c4642bn;
        aVar.f18829c = strM10832b;
        aVar.f18830d = strM10832b2;
        aVar.f18833g = jM15212aF;
        aVar.f18834h = jM15214aH;
        if (!ATSDK.isCnSDK()) {
            final C4912p c4912p = new C4912p(interfaceC4915s);
            m15770a(false, aVar, (InterfaceC4915s) c4912p);
            C4598c.m8739a().m8783a(new InterfaceC4599d() { // from class: com.anythink.core.e.o.2
                @Override // com.anythink.core.common.p120g.InterfaceC4599d
                /* JADX INFO: renamed from: a */
                public final void mo8794a(String str, String str2) {
                    c4912p.m11792a();
                    String strM14677e = C5202p.m14677e(strM10832b);
                    String strM14677e2 = C5202p.m14677e(strM10832b2);
                    boolean z = (TextUtils.isEmpty(str) || str.equals(strM14677e)) ? false : true;
                    boolean z2 = (TextUtils.isEmpty(str2) || str2.equals(strM14677e2)) ? false : true;
                    if (z || z2) {
                        C4598c.m8739a().m8784a(str, str2, strM10832b, z, aVar.f18828b.m9432k());
                    }
                    C4598c.m8739a();
                    aVar.f18832f = C4598c.m8754b(strM10832b2, str2);
                    if (z) {
                        C4598c.m8739a();
                        String strM8754b = C4598c.m8754b(strM10832b, str);
                        a aVar2 = aVar;
                        aVar2.f18831e = strM8754b;
                        C5276o.this.m15770a(true, aVar2, (InterfaceC4915s) c4912p);
                        return;
                    }
                    String str3 = String.format("The cdnMainDomain(%s) is not equal to curMainDomain(%s).", str, strM14677e);
                    c4912p.onLoadError(0, str3, ErrorCode.getErrorCode("9999", "", str3));
                }
            });
            return;
        }
        m15770a(false, aVar, interfaceC4915s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15770a(final boolean z, final a aVar, final InterfaceC4915s interfaceC4915s) {
        final String strM9432k = aVar.f18828b.m9432k();
        final String strM15773a = aVar.m15773a(z);
        final String strM15774b = aVar.m15774b(z);
        new AbstractC5262a(z, interfaceC4915s) { // from class: com.anythink.core.e.o.3
            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: a */
            public final void mo15059a(int i, C4912p c4912p) {
                boolean z2 = i == 0;
                String str = z2 ? strM15773a : strM15774b;
                a aVar2 = aVar;
                new C4917u(aVar2.f18827a, aVar2.f18828b).m11795b(str).m11794a(z).mo7194a(i, (InterfaceC4915s) c4912p);
                C5160f.m14134a(strM9432k, z2 ? 1 : 2, str, 1, m15068h(), m15069i(), z, aVar.f18828b.m9425d());
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: b */
            public final boolean mo15062b() {
                if (TextUtils.equals(strM15774b, aVar.f18835i)) {
                    return false;
                }
                aVar.f18835i = strM15774b;
                return true;
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: c */
            public final long mo15063c() {
                return aVar.f18833g;
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: d */
            public final long mo15064d() {
                return aVar.f18834h;
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: e */
            public final void mo15065e() {
                C5160f.m14134a(strM9432k, 0, "", 4, m15068h(), m15069i(), z, aVar.f18828b.m9425d());
                if (interfaceC4915s != null) {
                    String str = "request timeout for main(backup) strategy (" + aVar.f18833g + "/" + aVar.f18834h + ")";
                    interfaceC4915s.onLoadError(0, str, ErrorCode.getErrorCode("9999", "", str));
                }
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: b */
            public final void mo15061b(int i, Object obj) {
                C5276o.m15768a(C5276o.this, i, obj, aVar.f18828b);
            }

            @Override // com.anythink.core.p215e.p216a.AbstractC5262a
            /* JADX INFO: renamed from: a */
            public final void mo15060a(boolean z2, int i) {
                boolean z3 = i == 0;
                C5160f.m14134a(strM9432k, z3 ? 1 : 2, z3 ? strM15773a : strM15774b, z2 ? 2 : 3, m15068h(), m15069i(), z, aVar.f18828b.m9425d());
            }
        }.m15066f();
    }

    /* JADX INFO: renamed from: com.anythink.core.e.o$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        Context f18827a;

        /* JADX INFO: renamed from: b */
        C4642bn f18828b;

        /* JADX INFO: renamed from: c */
        String f18829c;

        /* JADX INFO: renamed from: d */
        String f18830d;

        /* JADX INFO: renamed from: e */
        String f18831e;

        /* JADX INFO: renamed from: f */
        String f18832f;

        /* JADX INFO: renamed from: g */
        long f18833g;

        /* JADX INFO: renamed from: h */
        long f18834h;

        /* JADX INFO: renamed from: i */
        String f18835i;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m15773a(boolean z) {
            if (z) {
                return this.f18831e;
            }
            return this.f18829c;
        }

        /* JADX INFO: renamed from: b */
        public final String m15774b(boolean z) {
            if (z) {
                return this.f18832f;
            }
            if (!TextUtils.isEmpty(this.f18832f)) {
                return this.f18832f;
            }
            return this.f18830d;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15768a(C5276o c5276o, int i, Object obj, C4642bn c4642bn) {
        C5273l c5273lM15750a;
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            try {
                jSONObject.put(C5273l.a.f18687ac, System.currentTimeMillis());
                jSONObject.put("strategy_domain_type_key", i == 1 ? 1 : 0);
                int iOptInt = jSONObject.optInt(C5273l.a.f18706av, 0);
                C5275n c5275n = c5276o.f18812b;
                if (c5275n != null && (c5273lM15750a = c5275n.m15750a(c4642bn.m9425d(), iOptInt)) != null) {
                    c5273lM15750a.m15381a(jSONObject, c4642bn.m9425d());
                }
            } catch (Throwable th) {
                Log.e(f18811a, "parse place strategy error:" + th.getMessage());
            }
            C5273l c5273lM15459a = C5273l.m15459a(c4642bn.m9425d(), jSONObject);
            C5275n c5275n2 = c5276o.f18812b;
            if (c5275n2 == null || c5273lM15459a == null) {
                return;
            }
            String strM9425d = c4642bn.m9425d();
            if (c5273lM15459a.m15671ar() != 1) {
                jSONObject = null;
            }
            c5275n2.m15754a(strM9425d, c5273lM15459a, jSONObject, c5273lM15459a.m15652aV());
        }
    }
}
