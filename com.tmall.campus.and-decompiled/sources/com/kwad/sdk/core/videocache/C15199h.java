package com.kwad.sdk.core.videocache;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.kwad.sdk.core.network.C15100p;
import com.kwad.sdk.core.network.C15102r;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.videocache.p1130b.InterfaceC15188b;
import com.kwad.sdk.core.videocache.p1132d.C15193b;
import com.kwad.sdk.core.videocache.p1132d.InterfaceC15194c;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.utils.C15571az;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C15199h extends AbstractC15207p {
    private final InterfaceC15194c aZN;
    private final InterfaceC15188b aZO;
    private C15205n bal;
    private HttpURLConnection bam;
    private InputStream ban;

    public C15199h(String str, InterfaceC15194c interfaceC15194c, InterfaceC15188b interfaceC15188b) {
        this.aZN = (InterfaceC15194c) C15571az.checkNotNull(interfaceC15194c);
        this.aZO = (InterfaceC15188b) C15571az.checkNotNull(interfaceC15188b);
        C15205n c15205nMo69358fG = interfaceC15194c.mo69358fG(str);
        this.bal = c15205nMo69358fG == null ? new C15205n(str, -2147483648L, C15203l.m69423fE(str)) : c15205nMo69358fG;
    }

    public C15199h(C15199h c15199h) {
        this.bal = c15199h.bal;
        this.aZN = c15199h.aZN;
        this.aZO = c15199h.aZO;
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15204m
    public final synchronized long length() {
        try {
            if (this.bal.baB == -2147483648L) {
                m69399Pg();
            }
            if (this.bal.baB == -2147483648L) {
                m69398Pe();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.bal.baB;
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15204m
    /* JADX INFO: renamed from: aP */
    public final void mo69405aP(long j) throws ProxyCacheException {
        try {
            HttpURLConnection httpURLConnectionM69403e = m69403e(j, -1);
            this.bam = httpURLConnectionM69403e;
            String contentType = httpURLConnectionM69403e.getContentType();
            this.ban = new BufferedInputStream(this.bam.getInputStream(), 1024);
            HttpURLConnection httpURLConnection = this.bam;
            C15205n c15205n = new C15205n(this.bal.url, m69400a(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.bal = c15205n;
            this.aZN.mo69357a(c15205n.url, c15205n);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + this.bal.url + " with offset " + j, e);
        }
    }

    /* JADX INFO: renamed from: a */
    private long m69400a(HttpURLConnection httpURLConnection, long j, int i) {
        long jM69402d = m69402d(httpURLConnection);
        return i == 200 ? jM69402d : i == 206 ? jM69402d + j : this.bal.baB;
    }

    /* JADX INFO: renamed from: d */
    private static long m69402d(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField(Constants.Protocol.CONTENT_LENGTH);
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15204m
    public final void close() {
        HttpURLConnection httpURLConnection = this.bam;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException unused) {
                C14994c.m68249e("HttpUrlSource", "Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue.");
            } catch (IllegalArgumentException e) {
                e = e;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e2) {
                e = e2;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15204m
    public final int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.ban;
        if (inputStream == null) {
            throw new ProxyCacheException("Error reading data from " + this.bal.url + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, 1024);
        } catch (InterruptedIOException e) {
            throw new InterruptedProxyCacheException("Reading source " + this.bal.url + " is interrupted", e);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error reading data from " + this.bal.url, e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.net.URLConnection] */
    /* JADX INFO: renamed from: Pe */
    private void m69398Pe() throws Throwable {
        HttpURLConnection httpURLConnectionM69403e;
        C14994c.m68247d("HttpUrlSource", "Read content info from " + this.bal.url);
        ?? r0 = 10000;
        InputStream inputStream = null;
        try {
            try {
                httpURLConnectionM69403e = m69403e(0L, 10000);
                try {
                    long jM69402d = m69402d(httpURLConnectionM69403e);
                    String contentType = httpURLConnectionM69403e.getContentType();
                    inputStream = httpURLConnectionM69403e.getInputStream();
                    C15205n c15205n = new C15205n(this.bal.url, jM69402d, contentType);
                    this.bal = c15205n;
                    this.aZN.mo69357a(c15205n.url, c15205n);
                    C14994c.m68247d("HttpUrlSource", "Source info fetched: " + this.bal);
                    r0 = httpURLConnectionM69403e;
                } catch (IOException unused) {
                    C14994c.m68249e("HttpUrlSource", "Error fetching info from " + this.bal.url);
                    r0 = httpURLConnectionM69403e;
                }
            } catch (Throwable th) {
                th = th;
                C15320b.closeQuietly(inputStream);
                C15320b.closeQuietly((URLConnection) r0);
                throw th;
            }
        } catch (IOException unused2) {
            httpURLConnectionM69403e = null;
        } catch (Throwable th2) {
            th = th2;
            r0 = 0;
            C15320b.closeQuietly(inputStream);
            C15320b.closeQuietly((URLConnection) r0);
            throw th;
        }
        C15320b.closeQuietly(inputStream);
        C15320b.closeQuietly((URLConnection) r0);
    }

    /* JADX INFO: renamed from: e */
    private HttpURLConnection m69403e(long j, int i) throws IOException, ProxyCacheException {
        String str;
        HttpURLConnection httpURLConnection;
        boolean z;
        String headerField = this.bal.url;
        int i2 = 0;
        do {
            StringBuilder sb = new StringBuilder("Open connection ");
            if (j > 0) {
                str = " with offset " + j;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(headerField);
            C14994c.m68247d("HttpUrlSource", sb.toString());
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            C15102r.wrapHttpURLConnection(httpURLConnection);
            m69401a(httpURLConnection, headerField);
            if (j > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-");
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            C15100p.m68672b(httpURLConnection);
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                headerField = httpURLConnection.getHeaderField("Location");
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    private void m69401a(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.aZO.mo69347Pn().entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.kwad.sdk.core.videocache.AbstractC15207p
    /* JADX INFO: renamed from: Pf */
    public final synchronized String mo69404Pf() {
        try {
            if (TextUtils.isEmpty(this.bal.baC)) {
                m69399Pg();
            }
            if (TextUtils.isEmpty(this.bal.baC)) {
                m69398Pe();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.bal.baC;
    }

    @Override // com.kwad.sdk.core.videocache.AbstractC15207p
    public final String getUrl() {
        return this.bal.url;
    }

    /* JADX INFO: renamed from: Pg */
    private void m69399Pg() {
        C15205n c15205nMo69358fG;
        InterfaceC15194c interfaceC15194c = this.aZN;
        if (interfaceC15194c == null || !(interfaceC15194c instanceof C15193b) || (c15205nMo69358fG = interfaceC15194c.mo69358fG(getUrl())) == null || TextUtils.isEmpty(c15205nMo69358fG.baC) || c15205nMo69358fG.baB == -2147483648L) {
            return;
        }
        this.bal = c15205nMo69358fG;
    }

    @Override // com.kwad.sdk.core.videocache.AbstractC15207p
    public final String toString() {
        return "HttpUrlSource{sourceInfo='" + this.bal + C3781i.f5608d;
    }
}
