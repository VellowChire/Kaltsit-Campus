package com.octopus.p1218ad.internal.p1261d;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1261d.p1263b.C17266d;
import com.octopus.p1218ad.internal.p1261d.p1263b.InterfaceC17265c;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.j */
/* JADX INFO: compiled from: HttpUrlSource.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17274j implements InterfaceC17282r {

    /* JADX INFO: renamed from: a */
    private final InterfaceC17265c f63861a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC17270f f63862b;

    /* JADX INFO: renamed from: c */
    private C17283s f63863c;

    /* JADX INFO: renamed from: d */
    private HttpURLConnection f63864d;

    /* JADX INFO: renamed from: e */
    private InputStream f63865e;

    public C17274j(String str) {
        this(str, C17266d.m75227a());
    }

    public C17274j(String str, InterfaceC17265c interfaceC17265c) {
        this(str, interfaceC17265c, new C17268d());
    }

    public C17274j(String str, InterfaceC17265c interfaceC17265c, InterfaceC17270f interfaceC17270f) {
        this.f63861a = (InterfaceC17265c) C17278n.m75292a(interfaceC17265c);
        this.f63862b = (InterfaceC17270f) C17278n.m75292a(interfaceC17270f);
        C17283s c17283sMo75225a = interfaceC17265c.mo75225a(str);
        this.f63863c = c17283sMo75225a == null ? new C17283s(str, -2147483648L, C17281q.m75311a(str)) : c17283sMo75225a;
    }

    public C17274j(C17274j c17274j) {
        this.f63863c = c17274j.f63863c;
        this.f63861a = c17274j.f63861a;
        this.f63862b = c17274j.f63862b;
    }

    @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17282r
    /* JADX INFO: renamed from: a */
    public synchronized long mo75278a() throws C17280p {
        try {
            if (this.f63863c.f63884b == -2147483648L) {
                m75276e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f63863c.f63884b;
    }

    @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17282r
    /* JADX INFO: renamed from: a */
    public void mo75279a(long j) throws C17280p {
        try {
            HttpURLConnection httpURLConnectionM75274a = m75274a(j, -1);
            this.f63864d = httpURLConnectionM75274a;
            String contentType = httpURLConnectionM75274a.getContentType();
            this.f63865e = new BufferedInputStream(this.f63864d.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f63864d;
            C17283s c17283s = new C17283s(this.f63863c.f63883a, m75273a(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.f63863c = c17283s;
            this.f63861a.mo75226a(c17283s.f63883a, c17283s);
        } catch (Exception e) {
            throw new C17280p("Error opening connection for " + this.f63863c.f63883a + " with offset " + j, e);
        }
    }

    /* JADX INFO: renamed from: a */
    private long m75273a(HttpURLConnection httpURLConnection, long j, int i) throws IOException {
        long jM75272a = m75272a(httpURLConnection);
        return i == 200 ? jM75272a : i == 206 ? jM75272a + j : this.f63863c.f63884b;
    }

    /* JADX INFO: renamed from: a */
    private long m75272a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField(Constants.Protocol.CONTENT_LENGTH);
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17282r
    /* JADX INFO: renamed from: b */
    public void mo75280b() throws C17280p {
        HttpURLConnection httpURLConnection = this.f63864d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e) {
                C17238f.m75102e(C17238f.f63749r, "Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(" + e.getMessage());
            } catch (IllegalArgumentException | NullPointerException unused) {
            }
        }
    }

    @Override // com.octopus.p1218ad.internal.p1261d.InterfaceC17282r
    /* JADX INFO: renamed from: a */
    public int mo75277a(byte[] bArr) throws C17280p {
        InputStream inputStream = this.f63865e;
        if (inputStream == null) {
            throw new C17280p("Error reading data from " + this.f63863c.f63883a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new C17276l("Reading source " + this.f63863c.f63883a + " is interrupted", e);
        } catch (Exception e2) {
            throw new C17280p("Error reading data from " + this.f63863c.f63883a, e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m75276e() throws Throwable {
        HttpURLConnection httpURLConnectionM75274a;
        C17238f.m75098b(C17238f.f63749r, "Read content info from " + this.f63863c.f63883a);
        ?? r0 = 0;
        InputStream inputStream = null;
        try {
            try {
                httpURLConnectionM75274a = m75274a(0L, 10000);
                try {
                    long jM75272a = m75272a(httpURLConnectionM75274a);
                    String contentType = httpURLConnectionM75274a.getContentType();
                    inputStream = httpURLConnectionM75274a.getInputStream();
                    C17283s c17283s = new C17283s(this.f63863c.f63883a, jM75272a, contentType);
                    this.f63863c = c17283s;
                    this.f63861a.mo75226a(c17283s.f63883a, c17283s);
                    C17238f.m75098b(C17238f.f63749r, "Source info fetched: " + this.f63863c);
                    C17281q.m75313a(inputStream);
                    r0 = httpURLConnectionM75274a;
                } catch (Exception e) {
                    e = e;
                    C17238f.m75102e(C17238f.f63749r, "Error fetching info from " + this.f63863c.f63883a + e.getMessage());
                    C17281q.m75313a(inputStream);
                    r0 = httpURLConnectionM75274a;
                    if (httpURLConnectionM75274a == null) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                C17281q.m75313a(inputStream);
                if (r0 != 0) {
                    r0.disconnect();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnectionM75274a = null;
        } catch (Throwable th2) {
            th = th2;
            r0 = 0;
            C17281q.m75313a(inputStream);
            if (r0 != 0) {
            }
            throw th;
        }
        r0.disconnect();
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m75274a(long j, int i) throws IOException, C17280p {
        String str;
        HttpURLConnection httpURLConnection;
        boolean z;
        String headerField = this.f63863c.f63883a;
        int i2 = 0;
        do {
            String str2 = C17238f.f63749r;
            StringBuilder sb = new StringBuilder();
            sb.append("Open connection ");
            if (j > 0) {
                str = " with offset " + j;
            } else {
                str = "";
            }
            sb.append(str);
            sb.append(" to ");
            sb.append(headerField);
            C17238f.m75098b(str2, sb.toString());
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            m75275a(httpURLConnection, headerField);
            if (j > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + j + "-");
            }
            if (i > 0) {
                httpURLConnection.setConnectTimeout(i);
                httpURLConnection.setReadTimeout(i);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                headerField = httpURLConnection.getHeaderField("Location");
                i2++;
                httpURLConnection.disconnect();
            }
            if (i2 > 5) {
                throw new C17280p("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    private void m75275a(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.f63862b.mo75230a(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized String m75281c() throws C17280p {
        try {
            if (TextUtils.isEmpty(this.f63863c.f63885c)) {
                m75276e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f63863c.f63885c;
    }

    /* JADX INFO: renamed from: d */
    public String m75282d() {
        return this.f63863c.f63883a;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f63863c + C3781i.f5608d;
    }
}
