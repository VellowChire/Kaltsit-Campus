package com.anythink.core.common.p164n.p166b.p167a.p169b;

import com.anythink.core.common.p164n.p166b.AbstractC5026r;
import com.anythink.core.common.p164n.p166b.C4936a;
import com.anythink.core.common.p164n.p166b.C5006ah;
import com.anythink.core.common.p164n.p166b.C5034z;
import com.anythink.core.common.p164n.p166b.InterfaceC5013e;
import com.anythink.core.common.p164n.p166b.InterfaceC5031w;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4953i;
import com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c;
import java.io.IOException;
import java.net.Socket;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.d */
/* JADX INFO: loaded from: classes2.dex */
final class C4948d {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f15593a = true;

    /* JADX INFO: renamed from: b */
    private final C4954j f15594b;

    /* JADX INFO: renamed from: c */
    private final C4936a f15595c;

    /* JADX INFO: renamed from: d */
    private final C4950f f15596d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC5013e f15597e;

    /* JADX INFO: renamed from: f */
    private final AbstractC5026r f15598f;

    /* JADX INFO: renamed from: g */
    private C4953i.a f15599g;

    /* JADX INFO: renamed from: h */
    private final C4953i f15600h;

    /* JADX INFO: renamed from: i */
    private C4949e f15601i;

    /* JADX INFO: renamed from: j */
    private boolean f15602j;

    /* JADX INFO: renamed from: k */
    private C5006ah f15603k;

    public C4948d(C4954j c4954j, C4950f c4950f, C4936a c4936a, InterfaceC5013e interfaceC5013e, AbstractC5026r abstractC5026r) {
        this.f15594b = c4954j;
        this.f15596d = c4950f;
        this.f15595c = c4936a;
        this.f15597e = interfaceC5013e;
        this.f15598f = abstractC5026r;
        this.f15600h = new C4953i(c4936a, c4950f.f15627a, interfaceC5013e, abstractC5026r);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC4958c m11992a(C5034z c5034z, InterfaceC5031w.a aVar, boolean z) {
        try {
            return m11989a(aVar.mo12153d(), aVar.mo12154e(), aVar.mo12155f(), c5034z.m12961b(), c5034z.m12975p(), z).m12005a(c5034z, aVar);
        } catch (C4952h e) {
            m11993b();
            throw e;
        } catch (IOException e2) {
            m11993b();
            throw new C4952h(e2);
        }
    }

    /* JADX INFO: renamed from: a */
    private C4949e m11989a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws Throwable {
        while (true) {
            C4949e c4949eM11988a = m11988a(i, i2, i3, i4, z);
            synchronized (this.f15596d) {
                if (c4949eM11988a.f15610d == 0 && !c4949eM11988a.m12020g()) {
                    return c4949eM11988a;
                }
                if (c4949eM11988a.m12014a(z2)) {
                    return c4949eM11988a;
                }
                c4949eM11988a.m12018e();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private C4949e m11988a(int i, int i2, int i3, int i4, boolean z) throws Throwable {
        Socket socketMo12015b;
        Socket socketM12058e;
        C4949e c4949e;
        boolean z2;
        C5006ah c5006ahM12044b;
        boolean z3;
        List<C5006ah> listM12045c;
        C4953i.a aVar;
        synchronized (this.f15596d) {
            try {
                if (this.f15594b.m12063j()) {
                    throw new IOException("Canceled");
                }
                this.f15602j = false;
                C4954j c4954j = this.f15594b;
                C4949e c4949e2 = c4954j.f15648a;
                socketMo12015b = null;
                socketM12058e = (c4949e2 == null || !c4949e2.f15608b) ? null : c4954j.m12058e();
                C4954j c4954j2 = this.f15594b;
                c4949e = c4954j2.f15648a;
                if (c4949e == null) {
                    c4949e = null;
                }
                if (c4949e != null) {
                    z2 = false;
                    c5006ahM12044b = null;
                } else if (this.f15596d.m12026a(this.f15595c, c4954j2, null, false)) {
                    c4949e = this.f15594b.f15648a;
                    c5006ahM12044b = null;
                    z2 = true;
                } else {
                    c5006ahM12044b = this.f15603k;
                    if (c5006ahM12044b != null) {
                        this.f15603k = null;
                    } else {
                        if (m11990e()) {
                            c5006ahM12044b = this.f15594b.f15648a.mo12007a();
                        }
                        z2 = false;
                        c5006ahM12044b = null;
                    }
                    z2 = false;
                }
            } finally {
            }
        }
        C4955c.m12087a(socketM12058e);
        if (c4949e != null) {
            return c4949e;
        }
        if (c5006ahM12044b != null || ((aVar = this.f15599g) != null && aVar.m12043a())) {
            z3 = false;
        } else {
            this.f15599g = this.f15600h.m12042b();
            z3 = true;
        }
        synchronized (this.f15596d) {
            try {
                if (this.f15594b.m12063j()) {
                    throw new IOException("Canceled");
                }
                if (z3) {
                    listM12045c = this.f15599g.m12045c();
                    if (this.f15596d.m12026a(this.f15595c, this.f15594b, listM12045c, false)) {
                        c4949e = this.f15594b.f15648a;
                        z2 = true;
                    }
                } else {
                    listM12045c = null;
                }
                if (!z2) {
                    if (c5006ahM12044b == null) {
                        c5006ahM12044b = this.f15599g.m12044b();
                    }
                    c4949e = new C4949e(this.f15596d, c5006ahM12044b);
                    this.f15601i = c4949e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            return c4949e;
        }
        c4949e.m12008a(i, i2, i3, i4, z);
        this.f15596d.f15627a.m12031b(c4949e.mo12007a());
        synchronized (this.f15596d) {
            try {
                this.f15601i = null;
                if (this.f15596d.m12026a(this.f15595c, this.f15594b, listM12045c, true)) {
                    c4949e.f15608b = true;
                    socketMo12015b = c4949e.mo12015b();
                    c4949e = this.f15594b.f15648a;
                    this.f15603k = c5006ahM12044b;
                } else {
                    this.f15596d.m12025a(c4949e);
                    this.f15594b.m12053a(c4949e);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C4955c.m12087a(socketMo12015b);
        return c4949e;
    }

    /* JADX INFO: renamed from: a */
    public final C4949e m11991a() {
        if (f15593a || Thread.holdsLock(this.f15596d)) {
            return this.f15601i;
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: b */
    public final void m11993b() {
        if (!f15593a && Thread.holdsLock(this.f15596d)) {
            throw new AssertionError();
        }
        synchronized (this.f15596d) {
            this.f15602j = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m11994c() {
        boolean z;
        synchronized (this.f15596d) {
            z = this.f15602j;
        }
        return z;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11995d() {
        synchronized (this.f15596d) {
            try {
                boolean z = true;
                if (this.f15603k != null) {
                    return true;
                }
                if (m11990e()) {
                    this.f15603k = this.f15594b.f15648a.mo12007a();
                    return true;
                }
                C4953i.a aVar = this.f15599g;
                if ((aVar == null || !aVar.m12043a()) && !this.f15600h.m12041a()) {
                    z = false;
                }
                return z;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m11990e() {
        C4949e c4949e = this.f15594b.f15648a;
        return c4949e != null && c4949e.f15609c == 0 && C4955c.m12088a(c4949e.mo12007a().m12606a().m11874a(), this.f15595c.m11874a());
    }
}
