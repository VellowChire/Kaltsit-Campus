package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.util.j */
/* JADX INFO: loaded from: classes5.dex */
public class C12780j {

    /* JADX INFO: renamed from: b */
    private static final String f53920b = "X509CertificateUtil";

    /* JADX INFO: renamed from: c */
    public static final String f53921c = "hmsrootcas.bks";

    /* JADX INFO: renamed from: d */
    public static final String f53922d = "";

    /* JADX INFO: renamed from: e */
    public static final String f53923e = "bks";

    /* JADX INFO: renamed from: f */
    public static final String f53924f = "052root";

    /* JADX INFO: renamed from: g */
    private static final String f53925g = "hmsincas.bks";

    /* JADX INFO: renamed from: h */
    private static final String f53926h = "huawei cbg application integration ca";

    /* JADX INFO: renamed from: a */
    private Context f53927a;

    public C12780j(Context context) {
        this.f53927a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX INFO: renamed from: a */
    public X509Certificate m57555a(String str, String str2) throws Throwable {
        InputStream inputStreamOpen;
        ?? r0 = 0;
        X509Certificate x509Certificate = null;
        try {
            try {
                KeyStore keyStore = KeyStore.getInstance(f53923e);
                inputStreamOpen = this.f53927a.getAssets().open(str);
                try {
                    inputStreamOpen.reset();
                    keyStore.load(inputStreamOpen, "".toCharArray());
                    x509Certificate = (X509Certificate) keyStore.getCertificate(str2);
                    str = inputStreamOpen;
                } catch (IOException e) {
                    e = e;
                    C12777g.m57539b(f53920b, "loadBksCA: exception : " + e.getMessage());
                    str = inputStreamOpen;
                } catch (KeyStoreException e2) {
                    e = e2;
                    C12777g.m57539b(f53920b, "loadBksCA: exception : " + e.getMessage());
                    str = inputStreamOpen;
                } catch (NoSuchAlgorithmException e3) {
                    e = e3;
                    C12777g.m57539b(f53920b, "loadBksCA: exception : " + e.getMessage());
                    str = inputStreamOpen;
                } catch (CertificateException e4) {
                    e = e4;
                    C12777g.m57539b(f53920b, "loadBksCA: exception : " + e.getMessage());
                    str = inputStreamOpen;
                }
            } catch (Throwable th) {
                th = th;
                r0 = str;
                AbstractC12776f.m57530a((InputStream) r0);
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            inputStreamOpen = null;
            C12777g.m57539b(f53920b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC12776f.m57530a((InputStream) str);
            return x509Certificate;
        } catch (KeyStoreException e6) {
            e = e6;
            inputStreamOpen = null;
            C12777g.m57539b(f53920b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC12776f.m57530a((InputStream) str);
            return x509Certificate;
        } catch (NoSuchAlgorithmException e7) {
            e = e7;
            inputStreamOpen = null;
            C12777g.m57539b(f53920b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC12776f.m57530a((InputStream) str);
            return x509Certificate;
        } catch (CertificateException e8) {
            e = e8;
            inputStreamOpen = null;
            C12777g.m57539b(f53920b, "loadBksCA: exception : " + e.getMessage());
            str = inputStreamOpen;
            AbstractC12776f.m57530a((InputStream) str);
            return x509Certificate;
        } catch (Throwable th2) {
            th = th2;
            AbstractC12776f.m57530a((InputStream) r0);
            throw th;
        }
        AbstractC12776f.m57530a((InputStream) str);
        return x509Certificate;
    }

    /* JADX INFO: renamed from: b */
    public X509Certificate m57556b() {
        return m57555a("hmsrootcas.bks", f53924f);
    }

    /* JADX INFO: renamed from: a */
    public X509Certificate m57554a() {
        return m57555a(f53925g, f53926h);
    }
}
