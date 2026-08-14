package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.C12772b;
import com.huawei.secure.android.common.ssl.util.C12773c;
import com.huawei.secure.android.common.ssl.util.C12777g;
import com.huawei.secure.android.common.ssl.util.C12780j;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12768c implements X509TrustManager {

    /* JADX INFO: renamed from: c */
    private static final String f53878c = "WebViewX509TrustManger";

    /* JADX INFO: renamed from: a */
    private X509Certificate f53879a;

    /* JADX INFO: renamed from: b */
    private List<X509TrustManager> f53880b = new ArrayList();

    public C12768c(Context context) {
        if (context == null) {
            throw new NullPointerException("WebViewX509TrustManger context is null");
        }
        C12773c.m57517a(context);
        X509Certificate x509CertificateM57556b = new C12780j(context).m57556b();
        this.f53879a = x509CertificateM57556b;
        if (x509CertificateM57556b == null) {
            throw new NullPointerException("WebViewX509TrustManger cannot get cbg root ca");
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        C12777g.m57540c(f53878c, "checkClientTrusted");
        if (this.f53880b.isEmpty()) {
            throw new CertificateException("checkClientTrusted CertificateException");
        }
        this.f53880b.get(0).checkClientTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        C12777g.m57540c(f53878c, "checkServerTrusted");
        boolean zM57511a = false;
        for (int i = 0; i < x509CertificateArr.length; i++) {
            C12777g.m57537a(f53878c, "checkServerTrusted " + i + " : " + x509CertificateArr[i].getIssuerDN().getName());
        }
        X509Certificate[] x509CertificateArr2 = new X509Certificate[x509CertificateArr.length];
        for (int i2 = 0; i2 < x509CertificateArr.length; i2++) {
            x509CertificateArr2[i2] = x509CertificateArr[(x509CertificateArr.length - 1) - i2];
        }
        CertificateException e = new CertificateException("CBG root CA CertificateException");
        try {
            zM57511a = C12772b.m57511a(this.f53879a, x509CertificateArr2);
        } catch (InvalidKeyException e2) {
            C12777g.m57539b(f53878c, "checkServerTrusted InvalidKeyException: " + e2.getMessage());
        } catch (NoSuchAlgorithmException e3) {
            C12777g.m57539b(f53878c, "checkServerTrusted NoSuchAlgorithmException: " + e3.getMessage());
        } catch (NoSuchProviderException e4) {
            C12777g.m57539b(f53878c, "checkServerTrusted NoSuchProviderException: " + e4.getMessage());
        } catch (SignatureException e5) {
            C12777g.m57539b(f53878c, "checkServerTrusted SignatureException: " + e5.getMessage());
        } catch (CertificateException e6) {
            e = e6;
            C12777g.m57539b(f53878c, "checkServerTrusted CertificateException: " + e.getMessage());
        }
        if (!zM57511a) {
            throw e;
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<X509TrustManager> it = this.f53880b.iterator();
            while (it.hasNext()) {
                arrayList.addAll(Arrays.asList(it.next().getAcceptedIssuers()));
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (Exception e) {
            C12777g.m57539b(f53878c, "getAcceptedIssuers exception : " + e.getMessage());
            return new X509Certificate[0];
        }
    }
}
