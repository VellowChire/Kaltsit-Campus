package com.byazt.p262an;

import com.byazt.bdp.C7164i;
import com.byazt.bdp.C7165mj;
import com.byazt.bdp.C7166t;
import com.byazt.nmd.C9179vf;
import com.byazt.p430ib.AbstractC8243gn;
import com.byazt.p430ib.AbstractC8256qa;
import com.byazt.p430ib.AbstractC8259td;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8251mj;
import com.byazt.p430ib.C8252n;
import com.byazt.p430ib.C8254p;
import com.byazt.p430ib.C8260tn;
import com.byazt.p430ib.C8261vf;
import com.byazt.p430ib.C8263ww;
import com.byazt.p430ib.EnumC8240e;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p430ib.InterfaceC8245i;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.DinamicConstant;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.byazt.an.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1710, 88})
public final class C7021fo implements InterfaceC8236c {

    /* JADX INFO: renamed from: a */
    public final boolean f28508a;

    /* JADX INFO: renamed from: dt */
    public Object f28509dt;

    /* JADX INFO: renamed from: i */
    public volatile boolean f28510i;

    /* JADX INFO: renamed from: t */
    public C7165mj f28511t;

    /* JADX INFO: renamed from: vf */
    public final C8254p f28512vf;

    public C7021fo(C8254p c8254p, boolean z) {
        this.f28512vf = c8254p;
        this.f28508a = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m26989vf() {
        this.f28510i = true;
        C7165mj c7165mj = this.f28511t;
        if (c7165mj != null) {
            c7165mj.m29316i();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m26988a() {
        return this.f28510i;
    }

    /* JADX INFO: renamed from: vf */
    public void m26990vf(Object obj) {
        this.f28509dt = obj;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c
    /* JADX INFO: renamed from: vf */
    public C8250mg mo26978vf(InterfaceC8236c.vf vfVar) throws IOException {
        String strM37457vf;
        String str;
        int i;
        ArrayList arrayList;
        C8250mg c8250mgM27011vf;
        int i2;
        C8263ww c8263wwMo27012vf = vfVar.mo27012vf();
        C7025mj c7025mj = (C7025mj) vfVar;
        InterfaceC8245i interfaceC8245iCall = c7025mj.call();
        AbstractC8256qa abstractC8256qaM27014y = c7025mj.m27014y();
        this.f28511t = new C7165mj(this.f28512vf.m37543lg(), m26983vf(c8263wwMo27012vf.m37661vf()), interfaceC8245iCall, abstractC8256qaM27014y, this.f28509dt);
        try {
            int i3 = Integer.parseInt(c8263wwMo27012vf.m37660t().m37457vf("csj_client_source_from"));
            strM37457vf = c8263wwMo27012vf.m37660t().m37457vf("csj_extra_info");
            try {
                c8263wwMo27012vf = c8263wwMo27012vf.m37663w().m37665a("csj_client_source_from").m37665a("csj_extra_info").m37675vf();
                i = i3;
                str = strM37457vf;
            } catch (Exception unused) {
                str = strM37457vf;
                i = 0;
            }
        } catch (Exception unused2) {
            strM37457vf = "";
        }
        String string = c8263wwMo27012vf.m37661vf().toString();
        ArrayList arrayList2 = new ArrayList();
        C8250mg c8250mg = null;
        int i4 = 0;
        while (!this.f28510i) {
            if (this.f28512vf.f36118gn != null && c8263wwMo27012vf.m37661vf() != null) {
                Iterator<String> it = this.f28512vf.f36118gn.iterator();
                while (it.hasNext()) {
                    Iterator<String> it2 = it;
                    String[] strArrSplit = it.next().split(DinamicConstant.DINAMIC_PREFIX_AT);
                    AbstractC8256qa abstractC8256qa = abstractC8256qaM27014y;
                    if (strArrSplit.length >= 2) {
                        String str2 = strArrSplit[0];
                        try {
                            i2 = Integer.parseInt(strArrSplit[1]);
                        } catch (Exception unused3) {
                            i2 = 0;
                        }
                        if ((i2 & i) != 0 && Pattern.compile(str2).matcher(c8263wwMo27012vf.m37661vf().toString()).find()) {
                            C8250mg.vf vfVar2 = new C8250mg.vf();
                            vfVar2.m37500vf(8848);
                            vfVar2.m37508vf(c8263wwMo27012vf.m37661vf().toString());
                            vfVar2.m37507vf(c8263wwMo27012vf);
                            vfVar2.m37503vf(EnumC8240e.HTTP_1_1);
                            vfVar2.m37504vf(C9649t.f43301t);
                            if (arrayList2.size() > 0) {
                                arrayList2.add(0, string);
                                return vfVar2.m37509vf("csj-location-record", arrayList2.toString()).m37509vf("csj-source-from", String.valueOf(i)).m37509vf("csj-extra-info", String.valueOf(str)).m37510vf();
                            }
                            return vfVar2.m37510vf();
                        }
                    }
                    it = it2;
                    abstractC8256qaM27014y = abstractC8256qa;
                }
            }
            AbstractC8256qa abstractC8256qa2 = abstractC8256qaM27014y;
            try {
                try {
                    c8250mgM27011vf = c7025mj.m27011vf(c8263wwMo27012vf, this.f28511t, null, null);
                    if (c8250mg != null) {
                        c8250mgM27011vf = c8250mgM27011vf.m37481g().m37499t(c8250mg.m37481g().m37504vf((AbstractC8243gn) null).m37510vf()).m37510vf();
                    }
                    c8263wwMo27012vf = m26984vf(c8250mgM27011vf);
                } catch (C7164i e) {
                    arrayList = arrayList2;
                    if (!m26987vf(e.m29306vf(), false, c8263wwMo27012vf)) {
                        throw e.m29306vf();
                    }
                } catch (IOException e2) {
                    arrayList = arrayList2;
                    if (!m26987vf(e2, !(e2 instanceof C9179vf), c8263wwMo27012vf)) {
                        throw e2;
                    }
                }
                if (c8263wwMo27012vf == null) {
                    if (!this.f28508a) {
                        this.f28511t.m29317t();
                    }
                    if (arrayList2.size() <= 0) {
                        return c8250mgM27011vf;
                    }
                    arrayList2.add(0, string);
                    return c8250mgM27011vf.m37481g().m37509vf("csj-location-record", arrayList2.toString()).m37509vf("csj-source-from", String.valueOf(i)).m37509vf("csj-extra-info", String.valueOf(str)).m37510vf();
                }
                arrayList2.add(c8263wwMo27012vf.m37661vf().toString());
                C9649t.m46157vf(c8250mgM27011vf.m37493y());
                int i5 = i4 + 1;
                if (i5 > 20) {
                    this.f28511t.m29317t();
                    throw new ProtocolException("Too many follow-up requests: ".concat(String.valueOf(i5)));
                }
                if (c8263wwMo27012vf.m37657dt() instanceof InterfaceC7024l) {
                    this.f28511t.m29317t();
                    throw new HttpRetryException("Cannot retry streamed HTTP body", c8250mgM27011vf.m37488t());
                }
                if (!m26985vf(c8250mgM27011vf, c8263wwMo27012vf.m37661vf())) {
                    this.f28511t.m29317t();
                    arrayList = arrayList2;
                    this.f28511t = new C7165mj(this.f28512vf.m37543lg(), m26983vf(c8263wwMo27012vf.m37661vf()), interfaceC8245iCall, abstractC8256qa2, this.f28509dt);
                } else {
                    arrayList = arrayList2;
                    if (this.f28511t.m29318vf() != null) {
                        throw new IllegalStateException("Closing the body of " + c8250mgM27011vf + " didn't close its backing stream. Bad interceptor?");
                    }
                }
                c8250mg = c8250mgM27011vf;
                i4 = i5;
                arrayList2 = arrayList;
                abstractC8256qaM27014y = abstractC8256qa2;
            } catch (Throwable th) {
                this.f28511t.m29322vf((IOException) null);
                this.f28511t.m29317t();
                throw th;
            }
        }
        this.f28511t.m29317t();
        throw new IOException("Canceled");
    }

    /* JADX INFO: renamed from: vf */
    private C8261vf m26983vf(C8260tn c8260tn) {
        SSLSocketFactory sSLSocketFactoryM37536fo;
        HostnameVerifier hostnameVerifierM37554z;
        C8251mj c8251mjM37542l;
        if (c8260tn.m37608dt()) {
            sSLSocketFactoryM37536fo = this.f28512vf.m37536fo();
            hostnameVerifierM37554z = this.f28512vf.m37554z();
            c8251mjM37542l = this.f28512vf.m37542l();
        } else {
            sSLSocketFactoryM37536fo = null;
            hostnameVerifierM37554z = null;
            c8251mjM37542l = null;
        }
        return new C8261vf(c8260tn.m37615mj(), c8260tn.m37620y(), this.f28512vf.m37553y(), this.f28512vf.m37537g(), sSLSocketFactoryM37536fo, hostnameVerifierM37554z, c8251mjM37542l, this.f28512vf.m37538h(), this.f28512vf.m37534dt(), this.f28512vf.m37531c(), this.f28512vf.m37545ot(), this.f28512vf.m37539i());
    }

    /* JADX INFO: renamed from: vf */
    private boolean m26987vf(IOException iOException, boolean z, C8263ww c8263ww) {
        this.f28511t.m29322vf(iOException);
        if (this.f28512vf.m37540jq()) {
            return !(z && (c8263ww.m37657dt() instanceof InterfaceC7024l)) && m26986vf(iOException, z) && this.f28511t.m29324w();
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m26986vf(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    private C8263ww m26984vf(C8250mg c8250mg) throws IOException {
        String strM37490vf;
        C8260tn c8260tnM37616t;
        Proxy proxyM37534dt;
        if (c8250mg == null) {
            throw new IllegalStateException();
        }
        C7166t c7166tM29314a = this.f28511t.m29314a();
        C8252n c8252nMo29336vf = c7166tM29314a != null ? c7166tM29314a.mo29336vf() : null;
        int iM37488t = c8250mg.m37488t();
        String strM37656a = c8250mg.m37489vf().m37656a();
        if (iM37488t == 307 || iM37488t == 308) {
            if (!"GET".equals(strM37656a) && !"HEAD".equals(strM37656a)) {
                return null;
            }
        } else {
            if (iM37488t == 401) {
                return this.f28512vf.m37541ju().mo37384vf(c8252nMo29336vf, c8250mg);
            }
            if (iM37488t == 407) {
                if (c8252nMo29336vf != null) {
                    proxyM37534dt = c8252nMo29336vf.m37519a();
                } else {
                    proxyM37534dt = this.f28512vf.m37534dt();
                }
                if (proxyM37534dt.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.f28512vf.m37538h().mo37384vf(c8252nMo29336vf, c8250mg);
            }
            if (iM37488t == 408) {
                if (!this.f28512vf.m37540jq() || (c8250mg.m37489vf().m37657dt() instanceof InterfaceC7024l)) {
                    return null;
                }
                if (c8250mg.m37494z() == null || c8250mg.m37494z().m37488t() != 408) {
                    return c8250mg.m37489vf();
                }
                return null;
            }
            switch (iM37488t) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.f28512vf.m37533cz() || (strM37490vf = c8250mg.m37490vf("Location")) == null || (c8260tnM37616t = c8250mg.m37489vf().m37661vf().m37616t(strM37490vf)) == null) {
            return null;
        }
        if (!c8260tnM37616t.m37617t().equals(c8250mg.m37489vf().m37661vf().m37617t()) && !this.f28512vf.m37547qa()) {
            return null;
        }
        C8263ww.vf vfVarM37663w = c8250mg.m37489vf().m37663w();
        if (C7028w.m27026t(strM37656a)) {
            boolean zM27024dt = C7028w.m27024dt(strM37656a);
            if (C7028w.m27025i(strM37656a)) {
                vfVarM37663w.m37672vf("GET", (AbstractC8259td) null);
            } else {
                vfVarM37663w.m37672vf(strM37656a, zM27024dt ? c8250mg.m37489vf().m37657dt() : null);
            }
            if (!zM27024dt) {
                vfVarM37663w.m37665a("Transfer-Encoding");
                vfVarM37663w.m37665a(Constants.Protocol.CONTENT_LENGTH);
                vfVarM37663w.m37665a("Content-Type");
            }
        }
        if (!m26985vf(c8250mg, c8260tnM37616t)) {
            vfVarM37663w.m37665a("Authorization");
        }
        return vfVarM37663w.m37669vf(c8260tnM37616t).m37675vf();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m26985vf(C8250mg c8250mg, C8260tn c8260tn) {
        C8260tn c8260tnM37661vf = c8250mg.m37489vf().m37661vf();
        return c8260tnM37661vf.m37615mj().equals(c8260tn.m37615mj()) && c8260tnM37661vf.m37620y() == c8260tn.m37620y() && c8260tnM37661vf.m37617t().equals(c8260tn.m37617t());
    }
}
