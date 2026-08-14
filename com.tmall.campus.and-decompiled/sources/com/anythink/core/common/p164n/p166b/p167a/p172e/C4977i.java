package com.anythink.core.common.p164n.p166b.p167a.p172e;

import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p179c.C5035a;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5058x;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.anythink.core.common.p164n.p179c.InterfaceC5056v;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C4977i {

    /* JADX INFO: renamed from: j */
    static final /* synthetic */ boolean f15921j = true;

    /* JADX INFO: renamed from: a */
    long f15922a = 0;

    /* JADX INFO: renamed from: b */
    long f15923b;

    /* JADX INFO: renamed from: c */
    final int f15924c;

    /* JADX INFO: renamed from: d */
    final C4974f f15925d;

    /* JADX INFO: renamed from: e */
    final a f15926e;

    /* JADX INFO: renamed from: f */
    final c f15927f;

    /* JADX INFO: renamed from: g */
    final c f15928g;

    /* JADX INFO: renamed from: h */
    EnumC4970b f15929h;

    /* JADX INFO: renamed from: i */
    IOException f15930i;

    /* JADX INFO: renamed from: k */
    private final Deque<C5029u> f15931k;

    /* JADX INFO: renamed from: l */
    private boolean f15932l;

    /* JADX INFO: renamed from: m */
    private final b f15933m;

    public C4977i(int i, C4974f c4974f, boolean z, boolean z2, C5029u c5029u) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f15931k = arrayDeque;
        this.f15927f = new c();
        this.f15928g = new c();
        if (c4974f == null) {
            throw new NullPointerException("connection == null");
        }
        this.f15924c = i;
        this.f15925d = c4974f;
        this.f15923b = c4974f.f15841p.m12379e();
        b bVar = new b(c4974f.f15840o.m12379e());
        this.f15933m = bVar;
        a aVar = new a();
        this.f15926e = aVar;
        bVar.f15943b = z2;
        aVar.f15937b = z;
        if (c5029u != null) {
            arrayDeque.add(c5029u);
        }
        if (m12324b() && c5029u != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!m12324b() && c5029u == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    /* JADX INFO: renamed from: j */
    private int m12312j() {
        return this.f15924c;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m12322a() {
        try {
            if (this.f15929h != null) {
                return false;
            }
            b bVar = this.f15933m;
            if (bVar.f15943b || bVar.f15942a) {
                a aVar = this.f15926e;
                if (aVar.f15937b || aVar.f15936a) {
                    if (this.f15932l) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12324b() {
        return this.f15925d.f15831f == ((this.f15924c & 1) == 1);
    }

    /* JADX INFO: renamed from: k */
    private C4974f m12313k() {
        return this.f15925d;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C5029u m12325c() {
        this.f15927f.m13024c();
        while (this.f15931k.isEmpty() && this.f15929h == null) {
            try {
                m12331i();
            } catch (Throwable th) {
                this.f15927f.m12341b();
                throw th;
            }
        }
        this.f15927f.m12341b();
        if (!this.f15931k.isEmpty()) {
        } else {
            IOException iOException = this.f15930i;
            if (iOException != null) {
                throw iOException;
            }
            throw new C4982n(this.f15929h);
        }
        return this.f15931k.removeFirst();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized C5029u m12326d() throws IOException {
        try {
            if (this.f15929h != null) {
                IOException iOException = this.f15930i;
                if (iOException != null) {
                    throw iOException;
                }
                throw new C4982n(this.f15929h);
            }
            b bVar = this.f15933m;
            if (!bVar.f15943b || !bVar.f15945e.mo13111g() || !this.f15933m.f15946f.mo13111g()) {
                throw new IllegalStateException("too early; can't read the trailers yet");
            }
            if (this.f15933m.f15948h != null) {
                return this.f15933m.f15948h;
            }
            return C4955c.f15667c;
        } finally {
        }
    }

    /* JADX INFO: renamed from: l */
    private synchronized EnumC4970b m12314l() {
        return this.f15929h;
    }

    /* JADX INFO: renamed from: a */
    private void m12310a(List<C4971c> list, boolean z, boolean z2) {
        boolean z3;
        if (!f15921j && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (list == null) {
            throw new NullPointerException("headers == null");
        }
        synchronized (this) {
            z3 = true;
            try {
                this.f15932l = true;
                if (z) {
                    this.f15926e.f15937b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z2) {
            synchronized (this.f15925d) {
                if (this.f15925d.f15839n != 0) {
                    z3 = false;
                }
            }
            z2 = z3;
        }
        this.f15925d.m12263a(this.f15924c, z, list);
        if (z2) {
            this.f15925d.f15843r.m12355b();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12309a(C5029u c5029u) {
        synchronized (this) {
            try {
                if (this.f15926e.f15937b) {
                    throw new IllegalStateException("already finished");
                }
                if (c5029u.m12818a() == 0) {
                    throw new IllegalArgumentException("trailers.size() == 0");
                }
                this.f15926e.f15940g = c5029u;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private C5058x m12315m() {
        return this.f15927f;
    }

    /* JADX INFO: renamed from: n */
    private C5058x m12316n() {
        return this.f15928g;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC5057w m12327e() {
        return this.f15933m;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC5056v m12328f() {
        synchronized (this) {
            try {
                if (!this.f15932l && !m12324b()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f15926e;
    }

    /* JADX INFO: renamed from: a */
    public final void m12319a(EnumC4970b enumC4970b, IOException iOException) {
        if (m12311b(enumC4970b, iOException)) {
            this.f15925d.m12269b(this.f15924c, enumC4970b);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12318a(EnumC4970b enumC4970b) {
        if (m12311b(enumC4970b, null)) {
            this.f15925d.m12258a(this.f15924c, enumC4970b);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m12311b(EnumC4970b enumC4970b, IOException iOException) {
        if (!f15921j && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            try {
                if (this.f15929h != null) {
                    return false;
                }
                if (this.f15933m.f15943b && this.f15926e.f15937b) {
                    return false;
                }
                this.f15929h = enumC4970b;
                this.f15930i = iOException;
                notifyAll();
                this.f15925d.m12267b(this.f15924c);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12321a(InterfaceC5039e interfaceC5039e, int i) {
        if (!f15921j && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.f15933m.m12339a(interfaceC5039e, i);
    }

    /* JADX INFO: renamed from: a */
    public final void m12320a(C5029u c5029u, boolean z) {
        boolean zM12322a;
        if (!f15921j && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            try {
                if (!this.f15932l || !z) {
                    this.f15932l = true;
                    this.f15931k.add(c5029u);
                } else {
                    this.f15933m.f15948h = c5029u;
                }
                if (z) {
                    this.f15933m.f15943b = true;
                }
                zM12322a = m12322a();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM12322a) {
            return;
        }
        this.f15925d.m12267b(this.f15924c);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m12323b(EnumC4970b enumC4970b) {
        if (this.f15929h == null) {
            this.f15929h = enumC4970b;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.i$b */
    public final class b implements InterfaceC5057w {

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ boolean f15941c = true;

        /* JADX INFO: renamed from: a */
        boolean f15942a;

        /* JADX INFO: renamed from: b */
        boolean f15943b;

        /* JADX INFO: renamed from: e */
        private final C5037c f15945e = new C5037c();

        /* JADX INFO: renamed from: f */
        private final C5037c f15946f = new C5037c();

        /* JADX INFO: renamed from: g */
        private final long f15947g;

        /* JADX INFO: renamed from: h */
        private C5029u f15948h;

        public b(long j) {
            this.f15947g = j;
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a_ */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final long mo11903a_(C5037c c5037c, long j) throws Throwable {
            Throwable c4982n;
            long jMo11903a_;
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            while (true) {
                synchronized (C4977i.this) {
                    try {
                        C4977i.this.f15927f.m13024c();
                        try {
                            C4977i c4977i = C4977i.this;
                            if (c4977i.f15929h != null) {
                                c4982n = c4977i.f15930i;
                                if (c4982n == null) {
                                    c4982n = new C4982n(C4977i.this.f15929h);
                                }
                            } else {
                                c4982n = null;
                            }
                            if (this.f15942a) {
                                throw new IOException("stream closed");
                            }
                            if (this.f15946f.m13080b() > 0) {
                                C5037c c5037c2 = this.f15946f;
                                jMo11903a_ = c5037c2.mo11903a_(c5037c, Math.min(j, c5037c2.m13080b()));
                                C4977i c4977i2 = C4977i.this;
                                long j2 = c4977i2.f15922a + jMo11903a_;
                                c4977i2.f15922a = j2;
                                if (c4982n == null && j2 >= c4977i2.f15925d.f15840o.m12379e() / 2) {
                                    C4977i c4977i3 = C4977i.this;
                                    c4977i3.f15925d.m12257a(c4977i3.f15924c, c4977i3.f15922a);
                                    C4977i.this.f15922a = 0L;
                                }
                            } else {
                                if (this.f15943b || c4982n != null) {
                                    break;
                                }
                                C4977i.this.m12331i();
                                C4977i.this.f15927f.m12341b();
                            }
                        } finally {
                            C4977i.this.f15927f.m12341b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (jMo11903a_ == -1) {
                    m12336a(jMo11903a_);
                    return jMo11903a_;
                }
                if (c4982n == null) {
                    return -1L;
                }
                throw c4982n;
            }
            jMo11903a_ = -1;
            C4977i.this.f15927f.m12341b();
            if (jMo11903a_ == -1) {
            }
        }

        /* JADX INFO: renamed from: a */
        private void m12336a(long j) {
            if (!f15941c && Thread.holdsLock(C4977i.this)) {
                throw new AssertionError();
            }
            C4977i.this.f15925d.m12264a(j);
        }

        /* JADX INFO: renamed from: a */
        public final void m12339a(InterfaceC5039e interfaceC5039e, long j) throws EOFException {
            boolean z;
            boolean z2;
            long jM13080b;
            if (!f15941c && Thread.holdsLock(C4977i.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (C4977i.this) {
                    z = this.f15943b;
                    z2 = this.f15946f.m13080b() + j > this.f15947g;
                }
                if (z2) {
                    interfaceC5039e.mo13117i(j);
                    C4977i.this.m12318a(EnumC4970b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    interfaceC5039e.mo13117i(j);
                    return;
                }
                long jMo11903a_ = interfaceC5039e.mo11903a_(this.f15945e, j);
                if (jMo11903a_ == -1) {
                    throw new EOFException();
                }
                j -= jMo11903a_;
                synchronized (C4977i.this) {
                    try {
                        if (this.f15942a) {
                            jM13080b = this.f15945e.m13080b();
                            this.f15945e.m13146z();
                        } else {
                            boolean z3 = this.f15946f.m13080b() == 0;
                            this.f15946f.mo13065a((InterfaceC5057w) this.f15945e);
                            if (z3) {
                                C4977i.this.notifyAll();
                            }
                            jM13080b = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (jM13080b > 0) {
                    m12336a(jM13080b);
                }
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
        /* JADX INFO: renamed from: a */
        public final C5058x mo11902a() {
            return C4977i.this.f15927f;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long jM13080b;
            synchronized (C4977i.this) {
                this.f15942a = true;
                jM13080b = this.f15946f.m13080b();
                this.f15946f.m13146z();
                C4977i.this.notifyAll();
            }
            if (jM13080b > 0) {
                m12336a(jM13080b);
            }
            C4977i.this.m12329g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002b  */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12329g() {
        boolean z;
        boolean zM12322a;
        if (!f15921j && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            try {
                b bVar = this.f15933m;
                if (bVar.f15943b || !bVar.f15942a) {
                    z = false;
                } else {
                    a aVar = this.f15926e;
                    if (aVar.f15937b || aVar.f15936a) {
                        z = true;
                    }
                }
                zM12322a = m12322a();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m12319a(EnumC4970b.CANCEL, (IOException) null);
        } else {
            if (zM12322a) {
                return;
            }
            this.f15925d.m12267b(this.f15924c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.i$a */
    public final class a implements InterfaceC5056v {

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ boolean f15934c = true;

        /* JADX INFO: renamed from: e */
        private static final long f15935e = 16384;

        /* JADX INFO: renamed from: a */
        boolean f15936a;

        /* JADX INFO: renamed from: b */
        boolean f15937b;

        /* JADX INFO: renamed from: f */
        private final C5037c f15939f = new C5037c();

        /* JADX INFO: renamed from: g */
        private C5029u f15940g;

        public a() {
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final void mo11955a(C5037c c5037c, long j) throws IOException {
            if (!f15934c && Thread.holdsLock(C4977i.this)) {
                throw new AssertionError();
            }
            this.f15939f.mo11955a(c5037c, j);
            while (this.f15939f.m13080b() >= 16384) {
                m12333a(false);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m12333a(boolean z) throws IOException {
            C4977i c4977i;
            long jMin;
            C4977i c4977i2;
            boolean z2;
            synchronized (C4977i.this) {
                C4977i.this.f15928g.m13024c();
                while (true) {
                    try {
                        c4977i = C4977i.this;
                        if (c4977i.f15923b > 0 || this.f15937b || this.f15936a || c4977i.f15929h != null) {
                            break;
                        } else {
                            c4977i.m12331i();
                        }
                    } finally {
                        C4977i.this.f15928g.m12341b();
                    }
                }
                c4977i.f15928g.m12341b();
                C4977i.this.m12330h();
                jMin = Math.min(C4977i.this.f15923b, this.f15939f.m13080b());
                c4977i2 = C4977i.this;
                c4977i2.f15923b -= jMin;
            }
            c4977i2.f15928g.m13024c();
            if (z) {
                try {
                    z2 = jMin == this.f15939f.m13080b();
                } catch (Throwable th) {
                    throw th;
                }
            }
            boolean z3 = z2;
            C4977i c4977i3 = C4977i.this;
            c4977i3.f15925d.m12262a(c4977i3.f15924c, z3, this.f15939f, jMin);
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
        public final void flush() throws IOException {
            if (!f15934c && Thread.holdsLock(C4977i.this)) {
                throw new AssertionError();
            }
            synchronized (C4977i.this) {
                C4977i.this.m12330h();
            }
            while (this.f15939f.m13080b() > 0) {
                m12333a(false);
                C4977i.this.f15925d.f15843r.m12355b();
            }
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final C5058x mo12194a() {
            return C4977i.this.f15928g;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (!f15934c && Thread.holdsLock(C4977i.this)) {
                throw new AssertionError();
            }
            synchronized (C4977i.this) {
                if (this.f15936a) {
                    return;
                }
                if (!C4977i.this.f15926e.f15937b) {
                    boolean z = this.f15939f.m13080b() > 0;
                    if (this.f15940g != null) {
                        while (this.f15939f.m13080b() > 0) {
                            m12333a(false);
                        }
                        C4977i c4977i = C4977i.this;
                        c4977i.f15925d.m12263a(c4977i.f15924c, true, C4955c.m12077a(this.f15940g));
                    } else if (z) {
                        while (this.f15939f.m13080b() > 0) {
                            m12333a(true);
                        }
                    } else {
                        C4977i c4977i2 = C4977i.this;
                        c4977i2.f15925d.m12262a(c4977i2.f15924c, true, (C5037c) null, 0L);
                    }
                }
                synchronized (C4977i.this) {
                    this.f15936a = true;
                }
                C4977i.this.f15925d.f15843r.m12355b();
                C4977i.this.m12329g();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12317a(long j) {
        this.f15923b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12330h() throws IOException {
        a aVar = this.f15926e;
        if (aVar.f15936a) {
            throw new IOException("stream closed");
        }
        if (aVar.f15937b) {
            throw new IOException("stream finished");
        }
        if (this.f15929h != null) {
            IOException iOException = this.f15930i;
            if (iOException == null) {
                throw new C4982n(this.f15929h);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12331i() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.i$c */
    public class c extends C5035a {
        public c() {
        }

        @Override // com.anythink.core.common.p164n.p179c.C5035a
        /* JADX INFO: renamed from: a */
        public final void mo12064a() {
            C4977i.this.m12318a(EnumC4970b.CANCEL);
            C4977i.this.f15925d.m12271c();
        }

        @Override // com.anythink.core.common.p164n.p179c.C5035a
        /* JADX INFO: renamed from: a */
        public final IOException mo12340a(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        /* JADX INFO: renamed from: b */
        public final void m12341b() throws IOException {
            if (m13025d()) {
                throw mo12340a((IOException) null);
            }
        }
    }
}
