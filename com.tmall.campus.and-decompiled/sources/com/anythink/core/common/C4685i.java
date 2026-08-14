package com.anythink.core.common;

import android.text.TextUtils;
import com.anythink.core.api.ATSDK;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p120g.C4598c;
import com.anythink.core.common.p121h.C4616ao;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5273l;

/* JADX INFO: renamed from: com.anythink.core.common.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4685i {

    /* JADX INFO: renamed from: a */
    private static volatile C4685i f13808a;

    /* JADX INFO: renamed from: a */
    private static String m10827a(String str) {
        return str;
    }

    private C4685i() {
    }

    /* JADX INFO: renamed from: a */
    public static C4685i m10824a() {
        if (f13808a == null) {
            synchronized (C4685i.class) {
                try {
                    if (f13808a == null) {
                        f13808a = new C4685i();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f13808a;
    }

    /* JADX INFO: renamed from: a */
    public static String m10829a(boolean z) {
        String str;
        if (z) {
            str = m10838h() ? C4559i.e.f11363B : C4559i.e.f11385f;
        } else {
            str = m10838h() ? C4559i.e.f11364C : C4559i.e.f11386g;
        }
        String strM15210aD = "";
        if (ATSDK.isCnSDK()) {
            C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null) {
                strM15210aD = z ? c5263bM15374b.m15210aD() : c5263bM15374b.m15211aE();
            }
            C4598c.m8739a();
            return C4598c.m8754b(str, strM15210aD);
        }
        return C4598c.m8739a().m8781a(str, "", z);
    }

    /* JADX INFO: renamed from: b */
    public static String m10832b(boolean z) {
        String str;
        if (z) {
            str = m10838h() ? C4559i.e.f11365D : C4559i.e.f11387h;
        } else {
            str = m10838h() ? C4559i.e.f11366E : C4559i.e.f11388i;
        }
        String strM15210aD = "";
        if (ATSDK.isCnSDK()) {
            C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null) {
                strM15210aD = z ? c5263bM15374b.m15210aD() : c5263bM15374b.m15211aE();
            }
            C4598c.m8739a();
            return C4598c.m8754b(str, strM15210aD);
        }
        return C4598c.m8739a().m8781a(str, "", z);
    }

    /* JADX INFO: renamed from: b */
    public static String m10830b() {
        return m10838h() ? C4559i.e.f11371J : C4559i.e.f11393n;
    }

    /* JADX INFO: renamed from: o */
    private static String m10845o() {
        return C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11377P : C4559i.e.f11400u, "");
    }

    /* JADX INFO: renamed from: a */
    public static String m10826a(C5273l c5273l, boolean z) {
        if (z) {
            String strM15616R = c5273l.m15616R();
            c5273l.m15636aF();
            if (!TextUtils.isEmpty(strM15616R)) {
                return strM15616R;
            }
        }
        C4616ao c4616aoM15282u = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p()).m15282u();
        String strM8780a = C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11372K : C4559i.e.f11394o, C4875g.f14994i);
        return c4616aoM15282u != null ? m10828a(c4616aoM15282u.m9047c(), strM8780a) : strM8780a;
    }

    /* JADX INFO: renamed from: a */
    public static String m10825a(C5273l c5273l) {
        String strM15612N = c5273l.m15612N();
        return TextUtils.isEmpty(strM15612N) ? "" : strM15612N;
    }

    /* JADX INFO: renamed from: b */
    public static String m10831b(C5273l c5273l) {
        return c5273l.m15611M();
    }

    /* JADX INFO: renamed from: p */
    private static String m10846p() {
        C4616ao c4616aoM15282u = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p()).m15282u();
        String strM8780a = C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11373L : C4559i.e.f11395p, C4875g.f14994i);
        return c4616aoM15282u != null ? m10828a(c4616aoM15282u.m9045b(), strM8780a) : strM8780a;
    }

    /* JADX INFO: renamed from: q */
    private static String m10847q() {
        C4616ao c4616aoM15282u = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p()).m15282u();
        String strM8780a = C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11374M : C4559i.e.f11396q, C4875g.f14992g);
        return c4616aoM15282u != null ? m10828a(c4616aoM15282u.m9049d(), strM8780a) : strM8780a;
    }

    /* JADX INFO: renamed from: r */
    private static String m10848r() {
        C4616ao c4616aoM15282u = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p()).m15282u();
        String strM8780a = C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11375N : C4559i.e.f11397r, C4875g.f14994i);
        return c4616aoM15282u != null ? m10828a(c4616aoM15282u.m9043a(), strM8780a) : strM8780a;
    }

    /* JADX INFO: renamed from: c */
    public static String m10833c() {
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        String strM8780a = C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11376O : C4559i.e.f11399t, C4875g.f14992g);
        return c5263bM15374b != null ? m10828a(c5263bM15374b.m15279r(), strM8780a) : strM8780a;
    }

    /* JADX INFO: renamed from: d */
    public static String m10834d() {
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        String strM8780a = C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11370I : C4559i.e.f11392m, C4875g.f14992g);
        return c5263bM15374b != null ? m10828a(c5263bM15374b.m15230ab(), strM8780a) : strM8780a;
    }

    /* JADX INFO: renamed from: e */
    public static String m10835e() {
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        String strM8780a = C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11368G : C4559i.e.f11390k, C4875g.f14993h);
        return c5263bM15374b != null ? m10828a(c5263bM15374b.m15235ag(), strM8780a) : strM8780a;
    }

    /* JADX INFO: renamed from: s */
    private static String m10849s() {
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        String strM8780a = C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11369H : C4559i.e.f11391l, C4875g.f14992g);
        if (c5263bM15374b != null) {
            String strM15220aN = c5263bM15374b.m15220aN();
            if (!TextUtils.isEmpty(strM15220aN)) {
                if (strM15220aN.startsWith("http")) {
                    return strM15220aN + "/v2/open/anr";
                }
                return C5202p.m14644a(strM8780a, strM15220aN);
            }
        }
        return strM8780a;
    }

    /* JADX INFO: renamed from: f */
    public static String m10836f() {
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b != null) {
            return m10828a(c5263bM15374b.m15197X(), "https:///gdpr/PrivacyPolicySetting.html");
        }
        C4568r c4568rM8298c = C4569s.m8182b().m8298c();
        String gdprUrl = c4568rM8298c != null ? c4568rM8298c.getGdprUrl() : "";
        return !TextUtils.isEmpty(gdprUrl) ? gdprUrl : "https:///gdpr/PrivacyPolicySetting.html";
    }

    /* JADX INFO: renamed from: g */
    public static String m10837g() {
        return C4559i.e.f11402w;
    }

    /* JADX INFO: renamed from: a */
    private static String m10828a(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m10838h() {
        return C4569s.m8182b().m8236N() && C4569s.m8182b().m8235M();
    }

    /* JADX INFO: renamed from: t */
    private static String m10850t() {
        return C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11378Q : C4559i.e.f11405z, "");
    }

    /* JADX INFO: renamed from: i */
    public static String m10839i() {
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        String strM8780a = C4598c.m8739a().m8780a(m10838h() ? C4559i.e.f11367F : C4559i.e.f11389j, C4875g.f14996k);
        return c5263bM15374b != null ? m10828a(c5263bM15374b.m15246ar(), strM8780a) : strM8780a;
    }

    /* JADX INFO: renamed from: j */
    public static String m10840j() {
        C4568r c4568rM8298c = C4569s.m8182b().m8298c();
        String cdnUrl = c4568rM8298c != null ? c4568rM8298c.getCdnUrl() : "";
        if (TextUtils.isEmpty(cdnUrl)) {
            cdnUrl = "https://se.anythinktech.com/v2/open/ns";
        }
        C5263b c5263bM15349a = C5265d.m15349a();
        if (c5263bM15349a == null) {
            return cdnUrl;
        }
        String strM15190Q = c5263bM15349a.m15190Q();
        if (TextUtils.isEmpty(strM15190Q)) {
            return cdnUrl;
        }
        if (strM15190Q.startsWith("http")) {
            return strM15190Q + "/v2/open/ns";
        }
        return C5202p.m14644a(cdnUrl, strM15190Q);
    }

    /* JADX INFO: renamed from: k */
    public static String m10841k() {
        C5263b c5263bM15349a = C5265d.m15349a();
        C4568r c4568rM8298c = C4569s.m8182b().m8298c();
        String cdnTcpDm = (c4568rM8298c == null || c4568rM8298c.getOsDmEntity() == null) ? "" : c4568rM8298c.getOsDmEntity().getCdnTcpDm();
        if (TextUtils.isEmpty(cdnTcpDm)) {
            cdnTcpDm = C4559i.g.b.f11421c;
        }
        if (c5263bM15349a == null) {
            return cdnTcpDm;
        }
        String strM15250av = c5263bM15349a.m15250av();
        return !TextUtils.isEmpty(strM15250av) ? strM15250av : cdnTcpDm;
    }

    /* JADX INFO: renamed from: l */
    public static int m10842l() {
        int iM15251aw;
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        return (c5263bM15374b == null || (iM15251aw = c5263bM15374b.m15251aw()) <= 0) ? C4559i.g.b.f11419a : iM15251aw;
    }

    /* JADX INFO: renamed from: m */
    public static String m10843m() {
        String str = m10838h() ? C4559i.e.f11379R : C4559i.e.f11362A;
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b != null && !TextUtils.isEmpty(c5263bM15374b.m15252ax())) {
            return c5263bM15374b.m15252ax();
        }
        return C4598c.m8739a().m8780a(str, "");
    }

    /* JADX INFO: renamed from: n */
    public static String m10844n() {
        String strReplace;
        C4568r c4568rM8298c = C4569s.m8182b().m8298c();
        String cdnUrl = c4568rM8298c != null ? c4568rM8298c.getCdnUrl() : "";
        if (TextUtils.isEmpty(cdnUrl)) {
            strReplace = "https://se.anythinktech.com/v2/open/api_hb";
        } else {
            strReplace = cdnUrl.replace("/v2/open/ns", "/v2/open/api_hb");
        }
        C5263b c5263bM15349a = C5265d.m15349a();
        if (c5263bM15349a == null) {
            return strReplace;
        }
        String strM15190Q = c5263bM15349a.m15190Q();
        if (TextUtils.isEmpty(strM15190Q)) {
            return strReplace;
        }
        if (strM15190Q.startsWith("http")) {
            return strM15190Q + "/v2/open/api_hb";
        }
        return "https://" + strM15190Q + "/v2/open/api_hb";
    }

    /* JADX INFO: renamed from: u */
    private static String m10851u() {
        return m10841k();
    }

    /* JADX INFO: renamed from: v */
    private static int m10852v() {
        return m10842l();
    }
}
