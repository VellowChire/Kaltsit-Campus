package com.anythink.core.common.p164n.p166b.p167a.p177j;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.j.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4990b implements InterfaceC4994f {

    /* JADX INFO: renamed from: a */
    private final Map<X500Principal, Set<X509Certificate>> f16008a = new LinkedHashMap();

    public C4990b(X509Certificate... x509CertificateArr) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Set<X509Certificate> linkedHashSet = this.f16008a.get(subjectX500Principal);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>(1);
                this.f16008a.put(subjectX500Principal, linkedHashSet);
            }
            linkedHashSet.add(x509Certificate);
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p177j.InterfaceC4994f
    /* JADX INFO: renamed from: a */
    public final X509Certificate mo12413a(X509Certificate x509Certificate) {
        Set<X509Certificate> set = this.f16008a.get(x509Certificate.getIssuerX500Principal());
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

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof C4990b) && ((C4990b) obj).f16008a.equals(this.f16008a);
    }

    public final int hashCode() {
        return this.f16008a.hashCode();
    }
}
