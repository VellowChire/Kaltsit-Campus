package com.anythink.core.common.p164n.p166b.p167a.p169b;

import com.anythink.core.common.p164n.p166b.AbstractC5003ae;
import com.anythink.core.common.p164n.p166b.C4936a;
import com.anythink.core.common.p164n.p166b.C4999aa;
import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5006ah;
import com.anythink.core.common.p164n.p166b.C5015g;
import com.anythink.core.common.p164n.p166b.C5020l;
import com.anythink.core.common.p164n.p166b.C5028t;
import com.anythink.core.common.p164n.p166b.C5030v;
import com.anythink.core.common.p164n.p166b.C5034z;
import com.anythink.core.common.p164n.p166b.EnumC5000ab;
import com.anythink.core.common.p164n.p166b.InterfaceC5018j;
import com.anythink.core.common.p164n.p166b.InterfaceC5031w;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p170c.InterfaceC4958c;
import com.anythink.core.common.p164n.p166b.p167a.p171d.C4968a;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4969a;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4974f;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4975g;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4977i;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4982n;
import com.anythink.core.common.p164n.p166b.p167a.p172e.EnumC4970b;
import com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c;
import com.anythink.core.common.p164n.p166b.p167a.p177j.C4993e;
import com.anythink.core.common.p164n.p166b.p167a.p178k.C4995a;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.C5058x;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.LongCompanionObject;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.b.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4949e extends C4974f.c implements InterfaceC5018j {

    /* JADX INFO: renamed from: g */
    static final /* synthetic */ boolean f15604g = true;

    /* JADX INFO: renamed from: i */
    private static final String f15605i = "throw with null exception";

    /* JADX INFO: renamed from: j */
    private static final int f15606j = 21;

    /* JADX INFO: renamed from: a */
    public final C4950f f15607a;

    /* JADX INFO: renamed from: b */
    boolean f15608b;

    /* JADX INFO: renamed from: c */
    int f15609c;

    /* JADX INFO: renamed from: d */
    int f15610d;

    /* JADX INFO: renamed from: k */
    private final C5006ah f15613k;

    /* JADX INFO: renamed from: l */
    private Socket f15614l;

    /* JADX INFO: renamed from: m */
    private Socket f15615m;

    /* JADX INFO: renamed from: n */
    private C5028t f15616n;

    /* JADX INFO: renamed from: o */
    private EnumC5000ab f15617o;

    /* JADX INFO: renamed from: p */
    private C4974f f15618p;

    /* JADX INFO: renamed from: q */
    private InterfaceC5039e f15619q;

    /* JADX INFO: renamed from: r */
    private InterfaceC5038d f15620r;

    /* JADX INFO: renamed from: s */
    private int f15621s;

    /* JADX INFO: renamed from: t */
    private int f15622t = 1;

    /* JADX INFO: renamed from: e */
    final List<Reference<C4954j>> f15611e = new ArrayList();

    /* JADX INFO: renamed from: f */
    long f15612f = LongCompanionObject.MAX_VALUE;

    public C4949e(C4950f c4950f, C5006ah c5006ah) {
        this.f15607a = c4950f;
        this.f15613k = c5006ah;
    }

    /* JADX INFO: renamed from: e */
    public final void m12018e() {
        if (!f15604g && Thread.holdsLock(this.f15607a)) {
            throw new AssertionError();
        }
        synchronized (this.f15607a) {
            this.f15608b = true;
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4949e m11996a(C4950f c4950f, C5006ah c5006ah, Socket socket, long j) {
        C4949e c4949e = new C4949e(c4950f, c5006ah);
        c4949e.f15615m = socket;
        c4949e.f15612f = j;
        return c4949e;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010a A[RETURN] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12008a(int i, int i2, int i3, int i4, boolean z) throws Throwable {
        if (this.f15617o != null) {
            throw new IllegalStateException("already connected");
        }
        List<C5020l> listM11880f = this.f15613k.m12606a().m11880f();
        C4946b c4946b = new C4946b(listM11880f);
        if (this.f15613k.m12606a().m11883i() == null) {
            if (!listM11880f.contains(C5020l.f16393d)) {
                throw new C4952h(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strM12877f = this.f15613k.m12606a().m11874a().m12877f();
            if (!C4986c.m12420e().mo12407b(strM12877f)) {
                throw new C4952h(new UnknownServiceException("CLEARTEXT communication to " + strM12877f + " not permitted by network security policy"));
            }
        } else if (this.f15613k.m12606a().m11879e().contains(EnumC5000ab.H2_PRIOR_KNOWLEDGE)) {
            throw new C4952h(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        C4952h c4952h = null;
        do {
            try {
                if (this.f15613k.m12609d()) {
                    m12000a(i, i2, i3);
                    if (this.f15614l == null) {
                    }
                    if (!this.f15613k.m12609d() && this.f15614l == null) {
                        throw new C4952h(new ProtocolException("Too many tunnel connections attempted: 21"));
                    }
                    if (this.f15618p == null) {
                        synchronized (this.f15607a) {
                            this.f15622t = this.f15618p.m12254a();
                        }
                        return;
                    }
                    return;
                }
                m11999a(i, i2);
                if (this.f15613k.m12606a().m11883i() == null) {
                    List<EnumC5000ab> listM11879e = this.f15613k.m12606a().m11879e();
                    EnumC5000ab enumC5000ab = EnumC5000ab.H2_PRIOR_KNOWLEDGE;
                    if (listM11879e.contains(enumC5000ab)) {
                        this.f15615m = this.f15614l;
                        this.f15617o = enumC5000ab;
                        m11998a(i4);
                    } else {
                        this.f15615m = this.f15614l;
                        this.f15617o = EnumC5000ab.HTTP_1_1;
                    }
                } else {
                    m12001a(c4946b);
                    if (this.f15617o == EnumC5000ab.HTTP_2) {
                        m11998a(i4);
                    }
                }
                this.f15613k.m12608c();
                this.f15613k.m12607b();
                if (!this.f15613k.m12609d()) {
                }
                if (this.f15618p == null) {
                }
            } catch (IOException e) {
                C4955c.m12087a(this.f15615m);
                C4955c.m12087a(this.f15614l);
                this.f15615m = null;
                this.f15614l = null;
                this.f15619q = null;
                this.f15620r = null;
                this.f15616n = null;
                this.f15617o = null;
                this.f15618p = null;
                this.f15613k.m12608c();
                this.f15613k.m12607b();
                if (c4952h == null) {
                    c4952h = new C4952h(e);
                } else {
                    c4952h.m12034a(e);
                }
                if (!z) {
                    throw c4952h;
                }
            }
        } while (c4946b.m11965a(e));
        throw c4952h;
    }

    /* JADX INFO: renamed from: a */
    private void m11999a(int i, int i2) throws IOException {
        Socket socketCreateSocket;
        Proxy proxyM12607b = this.f15613k.m12607b();
        C4936a c4936aM12606a = this.f15613k.m12606a();
        if (proxyM12607b.type() == Proxy.Type.DIRECT || proxyM12607b.type() == Proxy.Type.HTTP) {
            socketCreateSocket = c4936aM12606a.m11877c().createSocket();
        } else {
            socketCreateSocket = new Socket(proxyM12607b);
        }
        this.f15614l = socketCreateSocket;
        this.f15613k.m12608c();
        this.f15614l.setSoTimeout(i2);
        try {
            C4986c.m12420e().mo12405a(this.f15614l, this.f15613k.m12608c(), i);
            try {
                this.f15619q = C5048n.m13228a(C5048n.m13240b(this.f15614l));
                this.f15620r = C5048n.m13227a(C5048n.m13232a(this.f15614l));
            } catch (NullPointerException e) {
                if (f15605i.equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f15613k.m12608c());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12002a(C4946b c4946b, int i) throws Throwable {
        if (this.f15613k.m12606a().m11883i() == null) {
            List<EnumC5000ab> listM11879e = this.f15613k.m12606a().m11879e();
            EnumC5000ab enumC5000ab = EnumC5000ab.H2_PRIOR_KNOWLEDGE;
            if (listM11879e.contains(enumC5000ab)) {
                this.f15615m = this.f15614l;
                this.f15617o = enumC5000ab;
                m11998a(i);
                return;
            } else {
                this.f15615m = this.f15614l;
                this.f15617o = EnumC5000ab.HTTP_1_1;
                return;
            }
        }
        m12001a(c4946b);
        if (this.f15617o == EnumC5000ab.HTTP_2) {
            m11998a(i);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11998a(int i) throws SocketException {
        this.f15615m.setSoTimeout(0);
        C4974f c4974fM12278a = new C4974f.a().m12277a(this.f15615m, this.f15613k.m12606a().m11874a().m12877f(), this.f15619q, this.f15620r).m12276a(this).m12275a(i).m12278a();
        this.f15618p = c4974fM12278a;
        c4974fM12278a.m12268b();
    }

    /* JADX INFO: renamed from: a */
    private void m12001a(C4946b c4946b) throws Throwable {
        SSLSocket sSLSocket;
        EnumC5000ab enumC5000abM12494a;
        C4936a c4936aM12606a = this.f15613k.m12606a();
        SSLSocket sSLSocket2 = null;
        try {
            try {
                sSLSocket = (SSLSocket) c4936aM12606a.m11883i().createSocket(this.f15614l, c4936aM12606a.m11874a().m12877f(), c4936aM12606a.m11874a().m12878g(), true);
            } catch (Throwable th) {
                th = th;
            }
        } catch (AssertionError e) {
            e = e;
        }
        try {
            C5020l c5020lM11964a = c4946b.m11964a(sSLSocket);
            if (c5020lM11964a.m12704a()) {
                C4986c.m12420e().mo12391a(sSLSocket, c4936aM12606a.m11874a().m12877f(), c4936aM12606a.m11879e());
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            C5028t c5028tM12800a = C5028t.m12800a(session);
            if (!c4936aM12606a.m11884j().verify(c4936aM12606a.m11874a().m12877f(), session)) {
                List<Certificate> listM12806c = c5028tM12800a.m12806c();
                if (!listM12806c.isEmpty()) {
                    X509Certificate x509Certificate = (X509Certificate) listM12806c.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + c4936aM12606a.m11874a().m12877f() + " not verified:\n    certificate: " + C5015g.m12676a((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + C4993e.m12444a(x509Certificate));
                }
                throw new SSLPeerUnverifiedException("Hostname " + c4936aM12606a.m11874a().m12877f() + " not verified (no certificates)");
            }
            c4936aM12606a.m11885k().m12681a(c4936aM12606a.m11874a().m12877f(), c5028tM12800a.m12806c());
            String strMo12390a = c5020lM11964a.m12704a() ? C4986c.m12420e().mo12390a(sSLSocket) : null;
            this.f15615m = sSLSocket;
            this.f15619q = C5048n.m13228a(C5048n.m13240b(sSLSocket));
            this.f15620r = C5048n.m13227a(C5048n.m13232a(this.f15615m));
            this.f15616n = c5028tM12800a;
            if (strMo12390a != null) {
                enumC5000abM12494a = EnumC5000ab.m12494a(strMo12390a);
            } else {
                enumC5000abM12494a = EnumC5000ab.HTTP_1_1;
            }
            this.f15617o = enumC5000abM12494a;
            C4986c.m12420e();
        } catch (AssertionError e2) {
            e = e2;
            if (!C4955c.m12091a(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                C4986c.m12420e();
            }
            C4955c.m12087a((Socket) sSLSocket2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private C5002ad m11997a(int i, int i2, C5002ad c5002ad, C5030v c5030v) throws IOException {
        String str = "CONNECT " + C4955c.m12071a(c5030v, true) + " HTTP/1.1";
        while (true) {
            C4968a c4968a = new C4968a(null, null, this.f15619q, this.f15620r);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f15619q.mo11902a().mo13210a(i, timeUnit);
            this.f15620r.mo12194a().mo13210a(i2, timeUnit);
            c4968a.m12191a(c5002ad.m12522c(), str);
            c4968a.mo12112c();
            C5004af c5004afM12592a = c4968a.mo12107a(false).m12585a(c5002ad).m12592a();
            c4968a.m12192c(c5004afM12592a);
            int iM12567c = c5004afM12592a.m12567c();
            if (iM12567c == 200) {
                if (this.f15619q.mo13098d().mo13111g() && this.f15620r.mo13094c().mo13111g()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iM12567c == 407) {
                C5002ad c5002adMo12621a = this.f15613k.m12606a().m11878d().mo12621a();
                if (c5002adMo12621a == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
                if ("close".equalsIgnoreCase(c5004afM12592a.m12565a("Connection"))) {
                    return c5002adMo12621a;
                }
                c5002ad = c5002adMo12621a;
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + c5004afM12592a.m12567c());
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private C5002ad m12004h() {
        C5002ad c5002adM12545b = new C5002ad.a().m12540a(this.f15613k.m12606a().m11874a()).m12542a("CONNECT", (AbstractC5003ae) null).m12543a("Host", C4955c.m12071a(this.f15613k.m12606a().m11874a(), true)).m12543a("Proxy-Connection", "Keep-Alive").m12545b();
        new C5004af.a().m12585a(c5002adM12545b).m12584a(EnumC5000ab.HTTP_1_1).m12582a(407).m12590a("Preemptive Authenticate").m12587a(C4955c.f15668d).m12583a(-1L).m12593b(-1L).m12591a("Proxy-Authenticate", C4999aa.f16108a + "-Preemptive").m12592a();
        C5002ad c5002adMo12621a = this.f15613k.m12606a().m11878d().mo12621a();
        return c5002adMo12621a != null ? c5002adMo12621a : c5002adM12545b;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12012a(C4936a c4936a, List<C5006ah> list) {
        if (this.f15611e.size() >= this.f15622t || this.f15608b || !AbstractC4937a.f15492a.mo11895a(this.f15613k.m12606a(), c4936a)) {
            return false;
        }
        if (c4936a.m11874a().m12877f().equals(this.f15613k.m12606a().m11874a().m12877f())) {
            return true;
        }
        if (this.f15618p != null && list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C5006ah c5006ah = list.get(i);
                Proxy.Type type = c5006ah.m12607b().type();
                Proxy.Type type2 = Proxy.Type.DIRECT;
                if (type == type2 && this.f15613k.m12607b().type() == type2 && this.f15613k.m12608c().equals(c5006ah.m12608c())) {
                    if (c4936a.m11884j() != C4993e.f16016a || !m12013a(c4936a.m11874a())) {
                        return false;
                    }
                    try {
                        c4936a.m11885k().m12681a(c4936a.m11874a().m12877f(), this.f15616n.m12806c());
                        return true;
                    } catch (SSLPeerUnverifiedException unused) {
                        return false;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m12003a(List<C5006ah> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C5006ah c5006ah = list.get(i);
            Proxy.Type type = c5006ah.m12607b().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.f15613k.m12607b().type() == type2 && this.f15613k.m12608c().equals(c5006ah.m12608c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12013a(C5030v c5030v) {
        if (c5030v.m12878g() != this.f15613k.m12606a().m11874a().m12878g()) {
            return false;
        }
        if (c5030v.m12877f().equals(this.f15613k.m12606a().m11874a().m12877f())) {
            return true;
        }
        if (this.f15616n != null) {
            C4993e c4993e = C4993e.f16016a;
            if (C4993e.m12447a(c5030v.m12877f(), (X509Certificate) this.f15616n.m12806c().get(0))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC4958c m12005a(C5034z c5034z, InterfaceC5031w.a aVar) throws SocketException {
        if (this.f15618p != null) {
            return new C4975g(c5034z, this, aVar, this.f15618p);
        }
        this.f15615m.setSoTimeout(aVar.mo12154e());
        C5058x c5058xMo11902a = this.f15619q.mo11902a();
        long jMo12154e = aVar.mo12154e();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c5058xMo11902a.mo13210a(jMo12154e, timeUnit);
        this.f15620r.mo12194a().mo13210a(aVar.mo12155f(), timeUnit);
        return new C4968a(c5034z, this, this.f15619q, this.f15620r);
    }

    /* JADX INFO: renamed from: a */
    public final C4995a.e m12006a(final C4947c c4947c) throws SocketException {
        this.f15615m.setSoTimeout(0);
        m12018e();
        return new C4995a.e(this.f15619q, this.f15620r) { // from class: com.anythink.core.common.n.b.a.b.e.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                c4947c.m11974a(true, true, null);
            }
        };
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5018j
    /* JADX INFO: renamed from: a */
    public final C5006ah mo12007a() {
        return this.f15613k;
    }

    /* JADX INFO: renamed from: f */
    public final void m12019f() {
        C4955c.m12087a(this.f15614l);
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5018j
    /* JADX INFO: renamed from: b */
    public final Socket mo12015b() {
        return this.f15615m;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12014a(boolean z) {
        if (this.f15615m.isClosed() || this.f15615m.isInputShutdown() || this.f15615m.isOutputShutdown()) {
            return false;
        }
        C4974f c4974f = this.f15618p;
        if (c4974f != null) {
            return c4974f.m12270b(System.nanoTime());
        }
        if (z) {
            try {
                int soTimeout = this.f15615m.getSoTimeout();
                try {
                    this.f15615m.setSoTimeout(1);
                    return !this.f15619q.mo13111g();
                } finally {
                    this.f15615m.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4974f.c
    /* JADX INFO: renamed from: a */
    public final void mo12010a(C4977i c4977i) {
        c4977i.m12319a(EnumC4970b.REFUSED_STREAM, (IOException) null);
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p172e.C4974f.c
    /* JADX INFO: renamed from: a */
    public final void mo12009a(C4974f c4974f) {
        synchronized (this.f15607a) {
            this.f15622t = c4974f.m12254a();
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5018j
    /* JADX INFO: renamed from: c */
    public final C5028t mo12016c() {
        return this.f15616n;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12020g() {
        return this.f15618p != null;
    }

    /* JADX INFO: renamed from: a */
    public final void m12011a(IOException iOException) {
        if (!f15604g && Thread.holdsLock(this.f15607a)) {
            throw new AssertionError();
        }
        synchronized (this.f15607a) {
            try {
                if (iOException instanceof C4982n) {
                    EnumC4970b enumC4970b = ((C4982n) iOException).f15975a;
                    if (enumC4970b == EnumC4970b.REFUSED_STREAM) {
                        int i = this.f15621s + 1;
                        this.f15621s = i;
                        if (i > 1) {
                            this.f15608b = true;
                            this.f15609c++;
                        }
                    } else if (enumC4970b != EnumC4970b.CANCEL) {
                        this.f15608b = true;
                        this.f15609c++;
                    }
                } else if (!m12020g() || (iOException instanceof C4969a)) {
                    this.f15608b = true;
                    if (this.f15610d == 0) {
                        if (iOException != null) {
                            C4950f c4950f = this.f15607a;
                            C5006ah c5006ah = this.f15613k;
                            if (c5006ah.m12607b().type() != Proxy.Type.DIRECT) {
                                C4936a c4936aM12606a = c5006ah.m12606a();
                                c4936aM12606a.m11881g().connectFailed(c4936aM12606a.m11874a().m12871a(), c5006ah.m12607b().address(), iOException);
                            }
                            c4950f.f15627a.m12030a(c5006ah);
                        }
                        this.f15609c++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5018j
    /* JADX INFO: renamed from: d */
    public final EnumC5000ab mo12017d() {
        return this.f15617o;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.f15613k.m12606a().m11874a().m12877f());
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(this.f15613k.m12606a().m11874a().m12878g());
        sb.append(", proxy=");
        sb.append(this.f15613k.m12607b());
        sb.append(" hostAddress=");
        sb.append(this.f15613k.m12608c());
        sb.append(" cipherSuite=");
        C5028t c5028t = this.f15616n;
        sb.append(c5028t != null ? c5028t.m12805b() : "none");
        sb.append(" protocol=");
        sb.append(this.f15617o);
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private void m12000a(int i, int i2, int i3) throws IOException {
        C5002ad c5002adM12545b = new C5002ad.a().m12540a(this.f15613k.m12606a().m11874a()).m12542a("CONNECT", (AbstractC5003ae) null).m12543a("Host", C4955c.m12071a(this.f15613k.m12606a().m11874a(), true)).m12543a("Proxy-Connection", "Keep-Alive").m12545b();
        new C5004af.a().m12585a(c5002adM12545b).m12584a(EnumC5000ab.HTTP_1_1).m12582a(407).m12590a("Preemptive Authenticate").m12587a(C4955c.f15668d).m12583a(-1L).m12593b(-1L).m12591a("Proxy-Authenticate", C4999aa.f16108a + "-Preemptive").m12592a();
        C5002ad c5002adMo12621a = this.f15613k.m12606a().m11878d().mo12621a();
        if (c5002adMo12621a != null) {
            c5002adM12545b = c5002adMo12621a;
        }
        C5030v c5030vM12518a = c5002adM12545b.m12518a();
        for (int i4 = 0; i4 < 21; i4++) {
            m11999a(i, i2);
            c5002adM12545b = m11997a(i2, i3, c5002adM12545b, c5030vM12518a);
            if (c5002adM12545b == null) {
                return;
            }
            C4955c.m12087a(this.f15614l);
            this.f15614l = null;
            this.f15620r = null;
            this.f15619q = null;
            this.f15613k.m12608c();
            this.f15613k.m12607b();
        }
    }
}
