package com.huawei.secure.android.common.ssl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.AsyncTask;
import com.huawei.secure.android.common.ssl.util.AsyncTaskC12775e;
import com.huawei.secure.android.common.ssl.util.BksUtil;
import com.huawei.secure.android.common.ssl.util.C12773c;
import com.huawei.secure.android.common.ssl.util.C12777g;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: classes5.dex */
public class SSFSecureX509SingleInstance {

    /* JADX INFO: renamed from: a */
    private static final String f53816a = "SSFSecureX509SingleInstance";

    /* JADX INFO: renamed from: b */
    private static volatile SecureX509TrustManager f53817b;

    private SSFSecureX509SingleInstance() {
    }

    @SuppressLint({"NewApi"})
    public static SecureX509TrustManager getInstance(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException {
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        C12773c.m57517a(context);
        if (f53817b == null) {
            synchronized (SSFSecureX509SingleInstance.class) {
                try {
                    if (f53817b == null) {
                        InputStream filesBksIS = BksUtil.getFilesBksIS(context);
                        if (filesBksIS == null) {
                            C12777g.m57540c(f53816a, "get assets bks");
                            filesBksIS = context.getAssets().open("hmsrootcas.bks");
                        } else {
                            C12777g.m57540c(f53816a, "get files bks");
                        }
                        f53817b = new SecureX509TrustManager(filesBksIS, "", true);
                        new AsyncTaskC12775e().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, context);
                    }
                } finally {
                }
            }
        }
        return f53817b;
    }

    public static void updateBks(InputStream inputStream) {
        String str = f53816a;
        C12777g.m57540c(str, "update bks");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (inputStream != null && f53817b != null) {
            f53817b = new SecureX509TrustManager(inputStream, "", true);
            C12777g.m57537a(str, "updateBks: new SecureX509TrustManager cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
            SSFCompatiableSystemCA.m57464a(f53817b);
            SASFCompatiableSystemCA.m57462a(f53817b);
        }
        C12777g.m57537a(str, "update bks cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }
}
