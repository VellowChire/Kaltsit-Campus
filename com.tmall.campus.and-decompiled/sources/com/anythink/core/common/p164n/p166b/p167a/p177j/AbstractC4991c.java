package com.anythink.core.common.p164n.p166b.p167a.p177j;

import com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.j.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4991c {
    /* JADX INFO: renamed from: a */
    public abstract List<Certificate> mo12409a(List<Certificate> list, String str);

    /* JADX INFO: renamed from: a */
    private static AbstractC4991c m12434a(X509TrustManager x509TrustManager) {
        return C4986c.m12420e().mo12400a(x509TrustManager);
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC4991c m12435a(X509Certificate... x509CertificateArr) {
        return new C4989a(new C4990b(x509CertificateArr));
    }
}
