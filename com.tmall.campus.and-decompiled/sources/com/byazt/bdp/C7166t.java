package com.byazt.bdp;

import com.byazt.nmd.C9171g;
import com.byazt.nmd.C9177mj;
import com.byazt.nmd.C9180w;
import com.byazt.nmd.EnumC9168a;
import com.byazt.p262an.C7023i;
import com.byazt.p262an.InterfaceC7026t;
import com.byazt.p430ib.AbstractC8256qa;
import com.byazt.p430ib.C8238cz;
import com.byazt.p430ib.C8241fo;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8251mj;
import com.byazt.p430ib.C8252n;
import com.byazt.p430ib.C8254p;
import com.byazt.p430ib.C8260tn;
import com.byazt.p430ib.C8261vf;
import com.byazt.p430ib.C8263ww;
import com.byazt.p430ib.C8266z;
import com.byazt.p430ib.EnumC8240e;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p430ib.InterfaceC8242g;
import com.byazt.p430ib.InterfaceC8245i;
import com.byazt.p492kw.C8732c;
import com.byazt.p492kw.C8741l;
import com.byazt.p492kw.InterfaceC8734dt;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p492kw.InterfaceC8747tn;
import com.byazt.p543ni.C9142vf;
import com.byazt.p612qq.AbstractC9650vf;
import com.byazt.p612qq.C9648dt;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p771xl.C10744i;
import com.byazt.p778xu.C10849i;
import com.kwad.sdk.api.core.RequestParamsUtils;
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
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.LongCompanionObject;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.bdp.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1030, 15})
public final class C7166t extends C9177mj.a implements InterfaceC8242g {

    /* JADX INFO: renamed from: a */
    public int f29886a;

    /* JADX INFO: renamed from: fo */
    public Socket f29888fo;

    /* JADX INFO: renamed from: g */
    public Socket f29889g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8738i f29890h;

    /* JADX INFO: renamed from: ju */
    public C9177mj f29892ju;

    /* JADX INFO: renamed from: l */
    public EnumC8240e f29893l;

    /* JADX INFO: renamed from: lg */
    public InterfaceC8734dt f29894lg;

    /* JADX INFO: renamed from: mj */
    public final C8241fo f29895mj;

    /* JADX INFO: renamed from: vf */
    public boolean f29897vf;

    /* JADX INFO: renamed from: y */
    public final C8252n f29898y;

    /* JADX INFO: renamed from: z */
    public C8238cz f29899z;

    /* JADX INFO: renamed from: t */
    public int f29896t = 1;

    /* JADX INFO: renamed from: dt */
    public final List<Reference<C7165mj>> f29887dt = new ArrayList();

    /* JADX INFO: renamed from: i */
    public long f29891i = LongCompanionObject.MAX_VALUE;

    public C7166t(C8241fo c8241fo, C8252n c8252n) {
        this.f29895mj = c8241fo;
        this.f29898y = c8252n;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0 A[RETURN] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m29337vf(int i, int i2, int i3, boolean z, InterfaceC8245i interfaceC8245i, AbstractC8256qa abstractC8256qa) {
        if (this.f29893l != null) {
            throw new IllegalStateException("already connected");
        }
        List<C8266z> listM37651w = this.f29898y.m37522vf().m37651w();
        C7162a c7162a = new C7162a(listM37651w);
        if (this.f29898y.m37522vf().m37645g() == null) {
            if (!listM37651w.contains(C8266z.f36284t)) {
                throw new C7164i(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strM37615mj = this.f29898y.m37522vf().m37649vf().m37615mj();
            if (!C10744i.m52748a().mo52754a(strM37615mj)) {
                throw new C7164i(new UnknownServiceException("CLEARTEXT communication to " + strM37615mj + " not permitted by network security policy"));
            }
        }
        C7164i c7164i = null;
        do {
            try {
                if (this.f29898y.m37520dt()) {
                    m29326vf(i, i2, i3, interfaceC8245i, abstractC8256qa);
                    if (this.f29889g == null) {
                        if (!this.f29898y.m37520dt() && this.f29889g == null) {
                            throw new C7164i(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        if (this.f29892ju == null) {
                            synchronized (this.f29895mj) {
                                this.f29896t = this.f29892ju.m43193vf();
                            }
                            return;
                        }
                        return;
                    }
                } else {
                    try {
                        m29327vf(i, i2, interfaceC8245i, abstractC8256qa);
                    } catch (IOException e) {
                        e = e;
                        C9649t.m46158vf(this.f29888fo);
                        C9649t.m46158vf(this.f29889g);
                        this.f29888fo = null;
                        this.f29889g = null;
                        this.f29890h = null;
                        this.f29894lg = null;
                        this.f29899z = null;
                        this.f29893l = null;
                        this.f29892ju = null;
                        abstractC8256qa.mo37580vf(interfaceC8245i, this.f29898y.m37521t(), this.f29898y.m37519a(), null, e);
                        if (c7164i == null) {
                            c7164i = new C7164i(e);
                        } else {
                            c7164i.m29307vf(e);
                        }
                        if (!z) {
                            throw c7164i;
                        }
                    }
                }
                m29329vf(c7162a, interfaceC8245i, abstractC8256qa);
                if (!this.f29898y.m37520dt()) {
                }
                if (this.f29892ju == null) {
                }
            } catch (IOException e2) {
                e = e2;
            }
        } while (c7162a.m29301vf(e));
        throw c7164i;
    }

    /* JADX INFO: renamed from: vf */
    private void m29326vf(int i, int i2, int i3, InterfaceC8245i interfaceC8245i, AbstractC8256qa abstractC8256qa) throws IOException {
        C8263ww c8263wwM29330w = m29330w();
        C8260tn c8260tnM37661vf = c8263wwM29330w.m37661vf();
        for (int i4 = 0; i4 < 21; i4++) {
            m29327vf(i, i2, interfaceC8245i, abstractC8256qa);
            c8263wwM29330w = m29325vf(i2, i3, c8263wwM29330w, c8260tnM37661vf);
            if (c8263wwM29330w == null) {
                return;
            }
            C9649t.m46158vf(this.f29889g);
            this.f29889g = null;
            this.f29894lg = null;
            this.f29890h = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29327vf(int i, int i2, InterfaceC8245i interfaceC8245i, AbstractC8256qa abstractC8256qa) throws IOException {
        Proxy proxyM37519a = this.f29898y.m37519a();
        Socket socketCreateSocket = (proxyM37519a.type() == Proxy.Type.DIRECT || proxyM37519a.type() == Proxy.Type.HTTP) ? this.f29898y.m37522vf().m37648t().createSocket() : new Socket(proxyM37519a);
        this.f29889g = socketCreateSocket;
        socketCreateSocket.setSoTimeout(i2);
        try {
            C10744i.m52748a().mo52760vf(this.f29889g, this.f29898y.m37521t(), i);
            try {
                this.f29890h = C8741l.m40578vf(C8741l.m40574a(this.f29889g));
                this.f29894lg = C8741l.m40577vf(C8741l.m40582vf(this.f29889g));
            } catch (NullPointerException e) {
                if ("throw with null exception".equals(e.getMessage())) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f29898y.m37521t());
            connectException.initCause(e2);
            throw connectException;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29329vf(C7162a c7162a, InterfaceC8245i interfaceC8245i, AbstractC8256qa abstractC8256qa) throws Throwable {
        if (this.f29898y.m37522vf().m37645g() == null) {
            this.f29893l = EnumC8240e.HTTP_1_1;
            this.f29888fo = this.f29889g;
            return;
        }
        m29328vf(c7162a);
        try {
            if (this.f29893l == EnumC8240e.HTTP_2) {
                this.f29888fo.setSoTimeout(0);
                C9177mj c9177mjM43218vf = new C9177mj.vf(true).m43217vf(this.f29888fo, this.f29898y.m37522vf().m37649vf().m37615mj(), this.f29890h, this.f29894lg).m43216vf(this).m43218vf();
                this.f29892ju = c9177mjM43218vf;
                c9177mjM43218vf.m43191t();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29328vf(C7162a c7162a) throws Throwable {
        SSLSocket sSLSocket;
        C8261vf c8261vfM37522vf = this.f29898y.m37522vf();
        SSLSocket sSLSocket2 = null;
        try {
            try {
                sSLSocket = (SSLSocket) c8261vfM37522vf.m37645g().createSocket(this.f29889g, c8261vfM37522vf.m37649vf().m37615mj(), c8261vfM37522vf.m37649vf().m37620y(), true);
            } catch (AssertionError e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            C8266z c8266zM29300vf = c7162a.m29300vf(sSLSocket);
            if (c8266zM29300vf.m37696dt()) {
                C10744i.m52748a().mo52740vf(sSLSocket, c8261vfM37522vf.m37649vf().m37615mj(), c8261vfM37522vf.m37646i());
            }
            try {
                sSLSocket.startHandshake();
            } catch (Throwable unused) {
            }
            C8238cz c8238czM37396vf = C8238cz.m37396vf(sSLSocket.getSession());
            if (!c8261vfM37522vf.m37644fo().verify(c8261vfM37522vf.m37649vf().m37615mj(), sSLSocket.getSession())) {
                X509Certificate x509Certificate = (X509Certificate) c8238czM37396vf.m37399t().get(0);
                throw new SSLPeerUnverifiedException("Hostname " + c8261vfM37522vf.m37649vf().m37615mj() + " not verified:\n    certificate: " + C8251mj.m37513vf((Certificate) x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + C10849i.m52999vf(x509Certificate));
            }
            c8261vfM37522vf.m37653z().m37516vf(c8261vfM37522vf.m37649vf().m37615mj(), c8238czM37396vf.m37399t());
            String strMo52739vf = c8266zM29300vf.m37696dt() ? C10744i.m52748a().mo52739vf(sSLSocket) : null;
            this.f29888fo = sSLSocket;
            this.f29890h = C8741l.m40578vf(C8741l.m40574a(sSLSocket));
            this.f29894lg = C8741l.m40577vf(C8741l.m40582vf(this.f29888fo));
            this.f29899z = c8238czM37396vf;
            this.f29893l = strMo52739vf != null ? EnumC8240e.m37417vf(strMo52739vf) : EnumC8240e.HTTP_1_1;
            C10744i.m52748a().mo52753a(sSLSocket);
        } catch (AssertionError e2) {
            e = e2;
            if (!C9649t.m46160vf(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                C10744i.m52748a().mo52753a(sSLSocket2);
            }
            C9649t.m46158vf((Socket) sSLSocket2);
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private C8263ww m29325vf(int i, int i2, C8263ww c8263ww, C8260tn c8260tn) throws IOException {
        String str = "CONNECT " + C9649t.m46148vf(c8260tn, true) + " HTTP/1.1";
        while (true) {
            C9142vf c9142vf = new C9142vf(null, null, this.f29890h, this.f29894lg);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f29890h.mo35051vf().mo40515vf(i, timeUnit);
            this.f29894lg.mo40572vf().mo40515vf(i2, timeUnit);
            c9142vf.m42918vf(c8263ww.m37660t(), str);
            c9142vf.mo27015a();
            C8250mg c8250mgM37510vf = c9142vf.mo27018vf(false).m37507vf(c8263ww).m37510vf();
            long jM27001vf = C7023i.m27001vf(c8250mgM37510vf);
            if (jM27001vf == -1) {
                jM27001vf = 0;
            }
            InterfaceC8747tn interfaceC8747tnM42913a = c9142vf.m42913a(jM27001vf);
            C9649t.m46136a(interfaceC8747tnM42913a, Integer.MAX_VALUE, timeUnit);
            interfaceC8747tnM42913a.close();
            int iM37488t = c8250mgM37510vf.m37488t();
            if (iM37488t == 200) {
                if (this.f29890h.mo40559t().mo40554i() && this.f29894lg.mo40540t().mo40554i()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iM37488t == 407) {
                C8263ww c8263wwMo37384vf = this.f29898y.m37522vf().m37643dt().mo37384vf(this.f29898y, c8250mgM37510vf);
                if (c8263wwMo37384vf == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
                if ("close".equalsIgnoreCase(c8250mgM37510vf.m37490vf("Connection"))) {
                    return c8263wwMo37384vf;
                }
                c8263ww = c8263wwMo37384vf;
            } else {
                throw new IOException("Unexpected response code for CONNECT: " + c8250mgM37510vf.m37488t());
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private C8263ww m29330w() {
        return new C8263ww.vf().m37669vf(this.f29898y.m37522vf().m37649vf()).m37673vf("Host", C9649t.m46148vf(this.f29898y.m37522vf().m37649vf(), true)).m37673vf("Proxy-Connection", "Keep-Alive").m37673vf(RequestParamsUtils.USER_AGENT_KEY, C9648dt.m46133vf()).m37675vf();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29341vf(C8261vf c8261vf, C8252n c8252n) {
        if (this.f29887dt.size() >= this.f29896t || this.f29897vf || !AbstractC9650vf.f43308vf.mo37564vf(this.f29898y.m37522vf(), c8261vf)) {
            return false;
        }
        if (c8261vf.m37649vf().m37615mj().equals(mo29336vf().m37522vf().m37649vf().m37615mj())) {
            return true;
        }
        if (this.f29892ju == null || c8252n == null) {
            return false;
        }
        Proxy.Type type = c8252n.m37519a().type();
        Proxy.Type type2 = Proxy.Type.DIRECT;
        if (type != type2 || this.f29898y.m37519a().type() != type2 || !this.f29898y.m37521t().equals(c8252n.m37521t()) || c8252n.m37522vf().m37644fo() != C10849i.f49403vf || !m29340vf(c8261vf.m37649vf())) {
            return false;
        }
        try {
            c8261vf.m37653z().m37516vf(c8261vf.m37649vf().m37615mj(), m29332dt().m37399t());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29340vf(C8260tn c8260tn) {
        if (c8260tn.m37620y() != this.f29898y.m37522vf().m37649vf().m37620y()) {
            return false;
        }
        if (c8260tn.m37615mj().equals(this.f29898y.m37522vf().m37649vf().m37615mj())) {
            return true;
        }
        return this.f29899z != null && C10849i.f49403vf.m53002vf(c8260tn.m37615mj(), (X509Certificate) this.f29899z.m37399t().get(0));
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC7026t m29335vf(C8254p c8254p, InterfaceC8236c.vf vfVar, C7165mj c7165mj) throws SocketException {
        if (this.f29892ju != null) {
            return new C9180w(c8254p, vfVar, c7165mj, this.f29892ju);
        }
        this.f29888fo.setSoTimeout(vfVar.mo27009t());
        C8732c c8732cMo35051vf = this.f29890h.mo35051vf();
        long jMo27009t = vfVar.mo27009t();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c8732cMo35051vf.mo40515vf(jMo27009t, timeUnit);
        this.f29894lg.mo40572vf().mo40515vf(vfVar.mo27006dt(), timeUnit);
        return new C9142vf(c8254p, c7165mj, this.f29890h, this.f29894lg);
    }

    @Override // com.byazt.p430ib.InterfaceC8242g
    /* JADX INFO: renamed from: vf */
    public C8252n mo29336vf() {
        return this.f29898y;
    }

    /* JADX INFO: renamed from: a */
    public void m29331a() {
        C9649t.m46158vf(this.f29889g);
    }

    /* JADX INFO: renamed from: t */
    public Socket m29334t() {
        return this.f29888fo;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m29342vf(boolean z) {
        if (this.f29888fo.isClosed() || this.f29888fo.isInputShutdown() || this.f29888fo.isOutputShutdown()) {
            return false;
        }
        C9177mj c9177mj = this.f29892ju;
        if (c9177mj != null) {
            return !c9177mj.m43188dt();
        }
        if (z) {
            try {
                int soTimeout = this.f29888fo.getSoTimeout();
                try {
                    this.f29888fo.setSoTimeout(1);
                    return !this.f29890h.mo40554i();
                } finally {
                    this.f29888fo.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // com.byazt.nmd.C9177mj.a
    /* JADX INFO: renamed from: vf */
    public void mo29338vf(C9171g c9171g) throws IOException {
        c9171g.m43153vf(EnumC9168a.REFUSED_STREAM);
    }

    @Override // com.byazt.nmd.C9177mj.a
    /* JADX INFO: renamed from: vf */
    public void mo29339vf(C9177mj c9177mj) {
        synchronized (this.f29895mj) {
            this.f29896t = c9177mj.m43193vf();
        }
    }

    /* JADX INFO: renamed from: dt */
    public C8238cz m29332dt() {
        return this.f29899z;
    }

    /* JADX INFO: renamed from: i */
    public boolean m29333i() {
        return this.f29892ju != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.f29898y.m37522vf().m37649vf().m37615mj());
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(this.f29898y.m37522vf().m37649vf().m37620y());
        sb.append(", proxy=");
        sb.append(this.f29898y.m37519a());
        sb.append(" hostAddress=");
        sb.append(this.f29898y.m37521t());
        sb.append(" cipherSuite=");
        C8238cz c8238cz = this.f29899z;
        sb.append(c8238cz != null ? c8238cz.m37397a() : "none");
        sb.append(" protocol=");
        sb.append(this.f29893l);
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }
}
