package com.anythink.core.common.p183r;

import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.AdError;
import com.anythink.core.common.C4575f;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4662d;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p190t.C5129d;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;
import com.anythink.core.p215e.C5273l;

/* JADX INFO: renamed from: com.anythink.core.common.r.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5080c {

    /* JADX INFO: renamed from: l */
    private static final String f16795l = "c";

    /* JADX INFO: renamed from: a */
    String f16796a;

    /* JADX INFO: renamed from: b */
    C5085h f16797b;

    /* JADX INFO: renamed from: c */
    int f16798c;

    /* JADX INFO: renamed from: d */
    InterfaceC5081d f16799d;

    /* JADX INFO: renamed from: e */
    int f16800e;

    /* JADX INFO: renamed from: f */
    boolean f16801f;

    /* JADX INFO: renamed from: g */
    long f16802g;

    /* JADX INFO: renamed from: h */
    String f16803h;

    /* JADX INFO: renamed from: i */
    boolean f16804i;

    /* JADX INFO: renamed from: j */
    Boolean f16805j;

    /* JADX INFO: renamed from: k */
    InterfaceRunnableC5127b f16806k;

    /* JADX INFO: renamed from: m */
    private ATAdRequest f16807m;

    public C5080c(String str) {
        this.f16796a = str;
        this.f16803h = str + "_" + hashCode();
    }

    /* JADX INFO: renamed from: a */
    public final void m13392a(C5079b c5079b) {
        C5085h c5085h = c5079b.f16789a;
        this.f16797b = c5085h;
        this.f16798c = c5079b.f16790b;
        this.f16800e = c5085h.f16829a;
        this.f16799d = c5079b.f16793e;
        this.f16801f = c5079b.f16791c;
        this.f16802g = c5079b.f16792d;
        this.f16807m = c5079b.f16794f;
    }

    /* JADX INFO: renamed from: a */
    public final String m13391a() {
        return this.f16803h;
    }

    /* JADX INFO: renamed from: a */
    private void m13382a(Boolean bool) {
        this.f16805j = bool;
    }

    /* JADX INFO: renamed from: f */
    private Boolean m13384f() {
        return this.f16805j;
    }

    /* JADX INFO: renamed from: g */
    private void m13385g() {
        if (this.f16801f && this.f16802g != -1) {
            this.f16806k = new AnonymousClass1();
            C5129d.m13894a().mo13889a(this.f16806k, this.f16802g, false);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.r.c$1, reason: invalid class name */
    public class AnonymousClass1 implements InterfaceRunnableC5127b {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C5080c.this.m13389k();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m13386h() {
        if (this.f16806k != null) {
            C5129d.m13894a().mo13887a(this.f16806k);
        }
    }

    /* JADX INFO: renamed from: i */
    private C4575f m13387i() {
        return C4575f.m8382a(C4569s.m8182b().m8317g(), this.f16796a, String.valueOf(this.f16800e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public synchronized void m13388j() {
        m13386h();
        InterfaceC5081d interfaceC5081d = this.f16799d;
        if (interfaceC5081d != null) {
            interfaceC5081d.mo13397a(this.f16803h, this.f16797b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m13379a(AdError adError) {
        m13386h();
        InterfaceC5081d interfaceC5081d = this.f16799d;
        if (interfaceC5081d != null) {
            interfaceC5081d.mo13398a(this.f16803h, this.f16797b, adError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public synchronized void m13389k() {
        InterfaceC5081d interfaceC5081d = this.f16799d;
        if (interfaceC5081d != null) {
            interfaceC5081d.mo13399b(this.f16803h, this.f16797b);
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m13395d() {
        return this.f16798c;
    }

    /* JADX INFO: renamed from: e */
    public final String m13396e() {
        return this.f16796a;
    }

    /* JADX INFO: renamed from: l */
    private C4619ar m13390l() {
        C4662d c4662d;
        C4619ar c4619ar = new C4619ar();
        c4619ar.m9076a(C4569s.m8182b().m8237O());
        c4619ar.f12584c = this.f16798c;
        c4619ar.m9077a(this.f16807m);
        C5085h c5085h = this.f16797b;
        if (c5085h != null) {
            C4672n c4672n = c5085h.f16835g;
            C4619ar c4619ar2 = c5085h.f16834f;
            C5273l c5273l = c5085h.f16836h;
            C5084g c5084g = c5085h.f16838j;
            if (c4619ar2 != null) {
                c4662d = c4619ar2.f12590i;
                if (c4662d == null) {
                    c4662d = new C4662d();
                }
                c4662d.m9975a(c4619ar2.f12582a);
            } else {
                c4662d = new C4662d();
                if (this.f16798c == 17) {
                    c4662d.m9979b(c4672n != null ? 1 : 2);
                }
            }
            c4662d.m9973a(this.f16797b.f16837i);
            if (c4672n != null) {
                c4662d.m9976a(c4672n.m9532aO(), c4672n.m10175Z(), c4672n.m9530aM());
            } else if (c5273l != null) {
                c4662d.m9976a(c5273l.m15725i(), c5273l.m15676aw(), c5273l.m15660ag());
            }
            if (c5084g != null) {
                c4662d.m9980b(c5084g.m13415h());
                c4662d.m9974a(c5084g.m13413f());
                c4662d.m9977a(c5084g.m13418k());
            }
        } else {
            c4662d = null;
        }
        c4619ar.f12590i = c4662d;
        return c4619ar;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13393b() {
        return this.f16805j == null || !this.f16804i;
    }

    /* JADX INFO: renamed from: c */
    public final void m13394c() {
        C4662d c4662d;
        C4575f c4575fM8382a = C4575f.m8382a(C4569s.m8182b().m8317g(), this.f16796a, String.valueOf(this.f16800e));
        if (this.f16801f && this.f16802g != -1) {
            this.f16806k = new AnonymousClass1();
            C5129d.m13894a().mo13889a(this.f16806k, this.f16802g, false);
        }
        C4619ar c4619ar = new C4619ar();
        c4619ar.m9076a(C4569s.m8182b().m8237O());
        c4619ar.f12584c = this.f16798c;
        c4619ar.m9077a(this.f16807m);
        C5085h c5085h = this.f16797b;
        if (c5085h != null) {
            C4672n c4672n = c5085h.f16835g;
            C4619ar c4619ar2 = c5085h.f16834f;
            C5273l c5273l = c5085h.f16836h;
            C5084g c5084g = c5085h.f16838j;
            if (c4619ar2 != null) {
                c4662d = c4619ar2.f12590i;
                if (c4662d == null) {
                    c4662d = new C4662d();
                }
                c4662d.m9975a(c4619ar2.f12582a);
            } else {
                c4662d = new C4662d();
                if (this.f16798c == 17) {
                    c4662d.m9979b(c4672n != null ? 1 : 2);
                }
            }
            c4662d.m9973a(this.f16797b.f16837i);
            if (c4672n != null) {
                c4662d.m9976a(c4672n.m9532aO(), c4672n.m10175Z(), c4672n.m9530aM());
            } else if (c5273l != null) {
                c4662d.m9976a(c5273l.m15725i(), c5273l.m15676aw(), c5273l.m15660ag());
            }
            if (c5084g != null) {
                c4662d.m9980b(c5084g.m13415h());
                c4662d.m9974a(c5084g.m13413f());
                c4662d.m9977a(c5084g.m13418k());
            }
        } else {
            c4662d = null;
        }
        c4619ar.f12590i = c4662d;
        c4575fM8382a.m8437a(C4569s.m8182b().m8317g(), String.valueOf(this.f16800e), this.f16796a, c4619ar, new InterfaceC4551a() { // from class: com.anythink.core.common.r.c.2
            @Override // com.anythink.core.common.p117d.InterfaceC4551a
            public final void onAdLoaded() {
                C5080c.this.m13388j();
            }

            @Override // com.anythink.core.common.p117d.InterfaceC4551a
            public final void onAdLoadFail(AdError adError) {
                C5080c.this.m13379a(adError);
            }
        });
    }
}
