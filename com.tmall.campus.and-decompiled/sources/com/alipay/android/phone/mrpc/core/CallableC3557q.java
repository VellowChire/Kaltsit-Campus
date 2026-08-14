package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import mtopsdk.network.util.Constants;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.NoHttpResponseException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.HttpHostConnectException;
import org.apache.http.cookie.Cookie;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.q */
/* JADX INFO: loaded from: classes2.dex */
public final class CallableC3557q implements Callable<C3561u> {

    /* JADX INFO: renamed from: e */
    public static final HttpRequestRetryHandler f4751e = new C3541ad();

    /* JADX INFO: renamed from: a */
    public C3552l f4752a;

    /* JADX INFO: renamed from: b */
    public Context f4753b;

    /* JADX INFO: renamed from: c */
    public C3555o f4754c;

    /* JADX INFO: renamed from: d */
    public String f4755d;

    /* JADX INFO: renamed from: f */
    public HttpUriRequest f4756f;

    /* JADX INFO: renamed from: i */
    public CookieManager f4759i;

    /* JADX INFO: renamed from: j */
    public AbstractHttpEntity f4760j;

    /* JADX INFO: renamed from: k */
    public HttpHost f4761k;

    /* JADX INFO: renamed from: l */
    public URL f4762l;

    /* JADX INFO: renamed from: q */
    public String f4767q;

    /* JADX INFO: renamed from: g */
    public HttpContext f4757g = new BasicHttpContext();

    /* JADX INFO: renamed from: h */
    public CookieStore f4758h = new BasicCookieStore();

    /* JADX INFO: renamed from: m */
    public int f4763m = 0;

    /* JADX INFO: renamed from: n */
    public boolean f4764n = false;

    /* JADX INFO: renamed from: o */
    public boolean f4765o = false;

    /* JADX INFO: renamed from: p */
    public String f4766p = null;

    public CallableC3557q(C3552l c3552l, C3555o c3555o) {
        this.f4752a = c3552l;
        this.f4753b = c3552l.f4729a;
        this.f4754c = c3555o;
    }

    /* JADX INFO: renamed from: a */
    public static long m2197a(String[] strArr) {
        String str;
        for (int i = 0; i < strArr.length; i++) {
            if ("max-age".equalsIgnoreCase(strArr[i]) && (str = strArr[i + 1]) != null) {
                try {
                    return Long.parseLong(str);
                } catch (Exception unused) {
                    continue;
                }
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public static HttpUrlHeader m2198a(HttpResponse httpResponse) {
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    /* JADX INFO: renamed from: a */
    private C3561u m2199a(HttpResponse httpResponse, int i, String str) throws Throwable {
        String str2;
        Thread.currentThread().getId();
        HttpEntity entity = httpResponse.getEntity();
        ByteArrayOutputStream byteArrayOutputStream = null;
        String str3 = null;
        if (entity == null || httpResponse.getStatusLine().getStatusCode() != 200) {
            if (entity != null) {
                return null;
            }
            httpResponse.getStatusLine().getStatusCode();
            return null;
        }
        Thread.currentThread().getId();
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                m2201a(entity, byteArrayOutputStream2);
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                this.f4765o = false;
                this.f4752a.m2181c(System.currentTimeMillis() - jCurrentTimeMillis);
                this.f4752a.m2179a(byteArray.length);
                C3556p c3556p = new C3556p(m2198a(httpResponse), i, str, byteArray);
                long jM2202b = m2202b(httpResponse);
                Header contentType = httpResponse.getEntity().getContentType();
                if (contentType != null) {
                    HashMap<String, String> mapM2200a = m2200a(contentType.getValue());
                    str3 = mapM2200a.get("charset");
                    str2 = mapM2200a.get("Content-Type");
                } else {
                    str2 = null;
                }
                c3556p.m2217b(str2);
                c3556p.m2195a(str3);
                c3556p.m2194a(System.currentTimeMillis());
                c3556p.m2196b(jM2202b);
                try {
                    byteArrayOutputStream2.close();
                    return c3556p;
                } catch (IOException e) {
                    throw new RuntimeException("ArrayOutputStream close error!", e.getCause());
                }
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e2) {
                        throw new RuntimeException("ArrayOutputStream close error!", e2.getCause());
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m2200a(String str) {
        HashMap<String, String> map = new HashMap<>();
        for (String str2 : str.split(";")) {
            String[] strArrSplit = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            map.put(strArrSplit[0], strArrSplit[1]);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    private void m2201a(HttpEntity httpEntity, OutputStream outputStream) throws IOException {
        InputStream inputStreamM2153a = C3542b.m2153a(httpEntity);
        httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i = inputStreamM2153a.read(bArr);
                    if (i == -1 || this.f4754c.m2216h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, i);
                    this.f4754c.m2214f();
                }
                outputStream.flush();
                C3558r.m2212a(inputStreamM2153a);
            } catch (Exception e) {
                e.getCause();
                throw new IOException("HttpWorker Request Error!" + e.getLocalizedMessage());
            }
        } catch (Throwable th) {
            C3558r.m2212a(inputStreamM2153a);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m2202b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] strArrSplit = firstHeader.getValue().split("=");
            if (strArrSplit.length >= 2) {
                try {
                    return m2197a(strArrSplit);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return C3542b.m2158b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    private URI m2203b() {
        String strM2182a = this.f4754c.m2182a();
        String str = this.f4755d;
        if (str != null) {
            strM2182a = str;
        }
        if (strM2182a != null) {
            return new URI(strM2182a);
        }
        throw new RuntimeException("url should not be null");
    }

    /* JADX INFO: renamed from: c */
    private HttpUriRequest m2204c() {
        HttpUriRequest httpUriRequest = this.f4756f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f4760j == null) {
            byte[] bArrM2189b = this.f4754c.m2189b();
            String strM2188b = this.f4754c.m2188b("gzip");
            if (bArrM2189b != null) {
                if (TextUtils.equals(strM2188b, "true")) {
                    this.f4760j = C3542b.m2156a(bArrM2189b);
                } else {
                    this.f4760j = new ByteArrayEntity(bArrM2189b);
                }
                this.f4760j.setContentType(this.f4754c.m2190c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f4760j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m2203b());
            httpPost.setEntity(abstractHttpEntity);
            this.f4756f = httpPost;
        } else {
            this.f4756f = new HttpGet(m2203b());
        }
        return this.f4756f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f2  */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3561u call() throws Throwable {
        HttpHost httpHost;
        while (true) {
            try {
                NetworkInfo[] allNetworkInfo = ((ConnectivityManager) this.f4753b.getSystemService("connectivity")).getAllNetworkInfo();
                if (allNetworkInfo != null) {
                    for (NetworkInfo networkInfo : allNetworkInfo) {
                        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnectedOrConnecting()) {
                            ArrayList<Header> arrayListM2191d = this.f4754c.m2191d();
                            if (arrayListM2191d != null && !arrayListM2191d.isEmpty()) {
                                Iterator<Header> it = arrayListM2191d.iterator();
                                while (it.hasNext()) {
                                    m2204c().addHeader(it.next());
                                }
                            }
                            C3542b.m2157a((HttpRequest) m2204c());
                            C3542b.m2159b((HttpRequest) m2204c());
                            m2204c().addHeader("cookie", m2210i().getCookie(this.f4754c.m2182a()));
                            this.f4757g.setAttribute("http.cookie-store", this.f4758h);
                            this.f4752a.m2178a().m2161a(f4751e);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            m2207f();
                            this.f4756f.getURI().toString();
                            HttpParams params = this.f4752a.m2178a().getParams();
                            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f4753b.getSystemService("connectivity")).getActiveNetworkInfo();
                            HttpHost httpHost2 = null;
                            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                                httpHost = null;
                            } else {
                                String defaultHost = Proxy.getDefaultHost();
                                int defaultPort = Proxy.getDefaultPort();
                                if (defaultHost != null) {
                                    httpHost = new HttpHost(defaultHost, defaultPort);
                                }
                            }
                            if (httpHost == null || !TextUtils.equals(httpHost.getHostName(), HttpProxyCacheServer.PROXY_HOST) || httpHost.getPort() != 8087) {
                                httpHost2 = httpHost;
                            }
                            params.setParameter("http.route.default-proxy", httpHost2);
                            HttpHost httpHost3 = this.f4761k;
                            if (httpHost3 == null) {
                                URL urlM2209h = m2209h();
                                HttpHost httpHost4 = new HttpHost(urlM2209h.getHost(), m2208g(), urlM2209h.getProtocol());
                                this.f4761k = httpHost4;
                                httpHost3 = httpHost4;
                            }
                            if (m2208g() == 80) {
                                httpHost3 = new HttpHost(m2209h().getHost());
                            }
                            HttpResponse httpResponseExecute = this.f4752a.m2178a().execute(httpHost3, this.f4756f, this.f4757g);
                            this.f4752a.m2180b(System.currentTimeMillis() - jCurrentTimeMillis);
                            List<Cookie> cookies = this.f4758h.getCookies();
                            if (this.f4754c.m2192e()) {
                                m2210i().removeAllCookie();
                            }
                            if (!cookies.isEmpty()) {
                                for (Cookie cookie : cookies) {
                                    if (cookie.getDomain() != null) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(cookie.getName());
                                        sb.append("=");
                                        sb.append(cookie.getValue());
                                        sb.append("; domain=");
                                        sb.append(cookie.getDomain());
                                        sb.append(cookie.isSecure() ? "; Secure" : "");
                                        m2210i().setCookie(this.f4754c.m2182a(), sb.toString());
                                        CookieSyncManager.getInstance().sync();
                                    }
                                }
                            }
                            int statusCode = httpResponseExecute.getStatusLine().getStatusCode();
                            String reasonPhrase = httpResponseExecute.getStatusLine().getReasonPhrase();
                            if (statusCode != 200 && statusCode != 304) {
                                throw new HttpException(Integer.valueOf(httpResponseExecute.getStatusLine().getStatusCode()), httpResponseExecute.getStatusLine().getReasonPhrase());
                            }
                            C3561u c3561uM2199a = m2199a(httpResponseExecute, statusCode, reasonPhrase);
                            if (((c3561uM2199a == null || c3561uM2199a.m2218b() == null) ? -1L : c3561uM2199a.m2218b().length) == -1 && (c3561uM2199a instanceof C3556p)) {
                                try {
                                    Long.parseLong(((C3556p) c3561uM2199a).m2193a().getHead(Constants.Protocol.CONTENT_LENGTH));
                                } catch (Exception unused) {
                                }
                            }
                            if (this.f4754c.m2182a() != null && !TextUtils.isEmpty(m2207f())) {
                                m2207f();
                            }
                            return c3561uM2199a;
                        }
                    }
                }
                throw new HttpException(1, "The network is not available");
            } catch (HttpException e) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e.getCode();
                    e.getMsg();
                }
                e.toString();
                throw e;
            } catch (NullPointerException e2) {
                m2206e();
                int i = this.f4763m;
                if (i > 0) {
                    e2.toString();
                    throw new HttpException(0, String.valueOf(e2));
                }
                this.f4763m = i + 1;
            } catch (SocketTimeoutException e3) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e3.toString();
                }
                e3.toString();
                throw new HttpException(4, String.valueOf(e3));
            } catch (URISyntaxException e4) {
                throw new RuntimeException("Url parser error!", e4.getCause());
            } catch (UnknownHostException e5) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e5.toString();
                }
                e5.toString();
                throw new HttpException(9, String.valueOf(e5));
            } catch (SSLHandshakeException e6) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e6.toString();
                }
                e6.toString();
                throw new HttpException(2, String.valueOf(e6));
            } catch (SSLPeerUnverifiedException e7) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e7.toString();
                }
                e7.toString();
                throw new HttpException(2, String.valueOf(e7));
            } catch (SSLException e8) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e8.toString();
                }
                e8.toString();
                throw new HttpException(6, String.valueOf(e8));
            } catch (NoHttpResponseException e9) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e9.toString();
                }
                e9.toString();
                throw new HttpException(5, String.valueOf(e9));
            } catch (ConnectionPoolTimeoutException e10) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e10.toString();
                }
                e10.toString();
                throw new HttpException(3, String.valueOf(e10));
            } catch (ConnectTimeoutException e11) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e11.toString();
                }
                e11.toString();
                throw new HttpException(3, String.valueOf(e11));
            } catch (HttpHostConnectException e12) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e12.toString();
                }
                throw new HttpException(8, String.valueOf(e12));
            } catch (IOException e13) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e13.toString();
                }
                e13.toString();
                throw new HttpException(6, String.valueOf(e13));
            } catch (Exception e14) {
                m2206e();
                if (this.f4754c.m2214f() != null) {
                    e14.toString();
                }
                throw new HttpException(0, String.valueOf(e14));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m2206e() {
        HttpUriRequest httpUriRequest = this.f4756f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* JADX INFO: renamed from: f */
    private String m2207f() {
        if (!TextUtils.isEmpty(this.f4767q)) {
            return this.f4767q;
        }
        String strM2188b = this.f4754c.m2188b("operationType");
        this.f4767q = strM2188b;
        return strM2188b;
    }

    /* JADX INFO: renamed from: g */
    private int m2208g() {
        URL urlM2209h = m2209h();
        return urlM2209h.getPort() == -1 ? urlM2209h.getDefaultPort() : urlM2209h.getPort();
    }

    /* JADX INFO: renamed from: h */
    private URL m2209h() {
        URL url = this.f4762l;
        if (url != null) {
            return url;
        }
        URL url2 = new URL(this.f4754c.m2182a());
        this.f4762l = url2;
        return url2;
    }

    /* JADX INFO: renamed from: i */
    private CookieManager m2210i() {
        CookieManager cookieManager = this.f4759i;
        if (cookieManager != null) {
            return cookieManager;
        }
        CookieManager cookieManager2 = CookieManager.getInstance();
        this.f4759i = cookieManager2;
        return cookieManager2;
    }

    /* JADX INFO: renamed from: a */
    public final C3555o m2211a() {
        return this.f4754c;
    }
}
