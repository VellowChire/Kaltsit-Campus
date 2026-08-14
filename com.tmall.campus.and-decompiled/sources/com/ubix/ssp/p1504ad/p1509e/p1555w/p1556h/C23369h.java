package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h;

import android.net.TrafficStats;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1558t.C23388a;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1558t.InterfaceC23389b;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1559u.C23393d;
import com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.p1559u.InterfaceC23392c;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.h */
/* JADX INFO: loaded from: classes7.dex */
public class C23369h implements InterfaceC23377p {

    /* JADX INFO: renamed from: a */
    private final InterfaceC23392c f73224a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC23389b f73225b;

    /* JADX INFO: renamed from: c */
    private C23378q f73226c;

    /* JADX INFO: renamed from: d */
    private HttpURLConnection f73227d;

    /* JADX INFO: renamed from: e */
    private InputStream f73228e;

    public C23369h(C23369h c23369h) {
        this.f73226c = c23369h.f73226c;
        this.f73224a = c23369h.f73224a;
        this.f73225b = c23369h.f73225b;
    }

    public C23369h(String str) {
        this(str, C23393d.m80507a());
    }

    public C23369h(String str, InterfaceC23392c interfaceC23392c) {
        this(str, interfaceC23392c, new C23388a());
    }

    public C23369h(String str, InterfaceC23392c interfaceC23392c, InterfaceC23389b interfaceC23389b) {
        this.f73224a = (InterfaceC23392c) C23373l.m80458a(interfaceC23392c);
        this.f73225b = (InterfaceC23389b) C23373l.m80458a(interfaceC23389b);
        C23378q c23378qMo80505a = interfaceC23392c.mo80505a(str);
        this.f73226c = c23378qMo80505a == null ? new C23378q(str, -2147483648L, C23376o.m80483d(str)) : c23378qMo80505a;
    }

    /* JADX INFO: renamed from: a */
    private long m80439a(HttpURLConnection httpURLConnection) {
        String headerField = httpURLConnection.getHeaderField(Constants.Protocol.CONTENT_LENGTH);
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    /* JADX INFO: renamed from: a */
    private long m80440a(HttpURLConnection httpURLConnection, long j, int i) {
        long jM80439a = m80439a(httpURLConnection);
        return i == 200 ? jM80439a : i == 206 ? jM80439a + j : this.f73226c.f73248b;
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m80441a(long j, int i) throws IOException, C23375n {
        HttpURLConnection httpURLConnection;
        boolean z;
        String headerField = this.f73226c.f73247a;
        if (TrafficStats.getThreadStatsTag() == -1) {
            TrafficStats.setThreadStatsTag(1);
        }
        int i2 = 0;
        do {
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            m80442a(httpURLConnection, headerField);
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
                throw new C23375n("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    private void m80442a(HttpURLConnection httpURLConnection, String str) {
        for (Map.Entry<String, String> entry : this.f73225b.mo80502a(str).entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m80443b() throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        HttpURLConnection httpURLConnection = null;
        inputStream = null;
        InputStream inputStream3 = null;
        HttpURLConnection httpURLConnection2 = null;
        try {
            HttpURLConnection httpURLConnectionM80441a = m80441a(0L, 10000);
            try {
                long jM80439a = m80439a(httpURLConnectionM80441a);
                String contentType = httpURLConnectionM80441a.getContentType();
                inputStream3 = httpURLConnectionM80441a.getInputStream();
                C23378q c23378q = new C23378q(this.f73226c.f73247a, jM80439a, contentType);
                this.f73226c = c23378q;
                this.f73224a.mo80506a(c23378q.f73247a, c23378q);
                C23376o.m80479a(inputStream3);
                httpURLConnectionM80441a.disconnect();
            } catch (IOException unused) {
                InputStream inputStream4 = inputStream3;
                httpURLConnection2 = httpURLConnectionM80441a;
                inputStream2 = inputStream4;
                C23376o.m80479a(inputStream2);
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
            } catch (Throwable th) {
                th = th;
                InputStream inputStream5 = inputStream3;
                httpURLConnection = httpURLConnectionM80441a;
                inputStream = inputStream5;
                C23376o.m80479a(inputStream);
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (IOException unused2) {
            inputStream2 = null;
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23377p
    /* JADX INFO: renamed from: a */
    public int mo80444a(byte[] bArr) throws C23375n {
        InputStream inputStream = this.f73228e;
        if (inputStream == null) {
            throw new C23375n("Error reading data from " + this.f73226c.f73247a + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new C23371j("Reading source " + this.f73226c.f73247a + " is interrupted", e);
        } catch (IOException e2) {
            throw new C23375n("Error reading data from " + this.f73226c.f73247a, e2);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23377p
    /* JADX INFO: renamed from: a */
    public synchronized long mo80445a() {
        try {
            if (this.f73226c.f73248b == -2147483648L) {
                m80443b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f73226c.f73248b;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23377p
    /* JADX INFO: renamed from: a */
    public void mo80446a(long j) throws C23375n {
        try {
            HttpURLConnection httpURLConnectionM80441a = m80441a(j, -1);
            this.f73227d = httpURLConnectionM80441a;
            String contentType = httpURLConnectionM80441a.getContentType();
            this.f73228e = new BufferedInputStream(this.f73227d.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f73227d;
            C23378q c23378q = new C23378q(this.f73226c.f73247a, m80440a(httpURLConnection, j, httpURLConnection.getResponseCode()), contentType);
            this.f73226c = c23378q;
            this.f73224a.mo80506a(c23378q.f73247a, c23378q);
        } catch (IOException e) {
            throw new C23375n("Error opening connection for " + this.f73226c.f73247a + " with offset " + j, e);
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized String m80447c() {
        try {
            if (TextUtils.isEmpty(this.f73226c.f73249c)) {
                m80443b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f73226c.f73249c;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h.InterfaceC23377p
    public void close() {
        HttpURLConnection httpURLConnection = this.f73227d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException unused) {
            } catch (IllegalArgumentException e) {
                e = e;
                throw new RuntimeException("Wait... ", e);
            } catch (NullPointerException e2) {
                e = e2;
                throw new RuntimeException("Wait... ", e);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public String m80448d() {
        return this.f73226c.f73247a;
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.f73226c + C3781i.f5608d;
    }
}
