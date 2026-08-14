package android.taobao.windvane.connect;

import android.net.Uri;
import android.taobao.windvane.WVCookieManager;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.security.SSLTunnelSocketFactory;
import android.taobao.windvane.util.NetWork;
import android.taobao.windvane.util.TaoLog;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.HttpHost;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

/* JADX INFO: loaded from: classes.dex */
public class HttpConnector {
    public static String TAG = "HttpConnector";
    public int redirectTime = 0;
    public HttpConnectListener<HttpResponse> mListener = null;

    static {
        System.setProperty("http.keepAlive", "false");
    }

    public HttpResponse syncConnect(HttpRequest httpRequest, HttpConnectListener<HttpResponse> httpConnectListener) {
        if (httpRequest == null) {
            throw new NullPointerException("Http connect error, request is null");
        }
        this.mListener = httpConnectListener;
        int i = 0;
        this.redirectTime = 0;
        int retryTime = httpRequest.getRetryTime();
        String string = null;
        while (i < retryTime) {
            try {
                return dataConnect(httpRequest);
            } catch (HttpOverFlowException e) {
                e.printStackTrace();
                string = e.toString();
            } catch (HttpsErrorException e2) {
                e2.printStackTrace();
                string = e2.toString();
            } catch (NetWorkErrorException e3) {
                e3.printStackTrace();
                string = e3.toString();
                i++;
                try {
                    Thread.sleep(i * 2000);
                } catch (InterruptedException unused) {
                    TaoLog.m19e(TAG, "HttpConnector retry Sleep has been interrupted, go ahead");
                }
            } catch (RedirectException e4) {
                e4.printStackTrace();
                string = e4.toString();
            }
        }
        HttpResponse httpResponse = new HttpResponse();
        httpResponse.setErrorMsg(string);
        return httpResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0377 A[Catch: all -> 0x038d, TryCatch #49 {all -> 0x038d, blocks: (B:220:0x036f, B:222:0x0377, B:225:0x0391, B:226:0x039c, B:290:0x0443, B:292:0x0447, B:293:0x044d, B:294:0x044e, B:296:0x0452, B:297:0x0456), top: B:351:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03a1 A[Catch: all -> 0x03a8, TryCatch #4 {all -> 0x03a8, blocks: (B:227:0x039d, B:229:0x03a1, B:232:0x03b0, B:254:0x03e6, B:256:0x03ea, B:257:0x03f1, B:288:0x0439, B:289:0x0442, B:285:0x0436), top: B:320:0x002c, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03e2 A[PHI: r7
  0x03e2: PHI (r7v10 ??) = (r7v9 ??), (r7v11 ??) binds: [B:278:0x0421, B:252:0x03e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03ea A[Catch: all -> 0x03a8, TryCatch #4 {all -> 0x03a8, blocks: (B:227:0x039d, B:229:0x03a1, B:232:0x03b0, B:254:0x03e6, B:256:0x03ea, B:257:0x03f1, B:288:0x0439, B:289:0x0442, B:285:0x0436), top: B:320:0x002c, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0447 A[Catch: all -> 0x038d, TryCatch #49 {all -> 0x038d, blocks: (B:220:0x036f, B:222:0x0377, B:225:0x0391, B:226:0x039c, B:290:0x0443, B:292:0x0447, B:293:0x044d, B:294:0x044e, B:296:0x0452, B:297:0x0456), top: B:351:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0452 A[Catch: all -> 0x038d, TryCatch #49 {all -> 0x038d, blocks: (B:220:0x036f, B:222:0x0377, B:225:0x0391, B:226:0x039c, B:290:0x0443, B:292:0x0447, B:293:0x044d, B:294:0x044e, B:296:0x0452, B:297:0x0456), top: B:351:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0436 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x03ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x03b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x03c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:385:? A[Catch: all -> 0x038d, SYNTHETIC, TryCatch #49 {all -> 0x038d, blocks: (B:220:0x036f, B:222:0x0377, B:225:0x0391, B:226:0x039c, B:290:0x0443, B:292:0x0447, B:293:0x044d, B:294:0x044e, B:296:0x0452, B:297:0x0456), top: B:351:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:386:? A[Catch: all -> 0x038d, SYNTHETIC, TRY_LEAVE, TryCatch #49 {all -> 0x038d, blocks: (B:220:0x036f, B:222:0x0377, B:225:0x0391, B:226:0x039c, B:290:0x0443, B:292:0x0447, B:293:0x044d, B:294:0x044e, B:296:0x0452, B:297:0x0456), top: B:351:0x002c }] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.taobao.windvane.connect.HttpConnector] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.taobao.windvane.connect.HttpRequest] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.net.URLConnection, javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HttpResponse dataConnect(HttpRequest httpRequest) throws Throwable {
        Throwable th;
        SSLHandshakeException sSLHandshakeException;
        boolean z;
        ?? r7;
        OutOfMemoryError outOfMemoryError;
        GZIPInputStream gZIPInputStream;
        ?? r72;
        RedirectException redirectException;
        HttpOverFlowException httpOverFlowException;
        InputStream inputStream;
        HttpConnectListener<HttpResponse> httpConnectListener;
        HttpConnectListener<HttpResponse> httpConnectListener2;
        Throwable cause;
        HttpConnectListener<HttpResponse> httpConnectListener3;
        GZIPInputStream gZIPInputStream2;
        HttpConnectListener<HttpResponse> httpConnectListener4;
        HttpConnectListener<HttpResponse> httpConnectListener5;
        HttpConnectListener<HttpResponse> httpConnectListener6;
        String host;
        SSLTunnelSocketFactory sSLTunnelSocketFactory;
        ?? r73;
        ?? r74;
        ?? r75;
        ?? r76;
        int responseCode;
        GZIPInputStream gZIPInputStream3;
        SSLHandshakeException e;
        OutOfMemoryError e2;
        DataInputStream dataInputStream;
        GZIPInputStream gZIPInputStream4;
        int i;
        byte[] bArr;
        int i2;
        ?? r2 = httpRequest;
        ?? r3 = "http";
        ?? uri = httpRequest.getUri();
        HttpConnectListener<HttpResponse> httpConnectListener7 = this.mListener;
        if (httpConnectListener7 != null) {
            httpConnectListener7.onStart();
        }
        HttpResponse httpResponse = new HttpResponse();
        ?? EqualsIgnoreCase = "https".equalsIgnoreCase(uri.getScheme());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
        ?? r11 = 0;
        dataInputStream = null;
        dataInputStream = null;
        dataInputStream = null;
        dataInputStream = null;
        DataInputStream dataInputStream2 = null;
        try {
            try {
                try {
                    URL url = new URL(uri.toString());
                    host = url.getHost();
                    if (EqualsIgnoreCase != 0) {
                        try {
                            TaoLog.m22i(TAG, "proxy or https");
                            HttpHost httpsProxyInfo = NetWork.getHttpsProxyInfo(GlobalConfig.context);
                            if (httpsProxyInfo != null) {
                                sSLTunnelSocketFactory = new SSLTunnelSocketFactory(httpsProxyInfo.getHostName(), httpsProxyInfo.getPort(), null, "taobao_hybrid_8.5.0");
                            } else {
                                TaoLog.m17d(TAG, "https:proxy: none");
                                sSLTunnelSocketFactory = null;
                            }
                            r73 = (HttpsURLConnection) url.openConnection();
                            if (sSLTunnelSocketFactory != null) {
                                r73.setSSLSocketFactory(sSLTunnelSocketFactory);
                            }
                            r73.setHostnameVerifier(new StrictHostnameVerifier());
                        } catch (HttpOverFlowException e3) {
                            httpOverFlowException = e3;
                        } catch (RedirectException e4) {
                            redirectException = e4;
                            httpConnectListener5 = this.mListener;
                            if (httpConnectListener5 != null) {
                            }
                        } catch (OutOfMemoryError e5) {
                            outOfMemoryError = e5;
                            gZIPInputStream2 = null;
                            EqualsIgnoreCase = 0;
                            inputStream = null;
                            httpConnectListener4 = this.mListener;
                            if (httpConnectListener4 != null) {
                            }
                            outOfMemoryError.printStackTrace();
                            byteArrayOutputStream.reset();
                            if (dataInputStream2 != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (gZIPInputStream2 != null) {
                            }
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e6) {
                                e6.printStackTrace();
                            }
                            if (EqualsIgnoreCase != 0) {
                            }
                            httpConnectListener3 = this.mListener;
                            if (httpConnectListener3 != null) {
                            }
                            return new HttpResponse();
                        } catch (SSLHandshakeException e7) {
                            sSLHandshakeException = e7;
                            r2 = 0;
                            EqualsIgnoreCase = 0;
                            inputStream = null;
                            httpConnectListener2 = this.mListener;
                            if (httpConnectListener2 != null) {
                            }
                            cause = sSLHandshakeException.getCause();
                            if (cause == null) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            String message = th.getMessage();
                            httpConnectListener = this.mListener;
                            if (httpConnectListener != null) {
                            }
                            th.printStackTrace();
                            byteArrayOutputStream.reset();
                            throw new NetWorkErrorException(message);
                        }
                        try {
                            r73.setRequestProperty("Connection", "Keep-Alive");
                            r73 = r73;
                        } catch (HttpOverFlowException e8) {
                            httpOverFlowException = e8;
                            r76 = r73;
                            httpConnectListener6 = this.mListener;
                            if (httpConnectListener6 != null) {
                            }
                        } catch (RedirectException e9) {
                            redirectException = e9;
                            r75 = r73;
                            httpConnectListener5 = this.mListener;
                            if (httpConnectListener5 != null) {
                            }
                        } catch (OutOfMemoryError e10) {
                            outOfMemoryError = e10;
                            gZIPInputStream2 = null;
                            inputStream = null;
                            EqualsIgnoreCase = r73;
                            httpConnectListener4 = this.mListener;
                            if (httpConnectListener4 != null) {
                            }
                            outOfMemoryError.printStackTrace();
                            byteArrayOutputStream.reset();
                            if (dataInputStream2 != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (gZIPInputStream2 != null) {
                            }
                            byteArrayOutputStream.close();
                            if (EqualsIgnoreCase != 0) {
                            }
                            httpConnectListener3 = this.mListener;
                            if (httpConnectListener3 != null) {
                            }
                            return new HttpResponse();
                        } catch (SSLHandshakeException e11) {
                            sSLHandshakeException = e11;
                            r2 = 0;
                            inputStream = null;
                            EqualsIgnoreCase = r73;
                            httpConnectListener2 = this.mListener;
                            if (httpConnectListener2 != null) {
                            }
                            cause = sSLHandshakeException.getCause();
                            if (cause == null) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r74 = r73;
                            String message2 = th.getMessage();
                            httpConnectListener = this.mListener;
                            if (httpConnectListener != null) {
                            }
                            th.printStackTrace();
                            byteArrayOutputStream.reset();
                            throw new NetWorkErrorException(message2);
                        }
                    } else {
                        r73 = (HttpURLConnection) url.openConnection();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    uri = dataInputStream2;
                    r3 = inputStream;
                    ?? r16 = r2;
                    r11 = EqualsIgnoreCase;
                    Throwable th5 = th;
                    if (uri != 0) {
                        try {
                            uri.close();
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    }
                    if (r3 != 0) {
                        try {
                            r3.close();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                    if (r16 != 0) {
                        try {
                            r16.close();
                        } catch (Exception e14) {
                            e14.printStackTrace();
                        }
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception e15) {
                        e15.printStackTrace();
                    }
                    if (r11 == 0) {
                        throw th5;
                    }
                    r11.disconnect();
                    throw th5;
                }
            } catch (HttpOverFlowException e16) {
                httpOverFlowException = e16;
            } catch (RedirectException e17) {
                redirectException = e17;
            } catch (OutOfMemoryError e18) {
                outOfMemoryError = e18;
                gZIPInputStream = null;
                r72 = 0;
            } catch (SSLHandshakeException e19) {
                sSLHandshakeException = e19;
                z = false;
                r7 = 0;
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                setConnectProp(r73, r2);
                HttpConnectListener<HttpResponse> httpConnectListener8 = this.mListener;
                if (httpConnectListener8 != null) {
                    httpConnectListener8.onProcess(0);
                }
                int i3 = 1;
                if (TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST.equalsIgnoreCase(httpRequest.getMethod())) {
                    TaoLog.m17d(TAG, "post data: " + new String(httpRequest.getPostData()));
                    r73.setDoOutput(true);
                    r73.setDoInput(true);
                    r73.setRequestMethod("POST");
                    r73.connect();
                    OutputStream outputStream = r73.getOutputStream();
                    outputStream.write(httpRequest.getPostData());
                    outputStream.flush();
                    outputStream.close();
                } else {
                    try {
                        r73.connect();
                    } catch (AssertionError e20) {
                        throw new NetWorkErrorException(e20.getMessage());
                    }
                }
                responseCode = r73.getResponseCode();
                TaoLog.m17d(TAG, "responeCode:" + responseCode);
                if (responseCode >= 300 && responseCode < 400 && responseCode != 304 && httpRequest.isRedirect()) {
                    int i4 = this.redirectTime;
                    if (i4 > 5) {
                        throw new RedirectException("too many redirect");
                    }
                    this.redirectTime = i4 + 1;
                    String headerField = r73.getHeaderField("location");
                    if (headerField != null) {
                        if (!headerField.toLowerCase().startsWith("http")) {
                            headerField = new URL("http", host, headerField).toString();
                        }
                        if (responseCode == 305) {
                            HttpResponse httpResponseDataConnect = dataConnect(new HttpRequest(headerField));
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception e21) {
                                e21.printStackTrace();
                            }
                            r73.disconnect();
                            return httpResponseDataConnect;
                        }
                        r2.setUri(Uri.parse(headerField));
                        HttpResponse httpResponseDataConnect2 = dataConnect(httpRequest);
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception e22) {
                            e22.printStackTrace();
                        }
                        r73.disconnect();
                        return httpResponseDataConnect2;
                    }
                }
                httpResponse.setHttpCode(responseCode);
                while (true) {
                    String headerFieldKey = r73.getHeaderFieldKey(i3);
                    if (headerFieldKey == null) {
                        break;
                    }
                    i3++;
                    String headerField2 = r73.getHeaderField(headerFieldKey);
                    httpResponse.addHeader(headerFieldKey, headerField2);
                    if ("Set-Cookie".equals(headerFieldKey)) {
                        WVCookieManager.setCookie(uri.toString(), headerField2);
                    }
                }
            } catch (HttpOverFlowException e23) {
                httpOverFlowException = e23;
            } catch (RedirectException e24) {
                redirectException = e24;
            } catch (OutOfMemoryError e25) {
                outOfMemoryError = e25;
                gZIPInputStream = null;
                r72 = r73;
                dataInputStream2 = null;
                inputStream = null;
                gZIPInputStream2 = gZIPInputStream;
                EqualsIgnoreCase = r72;
                httpConnectListener4 = this.mListener;
                if (httpConnectListener4 != null) {
                }
                outOfMemoryError.printStackTrace();
                byteArrayOutputStream.reset();
                if (dataInputStream2 != null) {
                }
                if (inputStream != null) {
                }
                if (gZIPInputStream2 != null) {
                }
                byteArrayOutputStream.close();
                if (EqualsIgnoreCase != 0) {
                }
                httpConnectListener3 = this.mListener;
                if (httpConnectListener3 != null) {
                }
                return new HttpResponse();
            } catch (SSLHandshakeException e26) {
                sSLHandshakeException = e26;
                z = false;
                r7 = r73;
                dataInputStream2 = null;
                inputStream = null;
                r2 = z;
                EqualsIgnoreCase = r7;
                httpConnectListener2 = this.mListener;
                if (httpConnectListener2 != null) {
                }
                cause = sSLHandshakeException.getCause();
                if (cause == null) {
                }
            } catch (Throwable th7) {
                th = th7;
            }
            if (responseCode < 200 || responseCode >= 300) {
                gZIPInputStream3 = null;
                dataInputStream2 = null;
                inputStream = null;
            } else {
                int contentLength = r73.getContentLength();
                if (contentLength > 5242880) {
                    throw new HttpOverFlowException("The Content-Length is too large:" + contentLength);
                }
                InputStream inputStream2 = r73.getInputStream();
                try {
                    String contentEncoding = r73.getContentEncoding();
                    if (contentEncoding == null || !"gzip".equals(contentEncoding)) {
                        dataInputStream = new DataInputStream(inputStream2);
                        gZIPInputStream4 = null;
                    } else {
                        GZIPInputStream gZIPInputStream5 = new GZIPInputStream(inputStream2);
                        try {
                            gZIPInputStream4 = gZIPInputStream5;
                            dataInputStream = new DataInputStream(gZIPInputStream5);
                        } catch (HttpOverFlowException e27) {
                            httpOverFlowException = e27;
                        } catch (RedirectException e28) {
                            redirectException = e28;
                            httpConnectListener5 = this.mListener;
                            if (httpConnectListener5 != null) {
                            }
                        } catch (OutOfMemoryError e29) {
                            e2 = e29;
                            inputStream = inputStream2;
                            gZIPInputStream3 = gZIPInputStream5;
                            dataInputStream2 = null;
                            outOfMemoryError = e2;
                            gZIPInputStream2 = gZIPInputStream3;
                            EqualsIgnoreCase = r73;
                            httpConnectListener4 = this.mListener;
                            if (httpConnectListener4 != null) {
                            }
                            outOfMemoryError.printStackTrace();
                            byteArrayOutputStream.reset();
                            if (dataInputStream2 != null) {
                            }
                            if (inputStream != null) {
                            }
                            if (gZIPInputStream2 != null) {
                            }
                            byteArrayOutputStream.close();
                            if (EqualsIgnoreCase != 0) {
                            }
                            httpConnectListener3 = this.mListener;
                            if (httpConnectListener3 != null) {
                            }
                            return new HttpResponse();
                        } catch (SSLHandshakeException e30) {
                            e = e30;
                            inputStream = inputStream2;
                            gZIPInputStream3 = gZIPInputStream5;
                            dataInputStream2 = null;
                            sSLHandshakeException = e;
                            r2 = gZIPInputStream3;
                            EqualsIgnoreCase = r73;
                            httpConnectListener2 = this.mListener;
                            if (httpConnectListener2 != null) {
                            }
                            cause = sSLHandshakeException.getCause();
                            if (cause == null) {
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            String message22 = th.getMessage();
                            httpConnectListener = this.mListener;
                            if (httpConnectListener != null) {
                            }
                            th.printStackTrace();
                            byteArrayOutputStream.reset();
                            throw new NetWorkErrorException(message22);
                        }
                    }
                    i = 2048;
                    try {
                        bArr = new byte[2048];
                        i2 = 0;
                    } catch (HttpOverFlowException e31) {
                        httpOverFlowException = e31;
                        r76 = r73;
                    } catch (RedirectException e32) {
                        redirectException = e32;
                        r75 = r73;
                        httpConnectListener5 = this.mListener;
                        if (httpConnectListener5 != null) {
                            throw redirectException;
                        }
                        httpConnectListener5.onError(-1, "too many redirect");
                        throw redirectException;
                    } catch (OutOfMemoryError e33) {
                        inputStream = inputStream2;
                        gZIPInputStream2 = gZIPInputStream4;
                        outOfMemoryError = e33;
                        dataInputStream2 = dataInputStream;
                        EqualsIgnoreCase = r73;
                        httpConnectListener4 = this.mListener;
                        if (httpConnectListener4 != null) {
                            httpConnectListener4.onError(-5, "out of memory error");
                        }
                        outOfMemoryError.printStackTrace();
                        byteArrayOutputStream.reset();
                        if (dataInputStream2 != null) {
                            try {
                                dataInputStream2.close();
                            } catch (Exception e34) {
                                e34.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception e35) {
                                e35.printStackTrace();
                            }
                        }
                        if (gZIPInputStream2 != null) {
                            try {
                                gZIPInputStream2.close();
                            } catch (Exception e36) {
                                e36.printStackTrace();
                            }
                        }
                        byteArrayOutputStream.close();
                        if (EqualsIgnoreCase != 0) {
                            EqualsIgnoreCase.disconnect();
                        }
                        httpConnectListener3 = this.mListener;
                        if (httpConnectListener3 != null) {
                            httpConnectListener3.onFinish(new HttpResponse(), 0);
                        }
                        return new HttpResponse();
                    } catch (SSLHandshakeException e37) {
                        inputStream = inputStream2;
                        r2 = gZIPInputStream4;
                        sSLHandshakeException = e37;
                        dataInputStream2 = dataInputStream;
                        EqualsIgnoreCase = r73;
                        httpConnectListener2 = this.mListener;
                        if (httpConnectListener2 != null) {
                            httpConnectListener2.onError(-3, "ssl handshake exception");
                        }
                        cause = sSLHandshakeException.getCause();
                        if (cause == null) {
                            try {
                                throw cause;
                            } catch (Throwable th9) {
                                throw new HttpsErrorException(th9.getMessage());
                            }
                        }
                        if (dataInputStream2 != null) {
                            try {
                                dataInputStream2.close();
                            } catch (Exception e38) {
                                e38.printStackTrace();
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception e39) {
                                e39.printStackTrace();
                            }
                        }
                        if (r2 != 0) {
                            try {
                                r2.close();
                            } catch (Exception e40) {
                                e40.printStackTrace();
                            }
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception e41) {
                            e41.printStackTrace();
                        }
                        if (EqualsIgnoreCase != 0) {
                        }
                        httpConnectListener3 = this.mListener;
                        if (httpConnectListener3 != null) {
                        }
                        return new HttpResponse();
                    } catch (Throwable th10) {
                        th = th10;
                        r74 = r73;
                        String message222 = th.getMessage();
                        httpConnectListener = this.mListener;
                        if (httpConnectListener != null) {
                            httpConnectListener.onError(-4, "network exception: " + message222);
                        }
                        th.printStackTrace();
                        byteArrayOutputStream.reset();
                        throw new NetWorkErrorException(message222);
                    }
                } catch (HttpOverFlowException e42) {
                    httpOverFlowException = e42;
                } catch (RedirectException e43) {
                    redirectException = e43;
                    httpConnectListener5 = this.mListener;
                    if (httpConnectListener5 != null) {
                    }
                } catch (OutOfMemoryError e44) {
                    e2 = e44;
                    inputStream = inputStream2;
                    gZIPInputStream3 = null;
                } catch (SSLHandshakeException e45) {
                    e = e45;
                    inputStream = inputStream2;
                    gZIPInputStream3 = null;
                } catch (Throwable th11) {
                    th = th11;
                    String message2222 = th.getMessage();
                    httpConnectListener = this.mListener;
                    if (httpConnectListener != null) {
                    }
                    th.printStackTrace();
                    byteArrayOutputStream.reset();
                    throw new NetWorkErrorException(message2222);
                }
                while (true) {
                    int i5 = dataInputStream.read(bArr, 0, i);
                    if (i5 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i5);
                    HttpConnectListener<HttpResponse> httpConnectListener9 = this.mListener;
                    if (httpConnectListener9 != null) {
                        i2 += i5;
                        if (i2 > contentLength) {
                            contentLength = i2;
                        }
                        httpConnectListener9.onProcess((int) ((i2 / contentLength) * 100.0f));
                        i = 2048;
                    }
                    httpConnectListener6 = this.mListener;
                    if (httpConnectListener6 != null) {
                        throw httpOverFlowException;
                    }
                    httpConnectListener6.onError(-2, "connect file is too large");
                    throw httpOverFlowException;
                }
                httpResponse.setData(byteArrayOutputStream.toByteArray());
                inputStream = inputStream2;
                gZIPInputStream3 = gZIPInputStream4;
                dataInputStream2 = dataInputStream;
            }
            try {
                HttpConnectListener<HttpResponse> httpConnectListener10 = this.mListener;
                if (httpConnectListener10 != null) {
                    httpConnectListener10.onFinish(httpResponse, 0);
                }
                if (dataInputStream2 != null) {
                    try {
                        dataInputStream2.close();
                    } catch (Exception e46) {
                        e46.printStackTrace();
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Exception e47) {
                        e47.printStackTrace();
                    }
                }
                if (gZIPInputStream3 != null) {
                    try {
                        gZIPInputStream3.close();
                    } catch (Exception e48) {
                        e48.printStackTrace();
                    }
                }
                try {
                    byteArrayOutputStream.close();
                } catch (Exception e49) {
                    e49.printStackTrace();
                }
                r73.disconnect();
                return httpResponse;
            } catch (HttpOverFlowException e50) {
                httpOverFlowException = e50;
            } catch (RedirectException e51) {
                redirectException = e51;
                httpConnectListener5 = this.mListener;
                if (httpConnectListener5 != null) {
                }
            } catch (OutOfMemoryError e52) {
                e2 = e52;
                outOfMemoryError = e2;
                gZIPInputStream2 = gZIPInputStream3;
                EqualsIgnoreCase = r73;
                httpConnectListener4 = this.mListener;
                if (httpConnectListener4 != null) {
                }
                outOfMemoryError.printStackTrace();
                byteArrayOutputStream.reset();
                if (dataInputStream2 != null) {
                }
                if (inputStream != null) {
                }
                if (gZIPInputStream2 != null) {
                }
                byteArrayOutputStream.close();
                if (EqualsIgnoreCase != 0) {
                }
                httpConnectListener3 = this.mListener;
                if (httpConnectListener3 != null) {
                }
                return new HttpResponse();
            } catch (SSLHandshakeException e53) {
                e = e53;
                sSLHandshakeException = e;
                r2 = gZIPInputStream3;
                EqualsIgnoreCase = r73;
                httpConnectListener2 = this.mListener;
                if (httpConnectListener2 != null) {
                }
                cause = sSLHandshakeException.getCause();
                if (cause == null) {
                }
            } catch (Throwable th12) {
                th = th12;
                String message22222 = th.getMessage();
                httpConnectListener = this.mListener;
                if (httpConnectListener != null) {
                }
                th.printStackTrace();
                byteArrayOutputStream.reset();
                throw new NetWorkErrorException(message22222);
            }
        } catch (Throwable th13) {
            th = th13;
        }
    }

    public final void setConnectProp(HttpURLConnection httpURLConnection, HttpRequest httpRequest) {
        int retryTime = httpRequest.getRetryTime() + 1;
        httpURLConnection.setConnectTimeout(httpRequest.getConnectTimeout() * retryTime);
        httpURLConnection.setReadTimeout(httpRequest.getReadTimeout() * retryTime);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("Host", httpRequest.getUri().getHost());
        httpURLConnection.setRequestProperty("Connection", "close");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String cookie = WVCookieManager.getCookie(httpURLConnection.getURL().toString());
        if (cookie != null) {
            httpURLConnection.setRequestProperty("Cookie", cookie);
        }
        Map<String, String> headers = httpRequest.getHeaders();
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        httpURLConnection.setUseCaches(false);
    }

    public class HttpsErrorException extends Exception {
        public HttpsErrorException(String str) {
            super(str);
        }
    }

    public class NetWorkErrorException extends Exception {
        public NetWorkErrorException(String str) {
            super(str);
        }
    }

    public class HttpOverFlowException extends Exception {
        public HttpOverFlowException(String str) {
            super(str);
        }
    }

    public class RedirectException extends Exception {
        public RedirectException(String str) {
            super(str);
        }
    }
}
