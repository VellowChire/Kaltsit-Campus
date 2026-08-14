package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.huawei.hms.hatool.a0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12612a0 {

    /* JADX INFO: renamed from: com.huawei.hms.hatool.a0$a */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C12615b0 m56687a(String str, byte[] bArr, Map<String, String> map) {
        return m56688a(str, bArr, map, "POST");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.Map, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.Closeable] */
    /* JADX INFO: renamed from: a */
    public static C12615b0 m56688a(String str, byte[] bArr, Map<String, String> map, String str2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        if (TextUtils.isEmpty(str)) {
            return new C12615b0(-100, "");
        }
        BufferedOutputStream bufferedOutputStream2 = null;
        int responseCode = -102;
        try {
            try {
                str = m56689a((String) str, bArr.length, (Map<String, String>) map, str2);
                try {
                    if (str == 0) {
                        C12615b0 c12615b0 = new C12615b0(-101, "");
                        C12659r0.m56984a((Closeable) null);
                        C12659r0.m56984a((Closeable) null);
                        if (str != 0) {
                            C12659r0.m56987a((HttpURLConnection) str);
                        }
                        return c12615b0;
                    }
                    map = str.getOutputStream();
                    try {
                        bufferedOutputStream = new BufferedOutputStream(map);
                    } catch (a unused) {
                    } catch (SecurityException unused2) {
                    } catch (ConnectException unused3) {
                    } catch (UnknownHostException unused4) {
                    } catch (SSLHandshakeException unused5) {
                    } catch (SSLPeerUnverifiedException unused6) {
                    } catch (IOException unused7) {
                    }
                    try {
                        bufferedOutputStream.write(bArr);
                        bufferedOutputStream.flush();
                        responseCode = str.getResponseCode();
                        C12615b0 c12615b02 = new C12615b0(responseCode, m56691b(str));
                        C12659r0.m56984a((Closeable) bufferedOutputStream);
                        C12659r0.m56984a((Closeable) map);
                        C12659r0.m56987a((HttpURLConnection) str);
                        return c12615b02;
                    } catch (a unused8) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C12672y.m57060f("hmsSdk", "PostRequest(byte[]): No ssl socket factory set!");
                        C12615b0 c12615b03 = new C12615b0(-101, "");
                        C12659r0.m56984a((Closeable) bufferedOutputStream2);
                        C12659r0.m56984a((Closeable) map);
                        if (str != 0) {
                            C12659r0.m56987a((HttpURLConnection) str);
                        }
                        return c12615b03;
                    } catch (SecurityException unused9) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C12672y.m57060f("hmsSdk", "SecurityException with HttpClient. Please check INTERNET permission.");
                        C12615b0 c12615b04 = new C12615b0(responseCode, "");
                        C12659r0.m56984a((Closeable) bufferedOutputStream2);
                        C12659r0.m56984a((Closeable) map);
                        if (str != 0) {
                            C12659r0.m56987a((HttpURLConnection) str);
                        }
                        return c12615b04;
                    } catch (ConnectException unused10) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C12672y.m57060f("hmsSdk", "Network is unreachable or Connection refused");
                        C12615b0 c12615b05 = new C12615b0(responseCode, "");
                        C12659r0.m56984a((Closeable) bufferedOutputStream2);
                        C12659r0.m56984a((Closeable) map);
                        if (str != 0) {
                            C12659r0.m56987a((HttpURLConnection) str);
                        }
                        return c12615b05;
                    } catch (UnknownHostException unused11) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C12672y.m57060f("hmsSdk", "No address associated with hostname or No network");
                        C12615b0 c12615b06 = new C12615b0(responseCode, "");
                        C12659r0.m56984a((Closeable) bufferedOutputStream2);
                        C12659r0.m56984a((Closeable) map);
                        if (str != 0) {
                            C12659r0.m56987a((HttpURLConnection) str);
                        }
                        return c12615b06;
                    } catch (SSLHandshakeException unused12) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C12672y.m57060f("hmsSdk", "Chain validation failed,Certificate expired");
                        C12615b0 c12615b07 = new C12615b0(responseCode, "");
                        C12659r0.m56984a((Closeable) bufferedOutputStream2);
                        C12659r0.m56984a((Closeable) map);
                        if (str != 0) {
                            C12659r0.m56987a((HttpURLConnection) str);
                        }
                        return c12615b07;
                    } catch (SSLPeerUnverifiedException unused13) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C12672y.m57060f("hmsSdk", "Certificate has not been verified,Request is restricted!");
                        C12615b0 c12615b08 = new C12615b0(responseCode, "");
                        C12659r0.m56984a((Closeable) bufferedOutputStream2);
                        C12659r0.m56984a((Closeable) map);
                        if (str != 0) {
                            C12659r0.m56987a((HttpURLConnection) str);
                        }
                        return c12615b08;
                    } catch (IOException unused14) {
                        bufferedOutputStream2 = bufferedOutputStream;
                        C12672y.m57060f("hmsSdk", "events PostRequest(byte[]): IOException occurred.");
                        C12615b0 c12615b09 = new C12615b0(responseCode, "");
                        C12659r0.m56984a((Closeable) bufferedOutputStream2);
                        C12659r0.m56984a((Closeable) map);
                        if (str != 0) {
                            C12659r0.m56987a((HttpURLConnection) str);
                        }
                        return c12615b09;
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream2 = bufferedOutputStream;
                        C12659r0.m56984a((Closeable) bufferedOutputStream2);
                        C12659r0.m56984a((Closeable) map);
                        if (str != 0) {
                            C12659r0.m56987a((HttpURLConnection) str);
                        }
                        throw th;
                    }
                } catch (a unused15) {
                    map = 0;
                } catch (SecurityException unused16) {
                    map = 0;
                } catch (ConnectException unused17) {
                    map = 0;
                } catch (UnknownHostException unused18) {
                    map = 0;
                } catch (SSLHandshakeException unused19) {
                    map = 0;
                } catch (SSLPeerUnverifiedException unused20) {
                    map = 0;
                } catch (IOException unused21) {
                    map = 0;
                } catch (Throwable th2) {
                    th = th2;
                    map = 0;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (a unused22) {
            str = 0;
            map = 0;
        } catch (SecurityException unused23) {
            str = 0;
            map = 0;
        } catch (ConnectException unused24) {
            str = 0;
            map = 0;
        } catch (UnknownHostException unused25) {
            str = 0;
            map = 0;
        } catch (SSLHandshakeException unused26) {
            str = 0;
            map = 0;
        } catch (SSLPeerUnverifiedException unused27) {
            str = 0;
            map = 0;
        } catch (IOException unused28) {
            str = 0;
            map = 0;
        } catch (Throwable th4) {
            th = th4;
            str = 0;
            map = 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static HttpURLConnection m56689a(String str, int i, Map<String, String> map, String str2) throws ProtocolException, a {
        if (TextUtils.isEmpty(str)) {
            C12672y.m57052b("hmsSdk", "CreateConnection: invalid urlPath.");
            return null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        m56690a(httpURLConnection);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        httpURLConnection.setRequestProperty(Constants.Protocol.CONTENT_LENGTH, String.valueOf(i));
        httpURLConnection.setRequestProperty("Connection", "close");
        if (map != null && map.size() >= 1) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && !TextUtils.isEmpty(key)) {
                    httpURLConnection.setRequestProperty(key, entry.getValue());
                }
            }
        }
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    public static void m56690a(HttpURLConnection httpURLConnection) throws a {
        String str;
        SecureSSLSocketFactory secureSSLSocketFactory;
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            try {
                secureSSLSocketFactory = SecureSSLSocketFactory.getInstance(AbstractC12614b.m56702f());
            } catch (IOException unused) {
                str = "getSocketFactory(): IO Exception!";
                C12672y.m57060f("hmsSdk", str);
                secureSSLSocketFactory = null;
            } catch (IllegalAccessException unused2) {
                str = "getSocketFactory(): Illegal Access Exception ";
                C12672y.m57060f("hmsSdk", str);
                secureSSLSocketFactory = null;
            } catch (KeyStoreException unused3) {
                str = "getSocketFactory(): Key Store exception";
                C12672y.m57060f("hmsSdk", str);
                secureSSLSocketFactory = null;
            } catch (NoSuchAlgorithmException unused4) {
                str = "getSocketFactory(): Algorithm Exception!";
                C12672y.m57060f("hmsSdk", str);
                secureSSLSocketFactory = null;
            } catch (GeneralSecurityException unused5) {
                str = "getSocketFactory(): General Security Exception";
                C12672y.m57060f("hmsSdk", str);
                secureSSLSocketFactory = null;
            }
            if (secureSSLSocketFactory == null) {
                throw new a("No ssl socket factory set");
            }
            httpsURLConnection.setSSLSocketFactory(secureSSLSocketFactory);
            httpsURLConnection.setHostnameVerifier(new StrictHostnameVerifier());
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m56691b(HttpURLConnection httpURLConnection) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = httpURLConnection.getInputStream();
                return C12659r0.m56983a(inputStream);
            } catch (IOException unused) {
                C12672y.m57060f("hmsSdk", "When Response Content From Connection inputStream operation exception! " + httpURLConnection.getResponseCode());
                C12659r0.m56984a((Closeable) inputStream);
                return "";
            }
        } finally {
            C12659r0.m56984a((Closeable) inputStream);
        }
    }
}
