package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.AbstractC12776f;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.C12773c;
import com.huawei.secure.android.common.ssl.util.C12777g;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
public class SecureX509TrustManager implements X509TrustManager {

    /* JADX INFO: renamed from: c */
    private static final String f53848c = "SecureX509TrustManager";

    /* JADX INFO: renamed from: d */
    public static final String f53849d = "hmsrootcas.bks";

    /* JADX INFO: renamed from: e */
    private static final String f53850e = "";

    /* JADX INFO: renamed from: f */
    private static final String f53851f = "X509";

    /* JADX INFO: renamed from: g */
    private static final String f53852g = "bks";

    /* JADX INFO: renamed from: h */
    private static final String f53853h = "AndroidCAStore";

    /* JADX INFO: renamed from: a */
    protected List<X509TrustManager> f53854a;

    /* JADX INFO: renamed from: b */
    private X509Certificate[] f53855b;

    public SecureX509TrustManager(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, IllegalArgumentException {
        this(context, false);
    }

    /* JADX INFO: renamed from: a */
    private void m57469a() {
        C12777g.m57540c(f53848c, "loadSystemCA");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            KeyStore keyStore = KeyStore.getInstance(f53853h);
            keyStore.load(null, null);
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(f53851f);
            trustManagerFactory.init(keyStore);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            for (TrustManager trustManager : trustManagers) {
                if (trustManager instanceof X509TrustManager) {
                    this.f53854a.add((X509TrustManager) trustManager);
                }
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            C12777g.m57539b(f53848c, "loadSystemCA: exception : " + e.getMessage());
        }
        C12777g.m57537a(f53848c, "loadSystemCA: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        C12777g.m57540c(f53848c, "checkClientTrusted: ");
        Iterator<X509TrustManager> it = this.f53854a.iterator();
        while (it.hasNext()) {
            try {
                it.next().checkServerTrusted(x509CertificateArr, str);
                return;
            } catch (CertificateException e) {
                C12777g.m57539b(f53848c, "checkServerTrusted CertificateException" + e.getMessage());
            }
        }
        throw new CertificateException("checkServerTrusted CertificateException");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        setChain(x509CertificateArr);
        C12777g.m57540c(f53848c, "checkServerTrusted begin ,server ca chain size is : " + x509CertificateArr.length + " ,auth type is : " + str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int length = x509CertificateArr.length;
        for (int i = 0; i < length; i++) {
            X509Certificate x509Certificate = x509CertificateArr[i];
            String str2 = f53848c;
            C12777g.m57537a(str2, "server ca chain: getSubjectDN is :" + x509Certificate.getSubjectDN());
            C12777g.m57537a(str2, "IssuerDN :" + x509Certificate.getIssuerDN());
            C12777g.m57537a(str2, "SerialNumber : " + x509Certificate.getSerialNumber());
        }
        int size = this.f53854a.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                String str3 = f53848c;
                C12777g.m57540c(str3, "check server i : " + i2);
                X509TrustManager x509TrustManager = this.f53854a.get(i2);
                X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
                if (acceptedIssuers != null) {
                    C12777g.m57540c(str3, "client root ca size is : " + acceptedIssuers.length);
                    for (int i3 = 0; i3 < acceptedIssuers.length; i3++) {
                        C12777g.m57537a(f53848c, "client root ca getIssuerDN :" + acceptedIssuers[i3].getIssuerDN());
                    }
                }
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                C12777g.m57540c(f53848c, "checkServerTrusted succeed ,root ca issuer is : " + x509CertificateArr[x509CertificateArr.length - 1].getIssuerDN());
                return;
            } catch (CertificateException e) {
                String str4 = f53848c;
                C12777g.m57539b(str4, "checkServerTrusted error :" + e.getMessage() + " , time : " + i2);
                if (i2 == size - 1) {
                    if (x509CertificateArr.length > 0) {
                        C12777g.m57539b(str4, "root ca issuer : " + x509CertificateArr[x509CertificateArr.length - 1].getIssuerDN());
                    }
                    throw e;
                }
            }
        }
        C12777g.m57537a(f53848c, "checkServerTrusted: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<X509TrustManager> it = this.f53854a.iterator();
            while (it.hasNext()) {
                arrayList.addAll(Arrays.asList(it.next().getAcceptedIssuers()));
            }
            return (X509Certificate[]) arrayList.toArray(new X509Certificate[arrayList.size()]);
        } catch (Exception e) {
            C12777g.m57539b(f53848c, "getAcceptedIssuers exception : " + e.getMessage());
            return new X509Certificate[0];
        }
    }

    public X509Certificate[] getChain() {
        return this.f53855b;
    }

    public List<X509TrustManager> getX509TrustManagers() {
        return this.f53854a;
    }

    public void setChain(X509Certificate[] x509CertificateArr) {
        this.f53855b = x509CertificateArr;
    }

    public void setX509TrustManagers(List<X509TrustManager> list) {
        this.f53854a = list;
    }

    public SecureX509TrustManager(Context context, boolean z) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, IllegalArgumentException {
        this.f53854a = new ArrayList();
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        C12773c.m57517a(context);
        if (z) {
            m57469a();
        }
        m57470a(context);
        if (this.f53854a.isEmpty()) {
            throw new CertificateException("X509TrustManager is empty");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m57470a(Context context) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        String str = f53848c;
        C12777g.m57540c(str, "loadBksCA");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InputStream filesBksIS = BksUtil.getFilesBksIS(context);
        if (filesBksIS != null) {
            try {
                C12777g.m57540c(str, "get bks not from assets");
                m57471a(filesBksIS);
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
                C12777g.m57539b(f53848c, "loadBksCA: exception : " + e.getMessage());
            }
            if (filesBksIS == null) {
                C12777g.m57540c(f53848c, " get bks from assets ");
                m57471a(context.getAssets().open("hmsrootcas.bks"));
            }
        } else if (filesBksIS == null) {
        }
        C12777g.m57537a(f53848c, "loadBksCA: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    /* JADX INFO: renamed from: a */
    private void m57471a(InputStream inputStream) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(f53851f);
            KeyStore keyStore = KeyStore.getInstance("bks");
            keyStore.load(inputStream, "".toCharArray());
            trustManagerFactory.init(keyStore);
            for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                if (trustManager instanceof X509TrustManager) {
                    this.f53854a.add((X509TrustManager) trustManager);
                }
            }
        } finally {
            AbstractC12776f.m57530a(inputStream);
        }
    }

    public SecureX509TrustManager(InputStream inputStream, String str) throws IllegalArgumentException {
        this.f53854a = new ArrayList();
        m57472a(inputStream, str);
    }

    /* JADX INFO: renamed from: a */
    private void m57472a(InputStream inputStream, String str) {
        if (inputStream != null && str != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(f53851f);
                    KeyStore keyStore = KeyStore.getInstance("bks");
                    keyStore.load(inputStream, str.toCharArray());
                    trustManagerFactory.init(keyStore);
                    TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                    for (TrustManager trustManager : trustManagers) {
                        if (trustManager instanceof X509TrustManager) {
                            this.f53854a.add((X509TrustManager) trustManager);
                        }
                    }
                    AbstractC12776f.m57530a(inputStream);
                } finally {
                    AbstractC12776f.m57530a(inputStream);
                }
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
                C12777g.m57539b(f53848c, "loadInputStream: exception : " + e.getMessage());
            }
            C12777g.m57537a(f53848c, "loadInputStream: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            return;
        }
        throw new IllegalArgumentException("inputstream or trustPwd is null");
    }

    public SecureX509TrustManager(String str) throws IllegalArgumentException, FileNotFoundException {
        this(str, false);
    }

    public SecureX509TrustManager(String str, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        this.f53854a = new ArrayList();
        try {
            fileInputStream = new FileInputStream(str);
            try {
                m57472a(fileInputStream, "");
                AbstractC12776f.m57530a((InputStream) fileInputStream);
                if (z) {
                    m57469a();
                }
            } catch (Throwable th) {
                th = th;
                AbstractC12776f.m57530a((InputStream) fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    public SecureX509TrustManager(InputStream inputStream, String str, boolean z) throws IllegalArgumentException {
        this.f53854a = new ArrayList();
        if (z) {
            m57469a();
        }
        m57472a(inputStream, str);
    }
}
