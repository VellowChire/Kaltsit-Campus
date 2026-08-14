package com.byazt.p778xu;

import com.byazt.p675tg.InterfaceC10114vf;
import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: renamed from: com.byazt.xu.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1517, 16})
public final class C10851vf extends AbstractC10850t {

    /* JADX INFO: renamed from: vf */
    public final InterfaceC10852w f49404vf;

    public C10851vf(InterfaceC10852w interfaceC10852w) {
        this.f49404vf = interfaceC10852w;
    }

    @Override // com.byazt.p778xu.AbstractC10850t
    /* JADX INFO: renamed from: vf */
    public List<Certificate> mo52770vf(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add(arrayDeque.removeFirst());
        boolean z = false;
        for (int i = 0; i < 9; i++) {
            X509Certificate x509Certificate = (X509Certificate) arrayList.get(arrayList.size() - 1);
            X509Certificate x509CertificateMo52766vf = this.f49404vf.mo52766vf(x509Certificate);
            if (x509CertificateMo52766vf != null) {
                if (arrayList.size() > 1 || !x509Certificate.equals(x509CertificateMo52766vf)) {
                    arrayList.add(x509CertificateMo52766vf);
                }
                if (m53004vf(x509CertificateMo52766vf, x509CertificateMo52766vf)) {
                    return arrayList;
                }
                z = true;
            } else {
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    X509Certificate x509Certificate2 = (X509Certificate) it.next();
                    if (m53004vf(x509Certificate, x509Certificate2)) {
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

    /* JADX INFO: renamed from: vf */
    private boolean m53004vf(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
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

    public int hashCode() {
        return this.f49404vf.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C10851vf) && ((C10851vf) obj).f49404vf.equals(this.f49404vf);
    }
}
