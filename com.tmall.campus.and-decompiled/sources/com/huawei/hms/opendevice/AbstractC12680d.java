package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.util.IOUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.d */
/* JADX INFO: compiled from: HttpClient.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12680d {

    /* JADX INFO: renamed from: com.huawei.hms.opendevice.d$a */
    /* JADX INFO: compiled from: HttpClient.java */
    public enum a {
        GET("GET"),
        POST("POST");


        /* JADX INFO: renamed from: d */
        public String f53458d;

        a(String str) {
            this.f53458d = str;
        }

        /* JADX INFO: renamed from: a */
        public String m57101a() {
            return this.f53458d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.io.InputStream] */
    /* JADX INFO: renamed from: a */
    public static String m57098a(Context context, String str, String str2, Map<String, String> map) throws Throwable {
        ?? r8;
        ?? r9;
        ?? r10;
        HttpURLConnection httpURLConnectionM57099a;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        InputStream errorStream;
        ?? bufferedOutputStream;
        InputStream bufferedInputStream;
        InputStream inputStream4;
        InputStream inputStream5;
        ?? r82;
        ?? r2 = 0;
        if (str2 == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        int responseCode = -1;
        try {
            try {
                httpURLConnectionM57099a = m57099a(context, str, map, a.POST.m57101a());
                if (httpURLConnectionM57099a == null) {
                    IOUtil.closeSecure((OutputStream) null);
                    IOUtil.closeSecure((InputStream) null);
                    IOUtil.closeSecure((InputStream) null);
                    AbstractC12695s.m57152a(httpURLConnectionM57099a);
                    HMSLog.m57339i("PushHttpClient", "close connection");
                    return null;
                }
                try {
                    bufferedOutputStream = new BufferedOutputStream(httpURLConnectionM57099a.getOutputStream());
                } catch (IOException unused) {
                    inputStream3 = null;
                    errorStream = inputStream3;
                    bufferedOutputStream = inputStream3;
                    bufferedInputStream = errorStream;
                    StringBuilder sb = new StringBuilder();
                    sb.append("http execute encounter IOException - http code:");
                    sb.append(responseCode);
                    HMSLog.m57340w("PushHttpClient", sb.toString());
                    r82 = bufferedOutputStream;
                    inputStream5 = errorStream;
                    inputStream4 = bufferedInputStream;
                    IOUtil.closeSecure((OutputStream) r82);
                    IOUtil.closeSecure(inputStream5);
                    IOUtil.closeSecure(inputStream4);
                    AbstractC12695s.m57152a(httpURLConnectionM57099a);
                    HMSLog.m57339i("PushHttpClient", "close connection");
                    return null;
                } catch (RuntimeException unused2) {
                    inputStream2 = null;
                    errorStream = inputStream2;
                    bufferedOutputStream = inputStream2;
                    bufferedInputStream = errorStream;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("http execute encounter RuntimeException - http code:");
                    sb2.append(responseCode);
                    HMSLog.m57340w("PushHttpClient", sb2.toString());
                    r82 = bufferedOutputStream;
                    inputStream5 = errorStream;
                    inputStream4 = bufferedInputStream;
                    IOUtil.closeSecure((OutputStream) r82);
                    IOUtil.closeSecure(inputStream5);
                    IOUtil.closeSecure(inputStream4);
                    AbstractC12695s.m57152a(httpURLConnectionM57099a);
                    HMSLog.m57339i("PushHttpClient", "close connection");
                    return null;
                } catch (Exception unused3) {
                    inputStream = null;
                    errorStream = inputStream;
                    bufferedOutputStream = inputStream;
                    bufferedInputStream = errorStream;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("http execute encounter unknown exception - http code:");
                    sb3.append(responseCode);
                    HMSLog.m57340w("PushHttpClient", sb3.toString());
                    r82 = bufferedOutputStream;
                    inputStream5 = errorStream;
                    inputStream4 = bufferedInputStream;
                    IOUtil.closeSecure((OutputStream) r82);
                    IOUtil.closeSecure(inputStream5);
                    IOUtil.closeSecure(inputStream4);
                    AbstractC12695s.m57152a(httpURLConnectionM57099a);
                    HMSLog.m57339i("PushHttpClient", "close connection");
                    return null;
                } catch (Throwable th) {
                    r9 = 0;
                    r10 = 0;
                    r2 = httpURLConnectionM57099a;
                    th = th;
                    r8 = 0;
                }
                try {
                    bufferedOutputStream.write(str2.getBytes("UTF-8"));
                    bufferedOutputStream.flush();
                    responseCode = httpURLConnectionM57099a.getResponseCode();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("http post response code: ");
                    sb4.append(responseCode);
                    HMSLog.m57334d("PushHttpClient", sb4.toString());
                    errorStream = responseCode >= 400 ? httpURLConnectionM57099a.getErrorStream() : httpURLConnectionM57099a.getInputStream();
                    try {
                        bufferedInputStream = new BufferedInputStream(errorStream);
                        try {
                            String strM57148a = AbstractC12695s.m57148a(bufferedInputStream);
                            IOUtil.closeSecure((OutputStream) bufferedOutputStream);
                            IOUtil.closeSecure(errorStream);
                            IOUtil.closeSecure(bufferedInputStream);
                            AbstractC12695s.m57152a(httpURLConnectionM57099a);
                            HMSLog.m57339i("PushHttpClient", "close connection");
                            return strM57148a;
                        } catch (IOException unused4) {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append("http execute encounter IOException - http code:");
                            sb5.append(responseCode);
                            HMSLog.m57340w("PushHttpClient", sb5.toString());
                            r82 = bufferedOutputStream;
                            inputStream5 = errorStream;
                            inputStream4 = bufferedInputStream;
                            IOUtil.closeSecure((OutputStream) r82);
                            IOUtil.closeSecure(inputStream5);
                            IOUtil.closeSecure(inputStream4);
                            AbstractC12695s.m57152a(httpURLConnectionM57099a);
                            HMSLog.m57339i("PushHttpClient", "close connection");
                            return null;
                        } catch (RuntimeException unused5) {
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append("http execute encounter RuntimeException - http code:");
                            sb22.append(responseCode);
                            HMSLog.m57340w("PushHttpClient", sb22.toString());
                            r82 = bufferedOutputStream;
                            inputStream5 = errorStream;
                            inputStream4 = bufferedInputStream;
                            IOUtil.closeSecure((OutputStream) r82);
                            IOUtil.closeSecure(inputStream5);
                            IOUtil.closeSecure(inputStream4);
                            AbstractC12695s.m57152a(httpURLConnectionM57099a);
                            HMSLog.m57339i("PushHttpClient", "close connection");
                            return null;
                        } catch (Exception unused6) {
                            StringBuilder sb32 = new StringBuilder();
                            sb32.append("http execute encounter unknown exception - http code:");
                            sb32.append(responseCode);
                            HMSLog.m57340w("PushHttpClient", sb32.toString());
                            r82 = bufferedOutputStream;
                            inputStream5 = errorStream;
                            inputStream4 = bufferedInputStream;
                            IOUtil.closeSecure((OutputStream) r82);
                            IOUtil.closeSecure(inputStream5);
                            IOUtil.closeSecure(inputStream4);
                            AbstractC12695s.m57152a(httpURLConnectionM57099a);
                            HMSLog.m57339i("PushHttpClient", "close connection");
                            return null;
                        }
                    } catch (IOException unused7) {
                        bufferedInputStream = null;
                    } catch (RuntimeException unused8) {
                        bufferedInputStream = null;
                    } catch (Exception unused9) {
                        bufferedInputStream = null;
                    } catch (Throwable th2) {
                        r2 = httpURLConnectionM57099a;
                        th = th2;
                        r10 = 0;
                        r8 = bufferedOutputStream;
                        r9 = errorStream;
                        IOUtil.closeSecure((OutputStream) r8);
                        IOUtil.closeSecure((InputStream) r9);
                        IOUtil.closeSecure((InputStream) r10);
                        AbstractC12695s.m57152a((HttpURLConnection) r2);
                        HMSLog.m57339i("PushHttpClient", "close connection");
                        throw th;
                    }
                } catch (IOException unused10) {
                    errorStream = null;
                    bufferedOutputStream = bufferedOutputStream;
                    bufferedInputStream = errorStream;
                    StringBuilder sb52 = new StringBuilder();
                    sb52.append("http execute encounter IOException - http code:");
                    sb52.append(responseCode);
                    HMSLog.m57340w("PushHttpClient", sb52.toString());
                    r82 = bufferedOutputStream;
                    inputStream5 = errorStream;
                    inputStream4 = bufferedInputStream;
                    IOUtil.closeSecure((OutputStream) r82);
                    IOUtil.closeSecure(inputStream5);
                    IOUtil.closeSecure(inputStream4);
                    AbstractC12695s.m57152a(httpURLConnectionM57099a);
                    HMSLog.m57339i("PushHttpClient", "close connection");
                    return null;
                } catch (RuntimeException unused11) {
                    errorStream = null;
                    bufferedOutputStream = bufferedOutputStream;
                    bufferedInputStream = errorStream;
                    StringBuilder sb222 = new StringBuilder();
                    sb222.append("http execute encounter RuntimeException - http code:");
                    sb222.append(responseCode);
                    HMSLog.m57340w("PushHttpClient", sb222.toString());
                    r82 = bufferedOutputStream;
                    inputStream5 = errorStream;
                    inputStream4 = bufferedInputStream;
                    IOUtil.closeSecure((OutputStream) r82);
                    IOUtil.closeSecure(inputStream5);
                    IOUtil.closeSecure(inputStream4);
                    AbstractC12695s.m57152a(httpURLConnectionM57099a);
                    HMSLog.m57339i("PushHttpClient", "close connection");
                    return null;
                } catch (Exception unused12) {
                    errorStream = null;
                    bufferedOutputStream = bufferedOutputStream;
                    bufferedInputStream = errorStream;
                    StringBuilder sb322 = new StringBuilder();
                    sb322.append("http execute encounter unknown exception - http code:");
                    sb322.append(responseCode);
                    HMSLog.m57340w("PushHttpClient", sb322.toString());
                    r82 = bufferedOutputStream;
                    inputStream5 = errorStream;
                    inputStream4 = bufferedInputStream;
                    IOUtil.closeSecure((OutputStream) r82);
                    IOUtil.closeSecure(inputStream5);
                    IOUtil.closeSecure(inputStream4);
                    AbstractC12695s.m57152a(httpURLConnectionM57099a);
                    HMSLog.m57339i("PushHttpClient", "close connection");
                    return null;
                } catch (Throwable th3) {
                    r10 = 0;
                    r2 = httpURLConnectionM57099a;
                    th = th3;
                    r9 = 0;
                    r8 = bufferedOutputStream;
                }
            } catch (Throwable th4) {
                r2 = context;
                th = th4;
                r8 = str;
                r9 = str2;
                r10 = map;
            }
        } catch (IOException unused13) {
            httpURLConnectionM57099a = null;
            inputStream3 = null;
        } catch (RuntimeException unused14) {
            httpURLConnectionM57099a = null;
            inputStream2 = null;
        } catch (Exception unused15) {
            httpURLConnectionM57099a = null;
            inputStream = null;
        } catch (Throwable th5) {
            th = th5;
            r8 = 0;
            r9 = 0;
            r10 = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static HttpURLConnection m57099a(Context context, String str, Map<String, String> map, String str2) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        m57100a(context, httpURLConnection);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestProperty("Content-type", "application/json; charset=UTF-8");
        httpURLConnection.setRequestProperty("Connection", "close");
        if (map != null && map.size() >= 1) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && !TextUtils.isEmpty(key)) {
                    httpURLConnection.setRequestProperty(key, URLEncoder.encode(entry.getValue() == null ? "" : entry.getValue(), "UTF-8"));
                }
            }
        }
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    public static void m57100a(Context context, HttpURLConnection httpURLConnection) throws Exception {
        SecureSSLSocketFactory secureSSLSocketFactory;
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            try {
                secureSSLSocketFactory = SecureSSLSocketFactory.getInstance(context);
            } catch (IOException unused) {
                HMSLog.m57340w("PushHttpClient", "Get SocketFactory IO Exception.");
                secureSSLSocketFactory = null;
            } catch (IllegalAccessException unused2) {
                HMSLog.m57340w("PushHttpClient", "Get SocketFactory Illegal Access Exception.");
                secureSSLSocketFactory = null;
            } catch (IllegalArgumentException unused3) {
                HMSLog.m57340w("PushHttpClient", "Get SocketFactory Illegal Argument Exception.");
                secureSSLSocketFactory = null;
            } catch (KeyStoreException unused4) {
                HMSLog.m57340w("PushHttpClient", "Get SocketFactory Key Store exception.");
                secureSSLSocketFactory = null;
            } catch (NoSuchAlgorithmException unused5) {
                HMSLog.m57340w("PushHttpClient", "Get SocketFactory Algorithm Exception.");
                secureSSLSocketFactory = null;
            } catch (GeneralSecurityException unused6) {
                HMSLog.m57340w("PushHttpClient", "Get SocketFactory General Security Exception.");
                secureSSLSocketFactory = null;
            }
            if (secureSSLSocketFactory != null) {
                httpsURLConnection.setSSLSocketFactory(secureSSLSocketFactory);
                httpsURLConnection.setHostnameVerifier(SecureSSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                return;
            }
            throw new Exception("No ssl socket factory set.");
        }
    }
}
