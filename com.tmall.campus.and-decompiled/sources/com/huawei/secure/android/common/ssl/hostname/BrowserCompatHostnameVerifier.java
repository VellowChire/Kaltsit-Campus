package com.huawei.secure.android.common.ssl.hostname;

import com.huawei.secure.android.common.ssl.util.C12777g;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes5.dex */
public class BrowserCompatHostnameVerifier implements HostnameVerifier {
    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            X509Certificate x509Certificate = (X509Certificate) sSLSession.getPeerCertificates()[0];
            C12777g.m57537a("", "verify: certificate is : " + x509Certificate.getSubjectDN().getName());
            C12770b.m57485a(str, x509Certificate, false);
            return true;
        } catch (SSLException e) {
            C12777g.m57539b("", "SSLException : " + e.getMessage());
            return false;
        }
    }
}
