package com.anythink.core.common.p164n.p166b.p167a.p169b;

import com.anythink.core.common.p164n.p166b.AbstractC5026r;
import com.anythink.core.common.p164n.p166b.C4936a;
import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5015g;
import com.anythink.core.common.p164n.p166b.C5030v;
import com.anythink.core.common.p164n.p166b.C5034z;
import com.anythink.core.common.p164n.p166b.InterfaceC5013e;
import com.anythink.core.common.p164n.p166b.InterfaceC5031w;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c;
import com.anythink.core.common.p164n.p179c.C5035a;
import com.anythink.core.common.p164n.p179c.C5058x;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4954j {

    /* JADX INFO: renamed from: b */
    static final /* synthetic */ boolean f15647b = true;

    /* JADX INFO: renamed from: a */
    public C4949e f15648a;

    /* JADX INFO: renamed from: c */
    private final C5034z f15649c;

    /* JADX INFO: renamed from: d */
    private final C4950f f15650d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC5013e f15651e;

    /* JADX INFO: renamed from: f */
    private final AbstractC5026r f15652f;

    /* JADX INFO: renamed from: g */
    private final C5035a f15653g;

    /* JADX INFO: renamed from: h */
    private Object f15654h;

    /* JADX INFO: renamed from: i */
    private C5002ad f15655i;

    /* JADX INFO: renamed from: j */
    private C4948d f15656j;

    /* JADX INFO: renamed from: k */
    private C4947c f15657k;

    /* JADX INFO: renamed from: l */
    private boolean f15658l;

    /* JADX INFO: renamed from: m */
    private boolean f15659m;

    /* JADX INFO: renamed from: n */
    private boolean f15660n;

    /* JADX INFO: renamed from: o */
    private boolean f15661o;

    /* JADX INFO: renamed from: p */
    private boolean f15662p;

    public C4954j(C5034z c5034z, InterfaceC5013e interfaceC5013e) {
        C5035a c5035a = new C5035a() { // from class: com.anythink.core.common.n.b.a.b.j.1
            @Override // com.anythink.core.common.p164n.p179c.C5035a
            /* JADX INFO: renamed from: a */
            public final void mo12064a() {
                C4954j.this.m12062i();
            }
        };
        this.f15653g = c5035a;
        this.f15649c = c5034z;
        this.f15650d = AbstractC4937a.f15492a.mo11889a(c5034z.m12972m());
        this.f15651e = interfaceC5013e;
        this.f15652f = c5034z.m12978s().mo12789a();
        c5035a.mo13210a(c5034z.m12960a(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: a */
    public final C5058x m12050a() {
        return this.f15653g;
    }

    /* JADX INFO: renamed from: b */
    public final void m12055b() {
        this.f15653g.m13024c();
    }

    /* JADX INFO: renamed from: c */
    public final void m12056c() {
        if (this.f15661o) {
            throw new IllegalStateException();
        }
        this.f15661o = true;
        this.f15653g.m13025d();
    }

    /* JADX INFO: renamed from: b */
    private IOException m12048b(IOException iOException) {
        if (this.f15661o || !this.f15653g.m13025d()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: d */
    public final void m12057d() {
        this.f15654h = C4986c.m12420e().mo12401a("response.body().close()");
    }

    /* JADX INFO: renamed from: a */
    public final void m12054a(C5002ad c5002ad) {
        SSLSocketFactory sSLSocketFactoryM12967h;
        HostnameVerifier hostnameVerifierM12968i;
        C5015g c5015gM12969j;
        C5002ad c5002ad2 = this.f15655i;
        if (c5002ad2 != null) {
            if (C4955c.m12088a(c5002ad2.m12518a(), c5002ad.m12518a()) && this.f15656j.m11995d()) {
                return;
            }
            if (this.f15657k != null) {
                throw new IllegalStateException();
            }
            if (this.f15656j != null) {
                m12047a((IOException) null, true);
                this.f15656j = null;
            }
        }
        this.f15655i = c5002ad;
        C4950f c4950f = this.f15650d;
        C5030v c5030vM12518a = c5002ad.m12518a();
        if (c5030vM12518a.m12874c()) {
            sSLSocketFactoryM12967h = this.f15649c.m12967h();
            hostnameVerifierM12968i = this.f15649c.m12968i();
            c5015gM12969j = this.f15649c.m12969j();
        } else {
            sSLSocketFactoryM12967h = null;
            hostnameVerifierM12968i = null;
            c5015gM12969j = null;
        }
        this.f15656j = new C4948d(this, c4950f, new C4936a(c5030vM12518a.m12877f(), c5030vM12518a.m12878g(), this.f15649c.m12965f(), this.f15649c.m12966g(), sSLSocketFactoryM12967h, hostnameVerifierM12968i, c5015gM12969j, this.f15649c.m12971l(), this.f15649c.m12962c(), this.f15649c.m12976q(), this.f15649c.m12977r(), this.f15649c.m12963d()), this.f15651e, this.f15652f);
    }

    /* JADX INFO: renamed from: a */
    private C4936a m12046a(C5030v c5030v) {
        SSLSocketFactory sSLSocketFactoryM12967h;
        HostnameVerifier hostnameVerifierM12968i;
        C5015g c5015gM12969j;
        if (c5030v.m12874c()) {
            sSLSocketFactoryM12967h = this.f15649c.m12967h();
            hostnameVerifierM12968i = this.f15649c.m12968i();
            c5015gM12969j = this.f15649c.m12969j();
        } else {
            sSLSocketFactoryM12967h = null;
            hostnameVerifierM12968i = null;
            c5015gM12969j = null;
        }
        return new C4936a(c5030v.m12877f(), c5030v.m12878g(), this.f15649c.m12965f(), this.f15649c.m12966g(), sSLSocketFactoryM12967h, hostnameVerifierM12968i, c5015gM12969j, this.f15649c.m12971l(), this.f15649c.m12962c(), this.f15649c.m12976q(), this.f15649c.m12977r(), this.f15649c.m12963d());
    }

    /* JADX INFO: renamed from: a */
    public final C4947c m12049a(InterfaceC5031w.a aVar, boolean z) {
        synchronized (this.f15650d) {
            if (this.f15662p) {
                throw new IllegalStateException("released");
            }
            if (this.f15657k != null) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
        }
        C4947c c4947c = new C4947c(this, this.f15651e, this.f15652f, this.f15656j, this.f15656j.m11992a(this.f15649c, aVar, z));
        synchronized (this.f15650d) {
            this.f15657k = c4947c;
            this.f15658l = false;
            this.f15659m = false;
        }
        return c4947c;
    }

    /* JADX INFO: renamed from: a */
    public final void m12053a(C4949e c4949e) {
        if (!f15647b && !Thread.holdsLock(this.f15650d)) {
            throw new AssertionError();
        }
        if (this.f15648a != null) {
            throw new IllegalStateException();
        }
        this.f15648a = c4949e;
        c4949e.f15611e.add(new a(this, this.f15654h));
    }

    /* JADX INFO: renamed from: e */
    public final Socket m12058e() {
        if (!f15647b && !Thread.holdsLock(this.f15650d)) {
            throw new AssertionError();
        }
        int size = this.f15648a.f15611e.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            if (this.f15648a.f15611e.get(i).get() == this) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException();
        }
        C4949e c4949e = this.f15648a;
        c4949e.f15611e.remove(i);
        this.f15648a = null;
        if (c4949e.f15611e.isEmpty()) {
            c4949e.f15612f = System.nanoTime();
            if (this.f15650d.m12028b(c4949e)) {
                return c4949e.mo12015b();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m12059f() {
        synchronized (this.f15650d) {
            try {
                if (this.f15662p) {
                    throw new IllegalStateException();
                }
                this.f15657k = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final IOException m12051a(C4947c c4947c, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        synchronized (this.f15650d) {
            try {
                C4947c c4947c2 = this.f15657k;
                if (c4947c != c4947c2) {
                    return iOException;
                }
                boolean z4 = true;
                if (z) {
                    z3 = !this.f15658l;
                    this.f15658l = true;
                } else {
                    z3 = false;
                }
                if (z2) {
                    if (!this.f15659m) {
                        z3 = true;
                    }
                    this.f15659m = true;
                }
                if (this.f15658l && this.f15659m && z3) {
                    c4947c2.m11971a().f15610d++;
                    this.f15657k = null;
                } else {
                    z4 = false;
                }
                return z4 ? m12047a(iOException, false) : iOException;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final IOException m12052a(IOException iOException) {
        synchronized (this.f15650d) {
            this.f15662p = true;
        }
        return m12047a(iOException, false);
    }

    /* JADX INFO: renamed from: a */
    private IOException m12047a(IOException iOException, boolean z) {
        Socket socketM12058e;
        boolean z2;
        synchronized (this.f15650d) {
            if (z) {
                try {
                    if (this.f15657k != null) {
                        throw new IllegalStateException("cannot release connection while it is in use");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            socketM12058e = (this.f15648a != null && this.f15657k == null && (z || this.f15662p)) ? m12058e() : null;
            z2 = this.f15662p && this.f15657k == null;
        }
        C4955c.m12087a(socketM12058e);
        if (!z2 || this.f15661o || !this.f15653g.m13025d()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12060g() {
        return this.f15656j.m11994c() && this.f15656j.m11995d();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m12061h() {
        boolean z;
        synchronized (this.f15650d) {
            z = this.f15657k != null;
        }
        return z;
    }

    /* JADX INFO: renamed from: i */
    public final void m12062i() {
        C4947c c4947c;
        C4949e c4949eM11991a;
        synchronized (this.f15650d) {
            try {
                this.f15660n = true;
                c4947c = this.f15657k;
                C4948d c4948d = this.f15656j;
                if (c4948d != null && c4948d.m11991a() != null) {
                    c4949eM11991a = this.f15656j.m11991a();
                } else {
                    c4949eM11991a = this.f15648a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c4947c != null) {
            c4947c.f15581e.mo12114e();
        } else if (c4949eM11991a != null) {
            c4949eM11991a.m12019f();
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12063j() {
        boolean z;
        synchronized (this.f15650d) {
            z = this.f15660n;
        }
        return z;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.j$a */
    public static final class a extends WeakReference<C4954j> {

        /* JADX INFO: renamed from: a */
        final Object f15664a;

        public a(C4954j c4954j, Object obj) {
            super(c4954j);
            this.f15664a = obj;
        }
    }
}
