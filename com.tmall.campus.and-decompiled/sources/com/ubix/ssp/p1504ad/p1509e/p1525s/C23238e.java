package com.ubix.ssp.p1504ad.p1509e.p1525s;

import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.e */
/* JADX INFO: loaded from: classes7.dex */
public class C23238e implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public final List<String> f72547a = new ArrayList();

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return this.f72547a.isEmpty() || !this.f72547a.contains(str);
    }
}
