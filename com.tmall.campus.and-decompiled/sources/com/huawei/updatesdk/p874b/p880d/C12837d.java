package com.huawei.updatesdk.p874b.p880d;

import android.text.TextUtils;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.d.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12837d {

    /* JADX INFO: renamed from: a */
    private static volatile C12837d f54054a;

    /* JADX INFO: renamed from: a */
    public static synchronized C12837d m57844a() {
        try {
            if (f54054a == null) {
                f54054a = new C12837d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54054a;
    }

    /* JADX INFO: renamed from: b */
    public static String m57845b() {
        String strM57719b = C12810a.m57717c().m57719b();
        if (TextUtils.isEmpty(strM57719b)) {
            return "";
        }
        String str = strM57719b + "/updatesdk";
        File file = new File(str);
        return (file.exists() || file.mkdirs()) ? str : "";
    }

    /* JADX INFO: renamed from: a */
    public HttpURLConnection m57846a(String str) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(7000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        httpURLConnection.setInstanceFollowRedirects(true);
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            httpsURLConnection.setSSLSocketFactory(SecureSSLSocketFactory.getInstance(C12810a.m57717c().m57718a()));
            httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
        }
        return httpURLConnection;
    }
}
