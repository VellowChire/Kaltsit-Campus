package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p168a.C4938a;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4945a;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4954j;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4956a;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4957b;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4962g;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4965j;
import com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c;
import com.anythink.core.common.p164n.p179c.C5058x;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.ac */
/* JADX INFO: loaded from: classes2.dex */
final class C5001ac implements InterfaceC5013e {

    /* JADX INFO: renamed from: a */
    final C5034z f16117a;

    /* JADX INFO: renamed from: b */
    final C5002ad f16118b;

    /* JADX INFO: renamed from: c */
    final boolean f16119c;

    /* JADX INFO: renamed from: d */
    private C4954j f16120d;

    /* JADX INFO: renamed from: e */
    private boolean f16121e;

    private C5001ac(C5034z c5034z, C5002ad c5002ad, boolean z) {
        this.f16117a = c5034z;
        this.f16118b = c5002ad;
        this.f16119c = z;
    }

    /* JADX INFO: renamed from: a */
    public static C5001ac m12497a(C5034z c5034z, C5002ad c5002ad, boolean z) {
        C5001ac c5001ac = new C5001ac(c5034z, c5002ad, z);
        c5001ac.f16120d = new C4954j(c5034z, c5001ac);
        return c5001ac;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5013e
    /* JADX INFO: renamed from: a */
    public final C5002ad mo12499a() {
        return this.f16118b;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5013e
    /* JADX INFO: renamed from: b */
    public final C5004af mo12501b() {
        synchronized (this) {
            if (this.f16121e) {
                throw new IllegalStateException("Already Executed");
            }
            this.f16121e = true;
        }
        this.f16120d.m12055b();
        this.f16120d.m12057d();
        try {
            this.f16117a.f16512c.m12763a(this);
            return m12509j();
        } finally {
            this.f16117a.f16512c.m12765b(this);
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5013e
    /* JADX INFO: renamed from: a */
    public final void mo12500a(InterfaceC5014f interfaceC5014f) {
        synchronized (this) {
            if (this.f16121e) {
                throw new IllegalStateException("Already Executed");
            }
            this.f16121e = true;
        }
        this.f16120d.m12057d();
        this.f16117a.f16512c.m12762a(new a(interfaceC5014f));
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5013e
    /* JADX INFO: renamed from: c */
    public final void mo12502c() {
        this.f16120d.m12062i();
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5013e
    /* JADX INFO: renamed from: f */
    public final C5058x mo12505f() {
        return this.f16120d.m12050a();
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5013e
    /* JADX INFO: renamed from: d */
    public final synchronized boolean mo12503d() {
        return this.f16121e;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5013e
    /* JADX INFO: renamed from: e */
    public final boolean mo12504e() {
        return this.f16120d.m12063j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5013e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C5001ac mo12506g() {
        return m12497a(this.f16117a, this.f16118b, this.f16119c);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.ac$a */
    public final class a extends AbstractRunnableC4944b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ boolean f16122a = true;

        /* JADX INFO: renamed from: d */
        private final InterfaceC5014f f16124d;

        /* JADX INFO: renamed from: e */
        private volatile AtomicInteger f16125e;

        public a(InterfaceC5014f interfaceC5014f) {
            super("%s %s", C4999aa.f16108a, C5001ac.this.m12508i());
            this.f16125e = new AtomicInteger(0);
            this.f16124d = interfaceC5014f;
        }

        /* JADX INFO: renamed from: a */
        public final AtomicInteger m12512a() {
            return this.f16125e;
        }

        /* JADX INFO: renamed from: a */
        public final void m12513a(a aVar) {
            this.f16125e = aVar.f16125e;
        }

        /* JADX INFO: renamed from: b */
        public final String m12515b() {
            return C5001ac.this.f16118b.f16126a.f16463m;
        }

        /* JADX INFO: renamed from: d */
        private C5002ad m12510d() {
            return C5001ac.this.f16118b;
        }

        /* JADX INFO: renamed from: e */
        private C5001ac m12511e() {
            return C5001ac.this;
        }

        /* JADX INFO: renamed from: a */
        public final void m12514a(ExecutorService executorService) {
            if (!f16122a && Thread.holdsLock(C5001ac.this.f16117a.f16512c)) {
                throw new AssertionError();
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    C5001ac.this.f16120d.m12052a(interruptedIOException);
                    this.f16124d.mo11575a(interruptedIOException);
                    C5001ac.this.f16117a.f16512c.m12764b(this);
                }
            } catch (Throwable th) {
                C5001ac.this.f16117a.f16512c.m12764b(this);
                throw th;
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
        /* JADX INFO: renamed from: c */
        public final void mo11962c() {
            boolean z;
            Throwable th;
            IOException e;
            C5024p c5024p;
            C5001ac.this.f16120d.m12055b();
            try {
                try {
                    z = true;
                    try {
                        this.f16124d.mo11574a(C5001ac.this.m12509j());
                        c5024p = C5001ac.this.f16117a.f16512c;
                    } catch (IOException e2) {
                        e = e2;
                        if (z) {
                            C4986c.m12420e().mo12403a(4, "Callback failure for " + C5001ac.this.m12507h(), e);
                        } else {
                            this.f16124d.mo11575a(e);
                        }
                        c5024p = C5001ac.this.f16117a.f16512c;
                    } catch (Throwable th2) {
                        th = th2;
                        C5001ac.this.mo12502c();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to ".concat(String.valueOf(th)));
                            iOException.addSuppressed(th);
                            this.f16124d.mo11575a(iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    C5001ac.this.f16117a.f16512c.m12764b(this);
                    throw th3;
                }
            } catch (IOException e3) {
                z = false;
                e = e3;
            } catch (Throwable th4) {
                z = false;
                th = th4;
            }
            c5024p.m12764b(this);
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m12507h() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f16120d.m12063j() ? "canceled " : "");
        sb.append(this.f16119c ? "web socket" : "call");
        sb.append(" to ");
        sb.append(m12508i());
        return sb.toString();
    }

    /* JADX INFO: renamed from: i */
    public final String m12508i() {
        return this.f16118b.f16126a.m12883l();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5004af m12509j() throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f16117a.f16516g);
        arrayList.add(new C4965j(this.f16117a));
        arrayList.add(new C4956a(this.f16117a.f16520k));
        C5034z c5034z = this.f16117a;
        C5011c c5011c = c5034z.f16521l;
        arrayList.add(new C4938a(c5011c != null ? c5011c.f16195a : c5034z.f16522m));
        arrayList.add(new C4945a(this.f16117a));
        if (!this.f16119c) {
            arrayList.addAll(this.f16117a.f16517h);
        }
        arrayList.add(new C4957b(this.f16119c));
        C4954j c4954j = this.f16120d;
        C5002ad c5002ad = this.f16118b;
        C5034z c5034z2 = this.f16117a;
        C4962g c4962g = new C4962g(arrayList, c4954j, null, 0, c5002ad, this, c5034z2.f16508A, c5034z2.f16509B, c5034z2.f16510C);
        boolean z = false;
        try {
            C5004af c5004afMo12146a = c4962g.mo12146a(this.f16118b);
            if (this.f16120d.m12063j()) {
                C4955c.m12084a(c5004afMo12146a);
                throw new IOException("Canceled");
            }
            this.f16120d.m12052a((IOException) null);
            return c5004afMo12146a;
        } catch (IOException e) {
            try {
                throw this.f16120d.m12052a(e);
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    this.f16120d.m12052a((IOException) null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z) {
            }
            throw th;
        }
    }
}
