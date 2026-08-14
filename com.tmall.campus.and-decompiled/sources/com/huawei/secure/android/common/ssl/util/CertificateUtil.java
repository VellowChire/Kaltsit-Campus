package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes5.dex */
public final class CertificateUtil {

    /* JADX INFO: renamed from: a */
    private static final String f53908a = "CertificateUtil";

    private CertificateUtil() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.InputStream] */
    public static X509Certificate getHwCbgRootCA(Context context) throws Throwable {
        InputStream inputStreamOpen;
        ?? r0 = 0;
        X509Certificate x509Certificate = null;
        try {
            try {
                KeyStore keyStore = KeyStore.getInstance(C12780j.f53923e);
                inputStreamOpen = context.getAssets().open("hmsrootcas.bks");
                try {
                    inputStreamOpen.reset();
                    keyStore.load(inputStreamOpen, "".toCharArray());
                    x509Certificate = (X509Certificate) keyStore.getCertificate(C12780j.f53924f);
                    context = inputStreamOpen;
                } catch (IOException e) {
                    e = e;
                    C12777g.m57539b(f53908a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                } catch (KeyStoreException e2) {
                    e = e2;
                    C12777g.m57539b(f53908a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                } catch (NoSuchAlgorithmException e3) {
                    e = e3;
                    C12777g.m57539b(f53908a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                } catch (CertificateException e4) {
                    e = e4;
                    C12777g.m57539b(f53908a, "loadBksCA: exception : " + e.getMessage());
                    context = inputStreamOpen;
                }
            } catch (Throwable th) {
                r0 = context;
                th = th;
                AbstractC12776f.m57530a((InputStream) r0);
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            inputStreamOpen = null;
            C12777g.m57539b(f53908a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            AbstractC12776f.m57530a((InputStream) context);
            return x509Certificate;
        } catch (KeyStoreException e6) {
            e = e6;
            inputStreamOpen = null;
            C12777g.m57539b(f53908a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            AbstractC12776f.m57530a((InputStream) context);
            return x509Certificate;
        } catch (NoSuchAlgorithmException e7) {
            e = e7;
            inputStreamOpen = null;
            C12777g.m57539b(f53908a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            AbstractC12776f.m57530a((InputStream) context);
            return x509Certificate;
        } catch (CertificateException e8) {
            e = e8;
            inputStreamOpen = null;
            C12777g.m57539b(f53908a, "loadBksCA: exception : " + e.getMessage());
            context = inputStreamOpen;
            AbstractC12776f.m57530a((InputStream) context);
            return x509Certificate;
        } catch (Throwable th2) {
            th = th2;
            AbstractC12776f.m57530a((InputStream) r0);
            throw th;
        }
        AbstractC12776f.m57530a((InputStream) context);
        return x509Certificate;
    }
}
