package com.huawei.updatesdk.p860a.p861a.p862b;

import android.content.Context;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p861a.p866d.AbstractC12800d;
import com.huawei.updatesdk.p860a.p861a.p866d.C12798b;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import mtopsdk.network.util.Constants;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.b.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12795b {

    /* JADX INFO: renamed from: a */
    private HttpURLConnection f53972a = null;

    /* JADX INFO: renamed from: com.huawei.updatesdk.a.a.b.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private String f53973a;

        /* JADX INFO: renamed from: b */
        private int f53974b;

        /* JADX INFO: renamed from: a */
        public int m57638a() {
            return this.f53974b;
        }

        /* JADX INFO: renamed from: b */
        public String m57639b() {
            return this.f53973a;
        }
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m57632a(String str, Context context) throws IOException {
        URL url = new URL(str);
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpsURLConnection)) {
            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                return (HttpURLConnection) url.openConnection();
            }
            return null;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
        httpsURLConnection.setSSLSocketFactory(SecureSSLSocketFactory.getInstance(context));
        httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
        return httpsURLConnection;
    }

    /* JADX INFO: renamed from: a */
    private byte[] m57633a(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2 = null;
        dataOutputStream2 = null;
        dataOutputStream2 = null;
        dataOutputStream2 = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        dataOutputStream = new DataOutputStream(new GZIPOutputStream(byteArrayOutputStream, bArr.length));
                    } catch (IOException e) {
                        e = e;
                    }
                } catch (IOException e2) {
                    C12796a.m57641a("HttpsUtil", "gzip error!", e2);
                }
            } catch (IOException e3) {
                e = e3;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            int length = bArr.length;
            dataOutputStream.write(bArr, 0, length);
            dataOutputStream.flush();
            dataOutputStream.close();
            dataOutputStream2 = length;
        } catch (IOException e4) {
            e = e4;
            dataOutputStream2 = dataOutputStream;
            C12796a.m57641a("HttpsUtil", "gzip error!", e);
            if (dataOutputStream2 != null) {
                dataOutputStream2.close();
                dataOutputStream2 = dataOutputStream2;
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream2 = dataOutputStream;
            if (dataOutputStream2 != null) {
                try {
                    dataOutputStream2.close();
                } catch (IOException e5) {
                    C12796a.m57641a("HttpsUtil", "gzip error!", e5);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a m57634a(String str, String str2, String str3, String str4, Context context) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnectionM57632a;
        DataOutputStream dataOutputStream;
        a aVar = new a();
        BufferedInputStream bufferedInputStream = null;
        try {
            httpURLConnectionM57632a = m57632a(str, context);
            if (httpURLConnectionM57632a == null) {
                if (httpURLConnectionM57632a != null) {
                    httpURLConnectionM57632a.disconnect();
                }
                AbstractC12800d.m57652a((Closeable) null);
            } else {
                try {
                    this.f53972a = httpURLConnectionM57632a;
                    httpURLConnectionM57632a.setDoInput(true);
                    httpURLConnectionM57632a.setDoOutput(true);
                    httpURLConnectionM57632a.setUseCaches(false);
                    httpURLConnectionM57632a.setConnectTimeout(5000);
                    httpURLConnectionM57632a.setReadTimeout(10000);
                    httpURLConnectionM57632a.setRequestMethod("POST");
                    httpURLConnectionM57632a.setRequestProperty("Content-Type", "application/x-gzip");
                    httpURLConnectionM57632a.setRequestProperty(Constants.Protocol.CONTENT_ENCODING, "gzip");
                    httpURLConnectionM57632a.setRequestProperty("Connection", "Keep-Alive");
                    httpURLConnectionM57632a.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, str4);
                    dataOutputStream = new DataOutputStream(httpURLConnectionM57632a.getOutputStream());
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream = null;
                    if (httpURLConnectionM57632a != null) {
                        httpURLConnectionM57632a.disconnect();
                    }
                    AbstractC12800d.m57652a(dataOutputStream);
                    AbstractC12800d.m57652a(bufferedInputStream);
                    throw th;
                }
                try {
                    dataOutputStream.write(m57633a(str2.getBytes(str3)));
                    dataOutputStream.flush();
                    int responseCode = httpURLConnectionM57632a.getResponseCode();
                    aVar.f53974b = responseCode;
                    bufferedInputStream = responseCode == 200 ? new BufferedInputStream(httpURLConnectionM57632a.getInputStream()) : new BufferedInputStream(httpURLConnectionM57632a.getErrorStream());
                    C12798b c12798b = new C12798b();
                    byte[] bArrM57631a = C12794a.m57629b().m57631a();
                    while (true) {
                        int i = bufferedInputStream.read(bArrM57631a);
                        if (i == -1) {
                            break;
                        }
                        c12798b.m57649a(bArrM57631a, i);
                    }
                    C12794a.m57629b().m57630a(bArrM57631a);
                    aVar.f53973a = c12798b.m57648a();
                    httpURLConnectionM57632a.disconnect();
                    AbstractC12800d.m57652a(dataOutputStream);
                } catch (Throwable th3) {
                    th = th3;
                    if (httpURLConnectionM57632a != null) {
                    }
                    AbstractC12800d.m57652a(dataOutputStream);
                    AbstractC12800d.m57652a(bufferedInputStream);
                    throw th;
                }
            }
            AbstractC12800d.m57652a(bufferedInputStream);
            return aVar;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnectionM57632a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m57635a() {
        HttpURLConnection httpURLConnection = this.f53972a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
