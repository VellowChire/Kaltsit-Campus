package com.byazt.p778xu;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p771xl.C10744i;
import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.byazt.xu.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1517, 15})
public abstract class AbstractC10850t {
    /* JADX INFO: renamed from: vf */
    public abstract List<Certificate> mo52770vf(List<Certificate> list, String str) throws SSLPeerUnverifiedException;

    /* JADX INFO: renamed from: vf */
    public static AbstractC10850t m53003vf(X509TrustManager x509TrustManager) {
        return C10744i.m52748a().mo52756vf(x509TrustManager);
    }
}
