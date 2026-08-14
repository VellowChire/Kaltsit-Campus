package com.huawei.secure.android.common.ssl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import com.huawei.secure.android.common.ssl.util.AsyncTaskC12774d;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.C12773c;
import com.huawei.secure.android.common.ssl.util.C12777g;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes5.dex */
public class SecureX509SingleInstance {

    /* JADX INFO: renamed from: a */
    private static final String f53846a = "SecureX509SingleInstance";

    /* JADX INFO: renamed from: b */
    private static volatile SecureX509TrustManager f53847b;

    private SecureX509SingleInstance() {
    }

    @SuppressLint({"NewApi"})
    public static SecureX509TrustManager getInstance(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        C12773c.m57517a(context);
        if (f53847b == null) {
            synchronized (SecureX509SingleInstance.class) {
                try {
                    if (f53847b == null) {
                        InputStream filesBksIS = BksUtil.getFilesBksIS(context);
                        if (filesBksIS == null) {
                            C12777g.m57540c(f53846a, "get assets bks");
                            filesBksIS = context.getAssets().open("hmsrootcas.bks");
                        } else {
                            C12777g.m57540c(f53846a, "get files bks");
                        }
                        f53847b = new SecureX509TrustManager(filesBksIS, "");
                        new AsyncTaskC12774d().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, context);
                    }
                } finally {
                }
            }
        }
        C12777g.m57537a(f53846a, "SecureX509TrustManager getInstance: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return f53847b;
    }

    public static void updateBks(InputStream inputStream) {
        String str = f53846a;
        C12777g.m57540c(str, "update bks");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (inputStream != null && f53847b != null) {
            f53847b = new SecureX509TrustManager(inputStream, "");
            SecureSSLSocketFactory.m57468a(f53847b);
            SecureApacheSSLSocketFactory.m57466a(f53847b);
        }
        C12777g.m57540c(str, "SecureX509TrustManager update bks cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }
}
