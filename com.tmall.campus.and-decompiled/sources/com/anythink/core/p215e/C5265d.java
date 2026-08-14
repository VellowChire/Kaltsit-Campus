package com.anythink.core.p215e;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.bridge.p108a.C4491b;
import com.anythink.core.common.C4543c;
import com.anythink.core.common.C4820l;
import com.anythink.core.common.C5071q;
import com.anythink.core.common.C5162v;
import com.anythink.core.common.p114a.C4535o;
import com.anythink.core.common.p115b.C4538b;
import com.anythink.core.common.p116c.C4545b;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p119f.C4580e;
import com.anythink.core.common.p119f.C4581f;
import com.anythink.core.common.p121h.C4648bt;
import com.anythink.core.common.p121h.C4680v;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p180o.C5065e;
import com.anythink.core.common.p191u.p192a.C5133a;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.C5191e;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;
import com.anythink.core.p102a.C4440b;
import com.taobao.aranger.constant.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.e.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5265d {

    /* JADX INFO: renamed from: a */
    public static final String f18407a = "d";

    /* JADX INFO: renamed from: c */
    private static volatile C5265d f18408c;

    /* JADX INFO: renamed from: d */
    private static volatile C5263b f18409d;

    /* JADX INFO: renamed from: e */
    private Context f18411e;

    /* JADX INFO: renamed from: g */
    private Object f18413g = new Object();

    /* JADX INFO: renamed from: f */
    private boolean f18412f = false;

    /* JADX INFO: renamed from: b */
    List<a> f18410b = Collections.synchronizedList(new ArrayList(3));

    /* JADX INFO: renamed from: h */
    private String f18414h = C4570t.a.f11839k;

    /* JADX INFO: renamed from: i */
    private final C5279r f18415i = new C5279r();

    /* JADX INFO: renamed from: j */
    private final C5264c f18416j = new C5264c();

    /* JADX INFO: renamed from: com.anythink.core.e.d$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m15377a();

        /* JADX INFO: renamed from: b */
        void m15378b();
    }

    /* JADX INFO: renamed from: g */
    private static void m15370g() {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m15362b(C5265d c5265d) {
        c5265d.f18412f = false;
        return false;
    }

    private C5265d(Context context) {
        this.f18411e = context;
    }

    /* JADX INFO: renamed from: a */
    public static C5265d m15352a(Context context) {
        if (f18408c == null) {
            synchronized (C5265d.class) {
                try {
                    if (f18408c == null) {
                        f18408c = new C5265d(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18408c;
    }

    /* JADX INFO: renamed from: a */
    public static C5263b m15349a() {
        return m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
    }

    /* JADX INFO: renamed from: d */
    private Context m15366d() {
        return this.f18411e;
    }

    /* JADX INFO: renamed from: b */
    private void m15360b(Context context) {
        this.f18411e = context;
    }

    /* JADX INFO: renamed from: a */
    private void m15356a(a aVar) {
        synchronized (this.f18413g) {
            try {
                if (this.f18413g != null) {
                    this.f18410b.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m15368e() {
        synchronized (this.f18413g) {
            try {
                Iterator<a> it = this.f18410b.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                this.f18410b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m15361b(a aVar) {
        synchronized (this.f18413g) {
            if (aVar != null) {
                try {
                    this.f18410b.remove(aVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m15371a(String str) {
        C5263b c5263bM15374b = m15374b(str);
        if (c5263bM15374b == null) {
            return "1";
        }
        boolean zM15183J = c5263bM15374b.m15183J();
        boolean zM15224aS = c5263bM15374b.m15224aS();
        boolean zM15386ba = c5263bM15374b.m15386ba();
        Map<String, Object> map = c5263bM15374b.f18242c;
        Map<String, Object> mapM8329m = C4569s.m8182b().m8329m();
        boolean zEquals = true;
        if (map != null) {
            zEquals = true ^ map.equals(mapM8329m);
        } else if (mapM8329m == null) {
            zEquals = false;
        }
        if (zM15183J) {
            return "1";
        }
        if (zM15224aS) {
            return "2";
        }
        if (zEquals) {
            return "3";
        }
        if (zM15386ba) {
            return C4559i.ac.f11323n;
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    public final C5263b m15374b(String str) {
        C5279r c5279r;
        if (f18409d == null) {
            synchronized (this) {
                try {
                    if (f18409d == null) {
                        try {
                            if (this.f18411e == null) {
                                this.f18411e = C4569s.m8182b().m8317g();
                            }
                            f18409d = m15351a(this.f18411e, str);
                        } catch (Throwable unused) {
                        }
                        if (f18409d == null) {
                            Context context = this.f18411e;
                            C5263b c5263b = new C5263b();
                            c5263b.f18234b = true;
                            c5263b.m15194U();
                            c5263b.m15259c("0");
                            c5263b.m15202a(0L);
                            c5263b.m15229aa();
                            c5263b.m15232ad();
                            c5263b.m15234af();
                            c5263b.m15262d("");
                            c5263b.m15237ai();
                            c5263b.m15239ak();
                            c5263b.m15264e("");
                            c5263b.m15193T();
                            c5263b.m15187N();
                            c5263b.m15179F();
                            c5263b.m15181H();
                            c5263b.m15256b("[\"com.anythink\"]");
                            c5263b.m15175B();
                            c5263b.m15276o();
                            c5263b.m15255b();
                            c5263b.m15273l();
                            if (context != null && (c5279r = this.f18415i) != null) {
                                C5263b c5263bM15790b = c5279r.m15790b(C4569s.m8182b().m8334p());
                                if (c5263bM15790b != null) {
                                    c5263b.m15204a(c5263bM15790b.m15267g());
                                    c5263b.m15258c(c5263bM15790b.m15225aT());
                                    c5263b.m15261d(c5263bM15790b.m15226aU());
                                    c5263b.m15203a(c5263bM15790b.m15227aV());
                                    c5263b.m15206a(c5263bM15790b.m15228aW());
                                } else {
                                    c5263b.m15258c(1);
                                    c5263b.m15261d(2);
                                    c5263b.m15203a(C4538b.m7947c());
                                }
                            }
                            c5263b.m15213aG();
                            c5263b.m15215aI();
                            f18409d = c5263b;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18409d;
    }

    /* JADX INFO: renamed from: b */
    public static long m15359b() {
        return (f18409d == null || f18409d.m15186M() == 0) ? Constants.MAX_SIZE : f18409d.m15186M();
    }

    /* JADX INFO: renamed from: c */
    private C5263b m15365c(Context context) {
        C5279r c5279r;
        C5263b c5263b = new C5263b();
        c5263b.f18234b = true;
        c5263b.m15194U();
        c5263b.m15259c("0");
        c5263b.m15202a(0L);
        c5263b.m15229aa();
        c5263b.m15232ad();
        c5263b.m15234af();
        c5263b.m15262d("");
        c5263b.m15237ai();
        c5263b.m15239ak();
        c5263b.m15264e("");
        c5263b.m15193T();
        c5263b.m15187N();
        c5263b.m15179F();
        c5263b.m15181H();
        c5263b.m15256b("[\"com.anythink\"]");
        c5263b.m15175B();
        c5263b.m15276o();
        c5263b.m15255b();
        c5263b.m15273l();
        if (context != null && (c5279r = this.f18415i) != null) {
            C5263b c5263bM15790b = c5279r.m15790b(C4569s.m8182b().m8334p());
            if (c5263bM15790b != null) {
                c5263b.m15204a(c5263bM15790b.m15267g());
                c5263b.m15258c(c5263bM15790b.m15225aT());
                c5263b.m15261d(c5263bM15790b.m15226aU());
                c5263b.m15203a(c5263bM15790b.m15227aV());
                c5263b.m15206a(c5263bM15790b.m15228aW());
            } else {
                c5263b.m15258c(1);
                c5263b.m15261d(2);
                c5263b.m15203a(C4538b.m7947c());
            }
        }
        c5263b.m15213aG();
        c5263b.m15215aI();
        return c5263b;
    }

    /* JADX INFO: renamed from: a */
    private C5263b m15351a(Context context, String str) {
        C4648bt c4648bt;
        List<C4648bt> listM8523a = C4581f.m8512a(C4580e.m8507a(context)).m8523a(str, this.f18414h);
        if (listM8523a != null && listM8523a.size() > 0 && (c4648bt = listM8523a.get(0)) != null) {
            try {
                C5263b c5263bM15090a = C5263b.m15090a(new JSONObject(c4648bt.m9496d()));
                if (c5263bM15090a != null) {
                    c5263bM15090a.m15202a(Long.parseLong(c4648bt.m9490a()));
                    if (c5263bM15090a.m15387bb() == 1 && !c5263bM15090a.m15224aS()) {
                        c5263bM15090a.m15390e(1);
                    }
                }
                return c5263bM15090a;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private C5263b m15350a(int i, final Context context, final String str, final JSONObject jSONObject) {
        try {
            C5263b c5263bM15374b = m15352a(context).m15374b(str);
            if (!c5263bM15374b.m15183J()) {
                c5263bM15374b.m15381a(jSONObject, (String) null);
            }
        } catch (Throwable unused) {
        }
        if (jSONObject != null) {
            try {
                jSONObject.put("strategy_domain_type_key", i != 1 ? 0 : 1);
            } catch (Throwable unused2) {
            }
        }
        final C5263b c5263bM15090a = C5263b.m15090a(jSONObject);
        c5263bM15090a.m15202a(System.currentTimeMillis());
        C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.e.d.1
            @Override // java.lang.Runnable
            public final void run() {
                C4581f.m8512a(C4580e.m8507a(context)).m8522a(str, jSONObject.toString(), C5265d.this.f18414h);
                C5173ad.m14307a(context, C4570t.b.f11855a, C4570t.a.f11852x, c5263bM15090a.m15198Y());
                C5173ad.m14307a(context, C4570t.b.f11855a, C4570t.a.f11853y, c5263bM15090a.m15199Z());
            }
        });
        return c5263bM15090a;
    }

    /* JADX INFO: renamed from: f */
    private boolean m15369f() {
        return this.f18412f;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m15373a(final String str, String str2, String str3) {
        try {
            if (this.f18412f) {
                return;
            }
            this.f18412f = true;
            C4680v c4680v = new C4680v(str, str2);
            c4680v.m10398e();
            if (f18409d != null) {
                f18409d.m15390e(0);
                c4680v.m10392a(f18409d.m15384aZ());
            }
            if (!TextUtils.isEmpty(str3)) {
                c4680v.m10396c(str3);
            }
            this.f18416j.m15346a(this.f18411e, c4680v, new InterfaceC4915s() { // from class: com.anythink.core.e.d.2
                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadStart(int i) {
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadFinish(int i, Object obj) {
                    C5265d.m15362b(C5265d.this);
                    C5265d c5265d = C5265d.this;
                    c5265d.m15354a(c5265d.f18411e, i, obj, str);
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadError(int i, String str4, AdError adError) {
                    C5265d.m15362b(C5265d.this);
                    C5265d.this.m15368e();
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadCanceled(int i) {
                    C5265d.m15362b(C5265d.this);
                    C5265d.this.m15368e();
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m15355a(Context context, C5263b c5263b) {
        if (c5263b == null) {
            return;
        }
        String strM15278q = c5263b.m15278q();
        if (TextUtils.isEmpty(strM15278q)) {
            return;
        }
        C5089b.m13499a(context).m13514a(new C5095e(3, strM15278q), (C5089b.a) null);
    }

    /* JADX INFO: renamed from: a */
    private void m15358a(JSONObject jSONObject) {
        JSONObject jSONObjectM15221aO;
        try {
            C5263b c5263bM15374b = m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b == null || (jSONObjectM15221aO = c5263bM15374b.m15221aO()) == null) {
                return;
            }
            jSONObject.put("a_c", jSONObjectM15221aO);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m15375c(String str) {
        C4569s c4569sM8182b = C4569s.m8182b();
        final String strM8334p = c4569sM8182b.m8334p();
        String strM8337q = c4569sM8182b.m8337q();
        final Context context = this.f18411e;
        if (context == null || TextUtils.isEmpty(strM8334p) || TextUtils.isEmpty(strM8337q)) {
            return;
        }
        C5263b c5263bM15374b = m15374b(strM8334p);
        Map<String, String> map = new HashMap<>();
        if (!c5263bM15374b.f18234b) {
            map = c5263bM15374b.m15384aZ();
        }
        C4680v c4680v = new C4680v(strM8334p, strM8337q);
        c4680v.m10392a(map);
        if (!TextUtils.isEmpty(str)) {
            c4680v.m10394b(str);
        }
        c4680v.m10396c(C4559i.ac.f11324o);
        C5264c.m15345b(context, c4680v, new InterfaceC4915s() { // from class: com.anythink.core.e.d.3
            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadStart(int i) {
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadFinish(int i, Object obj) {
                C5265d.this.m15354a(context, i, obj, strM8334p);
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadError(int i, String str2, AdError adError) {
                C5265d.this.m15368e();
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadCanceled(int i) {
                C5265d.this.m15368e();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m15372a(Context context, Object obj, String str) {
        m15354a(context, 0, obj, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15354a(Context context, int i, Object obj, String str) {
        if (obj instanceof JSONObject) {
            C5263b c5263bM15350a = m15350a(i, context, str, (JSONObject) obj);
            if (c5263bM15350a != null) {
                f18409d = c5263bM15350a;
                String strM15283v = c5263bM15350a.m15283v();
                if (!TextUtils.isEmpty(strM15283v) && TextUtils.isEmpty(C4569s.m8182b().m8228E())) {
                    C4569s.m8182b().m8323j(strM15283v);
                }
                C5133a.m13904a();
                C5133a.m13905a(true);
                C5071q.m13335a(context).m13338a(f18409d);
                m15355a(context, f18409d);
                C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.e.d.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4545b.m8025a().m8045a(C5265d.f18409d.m15244ap());
                        C5065e.m13304a().m13309a(C5265d.f18409d);
                    }
                });
                C4569s.m8182b();
                C4569s.m8194c(c5263bM15350a);
                C5162v.m14189a().m14235a(f18409d.m15267g());
                C4543c.m8013a().m8021b(f18409d.m15270i());
                C4535o.m7915a().m7929c();
                C4569s.m8182b();
                C4568r c4568rM8298c = C4569s.m8182b().m8298c();
                if (c4568rM8298c != null) {
                    c4568rM8298c.startRefreshes(c5263bM15350a.m15200a());
                }
                C4440b.m7315a(context.getApplicationContext()).m7340a(c5263bM15350a.m15248at());
                C4569s.m8182b().m8232J();
                C4569s.m8182b().m8262a(c5263bM15350a);
                C5191e.m14450a().m14453a(c5263bM15350a.m15266f());
                C4568r c4568rM8298c2 = C4569s.m8182b().m8298c();
                if (c4568rM8298c2 != null) {
                    c4568rM8298c2.uploadAegisData(c5263bM15350a);
                }
                C4491b.m7534a().m7541a(context.getApplicationContext());
                C4820l.m11425a(context.getApplicationContext()).m11446a(c5263bM15350a.m15216aJ());
            }
            m15368e();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m15376d(String str) {
        C5279r c5279r = this.f18415i;
        if (c5279r != null) {
            c5279r.m15789a(str);
        }
    }
}
