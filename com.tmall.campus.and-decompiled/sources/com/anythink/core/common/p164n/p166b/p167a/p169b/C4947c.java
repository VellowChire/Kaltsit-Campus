package com.anythink.core.common.p164n.p166b.p167a.p169b;

import com.anythink.core.common.p164n.p166b.AbstractC5005ag;
import com.anythink.core.common.p164n.p166b.AbstractC5026r;
import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.InterfaceC5013e;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4963h;
import com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c;
import com.anythink.core.common.p164n.p166b.p167a.p178k.C4995a;
import com.anythink.core.common.p164n.p179c.AbstractC5042h;
import com.anythink.core.common.p164n.p179c.AbstractC5043i;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.InterfaceC5056v;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4947c {

    /* JADX INFO: renamed from: a */
    final C4954j f15577a;

    /* JADX INFO: renamed from: b */
    final InterfaceC5013e f15578b;

    /* JADX INFO: renamed from: c */
    final AbstractC5026r f15579c;

    /* JADX INFO: renamed from: d */
    final C4948d f15580d;

    /* JADX INFO: renamed from: e */
    final InterfaceC4958c f15581e;

    /* JADX INFO: renamed from: f */
    private boolean f15582f;

    /* JADX INFO: renamed from: k */
    private static void m11967k() {
    }

    /* JADX INFO: renamed from: l */
    private static void m11968l() {
    }

    public C4947c(C4954j c4954j, InterfaceC5013e interfaceC5013e, AbstractC5026r abstractC5026r, C4948d c4948d, InterfaceC4958c interfaceC4958c) {
        this.f15577a = c4954j;
        this.f15578b = interfaceC5013e;
        this.f15579c = abstractC5026r;
        this.f15580d = c4948d;
        this.f15581e = interfaceC4958c;
    }

    /* JADX INFO: renamed from: a */
    public final C4949e m11971a() {
        return this.f15581e.mo12106a();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m11977b() {
        return this.f15582f;
    }

    /* JADX INFO: renamed from: a */
    public final void m11975a(C5002ad c5002ad) throws IOException {
        try {
            this.f15581e.mo12109a(c5002ad);
        } catch (IOException e) {
            m11966a(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC5056v m11976b(C5002ad c5002ad) {
        this.f15582f = false;
        long jMo12555b = c5002ad.m12523d().mo12555b();
        return new a(this.f15581e.mo12108a(c5002ad, jMo12555b), jMo12555b);
    }

    /* JADX INFO: renamed from: c */
    public final void m11978c() throws IOException {
        try {
            this.f15581e.mo12111b();
        } catch (IOException e) {
            m11966a(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m11979d() throws IOException {
        try {
            this.f15581e.mo12112c();
        } catch (IOException e) {
            m11966a(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C5004af.a m11972a(boolean z) throws IOException {
        try {
            C5004af.a aVarMo12107a = this.f15581e.mo12107a(z);
            if (aVarMo12107a != null) {
                AbstractC4937a.f15492a.mo11891a(aVarMo12107a, this);
            }
            return aVarMo12107a;
        } catch (IOException e) {
            m11966a(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC5005ag m11973a(C5004af c5004af) throws IOException {
        try {
            String strM12565a = c5004af.m12565a("Content-Type");
            long jMo12105a = this.f15581e.mo12105a(c5004af);
            return new C4963h(strM12565a, jMo12105a, C5048n.m13228a(new b(this.f15581e.mo12110b(c5004af), jMo12105a)));
        } catch (IOException e) {
            m11966a(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: e */
    public final C5029u m11980e() {
        return this.f15581e.mo12113d();
    }

    /* JADX INFO: renamed from: m */
    private void m11969m() {
        this.f15577a.m12056c();
    }

    /* JADX INFO: renamed from: f */
    public final C4995a.e m11981f() {
        this.f15577a.m12056c();
        return this.f15581e.mo12106a().m12006a(this);
    }

    /* JADX INFO: renamed from: g */
    public final void m11982g() {
        m11974a(true, true, null);
    }

    /* JADX INFO: renamed from: h */
    public final void m11983h() {
        this.f15581e.mo12106a().m12018e();
    }

    /* JADX INFO: renamed from: n */
    private void m11970n() {
        this.f15581e.mo12114e();
    }

    /* JADX INFO: renamed from: i */
    public final void m11984i() {
        this.f15581e.mo12114e();
        this.f15577a.m12051a(this, true, true, null);
    }

    /* JADX INFO: renamed from: a */
    private void m11966a(IOException iOException) {
        this.f15580d.m11993b();
        this.f15581e.mo12106a().m12011a(iOException);
    }

    /* JADX INFO: renamed from: a */
    public final IOException m11974a(boolean z, boolean z2, IOException iOException) {
        if (iOException != null) {
            m11966a(iOException);
        }
        return this.f15577a.m12051a(this, z2, z, iOException);
    }

    /* JADX INFO: renamed from: j */
    public final void m11985j() {
        this.f15577a.m12051a(this, true, false, null);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.c$a */
    public final class a extends AbstractC5042h {

        /* JADX INFO: renamed from: b */
        private boolean f15584b;

        /* JADX INFO: renamed from: c */
        private long f15585c;

        /* JADX INFO: renamed from: d */
        private long f15586d;

        /* JADX INFO: renamed from: e */
        private boolean f15587e;

        public a(InterfaceC5056v interfaceC5056v, long j) {
            super(interfaceC5056v);
            this.f15585c = j;
        }

        @Override // com.anythink.core.common.p164n.p179c.AbstractC5042h, com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final void mo11955a(C5037c c5037c, long j) throws IOException {
            if (this.f15587e) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.f15585c;
            if (j2 != -1 && this.f15586d + j > j2) {
                throw new ProtocolException("expected " + this.f15585c + " bytes but received " + (this.f15586d + j));
            }
            try {
                super.mo11955a(c5037c, j);
                this.f15586d += j;
            } catch (IOException e) {
                throw m11986a(e);
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.AbstractC5042h, com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
        public final void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                throw m11986a(e);
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.AbstractC5042h, com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f15587e) {
                return;
            }
            this.f15587e = true;
            long j = this.f15585c;
            if (j != -1 && this.f15586d != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                m11986a(null);
            } catch (IOException e) {
                throw m11986a(e);
            }
        }

        /* JADX INFO: renamed from: a */
        private IOException m11986a(IOException iOException) {
            if (this.f15584b) {
                return iOException;
            }
            this.f15584b = true;
            return C4947c.this.m11974a(false, true, iOException);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.c$b */
    public final class b extends AbstractC5043i {

        /* JADX INFO: renamed from: b */
        private final long f15589b;

        /* JADX INFO: renamed from: c */
        private long f15590c;

        /* JADX INFO: renamed from: d */
        private boolean f15591d;

        /* JADX INFO: renamed from: e */
        private boolean f15592e;

        public b(InterfaceC5057w interfaceC5057w, long j) {
            super(interfaceC5057w);
            this.f15589b = j;
            if (j == 0) {
                m11987a(null);
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.AbstractC5043i, com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a_ */
        public final long mo11903a_(C5037c c5037c, long j) throws IOException {
            if (this.f15592e) {
                throw new IllegalStateException("closed");
            }
            try {
                long jMo11903a_ = m13206b().mo11903a_(c5037c, j);
                if (jMo11903a_ == -1) {
                    m11987a(null);
                    return -1L;
                }
                long j2 = this.f15590c + jMo11903a_;
                long j3 = this.f15589b;
                if (j3 != -1 && j2 > j3) {
                    throw new ProtocolException("expected " + this.f15589b + " bytes but received " + j2);
                }
                this.f15590c = j2;
                if (j2 == j3) {
                    m11987a(null);
                }
                return jMo11903a_;
            } catch (IOException e) {
                throw m11987a(e);
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.AbstractC5043i, com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f15592e) {
                return;
            }
            this.f15592e = true;
            try {
                super.close();
                m11987a(null);
            } catch (IOException e) {
                throw m11987a(e);
            }
        }

        /* JADX INFO: renamed from: a */
        private IOException m11987a(IOException iOException) {
            if (this.f15591d) {
                return iOException;
            }
            this.f15591d = true;
            return C4947c.this.m11974a(true, false, iOException);
        }
    }
}
