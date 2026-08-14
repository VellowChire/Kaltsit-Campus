package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.AbstractC5026r;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5020l;
import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.InterfaceC5008aj;
import com.anythink.core.common.p164n.p166b.InterfaceC5013e;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p168a.InterfaceC4943f;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4947c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4950f;
import com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c;
import com.anythink.core.common.p164n.p166b.p167a.p175h.C4987a;
import com.anythink.core.common.p164n.p166b.p167a.p177j.AbstractC4991c;
import com.anythink.core.common.p164n.p166b.p167a.p177j.C4993e;
import com.anythink.core.common.p164n.p166b.p167a.p178k.C4995a;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.z */
/* JADX INFO: loaded from: classes2.dex */
public class C5034z implements InterfaceC5008aj.a, InterfaceC5013e.a, Cloneable {

    /* JADX INFO: renamed from: a */
    static final List<EnumC5000ab> f16506a = C4955c.m12079a(EnumC5000ab.HTTP_2, EnumC5000ab.HTTP_1_1);

    /* JADX INFO: renamed from: b */
    static final List<C5020l> f16507b = C4955c.m12079a(C5020l.f16391b, C5020l.f16393d);

    /* JADX INFO: renamed from: A */
    final int f16508A;

    /* JADX INFO: renamed from: B */
    final int f16509B;

    /* JADX INFO: renamed from: C */
    final int f16510C;

    /* JADX INFO: renamed from: D */
    final int f16511D;

    /* JADX INFO: renamed from: c */
    final C5024p f16512c;

    /* JADX INFO: renamed from: d */
    final Proxy f16513d;

    /* JADX INFO: renamed from: e */
    final List<EnumC5000ab> f16514e;

    /* JADX INFO: renamed from: f */
    final List<C5020l> f16515f;

    /* JADX INFO: renamed from: g */
    final List<InterfaceC5031w> f16516g;

    /* JADX INFO: renamed from: h */
    final List<InterfaceC5031w> f16517h;

    /* JADX INFO: renamed from: i */
    final AbstractC5026r.a f16518i;

    /* JADX INFO: renamed from: j */
    final ProxySelector f16519j;

    /* JADX INFO: renamed from: k */
    final InterfaceC5022n f16520k;

    /* JADX INFO: renamed from: l */
    final C5011c f16521l;

    /* JADX INFO: renamed from: m */
    final InterfaceC4943f f16522m;

    /* JADX INFO: renamed from: n */
    final SocketFactory f16523n;

    /* JADX INFO: renamed from: o */
    final SSLSocketFactory f16524o;

    /* JADX INFO: renamed from: p */
    final AbstractC4991c f16525p;

    /* JADX INFO: renamed from: q */
    final HostnameVerifier f16526q;

    /* JADX INFO: renamed from: r */
    final C5015g f16527r;

    /* JADX INFO: renamed from: s */
    final InterfaceC5010b f16528s;

    /* JADX INFO: renamed from: t */
    final InterfaceC5010b f16529t;

    /* JADX INFO: renamed from: u */
    final C5019k f16530u;

    /* JADX INFO: renamed from: v */
    final InterfaceC5025q f16531v;

    /* JADX INFO: renamed from: w */
    final boolean f16532w;

    /* JADX INFO: renamed from: x */
    final boolean f16533x;

    /* JADX INFO: renamed from: y */
    final boolean f16534y;

    /* JADX INFO: renamed from: z */
    final int f16535z;

    static {
        AbstractC4937a.f15492a = new AbstractC4937a() { // from class: com.anythink.core.common.n.b.z.1
            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a
            /* JADX INFO: renamed from: a */
            public final void mo11893a(C5029u.a aVar, String str) {
                aVar.m12830a(str);
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a
            /* JADX INFO: renamed from: a */
            public final void mo11894a(C5029u.a aVar, String str, String str2) {
                aVar.m12835c(str, str2);
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a
            /* JADX INFO: renamed from: a */
            public final C4950f mo11889a(C5019k c5019k) {
                return c5019k.f16389a;
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a
            /* JADX INFO: renamed from: a */
            public final boolean mo11895a(C4936a c4936a, C4936a c4936a2) {
                return c4936a.m11875a(c4936a2);
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a
            /* JADX INFO: renamed from: a */
            public final int mo11887a(C5004af.a aVar) {
                return aVar.f16161c;
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a
            /* JADX INFO: renamed from: a */
            public final InterfaceC5013e mo11890a(C5034z c5034z, C5002ad c5002ad) {
                return C5001ac.m12497a(c5034z, c5002ad, true);
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a
            /* JADX INFO: renamed from: a */
            public final C4947c mo11888a(C5004af c5004af) {
                return c5004af.f16157m;
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a
            /* JADX INFO: renamed from: a */
            public final void mo11892a(C5020l c5020l, SSLSocket sSLSocket, boolean z) {
                String[] enabledCipherSuites;
                String[] enabledProtocols;
                if (c5020l.f16398g != null) {
                    enabledCipherSuites = C4955c.m12093a(C5017i.f16293a, sSLSocket.getEnabledCipherSuites(), c5020l.f16398g);
                } else {
                    enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
                }
                if (c5020l.f16399h != null) {
                    enabledProtocols = C4955c.m12093a(C4955c.f15671g, sSLSocket.getEnabledProtocols(), c5020l.f16399h);
                } else {
                    enabledProtocols = sSLSocket.getEnabledProtocols();
                }
                String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
                int iM12070a = C4955c.m12070a(C5017i.f16293a, supportedCipherSuites, "TLS_FALLBACK_SCSV");
                if (z && iM12070a != -1) {
                    enabledCipherSuites = C4955c.m12094a(enabledCipherSuites, supportedCipherSuites[iM12070a]);
                }
                C5020l c5020lM12713b = new C5020l.a(c5020l).m12711a(enabledCipherSuites).m12712b(enabledProtocols).m12713b();
                String[] strArr = c5020lM12713b.f16399h;
                if (strArr != null) {
                    sSLSocket.setEnabledProtocols(strArr);
                }
                String[] strArr2 = c5020lM12713b.f16398g;
                if (strArr2 != null) {
                    sSLSocket.setEnabledCipherSuites(strArr2);
                }
            }

            @Override // com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a
            /* JADX INFO: renamed from: a */
            public final void mo11891a(C5004af.a aVar, C4947c c4947c) {
                aVar.f16171m = c4947c;
            }
        };
    }

    public C5034z() {
        this(new a());
    }

    public C5034z(a aVar) {
        boolean z;
        this.f16512c = aVar.f16538a;
        this.f16513d = aVar.f16539b;
        this.f16514e = aVar.f16540c;
        List<C5020l> list = aVar.f16541d;
        this.f16515f = list;
        this.f16516g = C4955c.m12078a(aVar.f16542e);
        this.f16517h = C4955c.m12078a(aVar.f16543f);
        this.f16518i = aVar.f16544g;
        this.f16519j = aVar.f16545h;
        this.f16520k = aVar.f16546i;
        this.f16521l = aVar.f16547j;
        this.f16522m = aVar.f16548k;
        this.f16523n = aVar.f16549l;
        Iterator<C5020l> it = list.iterator();
        loop0: while (true) {
            z = false;
            while (it.hasNext()) {
                z = (z || it.next().f16396e) ? true : z;
            }
        }
        SSLSocketFactory sSLSocketFactory = aVar.f16550m;
        if (sSLSocketFactory != null || !z) {
            this.f16524o = sSLSocketFactory;
            this.f16525p = aVar.f16551n;
        } else {
            X509TrustManager x509TrustManagerM12082a = C4955c.m12082a();
            this.f16524o = m12953a(x509TrustManagerM12082a);
            this.f16525p = C4986c.m12420e().mo12400a(x509TrustManagerM12082a);
        }
        if (this.f16524o != null) {
            C4986c.m12420e();
        }
        this.f16526q = aVar.f16552o;
        this.f16527r = aVar.f16553p.m12680a(this.f16525p);
        this.f16528s = aVar.f16554q;
        this.f16529t = aVar.f16555r;
        this.f16530u = aVar.f16556s;
        this.f16531v = aVar.f16557t;
        this.f16532w = aVar.f16558u;
        this.f16533x = aVar.f16559v;
        this.f16534y = aVar.f16560w;
        this.f16535z = aVar.f16561x;
        this.f16508A = aVar.f16562y;
        this.f16509B = aVar.f16563z;
        this.f16510C = aVar.f16536A;
        this.f16511D = aVar.f16537B;
        if (this.f16516g.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f16516g);
        }
        if (this.f16517h.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f16517h);
        }
    }

    /* JADX INFO: renamed from: a */
    private static SSLSocketFactory m12953a(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextMo12408c = C4986c.m12420e().mo12408c();
            sSLContextMo12408c.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContextMo12408c.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m12960a() {
        return this.f16535z;
    }

    /* JADX INFO: renamed from: u */
    private int m12954u() {
        return this.f16508A;
    }

    /* JADX INFO: renamed from: v */
    private int m12955v() {
        return this.f16509B;
    }

    /* JADX INFO: renamed from: w */
    private int m12956w() {
        return this.f16510C;
    }

    /* JADX INFO: renamed from: b */
    public final int m12961b() {
        return this.f16511D;
    }

    /* JADX INFO: renamed from: c */
    public final Proxy m12962c() {
        return this.f16513d;
    }

    /* JADX INFO: renamed from: d */
    public final ProxySelector m12963d() {
        return this.f16519j;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC5022n m12964e() {
        return this.f16520k;
    }

    /* JADX INFO: renamed from: x */
    private C5011c m12957x() {
        return this.f16521l;
    }

    /* JADX INFO: renamed from: y */
    private InterfaceC4943f m12958y() {
        C5011c c5011c = this.f16521l;
        return c5011c != null ? c5011c.f16195a : this.f16522m;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC5025q m12965f() {
        return this.f16531v;
    }

    /* JADX INFO: renamed from: g */
    public final SocketFactory m12966g() {
        return this.f16523n;
    }

    /* JADX INFO: renamed from: h */
    public final SSLSocketFactory m12967h() {
        return this.f16524o;
    }

    /* JADX INFO: renamed from: i */
    public final HostnameVerifier m12968i() {
        return this.f16526q;
    }

    /* JADX INFO: renamed from: j */
    public final C5015g m12969j() {
        return this.f16527r;
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC5010b m12970k() {
        return this.f16529t;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC5010b m12971l() {
        return this.f16528s;
    }

    /* JADX INFO: renamed from: m */
    public final C5019k m12972m() {
        return this.f16530u;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m12973n() {
        return this.f16532w;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m12974o() {
        return this.f16533x;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m12975p() {
        return this.f16534y;
    }

    /* JADX INFO: renamed from: z */
    private C5024p m12959z() {
        return this.f16512c;
    }

    /* JADX INFO: renamed from: q */
    public final List<EnumC5000ab> m12976q() {
        return this.f16514e;
    }

    /* JADX INFO: renamed from: r */
    public final List<C5020l> m12977r() {
        return this.f16515f;
    }

    /* JADX INFO: renamed from: A */
    private List<InterfaceC5031w> m12951A() {
        return this.f16516g;
    }

    /* JADX INFO: renamed from: B */
    private List<InterfaceC5031w> m12952B() {
        return this.f16517h;
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC5026r.a m12978s() {
        return this.f16518i;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5013e.a
    /* JADX INFO: renamed from: a */
    public final InterfaceC5013e mo12674a(C5002ad c5002ad) {
        return C5001ac.m12497a(this, c5002ad, false);
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5008aj.a
    /* JADX INFO: renamed from: a */
    public final InterfaceC5008aj mo12614a(C5002ad c5002ad, AbstractC5009ak abstractC5009ak) {
        C4995a c4995a = new C4995a(c5002ad, abstractC5009ak, new Random(), this.f16511D);
        c4995a.m12463a(this);
        return c4995a;
    }

    /* JADX INFO: renamed from: t */
    public final a m12979t() {
        return new a(this);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.z$a */
    public static final class a {

        /* JADX INFO: renamed from: A */
        int f16536A;

        /* JADX INFO: renamed from: B */
        int f16537B;

        /* JADX INFO: renamed from: a */
        C5024p f16538a;

        /* JADX INFO: renamed from: b */
        Proxy f16539b;

        /* JADX INFO: renamed from: c */
        List<EnumC5000ab> f16540c;

        /* JADX INFO: renamed from: d */
        List<C5020l> f16541d;

        /* JADX INFO: renamed from: e */
        final List<InterfaceC5031w> f16542e;

        /* JADX INFO: renamed from: f */
        final List<InterfaceC5031w> f16543f;

        /* JADX INFO: renamed from: g */
        AbstractC5026r.a f16544g;

        /* JADX INFO: renamed from: h */
        ProxySelector f16545h;

        /* JADX INFO: renamed from: i */
        InterfaceC5022n f16546i;

        /* JADX INFO: renamed from: j */
        C5011c f16547j;

        /* JADX INFO: renamed from: k */
        InterfaceC4943f f16548k;

        /* JADX INFO: renamed from: l */
        SocketFactory f16549l;

        /* JADX INFO: renamed from: m */
        SSLSocketFactory f16550m;

        /* JADX INFO: renamed from: n */
        AbstractC4991c f16551n;

        /* JADX INFO: renamed from: o */
        HostnameVerifier f16552o;

        /* JADX INFO: renamed from: p */
        C5015g f16553p;

        /* JADX INFO: renamed from: q */
        InterfaceC5010b f16554q;

        /* JADX INFO: renamed from: r */
        InterfaceC5010b f16555r;

        /* JADX INFO: renamed from: s */
        C5019k f16556s;

        /* JADX INFO: renamed from: t */
        InterfaceC5025q f16557t;

        /* JADX INFO: renamed from: u */
        boolean f16558u;

        /* JADX INFO: renamed from: v */
        boolean f16559v;

        /* JADX INFO: renamed from: w */
        boolean f16560w;

        /* JADX INFO: renamed from: x */
        int f16561x;

        /* JADX INFO: renamed from: y */
        int f16562y;

        /* JADX INFO: renamed from: z */
        int f16563z;

        public a() {
            this.f16542e = new ArrayList();
            this.f16543f = new ArrayList();
            this.f16538a = new C5024p();
            this.f16540c = C5034z.f16506a;
            this.f16541d = C5034z.f16507b;
            this.f16544g = AbstractC5026r.m12766a(AbstractC5026r.f16436a);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f16545h = proxySelector;
            if (proxySelector == null) {
                this.f16545h = new C4987a();
            }
            this.f16546i = InterfaceC5022n.f16426a;
            this.f16549l = SocketFactory.getDefault();
            this.f16552o = C4993e.f16016a;
            this.f16553p = C5015g.f16256a;
            InterfaceC5010b interfaceC5010b = InterfaceC5010b.f16190a;
            this.f16554q = interfaceC5010b;
            this.f16555r = interfaceC5010b;
            this.f16556s = new C5019k();
            this.f16557t = InterfaceC5025q.f16435a;
            this.f16558u = true;
            this.f16559v = true;
            this.f16560w = true;
            this.f16561x = 0;
            this.f16562y = 10000;
            this.f16563z = 10000;
            this.f16536A = 10000;
            this.f16537B = 0;
        }

        public a(C5034z c5034z) {
            ArrayList arrayList = new ArrayList();
            this.f16542e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f16543f = arrayList2;
            this.f16538a = c5034z.f16512c;
            this.f16539b = c5034z.f16513d;
            this.f16540c = c5034z.f16514e;
            this.f16541d = c5034z.f16515f;
            arrayList.addAll(c5034z.f16516g);
            arrayList2.addAll(c5034z.f16517h);
            this.f16544g = c5034z.f16518i;
            this.f16545h = c5034z.f16519j;
            this.f16546i = c5034z.f16520k;
            this.f16548k = c5034z.f16522m;
            this.f16547j = c5034z.f16521l;
            this.f16549l = c5034z.f16523n;
            this.f16550m = c5034z.f16524o;
            this.f16551n = c5034z.f16525p;
            this.f16552o = c5034z.f16526q;
            this.f16553p = c5034z.f16527r;
            this.f16554q = c5034z.f16528s;
            this.f16555r = c5034z.f16529t;
            this.f16556s = c5034z.f16530u;
            this.f16557t = c5034z.f16531v;
            this.f16558u = c5034z.f16532w;
            this.f16559v = c5034z.f16533x;
            this.f16560w = c5034z.f16534y;
            this.f16561x = c5034z.f16535z;
            this.f16562y = c5034z.f16508A;
            this.f16563z = c5034z.f16509B;
            this.f16536A = c5034z.f16510C;
            this.f16537B = c5034z.f16511D;
        }

        /* JADX INFO: renamed from: d */
        private a m13003d(long j, TimeUnit timeUnit) {
            this.f16561x = C4955c.m12069a("timeout", j, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12988a(Duration duration) {
            this.f16561x = C4955c.m12069a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m13007a(long j, TimeUnit timeUnit) {
            this.f16562y = C4955c.m12069a("timeout", j, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12996b(Duration duration) {
            this.f16562y = C4955c.m12069a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m13014b(long j, TimeUnit timeUnit) {
            this.f16563z = C4955c.m12069a("timeout", j, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: c */
        private a m13000c(Duration duration) {
            this.f16563z = C4955c.m12069a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final a m13015c(long j, TimeUnit timeUnit) {
            this.f16536A = C4955c.m12069a("timeout", j, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: d */
        private a m13004d(Duration duration) {
            this.f16536A = C4955c.m12069a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* JADX INFO: renamed from: e */
        private a m13005e(long j, TimeUnit timeUnit) {
            this.f16537B = C4955c.m12069a("interval", j, timeUnit);
            return this;
        }

        /* JADX INFO: renamed from: e */
        private a m13006e(Duration duration) {
            this.f16537B = C4955c.m12069a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12986a(Proxy proxy) {
            this.f16539b = proxy;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12987a(ProxySelector proxySelector) {
            if (proxySelector == null) {
                throw new NullPointerException("proxySelector == null");
            }
            this.f16545h = proxySelector;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12983a(InterfaceC5022n interfaceC5022n) {
            if (interfaceC5022n == null) {
                throw new NullPointerException("cookieJar == null");
            }
            this.f16546i = interfaceC5022n;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12981a(C5011c c5011c) {
            this.f16547j = c5011c;
            this.f16548k = null;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m13010a(InterfaceC5025q interfaceC5025q) {
            this.f16557t = interfaceC5025q;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12989a(SocketFactory socketFactory) {
            if (socketFactory == null) {
                throw new NullPointerException("socketFactory == null");
            }
            if (socketFactory instanceof SSLSocketFactory) {
                throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
            }
            this.f16549l = socketFactory;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12991a(SSLSocketFactory sSLSocketFactory) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            this.f16550m = sSLSocketFactory;
            this.f16551n = C4986c.m12420e().m12425b(sSLSocketFactory);
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12992a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            if (x509TrustManager == null) {
                throw new NullPointerException("trustManager == null");
            }
            this.f16550m = sSLSocketFactory;
            this.f16551n = C4986c.m12420e().mo12400a(x509TrustManager);
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12990a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier == null) {
                throw new NullPointerException("hostnameVerifier == null");
            }
            this.f16552o = hostnameVerifier;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12982a(C5015g c5015g) {
            if (c5015g == null) {
                throw new NullPointerException("certificatePinner == null");
            }
            this.f16553p = c5015g;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12980a(InterfaceC5010b interfaceC5010b) {
            if (interfaceC5010b == null) {
                throw new NullPointerException("authenticator == null");
            }
            this.f16555r = interfaceC5010b;
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12994b(InterfaceC5010b interfaceC5010b) {
            if (interfaceC5010b == null) {
                throw new NullPointerException("proxyAuthenticator == null");
            }
            this.f16554q = interfaceC5010b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m13008a(C5019k c5019k) {
            if (c5019k == null) {
                throw new NullPointerException("connectionPool == null");
            }
            this.f16556s = c5019k;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12993a(boolean z) {
            this.f16558u = z;
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12998b(boolean z) {
            this.f16559v = z;
            return this;
        }

        /* JADX INFO: renamed from: c */
        private a m13001c(boolean z) {
            this.f16560w = z;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m13009a(C5024p c5024p) {
            this.f16538a = c5024p;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m13012a(List<EnumC5000ab> list) {
            ArrayList arrayList = new ArrayList(list);
            EnumC5000ab enumC5000ab = EnumC5000ab.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(enumC5000ab) && !arrayList.contains(EnumC5000ab.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: ".concat(String.valueOf(arrayList)));
            }
            if (arrayList.contains(enumC5000ab) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: ".concat(String.valueOf(arrayList)));
            }
            if (arrayList.contains(EnumC5000ab.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: ".concat(String.valueOf(arrayList)));
            }
            if (arrayList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            arrayList.remove(EnumC5000ab.SPDY_3);
            this.f16540c = Collections.unmodifiableList(arrayList);
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12997b(List<C5020l> list) {
            this.f16541d = C4955c.m12078a(list);
            return this;
        }

        /* JADX INFO: renamed from: b */
        private List<InterfaceC5031w> m12999b() {
            return this.f16542e;
        }

        /* JADX INFO: renamed from: a */
        private a m12985a(InterfaceC5031w interfaceC5031w) {
            if (interfaceC5031w == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.f16542e.add(interfaceC5031w);
            return this;
        }

        /* JADX INFO: renamed from: c */
        private List<InterfaceC5031w> m13002c() {
            return this.f16543f;
        }

        /* JADX INFO: renamed from: b */
        private a m12995b(InterfaceC5031w interfaceC5031w) {
            if (interfaceC5031w == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.f16543f.add(interfaceC5031w);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m13011a(AbstractC5026r abstractC5026r) {
            if (abstractC5026r == null) {
                throw new NullPointerException("eventListener == null");
            }
            this.f16544g = AbstractC5026r.m12766a(abstractC5026r);
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12984a(AbstractC5026r.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("eventListenerFactory == null");
            }
            this.f16544g = aVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C5034z m13013a() {
            return new C5034z(this);
        }
    }
}
