package p007cj.mobile;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.Objects;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class _ed implements _nd {

    /* JADX INFO: renamed from: _a */
    public final _nf f834_a;

    /* JADX INFO: renamed from: _b */
    public final _e2 f835_b;

    /* JADX INFO: renamed from: _c */
    public _ne f836_c;

    /* JADX INFO: renamed from: _d */
    public HttpURLConnection f837_d;

    /* JADX INFO: renamed from: _e */
    public BufferedInputStream f838_e;

    public _ed(_ed _edVar) {
        this.f836_c = _edVar.f836_c;
        this.f834_a = _edVar.f834_a;
        this.f835_b = _edVar.f835_b;
    }

    public _ed(String str, _nf _nfVar, _e2 _e2Var) {
        this.f834_a = (_nf) _hx.m760_a(_nfVar);
        this.f835_b = (_e2) _hx.m760_a(_e2Var);
        _ne _neVarMo484_a = _nfVar.mo484_a(str);
        this.f836_c = _neVarMo484_a == null ? new _ne(str, _i1.m772_b(str), -2147483648L) : _neVarMo484_a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m607_a() throws Throwable {
        HttpURLConnection httpURLConnectionM606_a;
        String str = this.f836_c.f2101_a;
        InputStream inputStream = null;
        try {
            httpURLConnectionM606_a = m606_a(0L, 10000);
            try {
                try {
                    String headerField = httpURLConnectionM606_a.getHeaderField(Constants.Protocol.CONTENT_LENGTH);
                    long j = headerField == null ? -1L : Long.parseLong(headerField);
                    String contentType = httpURLConnectionM606_a.getContentType();
                    inputStream = httpURLConnectionM606_a.getInputStream();
                    String str2 = this.f836_c.f2101_a;
                    _ne _neVar = new _ne(str2, contentType, j);
                    this.f836_c = _neVar;
                    this.f834_a.mo485_a(str2, _neVar);
                    Objects.toString(this.f836_c);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException unused2) {
                    String str3 = this.f836_c.f2101_a;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (httpURLConnectionM606_a == null) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                if (httpURLConnectionM606_a != null) {
                    throw th;
                }
                httpURLConnectionM606_a.disconnect();
                throw th;
            }
        } catch (IOException unused5) {
            httpURLConnectionM606_a = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionM606_a = null;
            if (inputStream != null) {
            }
            if (httpURLConnectionM606_a != null) {
            }
        }
        httpURLConnectionM606_a.disconnect();
    }

    @Override // p007cj.mobile._nd
    public final void close() {
        HttpURLConnection httpURLConnection = this.f837_d;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException unused) {
            } catch (IllegalArgumentException e) {
                e = e;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            } catch (NullPointerException e2) {
                e = e2;
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    @Override // p007cj.mobile._nd
    public final synchronized long length() {
        try {
            if (this.f836_c.f2102_b == -2147483648L) {
                m607_a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f836_c.f2102_b;
    }

    @Override // p007cj.mobile._nd
    public final int read(byte[] bArr) throws _i0 {
        BufferedInputStream bufferedInputStream = this.f838_e;
        if (bufferedInputStream == null) {
            StringBuilder sbM779_a = _ib.m779_a("Error reading data from ");
            sbM779_a.append(this.f836_c.f2101_a);
            sbM779_a.append(": connection is absent!");
            throw new _i0(sbM779_a.toString());
        }
        try {
            return bufferedInputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            StringBuilder sbM779_a2 = _ib.m779_a("Reading source ");
            sbM779_a2.append(this.f836_c.f2101_a);
            sbM779_a2.append(" is interrupted");
            throw new _fh(sbM779_a2.toString(), e);
        } catch (IOException e2) {
            StringBuilder sbM779_a3 = _ib.m779_a("Error reading data from ");
            sbM779_a3.append(this.f836_c.f2101_a);
            throw new _i0(sbM779_a3.toString(), e2);
        }
    }

    public final String toString() {
        StringBuilder sbM779_a = _ib.m779_a("HttpUrlSource{sourceInfo='");
        sbM779_a.append(this.f836_c);
        sbM779_a.append(C3781i.f5608d);
        return sbM779_a.toString();
    }

    @Override // p007cj.mobile._nd
    /* JADX INFO: renamed from: _a */
    public final void mo608_a(long j) throws _i0 {
        try {
            HttpURLConnection httpURLConnectionM606_a = m606_a(j, -1);
            this.f837_d = httpURLConnectionM606_a;
            String contentType = httpURLConnectionM606_a.getContentType();
            this.f838_e = new BufferedInputStream(this.f837_d.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.f837_d;
            int responseCode = httpURLConnection.getResponseCode();
            String headerField = httpURLConnection.getHeaderField(Constants.Protocol.CONTENT_LENGTH);
            long j2 = headerField == null ? -1L : Long.parseLong(headerField);
            if (responseCode != 200) {
                j2 = responseCode == 206 ? j2 + j : this.f836_c.f2102_b;
            }
            String str = this.f836_c.f2101_a;
            _ne _neVar = new _ne(str, contentType, j2);
            this.f836_c = _neVar;
            this.f834_a.mo485_a(str, _neVar);
        } catch (IOException e) {
            StringBuilder sbM779_a = _ib.m779_a("Error opening connection for ");
            sbM779_a.append(this.f836_c.f2101_a);
            sbM779_a.append(" with offset ");
            sbM779_a.append(j);
            throw new _i0(sbM779_a.toString(), e);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final HttpURLConnection m606_a(long j, int i) throws _i0, IOException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String headerField = this.f836_c.f2101_a;
        int i2 = 0;
        do {
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            for (Map.Entry entry : this.f835_b.mo559_a().entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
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
                throw new _i0("Too many redirects: " + i2);
            }
        } while (z);
        return httpURLConnection;
    }
}
