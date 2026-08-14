package com.anythink.core.common;

import android.content.Context;
import android.util.Log;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.AdError;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4654bz;
import com.anythink.core.common.p121h.C4659cd;
import com.anythink.core.common.p181p.InterfaceC5070d;
import com.anythink.core.common.p183r.C5084g;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C4922n {

    /* JADX INFO: renamed from: a */
    String f15386a;

    /* JADX INFO: renamed from: b */
    String f15387b;

    /* JADX INFO: renamed from: e */
    private List<InterfaceC4551a> f15390e;

    /* JADX INFO: renamed from: c */
    private final String f15388c = C4922n.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    private final Object f15389d = new Object();

    /* JADX INFO: renamed from: f */
    private InterfaceC4551a f15391f = new InterfaceC4551a() { // from class: com.anythink.core.common.n.1
        @Override // com.anythink.core.common.p117d.InterfaceC4551a
        public final void onAdLoaded() {
            synchronized (C4922n.this.f15389d) {
                try {
                    if (C4922n.this.f15390e != null) {
                        Iterator it = C4922n.this.f15390e.iterator();
                        while (it.hasNext()) {
                            InterfaceC4551a interfaceC4551a = (InterfaceC4551a) it.next();
                            if (interfaceC4551a != null) {
                                C4922n c4922n = C4922n.this;
                                C5170aa.m14281a(c4922n.f15386a, String.valueOf(c4922n.f15387b), C4559i.s.f11483F, C4559i.s.f11496m, "[listener:" + interfaceC4551a.toString() + "]");
                                interfaceC4551a.onAdLoaded();
                                it.remove();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.anythink.core.common.p117d.InterfaceC4551a
        public final void onAdLoadFail(AdError adError) {
            synchronized (C4922n.this.f15389d) {
                try {
                    Iterator it = C4922n.this.f15390e.iterator();
                    while (it.hasNext()) {
                        InterfaceC4551a interfaceC4551a = (InterfaceC4551a) it.next();
                        if (interfaceC4551a != null) {
                            C4922n c4922n = C4922n.this;
                            C5170aa.m14281a(c4922n.f15386a, String.valueOf(c4922n.f15387b), C4559i.s.f11483F, C4559i.s.f11497n, "returned no eligible ads from any mediated networks. [listener:" + interfaceC4551a.toString() + "]");
                            interfaceC4551a.onAdLoadFail(adError);
                            it.remove();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* JADX INFO: renamed from: a */
    private void m11803a(String str, String str2) {
        this.f15386a = str;
        this.f15387b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final void m11808a(InterfaceC4551a interfaceC4551a) {
        synchronized (this.f15389d) {
            try {
                if (this.f15390e == null) {
                    this.f15390e = new ArrayList();
                }
                if (interfaceC4551a == null) {
                    return;
                }
                Iterator<InterfaceC4551a> it = this.f15390e.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    if (it.next() == interfaceC4551a) {
                        z = true;
                    }
                }
                if (!z) {
                    this.f15390e.add(interfaceC4551a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11809b(InterfaceC4551a interfaceC4551a) {
        synchronized (this.f15389d) {
            try {
                List<InterfaceC4551a> list = this.f15390e;
                if (list == null) {
                    return;
                }
                list.remove(interfaceC4551a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.anythink.core.common.d.c, com.anythink.core.common.n] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX INFO: renamed from: a */
    public final void m11806a(int i, C4619ar c4619ar, C4659cd c4659cd, int i2) {
        ?? r7;
        boolean zM9921o;
        C5273l c5273l;
        InterfaceC5070d interfaceC5070d;
        C5273l c5273lM15749a;
        C5273l c5273lM9907a;
        C4575f c4575fM13867a = C5125t.m13864a().m13867a(this.f15386a, String.valueOf(this.f15387b));
        if (c4659cd != null && i2 != 10 && (c5273lM9907a = c4659cd.m9907a()) != null) {
            if (c5273lM9907a.m15732p() == 1) {
                if (i == 1 && c4575fM13867a != null) {
                    c4575fM13867a.m8440a(new C4654bz(System.currentTimeMillis(), c4659cd.m9919m()), c5273lM9907a);
                }
            } else if (c4575fM13867a != null) {
                c4575fM13867a.m8440a(new C4654bz(System.currentTimeMillis(), c4659cd.m9919m()), c5273lM9907a);
            }
        }
        if (c4575fM13867a != null) {
            c4575fM13867a.m8455e();
        }
        boolean z = (i2 == 13 || (c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(this.f15386a)) == null || c4575fM13867a == null || ATAdxSetting.getInstance().isAdxNetworkMode(this.f15386a) || c5273lM15749a.m15732p() != 1 || c4575fM13867a.m8451c() >= c5273lM15749a.m15733q()) ? false : true;
        this.f15391f.onAdLoaded();
        if (c4619ar.f12584c == 9 || i == 3 || !z || c4575fM13867a == null) {
            r7 = 0;
        } else {
            C4619ar c4619arM9079c = c4619ar.m9079c();
            c4619arM9079c.f12584c = 9;
            c4619arM9079c.f12586e = null;
            c4619arM9079c.f12585d = null;
            r7 = 0;
            c4575fM13867a.m8437a(C4569s.m8182b().m8317g(), this.f15387b, this.f15386a, c4619arM9079c, (InterfaceC4551a) null);
        }
        if (i == 1 && c4619ar.m9081e() && c4575fM13867a != null && (interfaceC5070d = c4575fM13867a.f11920j) != null) {
            interfaceC5070d.mo13329c();
        }
        if (!c4619ar.m9080d()) {
            if (c4659cd == null) {
                zM9921o = i == 3;
            } else {
                zM9921o = c4659cd.m9921o();
            }
            if (zM9921o) {
                C5275n c5275nM15745a = C5275n.m15745a(C4569s.m8182b().m8317g());
                C5273l c5273lM15759d = c5275nM15745a.m15759d(this.f15386a);
                C5273l c5273lM15760e = c5273lM15759d == null ? c5275nM15745a.m15760e(this.f15386a) : c5273lM15759d;
                zM9921o = c5273lM15760e != null && c5273lM15760e.m15696bd();
                c5273l = c5273lM15760e;
            } else {
                c5273l = r7;
            }
            if (zM9921o) {
                int i3 = c5273l.m15646aP() ? 13 : 14;
                C4575f c4575fM8382a = C4575f.m8382a(c4619ar.m9075a(), this.f15386a, this.f15387b);
                C4619ar c4619arM9079c2 = c4619ar.m9079c();
                c4619arM9079c2.f12584c = i3;
                c4619arM9079c2.f12586e = r7;
                c4619arM9079c2.f12585d = r7;
                c4575fM8382a.m8437a(c4619ar.m9075a(), this.f15387b, this.f15386a, c4619arM9079c2, (InterfaceC4551a) null);
            }
        }
        m11802a(c4659cd, c4619ar);
    }

    /* JADX INFO: renamed from: a */
    public final void m11807a(int i, final C4619ar c4619ar, C4659cd c4659cd, AdError adError) {
        boolean zIsMgWin;
        final C4575f c4575fM13867a = C5125t.m13864a().m13867a(this.f15386a, String.valueOf(this.f15387b));
        try {
            zIsMgWin = c4619ar.m9078b().getPreLoadInfo().getMgComparedResult().isMgWin();
        } catch (Throwable unused) {
            zIsMgWin = false;
        }
        if (c4659cd != null && i == 2 && c4659cd.m9908b() && !zIsMgWin) {
            if (c4575fM13867a != null && !C5125t.m13864a().m13884e(this.f15386a)) {
                C4569s.m8182b();
                C4569s.m8187b(new Runnable() { // from class: com.anythink.core.common.n.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4619ar c4619arM9079c = c4619ar.m9079c();
                        c4619arM9079c.f12584c = 8;
                        c4619arM9079c.f12586e = null;
                        c4619arM9079c.f12585d = null;
                        C4575f c4575f = c4575fM13867a;
                        Context contextM8317g = C4569s.m8182b().m8317g();
                        C4922n c4922n = C4922n.this;
                        c4575f.m8437a(contextM8317g, c4922n.f15387b, c4922n.f15386a, c4619arM9079c, (InterfaceC4551a) null);
                    }
                }, c4659cd.m9909c());
            }
        } else {
            if (i != 3 && c4575fM13867a != null) {
                c4575fM13867a.m8456f();
            }
            this.f15391f.onAdLoadFail(adError);
        }
        if (c4575fM13867a != null && c4619ar.m9081e()) {
            c4575fM13867a.m8438a(adError);
        }
        if (i != 2 && ATSDK.isNetworkLogDebug()) {
            Log.e("anythink", "ad load failed: " + this.f15386a + ", " + adError.printStackTrace());
        }
        m11802a(c4659cd, c4619ar);
    }

    /* JADX INFO: renamed from: a */
    private static void m11802a(C4659cd c4659cd, C4619ar c4619ar) {
        C5263b c5263bM15374b;
        C5084g c5084gM15267g;
        if (c4659cd == null || (c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p())) == null || (c5084gM15267g = c5263bM15374b.m15267g()) == null || !C5162v.m14189a().m14239a(c4659cd.m9907a())) {
            return;
        }
        C5162v.m14189a().m14236a(c5084gM15267g, c4659cd.m9907a(), c4619ar);
    }

    /* JADX INFO: renamed from: a */
    private boolean m11804a(C4575f c4575f, int i) {
        C5273l c5273lM15749a;
        return (i == 13 || (c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(this.f15386a)) == null || c4575f == null || ATAdxSetting.getInstance().isAdxNetworkMode(this.f15386a) || c5273lM15749a.m15732p() != 1 || c4575f.m8451c() >= c5273lM15749a.m15733q()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private void m11801a(int i, C4619ar c4619ar, C4659cd c4659cd) {
        boolean zM9921o;
        C5273l c5273lM15759d;
        if (c4619ar == null || c4619ar.m9080d()) {
            return;
        }
        boolean z = false;
        if (c4659cd == null) {
            zM9921o = i == 3;
        } else {
            zM9921o = c4659cd.m9921o();
        }
        if (zM9921o) {
            C5275n c5275nM15745a = C5275n.m15745a(C4569s.m8182b().m8317g());
            c5273lM15759d = c5275nM15745a.m15759d(this.f15386a);
            if (c5273lM15759d == null) {
                c5273lM15759d = c5275nM15745a.m15760e(this.f15386a);
            }
            if (c5273lM15759d != null && c5273lM15759d.m15696bd()) {
                z = true;
            }
            zM9921o = z;
        } else {
            c5273lM15759d = null;
        }
        if (zM9921o) {
            int i2 = c5273lM15759d.m15646aP() ? 13 : 14;
            C4575f c4575fM8382a = C4575f.m8382a(c4619ar.m9075a(), this.f15386a, this.f15387b);
            C4619ar c4619arM9079c = c4619ar.m9079c();
            c4619arM9079c.f12584c = i2;
            c4619arM9079c.f12586e = null;
            c4619arM9079c.f12585d = null;
            c4575fM8382a.m8437a(c4619ar.m9075a(), this.f15387b, this.f15386a, c4619arM9079c, (InterfaceC4551a) null);
        }
    }
}
