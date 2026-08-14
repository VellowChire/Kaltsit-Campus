package com.anythink.core.common.p164n.p166b.p167a.p178k;

import com.anythink.core.common.p164n.p166b.AbstractC5009ak;
import com.anythink.core.common.p164n.p166b.AbstractC5026r;
import com.anythink.core.common.p164n.p166b.C4999aa;
import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5034z;
import com.anythink.core.common.p164n.p166b.EnumC5000ab;
import com.anythink.core.common.p164n.p166b.InterfaceC5008aj;
import com.anythink.core.common.p164n.p166b.InterfaceC5013e;
import com.anythink.core.common.p164n.p166b.InterfaceC5014f;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4947c;
import com.anythink.core.common.p164n.p166b.p167a.p178k.C4997c;
import com.anythink.core.common.p164n.p166b.p167a.p178k.C4998d;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4995a implements C4997c.a, InterfaceC5008aj {

    /* JADX INFO: renamed from: b */
    static final /* synthetic */ boolean f16019b = true;

    /* JADX INFO: renamed from: c */
    private static final List<EnumC5000ab> f16020c = Collections.singletonList(EnumC5000ab.HTTP_1_1);

    /* JADX INFO: renamed from: d */
    private static final long f16021d = 16777216;

    /* JADX INFO: renamed from: e */
    private static final long f16022e = 60000;

    /* JADX INFO: renamed from: A */
    private boolean f16023A;

    /* JADX INFO: renamed from: a */
    final AbstractC5009ak f16024a;

    /* JADX INFO: renamed from: f */
    private final C5002ad f16025f;

    /* JADX INFO: renamed from: g */
    private final Random f16026g;

    /* JADX INFO: renamed from: h */
    private final long f16027h;

    /* JADX INFO: renamed from: i */
    private final String f16028i;

    /* JADX INFO: renamed from: j */
    private InterfaceC5013e f16029j;

    /* JADX INFO: renamed from: k */
    private final Runnable f16030k;

    /* JADX INFO: renamed from: l */
    private C4997c f16031l;

    /* JADX INFO: renamed from: m */
    private C4998d f16032m;

    /* JADX INFO: renamed from: n */
    private ScheduledExecutorService f16033n;

    /* JADX INFO: renamed from: o */
    private e f16034o;

    /* JADX INFO: renamed from: r */
    private long f16037r;

    /* JADX INFO: renamed from: s */
    private boolean f16038s;

    /* JADX INFO: renamed from: t */
    private ScheduledFuture<?> f16039t;

    /* JADX INFO: renamed from: v */
    private String f16041v;

    /* JADX INFO: renamed from: w */
    private boolean f16042w;

    /* JADX INFO: renamed from: x */
    private int f16043x;

    /* JADX INFO: renamed from: y */
    private int f16044y;

    /* JADX INFO: renamed from: z */
    private int f16045z;

    /* JADX INFO: renamed from: p */
    private final ArrayDeque<C5040f> f16035p = new ArrayDeque<>();

    /* JADX INFO: renamed from: q */
    private final ArrayDeque<Object> f16036q = new ArrayDeque<>();

    /* JADX INFO: renamed from: u */
    private int f16040u = -1;

    @Override // com.anythink.core.common.p164n.p166b.p167a.p178k.C4997c.a
    /* JADX INFO: renamed from: e */
    public final void mo12472e() {
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p178k.C4997c.a
    /* JADX INFO: renamed from: f */
    public final void mo12473f() {
    }

    public C4995a(C5002ad c5002ad, AbstractC5009ak abstractC5009ak, Random random, long j) {
        if (!"GET".equals(c5002ad.m12520b())) {
            throw new IllegalArgumentException("Request must be GET: " + c5002ad.m12520b());
        }
        this.f16025f = c5002ad;
        this.f16024a = abstractC5009ak;
        this.f16026g = random;
        this.f16027h = j;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f16028i = C5040f.m13158a(bArr).mo13190b();
        this.f16030k = new Runnable() { // from class: com.anythink.core.common.n.b.a.k.a.1
            @Override // java.lang.Runnable
            public final void run() {
                do {
                    try {
                    } catch (IOException unused) {
                        C4995a.this.m12477j();
                        return;
                    }
                } while (C4995a.this.m12475h());
            }
        };
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5008aj
    /* JADX INFO: renamed from: a */
    public final C5002ad mo12460a() {
        return this.f16025f;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5008aj
    /* JADX INFO: renamed from: b */
    public final synchronized long mo12467b() {
        return this.f16037r;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5008aj
    /* JADX INFO: renamed from: c */
    public final void mo12470c() {
        this.f16029j.mo12502c();
    }

    /* JADX INFO: renamed from: a */
    public final void m12463a(C5034z c5034z) {
        C5034z c5034zM13013a = c5034z.m12979t().m13011a(AbstractC5026r.f16436a).m13012a(f16020c).m13013a();
        final C5002ad c5002adM12545b = this.f16025f.m12524e().m12543a("Upgrade", "websocket").m12543a("Connection", "Upgrade").m12543a("Sec-WebSocket-Key", this.f16028i).m12543a("Sec-WebSocket-Version", AgooConstants.ACK_FLAG_NULL).m12545b();
        InterfaceC5013e interfaceC5013eMo11890a = AbstractC4937a.f15492a.mo11890a(c5034zM13013a, c5002adM12545b);
        this.f16029j = interfaceC5013eMo11890a;
        interfaceC5013eMo11890a.mo12500a(new InterfaceC5014f() { // from class: com.anythink.core.common.n.b.a.k.a.2
            @Override // com.anythink.core.common.p164n.p166b.InterfaceC5014f
            /* JADX INFO: renamed from: a */
            public final void mo11574a(C5004af c5004af) {
                C4947c c4947cMo11888a = AbstractC4937a.f15492a.mo11888a(c5004af);
                try {
                    C4995a.this.m12462a(c5004af, c4947cMo11888a);
                    try {
                        C4995a.this.m12464a(C4999aa.f16108a + " webSocket " + c5002adM12545b.m12518a().m12883l(), c4947cMo11888a.m11981f());
                        C4995a.this.m12471d();
                    } catch (Exception unused) {
                        C4995a.this.m12477j();
                    }
                } catch (IOException unused2) {
                    if (c4947cMo11888a != null) {
                        c4947cMo11888a.m11982g();
                    }
                    C4995a.this.m12477j();
                    C4955c.m12084a(c5004af);
                }
            }

            @Override // com.anythink.core.common.p164n.p166b.InterfaceC5014f
            /* JADX INFO: renamed from: a */
            public final void mo11575a(IOException iOException) {
                C4995a.this.m12477j();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m12462a(C5004af c5004af, C4947c c4947c) throws ProtocolException {
        if (c5004af.m12567c() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + c5004af.m12567c() + TextNode.PADDING_TEXT + c5004af.m12568d() + DXBindingXConstant.SINGLE_QUOTE);
        }
        String strM12565a = c5004af.m12565a("Connection");
        if (!"Upgrade".equalsIgnoreCase(strM12565a)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strM12565a + DXBindingXConstant.SINGLE_QUOTE);
        }
        String strM12565a2 = c5004af.m12565a("Upgrade");
        if (!"websocket".equalsIgnoreCase(strM12565a2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strM12565a2 + DXBindingXConstant.SINGLE_QUOTE);
        }
        String strM12565a3 = c5004af.m12565a("Sec-WebSocket-Accept");
        String strMo13190b = C5040f.m13154a(this.f16028i + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").mo13193d().mo13190b();
        if (strMo13190b.equals(strM12565a3)) {
            if (c4947c == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strMo13190b + "' but was '" + strM12565a3 + DXBindingXConstant.SINGLE_QUOTE);
    }

    /* JADX INFO: renamed from: a */
    public final void m12464a(String str, e eVar) {
        synchronized (this) {
            try {
                this.f16034o = eVar;
                this.f16032m = new C4998d(eVar.f16056c, eVar.f16058e, this.f16026g);
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, C4955c.m12081a(str, false));
                this.f16033n = scheduledThreadPoolExecutor;
                if (this.f16027h != 0) {
                    d dVar = new d();
                    long j = this.f16027h;
                    scheduledThreadPoolExecutor.scheduleAtFixedRate(dVar, j, j, TimeUnit.MILLISECONDS);
                }
                if (!this.f16036q.isEmpty()) {
                    m12459p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f16031l = new C4997c(eVar.f16056c, eVar.f16057d, this);
    }

    /* JADX INFO: renamed from: d */
    public final void m12471d() throws IOException {
        while (this.f16040u == -1) {
            this.f16031l.m12487a();
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m12454k() {
        try {
            this.f16031l.m12487a();
            return this.f16040u == -1;
        } catch (Exception unused) {
            m12477j();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12450a(int i, TimeUnit timeUnit) throws InterruptedException {
        this.f16033n.awaitTermination(i, timeUnit);
    }

    /* JADX INFO: renamed from: l */
    private void m12455l() throws InterruptedException {
        ScheduledFuture<?> scheduledFuture = this.f16039t;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f16033n.shutdown();
        this.f16033n.awaitTermination(10L, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: m */
    private synchronized int m12456m() {
        return this.f16043x;
    }

    /* JADX INFO: renamed from: n */
    private synchronized int m12457n() {
        return this.f16044y;
    }

    /* JADX INFO: renamed from: o */
    private synchronized int m12458o() {
        return this.f16045z;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p178k.C4997c.a
    /* JADX INFO: renamed from: b */
    public final synchronized void mo12468b(C5040f c5040f) {
        try {
            if (!this.f16042w && (!this.f16038s || !this.f16036q.isEmpty())) {
                this.f16035p.add(c5040f);
                m12459p();
                this.f16044y++;
            }
        } finally {
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p178k.C4997c.a
    /* JADX INFO: renamed from: g */
    public final synchronized void mo12474g() {
        this.f16045z++;
        this.f16023A = false;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p178k.C4997c.a
    /* JADX INFO: renamed from: a */
    public final void mo12461a(int i, String str) {
        e eVar;
        if (i == -1) {
            throw new IllegalArgumentException();
        }
        synchronized (this) {
            try {
                if (this.f16040u != -1) {
                    throw new IllegalStateException("already closed");
                }
                this.f16040u = i;
                this.f16041v = str;
                eVar = null;
                if (this.f16038s && this.f16036q.isEmpty()) {
                    e eVar2 = this.f16034o;
                    this.f16034o = null;
                    ScheduledFuture<?> scheduledFuture = this.f16039t;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f16033n.shutdown();
                    eVar = eVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C4955c.m12084a(eVar);
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5008aj
    /* JADX INFO: renamed from: a */
    public final boolean mo12466a(String str) {
        if (str == null) {
            throw new NullPointerException("text == null");
        }
        return m12451a(C5040f.m13154a(str), 1);
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5008aj
    /* JADX INFO: renamed from: a */
    public final boolean mo12465a(C5040f c5040f) {
        if (c5040f == null) {
            throw new NullPointerException("bytes == null");
        }
        return m12451a(c5040f, 2);
    }

    /* JADX INFO: renamed from: a */
    private synchronized boolean m12451a(C5040f c5040f, int i) {
        if (!this.f16042w && !this.f16038s) {
            if (this.f16037r + ((long) c5040f.mo13199j()) <= 16777216) {
                this.f16037r += (long) c5040f.mo13199j();
                this.f16036q.add(new c(i, c5040f));
                m12459p();
                return true;
            }
            m12453c((String) null);
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private synchronized boolean m12452c(C5040f c5040f) {
        try {
            if (!this.f16042w && (!this.f16038s || !this.f16036q.isEmpty())) {
                this.f16035p.add(c5040f);
                m12459p();
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5008aj
    /* JADX INFO: renamed from: b */
    public final boolean mo12469b(String str) {
        return m12453c(str);
    }

    /* JADX INFO: renamed from: c */
    private synchronized boolean m12453c(String str) {
        C5040f c5040fM13154a;
        try {
            C4996b.m12481b(1001);
            if (str != null) {
                c5040fM13154a = C5040f.m13154a(str);
                if (c5040fM13154a.mo13199j() > 123) {
                    throw new IllegalArgumentException("reason.size() > 123: ".concat(str));
                }
            } else {
                c5040fM13154a = null;
            }
            if (!this.f16042w && !this.f16038s) {
                this.f16038s = true;
                this.f16036q.add(new b(c5040fM13154a));
                m12459p();
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    private void m12459p() {
        if (!f16019b && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ScheduledExecutorService scheduledExecutorService = this.f16033n;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(this.f16030k);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m12475h() {
        e eVar;
        synchronized (this) {
            try {
                if (this.f16042w) {
                    return false;
                }
                C4998d c4998d = this.f16032m;
                C5040f c5040fPoll = this.f16035p.poll();
                Object obj = null;
                if (c5040fPoll == null) {
                    Object objPoll = this.f16036q.poll();
                    if (objPoll instanceof b) {
                        if (this.f16040u != -1) {
                            eVar = this.f16034o;
                            this.f16034o = null;
                            this.f16033n.shutdown();
                            obj = objPoll;
                        } else {
                            this.f16039t = this.f16033n.schedule(new a(), ((b) objPoll).f16052c, TimeUnit.MILLISECONDS);
                        }
                    } else if (objPoll == null) {
                        return false;
                    }
                    eVar = null;
                    obj = objPoll;
                } else {
                    eVar = null;
                }
                try {
                    if (c5040fPoll != null) {
                        c4998d.m12493b(c5040fPoll);
                    } else if (obj instanceof c) {
                        C5040f c5040f = ((c) obj).f16054b;
                        int i = ((c) obj).f16053a;
                        long jMo13199j = c5040f.mo13199j();
                        if (c4998d.f16100h) {
                            throw new IllegalStateException("Another message writer is active. Did you call close()?");
                        }
                        c4998d.f16100h = true;
                        C4998d.a aVar = c4998d.f16099g;
                        aVar.f16103a = i;
                        aVar.f16104b = jMo13199j;
                        aVar.f16105c = true;
                        aVar.f16106d = false;
                        InterfaceC5038d interfaceC5038dM13227a = C5048n.m13227a(aVar);
                        interfaceC5038dM13227a.mo13100d(c5040f);
                        interfaceC5038dM13227a.close();
                        synchronized (this) {
                            this.f16037r -= (long) c5040f.mo13199j();
                        }
                    } else if (obj instanceof b) {
                        b bVar = (b) obj;
                        c4998d.m12491a(bVar.f16050a, bVar.f16051b);
                    } else {
                        throw new AssertionError();
                    }
                    C4955c.m12084a(eVar);
                    return true;
                } catch (Throwable th) {
                    C4955c.m12084a(eVar);
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.a$d */
    public final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4995a.this.m12476i();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12476i() {
        synchronized (this) {
            try {
                if (this.f16042w) {
                    return;
                }
                C4998d c4998d = this.f16032m;
                int i = this.f16023A ? this.f16043x : -1;
                this.f16043x++;
                this.f16023A = true;
                if (i != -1) {
                    new SocketTimeoutException("sent ping but didn't receive pong within " + this.f16027h + "ms (after " + (i - 1) + " successful ping/pongs)");
                    m12477j();
                    return;
                }
                try {
                    c4998d.m12492a(C5040f.f16591b);
                } catch (IOException unused) {
                    m12477j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m12477j() {
        synchronized (this) {
            try {
                if (this.f16042w) {
                    return;
                }
                this.f16042w = true;
                e eVar = this.f16034o;
                this.f16034o = null;
                ScheduledFuture<?> scheduledFuture = this.f16039t;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ScheduledExecutorService scheduledExecutorService = this.f16033n;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdown();
                }
                C4955c.m12084a(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        final int f16053a;

        /* JADX INFO: renamed from: b */
        final C5040f f16054b;

        public c(int i, C5040f c5040f) {
            this.f16053a = i;
            this.f16054b = c5040f;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.a$b */
    public static final class b {

        /* JADX INFO: renamed from: b */
        final C5040f f16051b;

        /* JADX INFO: renamed from: a */
        final int f16050a = 1001;

        /* JADX INFO: renamed from: c */
        final long f16052c = 60000;

        public b(C5040f c5040f) {
            this.f16051b = c5040f;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.a$e */
    public static abstract class e implements Closeable {

        /* JADX INFO: renamed from: c */
        public final boolean f16056c = true;

        /* JADX INFO: renamed from: d */
        public final InterfaceC5039e f16057d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC5038d f16058e;

        public e(InterfaceC5039e interfaceC5039e, InterfaceC5038d interfaceC5038d) {
            this.f16057d = interfaceC5039e;
            this.f16058e = interfaceC5038d;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.a$a */
    public final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C4995a.this.mo12470c();
        }
    }
}
