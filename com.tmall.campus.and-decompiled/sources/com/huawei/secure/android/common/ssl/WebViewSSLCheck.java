package com.huawei.secure.android.common.ssl;

import android.content.Context;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import com.huawei.secure.android.common.ssl.WebViewSSLCheckThread;
import com.huawei.secure.android.common.ssl.util.C12772b;
import com.huawei.secure.android.common.ssl.util.C12777g;
import com.huawei.secure.android.common.ssl.util.C12780j;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes5.dex */
public class WebViewSSLCheck {

    /* JADX INFO: renamed from: a */
    private static final String f53856a = "WebViewSSLCheck";

    public static void checkServerCertificateNew(SslErrorHandler sslErrorHandler, SslError sslError, Context context) {
        checkServerCertificateNew(sslErrorHandler, sslError, null, context, null);
    }

    public static void checkServerCertificateNew(SslErrorHandler sslErrorHandler, SslError sslError, String str, Context context, WebViewSSLCheckThread.Callback callback) {
        String str2 = f53856a;
        C12777g.m57540c(str2, " error type : " + sslError.getPrimaryError() + " , cn is : " + sslError.getCertificate().getIssuedTo().getCName());
        X509Certificate x509CertificateM57506a = C12772b.m57506a(sslError.getCertificate());
        X509Certificate x509CertificateM57554a = new C12780j(context).m57554a();
        C12777g.m57537a(str2, "checkServerCertificateNew: error certificate is : " + x509CertificateM57506a);
        if (C12772b.m57510a(x509CertificateM57554a, x509CertificateM57506a)) {
            C12777g.m57540c(str2, "checkServerCertificateNew: proceed");
            if (callback != null) {
                callback.onProceed(context, str);
                return;
            } else {
                sslErrorHandler.proceed();
                return;
            }
        }
        C12777g.m57539b(str2, "checkServerCertificateNew: cancel");
        if (callback != null) {
            callback.onCancel(context, str);
        } else {
            sslErrorHandler.cancel();
        }
    }

    public static boolean checkServerCertificateNew(X509Certificate x509Certificate, SslError sslError) {
        return C12772b.m57510a(x509Certificate, C12772b.m57506a(sslError.getCertificate()));
    }

    public static boolean checkServerCertificateNew(String str, SslError sslError) {
        return checkServerCertificateNew(C12772b.m57507a(str), sslError);
    }
}
