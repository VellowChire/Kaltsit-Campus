package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.IOException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5028t {

    /* JADX INFO: renamed from: a */
    private final EnumC5007ai f16444a;

    /* JADX INFO: renamed from: b */
    private final C5017i f16445b;

    /* JADX INFO: renamed from: c */
    private final List<Certificate> f16446c;

    /* JADX INFO: renamed from: d */
    private final List<Certificate> f16447d;

    private C5028t(EnumC5007ai enumC5007ai, C5017i c5017i, List<Certificate> list, List<Certificate> list2) {
        this.f16444a = enumC5007ai;
        this.f16445b = c5017i;
        this.f16446c = list;
        this.f16447d = list2;
    }

    /* JADX INFO: renamed from: a */
    public static C5028t m12800a(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        List listEmptyList;
        List listEmptyList2;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        C5017i c5017iM12690a = C5017i.m12690a(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        EnumC5007ai enumC5007aiM12610a = EnumC5007ai.m12610a(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        if (peerCertificates != null) {
            listEmptyList = C4955c.m12079a(peerCertificates);
        } else {
            listEmptyList = Collections.emptyList();
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listEmptyList2 = C4955c.m12079a(localCertificates);
        } else {
            listEmptyList2 = Collections.emptyList();
        }
        return new C5028t(enumC5007aiM12610a, c5017iM12690a, listEmptyList, listEmptyList2);
    }

    /* JADX INFO: renamed from: a */
    public static C5028t m12799a(EnumC5007ai enumC5007ai, C5017i c5017i, List<Certificate> list, List<Certificate> list2) {
        if (enumC5007ai == null) {
            throw new NullPointerException("tlsVersion == null");
        }
        if (c5017i == null) {
            throw new NullPointerException("cipherSuite == null");
        }
        return new C5028t(enumC5007ai, c5017i, C4955c.m12078a(list), C4955c.m12078a(list2));
    }

    /* JADX INFO: renamed from: a */
    public final EnumC5007ai m12804a() {
        return this.f16444a;
    }

    /* JADX INFO: renamed from: b */
    public final C5017i m12805b() {
        return this.f16445b;
    }

    /* JADX INFO: renamed from: c */
    public final List<Certificate> m12806c() {
        return this.f16446c;
    }

    /* JADX INFO: renamed from: e */
    private Principal m12802e() {
        if (this.f16446c.isEmpty()) {
            return null;
        }
        return ((X509Certificate) this.f16446c.get(0)).getSubjectX500Principal();
    }

    /* JADX INFO: renamed from: d */
    public final List<Certificate> m12807d() {
        return this.f16447d;
    }

    /* JADX INFO: renamed from: f */
    private Principal m12803f() {
        if (this.f16447d.isEmpty()) {
            return null;
        }
        return ((X509Certificate) this.f16447d.get(0)).getSubjectX500Principal();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5028t)) {
            return false;
        }
        C5028t c5028t = (C5028t) obj;
        return this.f16444a.equals(c5028t.f16444a) && this.f16445b.equals(c5028t.f16445b) && this.f16446c.equals(c5028t.f16446c) && this.f16447d.equals(c5028t.f16447d);
    }

    public final int hashCode() {
        return ((((((this.f16444a.hashCode() + 527) * 31) + this.f16445b.hashCode()) * 31) + this.f16446c.hashCode()) * 31) + this.f16447d.hashCode();
    }

    public final String toString() {
        return "Handshake{tlsVersion=" + this.f16444a + " cipherSuite=" + this.f16445b + " peerCertificates=" + m12801a(this.f16446c) + " localCertificates=" + m12801a(this.f16447d) + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m12801a(List<Certificate> list) {
        ArrayList arrayList = new ArrayList();
        for (Certificate certificate : list) {
            if (certificate instanceof X509Certificate) {
                arrayList.add(String.valueOf(((X509Certificate) certificate).getSubjectDN()));
            } else {
                arrayList.add(certificate.getType());
            }
        }
        return arrayList;
    }
}
