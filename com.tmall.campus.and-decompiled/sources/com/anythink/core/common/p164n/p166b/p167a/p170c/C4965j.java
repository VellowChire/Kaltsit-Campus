package com.anythink.core.common.p164n.p166b.p167a.p170c;

import com.anythink.core.common.p164n.p166b.AbstractC5003ae;
import com.anythink.core.common.p164n.p166b.AbstractC5005ag;
import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5006ah;
import com.anythink.core.common.p164n.p166b.C5030v;
import com.anythink.core.common.p164n.p166b.C5034z;
import com.anythink.core.common.p164n.p166b.InterfaceC5031w;
import com.anythink.core.common.p164n.p166b.p167a.AbstractC4937a;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4947c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4952h;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4954j;
import com.anythink.core.common.p164n.p166b.p167a.p172e.C4969a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.c.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4965j implements InterfaceC5031w {

    /* JADX INFO: renamed from: a */
    private static final int f15701a = 20;

    /* JADX INFO: renamed from: b */
    private final C5034z f15702b;

    public C4965j(C5034z c5034z) {
        this.f15702b = c5034z;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x019e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01aa  */
    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5004af mo11901a(InterfaceC5031w.a aVar) throws IOException {
        C4947c c4947cMo11888a;
        C5006ah c5006ahMo12007a;
        C5002ad c5002adM12545b;
        String strM12565a;
        C5030v c5030vM12873c;
        Proxy proxyM12962c;
        C5002ad c5002adMo12145a = aVar.mo12145a();
        C4962g c4962g = (C4962g) aVar;
        C4954j c4954jM12156g = c4962g.m12156g();
        int i = 0;
        C5004af c5004af = null;
        while (true) {
            c4954jM12156g.m12054a(c5002adMo12145a);
            if (c4954jM12156g.m12063j()) {
                throw new IOException("Canceled");
            }
            try {
                try {
                    C5004af c5004afM12147a = c4962g.m12147a(c5002adMo12145a, c4954jM12156g, null);
                    if (c5004af != null) {
                        c5004afM12147a = c5004afM12147a.m12572h().m12596c(c5004af.m12572h().m12587a((AbstractC5005ag) null).m12592a()).m12592a();
                    }
                    c5004af = c5004afM12147a;
                    c4947cMo11888a = AbstractC4937a.f15492a.mo11888a(c5004af);
                    c5006ahMo12007a = c4947cMo11888a != null ? c4947cMo11888a.m11971a().mo12007a() : null;
                } catch (C4952h e) {
                    if (!m12166a(e.m12035b(), c4954jM12156g, false, c5002adMo12145a)) {
                        throw e.m12033a();
                    }
                } catch (IOException e2) {
                    if (!m12166a(e2, c4954jM12156g, !(e2 instanceof C4969a), c5002adMo12145a)) {
                        throw e2;
                    }
                }
                if (c5004af == null) {
                    throw new IllegalStateException();
                }
                int iM12567c = c5004af.m12567c();
                String strM12520b = c5004af.m12564a().m12520b();
                if (iM12567c == 307 || iM12567c == 308) {
                    if (!strM12520b.equals("GET") && !strM12520b.equals("HEAD")) {
                        c5002adM12545b = null;
                    } else if (!this.f15702b.m12974o() || (strM12565a = c5004af.m12565a("Location")) == null || (c5030vM12873c = c5004af.m12564a().m12518a().m12873c(strM12565a)) == null) {
                        c5002adM12545b = null;
                    } else if (c5030vM12873c.m12872b().equals(c5004af.m12564a().m12518a().m12872b()) || this.f15702b.m12973n()) {
                        C5002ad.a aVarM12524e = c5004af.m12564a().m12524e();
                        if (C4961f.m12142c(strM12520b)) {
                            boolean zEquals = strM12520b.equals("PROPFIND");
                            if (!strM12520b.equals("PROPFIND")) {
                                aVarM12524e.m12542a("GET", (AbstractC5003ae) null);
                            } else {
                                aVarM12524e.m12542a(strM12520b, zEquals ? c5004af.m12564a().m12523d() : null);
                            }
                            if (!zEquals) {
                                aVarM12524e.m12544b("Transfer-Encoding");
                                aVarM12524e.m12544b(Constants.Protocol.CONTENT_LENGTH);
                                aVarM12524e.m12544b("Content-Type");
                            }
                        }
                        if (!C4955c.m12088a(c5004af.m12564a().m12518a(), c5030vM12873c)) {
                            aVarM12524e.m12544b("Authorization");
                        }
                        c5002adM12545b = aVarM12524e.m12540a(c5030vM12873c).m12545b();
                    } else {
                        c5002adM12545b = null;
                    }
                    if (c5002adM12545b != null) {
                        if (c4947cMo11888a != null && c4947cMo11888a.m11977b()) {
                            c4954jM12156g.m12056c();
                        }
                        return c5004af;
                    }
                    c5002adM12545b.m12523d();
                    C4955c.m12084a(c5004af.m12571g());
                    if (c4954jM12156g.m12061h()) {
                        c4947cMo11888a.m11984i();
                    }
                    i++;
                    if (i > 20) {
                        throw new ProtocolException("Too many follow-up requests: ".concat(String.valueOf(i)));
                    }
                    c5002adMo12145a = c5002adM12545b;
                } else {
                    if (iM12567c == 401) {
                        c5002adM12545b = this.f15702b.m12970k().mo12621a();
                    } else if (iM12567c == 503) {
                        c5002adM12545b = ((c5004af.m12574j() == null || c5004af.m12574j().m12567c() != 503) && m12164a(c5004af, Integer.MAX_VALUE) == 0) ? c5004af.m12564a() : null;
                    } else if (iM12567c == 407) {
                        if (c5006ahMo12007a != null) {
                            proxyM12962c = c5006ahMo12007a.m12607b();
                        } else {
                            proxyM12962c = this.f15702b.m12962c();
                        }
                        if (proxyM12962c.type() != Proxy.Type.HTTP) {
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                        c5002adM12545b = this.f15702b.m12971l().mo12621a();
                    } else if (iM12567c != 408) {
                        switch (iM12567c) {
                            case 300:
                            case 301:
                            case 302:
                            case 303:
                                break;
                            default:
                                c5002adM12545b = null;
                                break;
                        }
                    } else if (this.f15702b.m12975p()) {
                        c5004af.m12564a().m12523d();
                        c5002adM12545b = ((c5004af.m12574j() == null || c5004af.m12574j().m12567c() != 408) && m12164a(c5004af, 0) <= 0) ? c5004af.m12564a() : null;
                    } else {
                        c5002adM12545b = null;
                    }
                    if (c5002adM12545b != null) {
                    }
                }
            } finally {
                c4954jM12156g.m12059f();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m12166a(IOException iOException, C4954j c4954j, boolean z, C5002ad c5002ad) {
        if (this.f15702b.m12975p()) {
            return !(z && m12167a(iOException, c5002ad)) && m12168a(iOException, z) && c4954j.m12060g();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m12167a(IOException iOException, C5002ad c5002ad) {
        c5002ad.m12523d();
        return iOException instanceof FileNotFoundException;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m12168a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private C5002ad m12165a(C5004af c5004af, C5006ah c5006ah) throws ProtocolException {
        String strM12565a;
        C5030v c5030vM12873c;
        Proxy proxyM12962c;
        if (c5004af == null) {
            throw new IllegalStateException();
        }
        int iM12567c = c5004af.m12567c();
        String strM12520b = c5004af.m12564a().m12520b();
        if (iM12567c == 307 || iM12567c == 308) {
            if (!strM12520b.equals("GET") && !strM12520b.equals("HEAD")) {
                return null;
            }
        } else {
            if (iM12567c == 401) {
                return this.f15702b.m12970k().mo12621a();
            }
            if (iM12567c == 503) {
                if ((c5004af.m12574j() == null || c5004af.m12574j().m12567c() != 503) && m12164a(c5004af, Integer.MAX_VALUE) == 0) {
                    return c5004af.m12564a();
                }
                return null;
            }
            if (iM12567c == 407) {
                if (c5006ah != null) {
                    proxyM12962c = c5006ah.m12607b();
                } else {
                    proxyM12962c = this.f15702b.m12962c();
                }
                if (proxyM12962c.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.f15702b.m12971l().mo12621a();
            }
            if (iM12567c == 408) {
                if (!this.f15702b.m12975p()) {
                    return null;
                }
                c5004af.m12564a().m12523d();
                if ((c5004af.m12574j() == null || c5004af.m12574j().m12567c() != 408) && m12164a(c5004af, 0) <= 0) {
                    return c5004af.m12564a();
                }
                return null;
            }
            switch (iM12567c) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.f15702b.m12974o() || (strM12565a = c5004af.m12565a("Location")) == null || (c5030vM12873c = c5004af.m12564a().m12518a().m12873c(strM12565a)) == null) {
            return null;
        }
        if (!c5030vM12873c.m12872b().equals(c5004af.m12564a().m12518a().m12872b()) && !this.f15702b.m12973n()) {
            return null;
        }
        C5002ad.a aVarM12524e = c5004af.m12564a().m12524e();
        if (C4961f.m12142c(strM12520b)) {
            boolean zEquals = strM12520b.equals("PROPFIND");
            if (!strM12520b.equals("PROPFIND")) {
                aVarM12524e.m12542a("GET", (AbstractC5003ae) null);
            } else {
                aVarM12524e.m12542a(strM12520b, zEquals ? c5004af.m12564a().m12523d() : null);
            }
            if (!zEquals) {
                aVarM12524e.m12544b("Transfer-Encoding");
                aVarM12524e.m12544b(Constants.Protocol.CONTENT_LENGTH);
                aVarM12524e.m12544b("Content-Type");
            }
        }
        if (!C4955c.m12088a(c5004af.m12564a().m12518a(), c5030vM12873c)) {
            aVarM12524e.m12544b("Authorization");
        }
        return aVarM12524e.m12540a(c5030vM12873c).m12545b();
    }

    /* JADX INFO: renamed from: a */
    private static int m12164a(C5004af c5004af, int i) {
        String strM12565a = c5004af.m12565a("Retry-After");
        if (strM12565a == null) {
            return i;
        }
        if (strM12565a.matches("\\d+")) {
            return Integer.valueOf(strM12565a).intValue();
        }
        return Integer.MAX_VALUE;
    }
}
