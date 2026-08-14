package com.anythink.core.common.p164n.p166b.p167a.p172e;

import com.anythink.core.common.p164n.p166b.C4999aa;
import com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h;
import com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4974f implements Closeable {

    /* JADX INFO: renamed from: a */
    static final int f15818a = 16777216;

    /* JADX INFO: renamed from: b */
    static final int f15819b = 1;

    /* JADX INFO: renamed from: c */
    static final int f15820c = 2;

    /* JADX INFO: renamed from: d */
    static final int f15821d = 3;

    /* JADX INFO: renamed from: e */
    static final long f15822e = 1000000000;

    /* JADX INFO: renamed from: u */
    static final /* synthetic */ boolean f15823u = true;

    /* JADX INFO: renamed from: v */
    private static final ExecutorService f15824v = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C4955c.m12081a(C4999aa.f16108a + " Http2Connection", true));

    /* JADX INFO: renamed from: f */
    final boolean f15831f;

    /* JADX INFO: renamed from: g */
    final c f15832g;

    /* JADX INFO: renamed from: i */
    final String f15834i;

    /* JADX INFO: renamed from: j */
    int f15835j;

    /* JADX INFO: renamed from: k */
    int f15836k;

    /* JADX INFO: renamed from: l */
    final InterfaceC4980l f15837l;

    /* JADX INFO: renamed from: n */
    long f15839n;

    /* JADX INFO: renamed from: p */
    final C4981m f15841p;

    /* JADX INFO: renamed from: q */
    final Socket f15842q;

    /* JADX INFO: renamed from: r */
    final C4978j f15843r;

    /* JADX INFO: renamed from: s */
    final e f15844s;

    /* JADX INFO: renamed from: t */
    final Set<Integer> f15845t;

    /* JADX INFO: renamed from: w */
    private boolean f15846w;

    /* JADX INFO: renamed from: x */
    private final ScheduledExecutorService f15847x;

    /* JADX INFO: renamed from: y */
    private final ExecutorService f15848y;

    /* JADX INFO: renamed from: h */
    final Map<Integer, C4977i> f15833h = new LinkedHashMap();

    /* JADX INFO: renamed from: z */
    private long f15849z = 0;

    /* JADX INFO: renamed from: A */
    private long f15825A = 0;

    /* JADX INFO: renamed from: B */
    private long f15826B = 0;

    /* JADX INFO: renamed from: C */
    private long f15827C = 0;

    /* JADX INFO: renamed from: D */
    private long f15828D = 0;

    /* JADX INFO: renamed from: E */
    private long f15829E = 0;

    /* JADX INFO: renamed from: F */
    private long f15830F = 0;

    /* JADX INFO: renamed from: m */
    long f15838m = 0;

    /* JADX INFO: renamed from: o */
    C4981m f15840o = new C4981m();

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.f$c */
    public static abstract class c {

        /* JADX INFO: renamed from: h */
        public static final c f15881h = new c() { // from class: com.anythink.core.common.n.b.a.e.f.c.1
            @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4974f.c
            /* JADX INFO: renamed from: a */
            public final void mo12010a(C4977i c4977i) {
                c4977i.m12319a(EnumC4970b.REFUSED_STREAM, (IOException) null);
            }
        };

        /* JADX INFO: renamed from: a */
        public void mo12009a(C4974f c4974f) {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo12010a(C4977i c4977i);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m12240c(int i) {
        return i != 0 && (i & 1) == 0;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ long m12238c(C4974f c4974f) {
        long j = c4974f.f15849z;
        c4974f.f15849z = 1 + j;
        return j;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m12245f(C4974f c4974f) {
        long j = c4974f.f15825A;
        c4974f.f15825A = 1 + j;
        return j;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ long m12247g(C4974f c4974f) {
        long j = c4974f.f15827C;
        c4974f.f15827C = 1 + j;
        return j;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ long m12249h(C4974f c4974f) {
        long j = c4974f.f15829E;
        c4974f.f15829E = 1 + j;
        return j;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ boolean m12252i(C4974f c4974f) {
        c4974f.f15846w = true;
        return true;
    }

    public C4974f(a aVar) {
        C4981m c4981m = new C4981m();
        this.f15841p = c4981m;
        this.f15845t = new LinkedHashSet();
        this.f15837l = aVar.f15877f;
        boolean z = aVar.f15878g;
        this.f15831f = z;
        this.f15832g = aVar.f15876e;
        int i = z ? 1 : 2;
        this.f15836k = i;
        if (z) {
            this.f15836k = i + 2;
        }
        if (z) {
            this.f15840o.m12370a(7, 16777216);
        }
        String str = aVar.f15873b;
        this.f15834i = str;
        String str2 = C4999aa.f16108a;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, C4955c.m12081a(C4955c.m12074a("%s %s Writer", str2, str), false));
        this.f15847x = scheduledThreadPoolExecutor;
        if (aVar.f15879h != 0) {
            b bVar = new b();
            int i2 = aVar.f15879h;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(bVar, i2, i2, TimeUnit.MILLISECONDS);
        }
        this.f15848y = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C4955c.m12081a(C4955c.m12074a("%s %s Push Observer", str2, str), true));
        c4981m.m12370a(7, 65535);
        c4981m.m12370a(5, 16384);
        this.f15839n = c4981m.m12379e();
        this.f15842q = aVar.f15872a;
        this.f15843r = new C4978j(aVar.f15875d, z);
        this.f15844s = new e(new C4976h(aVar.f15874c, z));
    }

    /* JADX INFO: renamed from: e */
    private synchronized int m12243e() {
        return this.f15833h.size();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C4977i m12255a(int i) {
        return this.f15833h.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C4977i m12267b(int i) {
        C4977i c4977iRemove;
        c4977iRemove = this.f15833h.remove(Integer.valueOf(i));
        notifyAll();
        return c4977iRemove;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m12254a() {
        return this.f15841p.m12378d();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12264a(long j) {
        long j2 = this.f15838m + j;
        this.f15838m = j2;
        if (j2 >= this.f15840o.m12379e() / 2) {
            m12257a(0, this.f15838m);
            this.f15838m = 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    private C4977i m12237b(int i, List<C4971c> list, boolean z) {
        if (this.f15831f) {
            throw new IllegalStateException("Client cannot push requests.");
        }
        return m12239c(i, list, z);
    }

    /* JADX INFO: renamed from: a */
    public final C4977i m12256a(List<C4971c> list, boolean z) {
        return m12239c(0, list, z);
    }

    /* JADX INFO: renamed from: c */
    private C4977i m12239c(int i, List<C4971c> list, boolean z) {
        int i2;
        C4977i c4977i;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.f15843r) {
            try {
                synchronized (this) {
                    try {
                        if (this.f15836k > 1073741823) {
                            m12232a(EnumC4970b.REFUSED_STREAM);
                        }
                        if (this.f15846w) {
                            throw new C4969a();
                        }
                        i2 = this.f15836k;
                        this.f15836k = i2 + 2;
                        c4977i = new C4977i(i2, this, z3, false, null);
                        z2 = !z || this.f15839n == 0 || c4977i.f15923b == 0;
                        if (c4977i.m12322a()) {
                            this.f15833h.put(Integer.valueOf(i2), c4977i);
                        }
                    } finally {
                    }
                }
                if (i == 0) {
                    this.f15843r.m12354a(z3, i2, list);
                } else {
                    if (this.f15831f) {
                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                    }
                    this.f15843r.m12347a(i, i2, list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            this.f15843r.m12355b();
        }
        return c4977i;
    }

    /* JADX INFO: renamed from: a */
    public final void m12263a(int i, boolean z, List<C4971c> list) {
        this.f15843r.m12354a(z, i, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.f15843r.m12357c());
        r6 = r2;
        r8.f15839n -= r6;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12262a(int i, boolean z, C5037c c5037c, long j) {
        int iMin;
        long j2;
        if (j == 0) {
            this.f15843r.m12353a(z, i, c5037c, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j3 = this.f15839n;
                            if (j3 > 0) {
                                break;
                            } else {
                                if (!this.f15833h.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j -= j2;
            this.f15843r.m12353a(z && j == 0, i, c5037c, iMin);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12258a(final int i, final EnumC4970b enumC4970b) {
        try {
            this.f15847x.execute(new AbstractRunnableC4944b("%s %s stream %d", new Object[]{C4999aa.f16108a, this.f15834i, Integer.valueOf(i)}) { // from class: com.anythink.core.common.n.b.a.e.f.1
                @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
                /* JADX INFO: renamed from: c */
                public final void mo11962c() {
                    try {
                        C4974f.this.m12269b(i, enumC4970b);
                    } catch (IOException e2) {
                        C4974f.this.m12235a(e2);
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12269b(int i, EnumC4970b enumC4970b) {
        this.f15843r.m12349a(i, enumC4970b);
    }

    /* JADX INFO: renamed from: a */
    public final void m12257a(final int i, final long j) {
        try {
            this.f15847x.execute(new AbstractRunnableC4944b("%s Window Update %s stream %d", new Object[]{C4999aa.f16108a, this.f15834i, Integer.valueOf(i)}) { // from class: com.anythink.core.common.n.b.a.e.f.2
                @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
                /* JADX INFO: renamed from: c */
                public final void mo11962c() {
                    try {
                        C4974f.this.f15843r.m12348a(i, j);
                    } catch (IOException e2) {
                        C4974f.this.m12235a(e2);
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.f$d */
    public final class d extends AbstractRunnableC4944b {

        /* JADX INFO: renamed from: a */
        final boolean f15882a;

        /* JADX INFO: renamed from: b */
        final int f15883b;

        /* JADX INFO: renamed from: d */
        final int f15884d;

        public d(int i, int i2) {
            super(C4999aa.f16108a + " %s ping %08x%08x", C4974f.this.f15834i, Integer.valueOf(i), Integer.valueOf(i2));
            this.f15882a = true;
            this.f15883b = i;
            this.f15884d = i2;
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
        /* JADX INFO: renamed from: c */
        public final void mo11962c() {
            C4974f.this.m12266a(this.f15882a, this.f15883b, this.f15884d);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.f$b */
    public final class b extends AbstractRunnableC4944b {
        public b() {
            super(C4999aa.f16108a + " %s ping", C4974f.this.f15834i);
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
        /* JADX INFO: renamed from: c */
        public final void mo11962c() {
            boolean z;
            synchronized (C4974f.this) {
                if (C4974f.this.f15825A < C4974f.this.f15849z) {
                    z = true;
                } else {
                    C4974f.m12238c(C4974f.this);
                    z = false;
                }
            }
            if (z) {
                C4974f.this.m12235a((IOException) null);
            } else {
                C4974f.this.m12266a(false, 1, 0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12266a(boolean z, int i, int i2) {
        try {
            this.f15843r.m12352a(z, i, i2);
        } catch (IOException e2) {
            m12235a(e2);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m12248g() {
        synchronized (this) {
            this.f15828D++;
        }
        m12266a(false, 3, 1330343787);
    }

    /* JADX INFO: renamed from: h */
    private synchronized void m12250h() {
        while (this.f15829E < this.f15828D) {
            wait();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m12251i() {
        this.f15843r.m12355b();
    }

    /* JADX INFO: renamed from: a */
    private void m12232a(EnumC4970b enumC4970b) {
        synchronized (this.f15843r) {
            synchronized (this) {
                if (this.f15846w) {
                    return;
                }
                this.f15846w = true;
                this.f15843r.m12350a(this.f15835j, enumC4970b, C4955c.f15665a);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m12265a(EnumC4970b.NO_ERROR, EnumC4970b.CANCEL, (IOException) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m12265a(EnumC4970b enumC4970b, EnumC4970b enumC4970b2, IOException iOException) {
        C4977i[] c4977iArr;
        if (!f15823u && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        try {
            m12232a(enumC4970b);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f15833h.isEmpty()) {
                    c4977iArr = null;
                } else {
                    c4977iArr = (C4977i[]) this.f15833h.values().toArray(new C4977i[this.f15833h.size()]);
                    this.f15833h.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c4977iArr != null) {
            for (C4977i c4977i : c4977iArr) {
                try {
                    c4977i.m12319a(enumC4970b2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f15843r.close();
        } catch (IOException unused3) {
        }
        try {
            this.f15842q.close();
        } catch (IOException unused4) {
        }
        this.f15847x.shutdown();
        this.f15848y.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m12235a(IOException iOException) {
        EnumC4970b enumC4970b = EnumC4970b.PROTOCOL_ERROR;
        m12265a(enumC4970b, enumC4970b, iOException);
    }

    /* JADX INFO: renamed from: j */
    private void m12253j() {
        this.f15843r.m12346a();
        this.f15843r.m12356b(this.f15840o);
        if (this.f15840o.m12379e() != 65535) {
            this.f15843r.m12348a(0, r0 - 65535);
        }
        new Thread(this.f15844s).start();
    }

    /* JADX INFO: renamed from: a */
    private void m12234a(C4981m c4981m) {
        synchronized (this.f15843r) {
            synchronized (this) {
                if (this.f15846w) {
                    throw new C4969a();
                }
                this.f15840o.m12372a(c4981m);
            }
            this.f15843r.m12356b(c4981m);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m12270b(long j) {
        if (this.f15846w) {
            return false;
        }
        if (this.f15827C < this.f15826B) {
            if (j >= this.f15830F) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m12271c() {
        synchronized (this) {
            try {
                long j = this.f15827C;
                long j2 = this.f15826B;
                if (j < j2) {
                    return;
                }
                this.f15826B = j2 + 1;
                this.f15830F = System.nanoTime() + 1000000000;
                try {
                    this.f15847x.execute(new AbstractRunnableC4944b(C4999aa.f16108a + " %s ping", this.f15834i) { // from class: com.anythink.core.common.n.b.a.e.f.3
                        @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
                        /* JADX INFO: renamed from: c */
                        public final void mo11962c() {
                            C4974f.this.m12266a(false, 2, 0);
                        }
                    });
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.f$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        Socket f15872a;

        /* JADX INFO: renamed from: b */
        String f15873b;

        /* JADX INFO: renamed from: c */
        InterfaceC5039e f15874c;

        /* JADX INFO: renamed from: d */
        InterfaceC5038d f15875d;

        /* JADX INFO: renamed from: e */
        c f15876e = c.f15881h;

        /* JADX INFO: renamed from: f */
        InterfaceC4980l f15877f = InterfaceC4980l.f15964a;

        /* JADX INFO: renamed from: g */
        boolean f15878g = true;

        /* JADX INFO: renamed from: h */
        int f15879h;

        /* JADX INFO: renamed from: a */
        private a m12274a(Socket socket) {
            String string;
            SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
            if (remoteSocketAddress instanceof InetSocketAddress) {
                string = ((InetSocketAddress) remoteSocketAddress).getHostName();
            } else {
                string = remoteSocketAddress.toString();
            }
            return m12277a(socket, string, C5048n.m13228a(C5048n.m13240b(socket)), C5048n.m13227a(C5048n.m13232a(socket)));
        }

        /* JADX INFO: renamed from: a */
        public final a m12277a(Socket socket, String str, InterfaceC5039e interfaceC5039e, InterfaceC5038d interfaceC5038d) {
            this.f15872a = socket;
            this.f15873b = str;
            this.f15874c = interfaceC5039e;
            this.f15875d = interfaceC5038d;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12276a(c cVar) {
            this.f15876e = cVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12273a(InterfaceC4980l interfaceC4980l) {
            this.f15877f = interfaceC4980l;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12275a(int i) {
            this.f15879h = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C4974f m12278a() {
            return new C4974f(this);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.f$e */
    public class e extends AbstractRunnableC4944b implements C4976h.b {

        /* JADX INFO: renamed from: a */
        final C4976h f15886a;

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: a */
        public final void mo12280a() {
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: b */
        public final void mo12289b() {
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: d */
        public final void mo12290d() {
        }

        public e(C4976h c4976h) {
            super(C4999aa.f16108a + " %s", C4974f.this.f15834i);
            this.f15886a = c4976h;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.anythink.core.common.n.b.a.e.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.anythink.core.common.n.b.a.e.h, java.io.Closeable] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
        /* JADX INFO: renamed from: c */
        public final void mo11962c() throws Throwable {
            EnumC4970b enumC4970b;
            EnumC4970b enumC4970b2 = EnumC4970b.INTERNAL_ERROR;
            IOException e = null;
            try {
                try {
                    this.f15886a.m12306a(this);
                    while (this.f15886a.m12307a(false, (C4976h.b) this)) {
                    }
                    EnumC4970b enumC4970b3 = EnumC4970b.NO_ERROR;
                    try {
                        C4974f.this.m12265a(enumC4970b3, EnumC4970b.CANCEL, (IOException) null);
                        enumC4970b = enumC4970b3;
                    } catch (IOException e2) {
                        e = e2;
                        EnumC4970b enumC4970b4 = EnumC4970b.PROTOCOL_ERROR;
                        C4974f c4974f = C4974f.this;
                        c4974f.m12265a(enumC4970b4, enumC4970b4, e);
                        enumC4970b = c4974f;
                    }
                } catch (Throwable th) {
                    th = th;
                    C4974f.this.m12265a(enumC4970b, enumC4970b2, e);
                    C4955c.m12084a(this.f15886a);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
            } catch (Throwable th2) {
                th = th2;
                enumC4970b = enumC4970b2;
                C4974f.this.m12265a(enumC4970b, enumC4970b2, e);
                C4955c.m12084a(this.f15886a);
                throw th;
            }
            enumC4970b2 = this.f15886a;
            C4955c.m12084a((Closeable) enumC4970b2);
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: a */
        public final void mo12287a(boolean z, int i, InterfaceC5039e interfaceC5039e, int i2) throws IOException {
            if (C4974f.m12240c(i)) {
                C4974f.this.m12259a(i, interfaceC5039e, i2, z);
                return;
            }
            C4977i c4977iM12255a = C4974f.this.m12255a(i);
            if (c4977iM12255a == null) {
                C4974f.this.m12258a(i, EnumC4970b.PROTOCOL_ERROR);
                long j = i2;
                C4974f.this.m12264a(j);
                interfaceC5039e.mo13117i(j);
                return;
            }
            c4977iM12255a.m12321a(interfaceC5039e, i2);
            if (z) {
                c4977iM12255a.m12320a(C4955c.f15667c, true);
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: a */
        public final void mo12288a(boolean z, int i, List<C4971c> list) {
            if (C4974f.m12240c(i)) {
                C4974f.this.m12261a(i, list, z);
                return;
            }
            synchronized (C4974f.this) {
                try {
                    C4977i c4977iM12255a = C4974f.this.m12255a(i);
                    if (c4977iM12255a == null) {
                        if (C4974f.this.f15846w) {
                            return;
                        }
                        C4974f c4974f = C4974f.this;
                        if (i <= c4974f.f15835j) {
                            return;
                        }
                        if (i % 2 == c4974f.f15836k % 2) {
                            return;
                        }
                        final C4977i c4977i = new C4977i(i, C4974f.this, false, z, C4955c.m12097b(list));
                        C4974f c4974f2 = C4974f.this;
                        c4974f2.f15835j = i;
                        c4974f2.f15833h.put(Integer.valueOf(i), c4977i);
                        C4974f.f15824v.execute(new AbstractRunnableC4944b(C4999aa.f16108a + " %s stream %d", new Object[]{C4974f.this.f15834i, Integer.valueOf(i)}) { // from class: com.anythink.core.common.n.b.a.e.f.e.1
                            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
                            /* JADX INFO: renamed from: c */
                            public final void mo11962c() {
                                try {
                                    C4974f.this.f15832g.mo12010a(c4977i);
                                } catch (IOException e) {
                                    C4986c.m12420e().mo12403a(4, "Http2Connection.Listener failure for " + C4974f.this.f15834i, e);
                                    try {
                                        c4977i.m12319a(EnumC4970b.PROTOCOL_ERROR, e);
                                    } catch (IOException unused) {
                                    }
                                }
                            }
                        });
                        return;
                    }
                    c4977iM12255a.m12320a(C4955c.m12097b(list), z);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: a */
        public final void mo12282a(int i, EnumC4970b enumC4970b) {
            if (C4974f.m12240c(i)) {
                C4974f.this.m12272c(i, enumC4970b);
                return;
            }
            C4977i c4977iM12267b = C4974f.this.m12267b(i);
            if (c4977iM12267b != null) {
                c4977iM12267b.m12323b(enumC4970b);
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: a */
        public final void mo12285a(final C4981m c4981m) {
            try {
                C4974f.this.f15847x.execute(new AbstractRunnableC4944b(C4999aa.f16108a + " %s ACK Settings", new Object[]{C4974f.this.f15834i}) { // from class: com.anythink.core.common.n.b.a.e.f.e.2

                    /* JADX INFO: renamed from: a */
                    final /* synthetic */ boolean f15890a = false;

                    @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
                    /* JADX INFO: renamed from: c */
                    public final void mo11962c() {
                        C4977i[] c4977iArr;
                        long j;
                        e eVar = e.this;
                        boolean z = this.f15890a;
                        C4981m c4981m2 = c4981m;
                        synchronized (C4974f.this.f15843r) {
                            synchronized (C4974f.this) {
                                try {
                                    int iM12379e = C4974f.this.f15841p.m12379e();
                                    if (z) {
                                        C4974f.this.f15841p.m12371a();
                                    }
                                    C4974f.this.f15841p.m12372a(c4981m2);
                                    int iM12379e2 = C4974f.this.f15841p.m12379e();
                                    c4977iArr = null;
                                    if (iM12379e2 == -1 || iM12379e2 == iM12379e) {
                                        j = 0;
                                    } else {
                                        j = iM12379e2 - iM12379e;
                                        if (!C4974f.this.f15833h.isEmpty()) {
                                            c4977iArr = (C4977i[]) C4974f.this.f15833h.values().toArray(new C4977i[C4974f.this.f15833h.size()]);
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            try {
                                C4974f c4974f = C4974f.this;
                                c4974f.f15843r.m12351a(c4974f.f15841p);
                            } catch (IOException e) {
                                C4974f.this.m12235a(e);
                            }
                        }
                        if (c4977iArr != null) {
                            for (C4977i c4977i : c4977iArr) {
                                synchronized (c4977i) {
                                    c4977i.m12317a(j);
                                }
                            }
                        }
                        C4974f.f15824v.execute(eVar.new AnonymousClass3(C4999aa.f16108a + " %s settings", C4974f.this.f15834i));
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        private void m12279a(boolean z, C4981m c4981m) {
            C4977i[] c4977iArr;
            long j;
            synchronized (C4974f.this.f15843r) {
                synchronized (C4974f.this) {
                    try {
                        int iM12379e = C4974f.this.f15841p.m12379e();
                        if (z) {
                            C4974f.this.f15841p.m12371a();
                        }
                        C4974f.this.f15841p.m12372a(c4981m);
                        int iM12379e2 = C4974f.this.f15841p.m12379e();
                        c4977iArr = null;
                        if (iM12379e2 == -1 || iM12379e2 == iM12379e) {
                            j = 0;
                        } else {
                            j = iM12379e2 - iM12379e;
                            if (!C4974f.this.f15833h.isEmpty()) {
                                c4977iArr = (C4977i[]) C4974f.this.f15833h.values().toArray(new C4977i[C4974f.this.f15833h.size()]);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    C4974f c4974f = C4974f.this;
                    c4974f.f15843r.m12351a(c4974f.f15841p);
                } catch (IOException e) {
                    C4974f.this.m12235a(e);
                }
            }
            if (c4977iArr != null) {
                for (C4977i c4977i : c4977iArr) {
                    synchronized (c4977i) {
                        c4977i.m12317a(j);
                    }
                }
            }
            C4974f.f15824v.execute(new AnonymousClass3(C4999aa.f16108a + " %s settings", C4974f.this.f15834i));
        }

        /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.e.f$e$3, reason: invalid class name */
        public class AnonymousClass3 extends AbstractRunnableC4944b {
            public AnonymousClass3(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
            /* JADX INFO: renamed from: c */
            public final void mo11962c() {
                C4974f c4974f = C4974f.this;
                c4974f.f15832g.mo12009a(c4974f);
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: a */
        public final void mo12286a(boolean z, int i, int i2) {
            if (!z) {
                try {
                    C4974f.this.f15847x.execute(C4974f.this.new d(i, i2));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
            synchronized (C4974f.this) {
                try {
                    if (i == 1) {
                        C4974f.m12245f(C4974f.this);
                    } else if (i == 2) {
                        C4974f.m12247g(C4974f.this);
                    } else if (i == 3) {
                        C4974f.m12249h(C4974f.this);
                        C4974f.this.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: a */
        public final void mo12283a(int i, C5040f c5040f) {
            C4977i[] c4977iArr;
            c5040f.mo13199j();
            synchronized (C4974f.this) {
                c4977iArr = (C4977i[]) C4974f.this.f15833h.values().toArray(new C4977i[C4974f.this.f15833h.size()]);
                C4974f.m12252i(C4974f.this);
            }
            for (C4977i c4977i : c4977iArr) {
                if (c4977i.f15924c > i && c4977i.m12324b()) {
                    c4977i.m12323b(EnumC4970b.REFUSED_STREAM);
                    C4974f.this.m12267b(c4977i.f15924c);
                }
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: a */
        public final void mo12281a(int i, long j) {
            if (i == 0) {
                synchronized (C4974f.this) {
                    C4974f c4974f = C4974f.this;
                    c4974f.f15839n += j;
                    c4974f.notifyAll();
                }
                return;
            }
            C4977i c4977iM12255a = C4974f.this.m12255a(i);
            if (c4977iM12255a != null) {
                synchronized (c4977iM12255a) {
                    c4977iM12255a.m12317a(j);
                }
            }
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4976h.b
        /* JADX INFO: renamed from: a */
        public final void mo12284a(int i, List<C4971c> list) {
            C4974f.this.m12260a(i, list);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12260a(final int i, final List<C4971c> list) {
        synchronized (this) {
            try {
                if (this.f15845t.contains(Integer.valueOf(i))) {
                    m12258a(i, EnumC4970b.PROTOCOL_ERROR);
                    return;
                }
                this.f15845t.add(Integer.valueOf(i));
                try {
                    m12231a(new AbstractRunnableC4944b(C4999aa.f16108a + " %s Push Request[%s]", new Object[]{this.f15834i, Integer.valueOf(i)}) { // from class: com.anythink.core.common.n.b.a.e.f.4
                        @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
                        /* JADX INFO: renamed from: c */
                        public final void mo11962c() {
                            try {
                                C4974f.this.f15843r.m12349a(i, EnumC4970b.CANCEL);
                                synchronized (C4974f.this) {
                                    C4974f.this.f15845t.remove(Integer.valueOf(i));
                                }
                            } catch (IOException unused) {
                            }
                        }
                    });
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12261a(final int i, final List<C4971c> list, final boolean z) {
        try {
            m12231a(new AbstractRunnableC4944b(C4999aa.f16108a + " %s Push Headers[%s]", new Object[]{this.f15834i, Integer.valueOf(i)}) { // from class: com.anythink.core.common.n.b.a.e.f.5
                @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
                /* JADX INFO: renamed from: c */
                public final void mo11962c() {
                    try {
                        C4974f.this.f15843r.m12349a(i, EnumC4970b.CANCEL);
                        synchronized (C4974f.this) {
                            C4974f.this.f15845t.remove(Integer.valueOf(i));
                        }
                    } catch (IOException unused) {
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12259a(final int i, InterfaceC5039e interfaceC5039e, final int i2, final boolean z) throws IOException {
        final C5037c c5037c = new C5037c();
        long j = i2;
        interfaceC5039e.mo13077a(j);
        interfaceC5039e.mo11903a_(c5037c, j);
        if (c5037c.m13080b() != j) {
            throw new IOException(c5037c.m13080b() + " != " + i2);
        }
        m12231a(new AbstractRunnableC4944b(C4999aa.f16108a + " %s Push Data[%s]", new Object[]{this.f15834i, Integer.valueOf(i)}) { // from class: com.anythink.core.common.n.b.a.e.f.6
            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
            /* JADX INFO: renamed from: c */
            public final void mo11962c() {
                try {
                    C4974f.this.f15837l.mo12365a(c5037c, i2);
                    C4974f.this.f15843r.m12349a(i, EnumC4970b.CANCEL);
                    synchronized (C4974f.this) {
                        C4974f.this.f15845t.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m12272c(final int i, final EnumC4970b enumC4970b) {
        m12231a(new AbstractRunnableC4944b(C4999aa.f16108a + " %s Push Reset[%s]", new Object[]{this.f15834i, Integer.valueOf(i)}) { // from class: com.anythink.core.common.n.b.a.e.f.7
            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractRunnableC4944b
            /* JADX INFO: renamed from: c */
            public final void mo11962c() {
                synchronized (C4974f.this) {
                    C4974f.this.f15845t.remove(Integer.valueOf(i));
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m12231a(AbstractRunnableC4944b abstractRunnableC4944b) {
        if (!this.f15846w) {
            this.f15848y.execute(abstractRunnableC4944b);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m12246f() {
        synchronized (this) {
            this.f15828D++;
        }
        m12266a(false, 3, 1330343787);
        m12250h();
    }

    /* JADX INFO: renamed from: b */
    public final void m12268b() {
        this.f15843r.m12346a();
        this.f15843r.m12356b(this.f15840o);
        if (this.f15840o.m12379e() != 65535) {
            this.f15843r.m12348a(0, r0 - 65535);
        }
        new Thread(this.f15844s).start();
    }
}
