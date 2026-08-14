package com.anythink.core.common.p164n.p166b.p167a.p177j;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.j.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4989a extends AbstractC4991c {

    /* JADX INFO: renamed from: a */
    private static final int f16006a = 9;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4994f f16007b;

    public C4989a(InterfaceC4994f interfaceC4994f) {
        this.f16007b = interfaceC4994f;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p177j.AbstractC4991c
    /* JADX INFO: renamed from: a */
    public final List<Certificate> mo12409a(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((Certificate) arrayDeque.removeFirst());
        boolean z = false;
        for (int i = 0; i < 9; i++) {
            X509Certificate x509Certificate = (X509Certificate) arrayList.get(arrayList.size() - 1);
            X509Certificate x509CertificateMo12413a = this.f16007b.mo12413a(x509Certificate);
            if (x509CertificateMo12413a != null) {
                if (arrayList.size() > 1 || !x509Certificate.equals(x509CertificateMo12413a)) {
                    arrayList.add(x509CertificateMo12413a);
                }
                if (m12433a(x509CertificateMo12413a, x509CertificateMo12413a)) {
                    return arrayList;
                }
                z = true;
            } else {
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    X509Certificate x509Certificate2 = (X509Certificate) it.next();
                    if (m12433a(x509Certificate, x509Certificate2)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (z) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed ".concat(String.valueOf(x509Certificate)));
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: ".concat(String.valueOf(arrayList)));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m12433a(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!x509Certificate.getIssuerDN().equals(x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    public final int hashCode() {
        return this.f16007b.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C4989a) && ((C4989a) obj).f16007b.equals(this.f16007b);
    }
}
