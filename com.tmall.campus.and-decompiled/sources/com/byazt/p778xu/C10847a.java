package com.byazt.p778xu;

import com.byazt.p675tg.InterfaceC10114vf;
import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: renamed from: com.byazt.xu.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1517, 63})
public final class C10847a implements InterfaceC10852w {

    /* JADX INFO: renamed from: vf */
    public final Map<X500Principal, Set<X509Certificate>> f49395vf = new LinkedHashMap();

    public C10847a(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set<X509Certificate> linkedHashSet = this.f49395vf.get(subjectX500Principal);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>(1);
                this.f49395vf.put(subjectX500Principal, linkedHashSet);
            }
            linkedHashSet.add(x509Certificate);
        }
    }

    @Override // com.byazt.p778xu.InterfaceC10852w
    /* JADX INFO: renamed from: vf */
    public X509Certificate mo52766vf(X509Certificate x509Certificate) {
        Set<X509Certificate> set = this.f49395vf.get(x509Certificate.getIssuerX500Principal());
        if (set == null) {
            return null;
        }
        for (X509Certificate x509Certificate2 : set) {
            try {
                x509Certificate.verify(x509Certificate2.getPublicKey());
                return x509Certificate2;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C10847a) && ((C10847a) obj).f49395vf.equals(this.f49395vf);
    }

    public int hashCode() {
        return this.f49395vf.hashCode();
    }
}
