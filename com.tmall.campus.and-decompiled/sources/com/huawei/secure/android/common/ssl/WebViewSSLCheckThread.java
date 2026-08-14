package com.huawei.secure.android.common.ssl;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import com.huawei.secure.android.common.ssl.util.AbstractC12776f;
import com.huawei.secure.android.common.ssl.util.C12777g;
import java.io.IOException;
import java.io.Reader;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.X509HostnameVerifier;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;

/* JADX INFO: loaded from: classes5.dex */
public class WebViewSSLCheckThread extends Thread {

    /* JADX INFO: renamed from: i */
    private static final String f53857i = "WebViewSSLCheckThread";

    /* JADX INFO: renamed from: a */
    private SSLSocketFactory f53858a;

    /* JADX INFO: renamed from: b */
    private HostnameVerifier f53859b;

    /* JADX INFO: renamed from: c */
    private org.apache.http.conn.ssl.SSLSocketFactory f53860c;

    /* JADX INFO: renamed from: d */
    private X509HostnameVerifier f53861d;

    /* JADX INFO: renamed from: e */
    private SslErrorHandler f53862e;

    /* JADX INFO: renamed from: f */
    private String f53863f;

    /* JADX INFO: renamed from: g */
    private Callback f53864g;

    /* JADX INFO: renamed from: h */
    private Context f53865h;

    public interface Callback {
        void onCancel(Context context, String str);

        void onProceed(Context context, String str);
    }

    /* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.WebViewSSLCheckThread$a */
    public static class C12765a implements okhttp3.Callback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Callback f53866a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f53867b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f53868c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ SslErrorHandler f53869d;

        public C12765a(Callback callback, Context context, String str, SslErrorHandler sslErrorHandler) {
            this.f53866a = callback;
            this.f53867b = context;
            this.f53868c = str;
            this.f53869d = sslErrorHandler;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            C12777g.m57539b(WebViewSSLCheckThread.f53857i, "onFailure , IO Exception : " + iOException.getMessage());
            Callback callback = this.f53866a;
            if (callback != null) {
                callback.onCancel(this.f53867b, this.f53868c);
            } else {
                this.f53869d.cancel();
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            C12777g.m57539b(WebViewSSLCheckThread.f53857i, "onResponse . proceed");
            Callback callback = this.f53866a;
            if (callback != null) {
                callback.onProceed(this.f53867b, this.f53868c);
            } else {
                this.f53869d.proceed();
            }
        }
    }

    public WebViewSSLCheckThread() {
    }

    /* JADX INFO: renamed from: b */
    private void m57474b() {
        String str = f53857i;
        C12777g.m57540c(str, "callbackCancel: ");
        Callback callback = this.f53864g;
        if (callback != null) {
            callback.onCancel(this.f53865h, this.f53863f);
        } else if (this.f53862e != null) {
            C12777g.m57540c(str, "callbackCancel 2: ");
            this.f53862e.cancel();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m57475c() {
        C12777g.m57540c(f53857i, "callbackProceed: ");
        Callback callback = this.f53864g;
        if (callback != null) {
            callback.onProceed(this.f53865h, this.f53863f);
            return;
        }
        SslErrorHandler sslErrorHandler = this.f53862e;
        if (sslErrorHandler != null) {
            sslErrorHandler.proceed();
        }
    }

    public static void checkServerCertificateWithOK(SslErrorHandler sslErrorHandler, String str, Context context) {
        checkServerCertificateWithOK(sslErrorHandler, str, context, null);
    }

    public X509HostnameVerifier getApacheHostnameVerifier() {
        return this.f53861d;
    }

    public org.apache.http.conn.ssl.SSLSocketFactory getApacheSSLSocketFactory() {
        return this.f53860c;
    }

    public Callback getCallback() {
        return this.f53864g;
    }

    public Context getContext() {
        return this.f53865h;
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.f53859b;
    }

    public SslErrorHandler getSslErrorHandler() {
        return this.f53862e;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.f53858a;
    }

    public String getUrl() {
        return this.f53863f;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0149  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        Throwable th;
        HttpsURLConnection httpsURLConnection;
        Exception e;
        super.run();
        HttpsURLConnection httpsURLConnection2 = null;
        if (this.f53860c != null && this.f53861d != null) {
            if (this.f53862e == null || TextUtils.isEmpty(this.f53863f)) {
                C12777g.m57539b(f53857i, "sslErrorHandler or url is null");
                m57474b();
                return;
            }
            try {
                try {
                    this.f53860c.setHostnameVerifier(this.f53861d);
                    org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory = this.f53860c;
                    if (sSLSocketFactory instanceof SecureApacheSSLSocketFactory) {
                        ((SecureApacheSSLSocketFactory) sSLSocketFactory).setContext(this.f53865h);
                    }
                    BasicHttpParams basicHttpParams = new BasicHttpParams();
                    HttpConnectionParams.setConnectionTimeout(basicHttpParams, 30000);
                    HttpConnectionParams.setSoTimeout(basicHttpParams, 30000);
                    SchemeRegistry schemeRegistry = new SchemeRegistry();
                    schemeRegistry.register(new Scheme("https", this.f53860c, 443));
                    schemeRegistry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
                    DefaultHttpClient defaultHttpClient = new DefaultHttpClient(new ThreadSafeClientConnManager(basicHttpParams, schemeRegistry), basicHttpParams);
                    HttpGet httpGet = new HttpGet();
                    httpGet.setURI(new URI(this.f53863f));
                    HttpResponse httpResponseExecute = defaultHttpClient.execute(httpGet);
                    C12777g.m57540c(f53857i, "status code is : " + httpResponseExecute.getStatusLine().getStatusCode());
                    AbstractC12776f.m57532a((Reader) null);
                    m57475c();
                    return;
                } catch (Exception e2) {
                    C12777g.m57539b(f53857i, "run: exception : " + e2.getMessage());
                    m57474b();
                    AbstractC12776f.m57532a((Reader) null);
                    return;
                }
            } catch (Throwable th2) {
                AbstractC12776f.m57532a((Reader) null);
                throw th2;
            }
        }
        if (this.f53858a == null || this.f53859b == null) {
            m57474b();
            return;
        }
        try {
            URLConnection uRLConnectionOpenConnection = new URL(this.f53863f).openConnection();
            if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
                httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                try {
                    try {
                        httpsURLConnection.setSSLSocketFactory(this.f53858a);
                        httpsURLConnection.setHostnameVerifier(this.f53859b);
                        httpsURLConnection.setRequestMethod("GET");
                        httpsURLConnection.setConnectTimeout(10000);
                        httpsURLConnection.setReadTimeout(20000);
                        httpsURLConnection.connect();
                        httpsURLConnection2 = httpsURLConnection;
                    } catch (Exception e3) {
                        e = e3;
                        C12777g.m57539b(f53857i, "exception : " + e.getMessage());
                        m57474b();
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                            return;
                        }
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    throw th;
                }
            }
            if (httpsURLConnection2 != null) {
                httpsURLConnection2.disconnect();
            }
            m57475c();
        } catch (Exception e4) {
            e = e4;
            httpsURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            httpsURLConnection = null;
            if (httpsURLConnection != null) {
            }
            throw th;
        }
    }

    public void setApacheHostnameVerifier(X509HostnameVerifier x509HostnameVerifier) {
        this.f53861d = x509HostnameVerifier;
    }

    public void setApacheSSLSocketFactory(org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory) {
        this.f53860c = sSLSocketFactory;
    }

    public void setCallback(Callback callback) {
        this.f53864g = callback;
    }

    public void setContext(Context context) {
        this.f53865h = context;
    }

    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.f53859b = hostnameVerifier;
    }

    public void setSslErrorHandler(SslErrorHandler sslErrorHandler) {
        this.f53862e = sslErrorHandler;
    }

    public void setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.f53858a = sSLSocketFactory;
    }

    public void setUrl(String str) {
        this.f53863f = str;
    }

    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyManagementException, KeyStoreException {
        setSslErrorHandler(sslErrorHandler);
        setUrl(str);
        setContext(context);
        setSslSocketFactory(new SecureSSLSocketFactory(new C12768c(context)));
        setHostnameVerifier(SecureSSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
        try {
            setApacheSSLSocketFactory(new SecureApacheSSLSocketFactory((KeyStore) null, new C12768c(context)));
        } catch (UnrecoverableKeyException e) {
            C12777g.m57539b(f53857i, "WebViewSSLCheckThread: UnrecoverableKeyException : " + e.getMessage());
        }
        setApacheHostnameVerifier(SecureApacheSSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
    }

    public static void checkServerCertificateWithOK(SslErrorHandler sslErrorHandler, String str, Context context, Callback callback) {
        if (sslErrorHandler == null || TextUtils.isEmpty(str) || context == null) {
            C12777g.m57539b(f53857i, "checkServerCertificateWithOK: handler or url or context is null");
            return;
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        try {
            SecureSSLSocketFactory secureSSLSocketFactory = new SecureSSLSocketFactory(new C12768c(context));
            secureSSLSocketFactory.setContext(context);
            builder.sslSocketFactory(secureSSLSocketFactory, new C12768c(context));
            builder.hostnameVerifier(SecureSSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
            builder.build().newCall(new Request.Builder().url(str).build()).enqueue(new C12765a(callback, context, str, sslErrorHandler));
        } catch (Exception e) {
            C12777g.m57539b(f53857i, "checkServerCertificateWithOK: exception : " + e.getMessage());
            sslErrorHandler.cancel();
        }
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier) {
        setSslErrorHandler(sslErrorHandler);
        setUrl(str);
        setSslSocketFactory(sSLSocketFactory);
        setHostnameVerifier(hostnameVerifier);
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory, X509HostnameVerifier x509HostnameVerifier) {
        setSslErrorHandler(sslErrorHandler);
        setUrl(str);
        setApacheSSLSocketFactory(sSLSocketFactory);
        setApacheHostnameVerifier(x509HostnameVerifier);
    }

    @Deprecated
    public WebViewSSLCheckThread(SslErrorHandler sslErrorHandler, String str, org.apache.http.conn.ssl.SSLSocketFactory sSLSocketFactory, X509HostnameVerifier x509HostnameVerifier, Callback callback, Context context) {
        this.f53862e = sslErrorHandler;
        this.f53863f = str;
        this.f53860c = sSLSocketFactory;
        this.f53861d = x509HostnameVerifier;
        this.f53864g = callback;
        this.f53865h = context;
    }
}
