package com.anythink.core.common.p120g;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATOsDmEntity;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p157m.AbstractC4877c;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5173ad;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5261a;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.g.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4598c {

    /* JADX INFO: renamed from: a */
    public static final long f12292a = 1800000;

    /* JADX INFO: renamed from: b */
    private static final String f12293b = "DomainManager";

    /* JADX INFO: renamed from: c */
    private static final String f12294c = "anythink_sdk";

    /* JADX INFO: renamed from: d */
    private static final String f12295d = "ru";

    /* JADX INFO: renamed from: e */
    private static final String f12296e = "api.";

    /* JADX INFO: renamed from: f */
    private static final String f12297f = C5196j.m14472b("");

    /* JADX INFO: renamed from: s */
    private static volatile C4598c f12298s;

    /* JADX INFO: renamed from: i */
    private volatile boolean f12301i;

    /* JADX INFO: renamed from: j */
    private volatile boolean f12302j;

    /* JADX INFO: renamed from: k */
    private volatile long f12303k;

    /* JADX INFO: renamed from: p */
    private ArrayDeque<a> f12308p;

    /* JADX INFO: renamed from: q */
    private String f12309q;

    /* JADX INFO: renamed from: r */
    private String f12310r;

    /* JADX INFO: renamed from: g */
    private final Object f12299g = new Object();

    /* JADX INFO: renamed from: h */
    private final Object f12300h = new Object();

    /* JADX INFO: renamed from: l */
    private volatile String f12304l = "";

    /* JADX INFO: renamed from: m */
    private volatile String f12305m = "";

    /* JADX INFO: renamed from: n */
    private volatile String f12306n = "";

    /* JADX INFO: renamed from: o */
    private volatile String f12307o = "";

    /* JADX INFO: renamed from: com.anythink.core.common.g.c$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo8788a(int i, Object obj, Object obj2, long j);

        /* JADX INFO: renamed from: a */
        void mo8789a(int i, String str, AdError adError, long j);

        /* JADX INFO: renamed from: a */
        void mo8790a(String str, String str2);

        /* JADX INFO: renamed from: b */
        void mo8791b(String str, String str2);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m8771g() {
    }

    /* JADX INFO: renamed from: j */
    private static void m8774j() {
    }

    /* JADX INFO: renamed from: k */
    private static void m8775k() {
    }

    /* JADX INFO: renamed from: m */
    private static long m8777m() {
        return f12292a;
    }

    private C4598c() {
    }

    /* JADX INFO: renamed from: a */
    public static C4598c m8739a() {
        if (f12298s == null) {
            synchronized (C4598c.class) {
                f12298s = new C4598c();
            }
        }
        return f12298s;
    }

    /* JADX INFO: renamed from: a */
    public final void m8782a(Context context) {
        if (ATSDK.isCnSDK()) {
            return;
        }
        if (context instanceof Activity) {
            context = context.getApplicationContext();
        }
        if (this.f12301i) {
            return;
        }
        this.f12301i = true;
        boolean zM8765d = m8765d();
        this.f12306n = zM8765d ? f12297f : C4559i.g.a.f11413a;
        this.f12307o = C4559i.g.a.f11414b;
        C4568r c4568rM8298c = C4569s.m8182b().m8298c();
        if (c4568rM8298c != null && c4568rM8298c.getOsDmEntity() != null) {
            ATOsDmEntity osDmEntity = c4568rM8298c.getOsDmEntity();
            String mainDm = osDmEntity.getMainDm();
            if (!TextUtils.isEmpty(mainDm)) {
                this.f12306n = mainDm;
                String ruBpDm = osDmEntity.getRuBpDm();
                if (zM8765d && !TextUtils.isEmpty(ruBpDm)) {
                    this.f12306n = ruBpDm;
                }
            }
            String backupDm = osDmEntity.getBackupDm();
            if (!TextUtils.isEmpty(backupDm)) {
                this.f12307o = backupDm;
            }
        }
        C4569s.m8182b();
        String strM14317c = C5173ad.m14317c(context, "anythink_sdk", C4570t.a.f11822J, "");
        if (!TextUtils.isEmpty(strM14317c)) {
            this.f12306n = strM14317c;
        }
        C4569s.m8182b();
        String strM14317c2 = C5173ad.m14317c(context, "anythink_sdk", C4570t.a.f11823K, "");
        if (!TextUtils.isEmpty(strM14317c2)) {
            this.f12307o = strM14317c2;
        }
        m8761c(this.f12306n, this.f12307o);
    }

    /* JADX INFO: renamed from: a */
    private static String m8743a(boolean z) {
        String strM15210aD;
        C5263b c5263bM15349a = C5265d.m15349a();
        if (c5263bM15349a == null) {
            strM15210aD = "";
        } else {
            strM15210aD = z ? c5263bM15349a.m15210aD() : c5263bM15349a.m15211aE();
        }
        return !TextUtils.isEmpty(strM15210aD) ? strM15210aD : z ? C4559i.g.a.f11413a : C4559i.g.a.f11414b;
    }

    /* JADX INFO: renamed from: b */
    public final String m8785b() {
        if (ATSDK.isCnSDK()) {
            return m8743a(true);
        }
        return this.f12304l;
    }

    /* JADX INFO: renamed from: c */
    public final String m8787c() {
        if (ATSDK.isCnSDK()) {
            return m8743a(false);
        }
        return this.f12305m;
    }

    /* JADX INFO: renamed from: h */
    private static String m8772h() {
        C4569s.m8182b();
        return C4570t.a.f11822J;
    }

    /* JADX INFO: renamed from: i */
    private static String m8773i() {
        C4569s.m8182b();
        return C4570t.a.f11823K;
    }

    /* JADX INFO: renamed from: c */
    private void m8761c(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.f12304l = str;
            Context contextM8317g = C4569s.m8182b().m8317g();
            C4569s.m8182b();
            C5173ad.m14315b(contextM8317g, "anythink_sdk", C4570t.a.f11822J, str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f12305m = str2;
        Context contextM8317g2 = C4569s.m8182b().m8317g();
        C4569s.m8182b();
        C5173ad.m14315b(contextM8317g2, "anythink_sdk", C4570t.a.f11823K, str2);
    }

    /* JADX INFO: renamed from: a */
    public final String m8779a(String str) {
        return m8781a(str, "", true);
    }

    /* JADX INFO: renamed from: a */
    public final String m8780a(String str, String str2) {
        return m8781a(str, str2, true);
    }

    /* JADX INFO: renamed from: a */
    public final String m8781a(String str, String str2, boolean z) {
        return ATSDK.isCnSDK() ? str : m8754b(str, m8742a(str2, z));
    }

    /* JADX INFO: renamed from: b */
    public static String m8754b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            String host = new URL(str).getHost();
            return !str2.equals(host) ? str.replace(host, str2) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m8742a(String str, boolean z) {
        ATOsDmEntity osDmEntity;
        if (TextUtils.isEmpty(str)) {
            return z ? this.f12304l : this.f12305m;
        }
        C4568r c4568rM8298c = C4569s.m8182b().m8298c();
        if (c4568rM8298c == null || c4568rM8298c.getOsDmEntity() == null) {
            return "";
        }
        osDmEntity = c4568rM8298c.getOsDmEntity();
        str.hashCode();
        switch (str) {
            case "smart_wf":
                return osDmEntity.getSmartWFDm();
            case "bid":
                return osDmEntity.getBidDm();
            case "agent":
                return osDmEntity.getDaDm();
            case "tracking":
                return osDmEntity.getTkDm();
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8784a(String str, String str2, String str3, boolean z, String str4) {
        String str5 = this.f12304l;
        String str6 = this.f12305m;
        m8761c(str, str2);
        if (z) {
            C5265d.m15352a(C4569s.m8182b().m8317g()).m15375c(str4);
        }
        C5160f.m14164a(this.f12306n, str, str3, String.valueOf(m8759c(C4569s.m8182b().m8317g())), "", "", str5, "", "", "", "", 0, str2, str6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public Long m8759c(Context context) {
        long jM14312b = this.f12303k;
        if (jM14312b == 0) {
            jM14312b = C5173ad.m14312b(context, "anythink_sdk", C4570t.a.f11821I, 0L);
        }
        return Long.valueOf(jM14312b);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m8765d() {
        String language;
        try {
            language = Locale.getDefault().getLanguage();
        } catch (Exception unused) {
            language = "";
        }
        return language.equalsIgnoreCase(f12295d);
    }

    /* JADX INFO: renamed from: b */
    private static void m8756b(String str) {
        C5265d.m15352a(C4569s.m8182b().m8317g()).m15375c(str);
    }

    /* JADX INFO: renamed from: a */
    private void m8750a(String str, String str2, String str3, String str4, String str5) {
        C5160f.m14164a(this.f12306n, str, str5, String.valueOf(m8759c(C4569s.m8182b().m8317g())), "", "", str3, "", "", "", "", 0, str2, str4);
    }

    /* JADX INFO: renamed from: e */
    public static String m8766e() {
        return f12297f;
    }

    /* JADX INFO: renamed from: a */
    private void m8751a(boolean z, String str, String str2, long j, int i) {
        C5160f.m14164a(this.f12306n, this.f12304l, "", String.valueOf(this.f12303k), "", "", "", "1", z ? "1" : "0", str, String.valueOf(j), i, str2, this.f12305m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m8749a(InterfaceC4599d interfaceC4599d, boolean z) {
        if (interfaceC4599d == null) {
            return;
        }
        synchronized (this.f12300h) {
            try {
                if (this.f12308p == null) {
                    this.f12308p = new ArrayDeque<>();
                }
                this.f12308p.addLast(new a(interfaceC4599d, z));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private a m8776l() {
        a aVarRemoveFirst;
        ArrayDeque<a> arrayDeque = this.f12308p;
        if (arrayDeque == null || arrayDeque.isEmpty()) {
            return null;
        }
        synchronized (this.f12300h) {
            aVarRemoveFirst = this.f12308p.removeFirst();
        }
        return aVarRemoveFirst;
    }

    /* JADX INFO: renamed from: d */
    private void m8762d(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f12303k = jCurrentTimeMillis;
        C5173ad.m14308a(context, "anythink_sdk", C4570t.a.f11821I, jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: a */
    private void m8744a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.f12309q = str;
            C5173ad.m14315b(context, "anythink_sdk", C4570t.a.f11824L, str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f12310r = str2;
        C5173ad.m14315b(context, "anythink_sdk", C4570t.a.f11825M, str2);
    }

    /* JADX INFO: renamed from: b */
    public final void m8786b(Context context) {
        if (context == null) {
            return;
        }
        this.f12303k = 0L;
        C5173ad.m14306a(context, "anythink_sdk", C4570t.a.f11821I);
    }

    /* JADX INFO: renamed from: e */
    private String m8767e(Context context) {
        String str = this.f12309q;
        return TextUtils.isEmpty(str) ? C5173ad.m14317c(context, "anythink_sdk", C4570t.a.f11824L, "") : str;
    }

    /* JADX INFO: renamed from: f */
    private String m8770f(Context context) {
        String str = this.f12310r;
        return TextUtils.isEmpty(str) ? C5173ad.m14317c(context, "anythink_sdk", C4570t.a.f11825M, "") : str;
    }

    /* JADX INFO: renamed from: a */
    public final void m8783a(InterfaceC4599d interfaceC4599d) {
        m8755b(interfaceC4599d);
    }

    /* JADX INFO: renamed from: b */
    private void m8755b(final InterfaceC4599d interfaceC4599d) {
        m8745a(new c() { // from class: com.anythink.core.common.g.c.1
            @Override // com.anythink.core.common.p120g.C4598c.c
            /* JADX INFO: renamed from: a */
            public final void mo8788a(int i, Object obj, Object obj2, long j) {
            }

            @Override // com.anythink.core.common.p120g.C4598c.c
            /* JADX INFO: renamed from: a */
            public final void mo8789a(int i, String str, AdError adError, long j) {
            }

            @Override // com.anythink.core.common.p120g.C4598c.c
            /* JADX INFO: renamed from: b */
            public final void mo8791b(String str, String str2) {
            }

            @Override // com.anythink.core.common.p120g.C4598c.c
            /* JADX INFO: renamed from: a */
            public final void mo8790a(String str, String str2) {
                InterfaceC4599d interfaceC4599d2 = interfaceC4599d;
                if (interfaceC4599d2 != null) {
                    interfaceC4599d2.mo8794a(str, str2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m8745a(c cVar) {
        String str = this.f12304l;
        String str2 = this.f12305m;
        final Context contextM8317g = C4569s.m8182b().m8317g();
        if (contextM8317g == null || ATSDK.isCnSDK() || !C5202p.m14652a(contextM8317g)) {
            cVar.mo8790a(str, str2);
            return;
        }
        final b bVar = new b(cVar);
        if (this.f12302j) {
            m8749a((InterfaceC4599d) bVar, true);
        } else {
            C5185d.m14395a().m14411c(new Runnable() { // from class: com.anythink.core.common.g.c.2

                /* JADX INFO: renamed from: b */
                final /* synthetic */ boolean f12314b = true;

                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (C4598c.this.f12299g) {
                        try {
                            if (C4598c.this.f12302j) {
                                C4598c.this.m8749a(bVar, this.f12314b);
                                return;
                            }
                            C4598c.this.f12302j = true;
                            C4598c c4598c = C4598c.this;
                            c4598c.f12303k = c4598c.m8759c(contextM8317g).longValue();
                            final long jCurrentTimeMillis = System.currentTimeMillis();
                            long j = jCurrentTimeMillis - C4598c.this.f12303k;
                            long unused = C4598c.f12292a;
                            if (C4598c.this.f12303k <= 0 || j >= C4598c.f12292a) {
                                String unused2 = C4598c.this.f12304l;
                                C4598c.m8771g();
                                C5261a c5261a = new C5261a(C5265d.m15349a());
                                final int iM15054a = c5261a.m15054a();
                                c5261a.m15055a(new AbstractC4877c() { // from class: com.anythink.core.common.g.c.2.1
                                    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
                                    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
                                    @Override // com.anythink.core.common.p157m.InterfaceC4915s
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void onLoadFinish(int i, Object obj) {
                                        String strOptString;
                                        Throwable th;
                                        String strOptString2;
                                        String strConcat;
                                        C4598c.this.f12302j = false;
                                        String str3 = "";
                                        try {
                                        } catch (Throwable th2) {
                                            strOptString = "";
                                            th = th2;
                                            strOptString2 = strOptString;
                                        }
                                        if (!(obj instanceof String) || TextUtils.isEmpty(obj.toString())) {
                                            strConcat = "";
                                        } else {
                                            JSONObject jSONObject = new JSONObject(obj.toString());
                                            int iOptInt = jSONObject.optInt("code", 0);
                                            if (iOptInt == 0) {
                                                strOptString2 = jSONObject.optString("data");
                                                try {
                                                    strOptString = jSONObject.optString("data_bck");
                                                } catch (Throwable th3) {
                                                    strOptString = "";
                                                    th = th3;
                                                }
                                                try {
                                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                                    C4598c.m8764d(C4598c.this, contextM8317g);
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    str3 = "parse cdn domain error: " + th.getMessage();
                                                }
                                                AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                                C4598c.m8746a(C4598c.this, contextM8317g, strOptString2, strOptString);
                                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                                if (!TextUtils.isEmpty(str3)) {
                                                    String str4 = strOptString2;
                                                    String str5 = strOptString;
                                                    C4598c.m8748a(C4598c.this, true, str4, str5, jCurrentTimeMillis2, iM15054a);
                                                    bVar.mo8788a(0, str4, str5, jCurrentTimeMillis);
                                                } else {
                                                    String str6 = str3;
                                                    C4598c.m8748a(C4598c.this, false, str6, "", jCurrentTimeMillis2, iM15054a);
                                                    bVar.mo8789a(0, str6, (AdError) null, jCurrentTimeMillis);
                                                }
                                                C4598c.m8763d(C4598c.this);
                                            }
                                            strConcat = "request failed. error code: ".concat(String.valueOf(iOptInt));
                                        }
                                        strOptString = "";
                                        str3 = strConcat;
                                        strOptString2 = strOptString;
                                        AnonymousClass2 anonymousClass222 = AnonymousClass2.this;
                                        C4598c.m8746a(C4598c.this, contextM8317g, strOptString2, strOptString);
                                        long jCurrentTimeMillis22 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        if (!TextUtils.isEmpty(str3)) {
                                        }
                                        C4598c.m8763d(C4598c.this);
                                    }

                                    @Override // com.anythink.core.common.p157m.InterfaceC4915s
                                    public final void onLoadError(int i, String str3, AdError adError) {
                                        C4598c.this.f12302j = false;
                                        C4598c.m8748a(C4598c.this, false, str3, "", System.currentTimeMillis() - jCurrentTimeMillis, iM15054a);
                                        bVar.mo8789a(-1, str3, (AdError) null, jCurrentTimeMillis);
                                        C4598c.m8763d(C4598c.this);
                                    }
                                });
                                return;
                            }
                            String strM8753b = C4598c.m8753b(C4598c.this, contextM8317g);
                            String strM8760c = C4598c.m8760c(C4598c.this, contextM8317g);
                            C4598c.m8771g();
                            C4598c.this.f12302j = false;
                            bVar.mo8791b(strM8753b, strM8760c);
                            C4598c.m8763d(C4598c.this);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: n */
    private void m8778n() {
        try {
            a aVarM8776l = m8776l();
            if (aVarM8776l != null) {
                InterfaceC4599d interfaceC4599dM8792a = aVarM8776l.m8792a();
                aVarM8776l.m8793b();
                Objects.toString(interfaceC4599dM8792a);
                if (interfaceC4599dM8792a != null) {
                    m8755b(interfaceC4599dM8792a);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.g.c$b */
    public static class b implements c, InterfaceC4599d {

        /* JADX INFO: renamed from: a */
        private boolean f12322a;

        /* JADX INFO: renamed from: b */
        private final c f12323b;

        public b(c cVar) {
            this.f12323b = cVar;
        }

        @Override // com.anythink.core.common.p120g.C4598c.c
        /* JADX INFO: renamed from: a */
        public final void mo8790a(String str, String str2) {
            c cVar;
            if (this.f12322a || (cVar = this.f12323b) == null) {
                return;
            }
            this.f12322a = true;
            cVar.mo8790a(str, str2);
        }

        @Override // com.anythink.core.common.p120g.C4598c.c
        /* JADX INFO: renamed from: b */
        public final void mo8791b(String str, String str2) {
            c cVar = this.f12323b;
            if (cVar != null) {
                cVar.mo8791b(str, str2);
            }
            mo8790a(str, str2);
        }

        @Override // com.anythink.core.common.p120g.C4598c.c
        /* JADX INFO: renamed from: a */
        public final void mo8789a(int i, String str, AdError adError, long j) {
            c cVar = this.f12323b;
            if (cVar != null) {
                cVar.mo8789a(i, str, adError, j);
            }
            mo8790a("", "");
        }

        @Override // com.anythink.core.common.p120g.C4598c.c
        /* JADX INFO: renamed from: a */
        public final void mo8788a(int i, Object obj, Object obj2, long j) {
            c cVar = this.f12323b;
            if (cVar != null) {
                cVar.mo8788a(i, obj, obj2, j);
            }
            mo8790a(obj != null ? obj.toString() : "", obj2 != null ? obj2.toString() : "");
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.g.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private InterfaceC4599d f12320a;

        /* JADX INFO: renamed from: b */
        private boolean f12321b;

        public a(InterfaceC4599d interfaceC4599d, boolean z) {
            this.f12320a = interfaceC4599d;
            this.f12321b = z;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC4599d m8792a() {
            return this.f12320a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m8793b() {
            return this.f12321b;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m8753b(C4598c c4598c, Context context) {
        String str = c4598c.f12309q;
        return TextUtils.isEmpty(str) ? C5173ad.m14317c(context, "anythink_sdk", C4570t.a.f11824L, "") : str;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m8760c(C4598c c4598c, Context context) {
        String str = c4598c.f12310r;
        return TextUtils.isEmpty(str) ? C5173ad.m14317c(context, "anythink_sdk", C4570t.a.f11825M, "") : str;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m8763d(C4598c c4598c) {
        try {
            a aVarM8776l = c4598c.m8776l();
            if (aVarM8776l != null) {
                InterfaceC4599d interfaceC4599dM8792a = aVarM8776l.m8792a();
                aVarM8776l.m8793b();
                Objects.toString(interfaceC4599dM8792a);
                if (interfaceC4599dM8792a != null) {
                    c4598c.m8755b(interfaceC4599dM8792a);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m8764d(C4598c c4598c, Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        c4598c.f12303k = jCurrentTimeMillis;
        C5173ad.m14308a(context, "anythink_sdk", C4570t.a.f11821I, jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8746a(C4598c c4598c, Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            c4598c.f12309q = str;
            C5173ad.m14315b(context, "anythink_sdk", C4570t.a.f11824L, str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        c4598c.f12310r = str2;
        C5173ad.m14315b(context, "anythink_sdk", C4570t.a.f11825M, str2);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8748a(C4598c c4598c, boolean z, String str, String str2, long j, int i) {
        C5160f.m14164a(c4598c.f12306n, c4598c.f12304l, "", String.valueOf(c4598c.f12303k), "", "", "", "1", z ? "1" : "0", str, String.valueOf(j), i, str2, c4598c.f12305m);
    }
}
