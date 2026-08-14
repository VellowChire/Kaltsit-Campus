package com.smartdigimkt.p1414u0;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.smartdigimkt.u0.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C18989o implements InterfaceC18983i {

    /* JADX INFO: renamed from: n */
    public static final Pattern f70110n = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* JADX INFO: renamed from: o */
    public static final AtomicReference f70111o = new AtomicReference();

    /* JADX INFO: renamed from: a */
    public final boolean f70112a;

    /* JADX INFO: renamed from: b */
    public final int f70113b;

    /* JADX INFO: renamed from: c */
    public final int f70114c;

    /* JADX INFO: renamed from: d */
    public final String f70115d;

    /* JADX INFO: renamed from: e */
    public final C18995u f70116e;

    /* JADX INFO: renamed from: f */
    public final C18995u f70117f;

    /* JADX INFO: renamed from: g */
    public HttpURLConnection f70118g;

    /* JADX INFO: renamed from: h */
    public InputStream f70119h;

    /* JADX INFO: renamed from: i */
    public boolean f70120i;

    /* JADX INFO: renamed from: j */
    public long f70121j;

    /* JADX INFO: renamed from: k */
    public long f70122k;

    /* JADX INFO: renamed from: l */
    public long f70123l;

    /* JADX INFO: renamed from: m */
    public long f70124m;

    public C18989o(String str, int i, int i2, boolean z, C18995u c18995u) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f70115d = str;
        this.f70117f = new C18995u();
        this.f70113b = i;
        this.f70114c = i2;
        this.f70112a = z;
        this.f70116e = c18995u;
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final Uri mo77892a() {
        HttpURLConnection httpURLConnection = this.f70118g;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* JADX INFO: renamed from: b */
    public final HttpURLConnection m77899b(C18985k c18985k) throws IOException {
        URL url = new URL(c18985k.f70090a.toString());
        long j = c18985k.f70092c;
        if (!this.f70112a) {
            return m77898a(url, null, j, -1L, false, true);
        }
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i > 20) {
                throw new NoRouteToHostException("Too many redirects: " + i2);
            }
            HttpURLConnection httpURLConnectionM77898a = m77898a(url, null, j, -1L, false, false);
            int responseCode = httpURLConnectionM77898a.getResponseCode();
            if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                return httpURLConnectionM77898a;
            }
            String headerField = httpURLConnectionM77898a.getHeaderField("Location");
            httpURLConnectionM77898a.disconnect();
            if (headerField == null) {
                throw new ProtocolException("Null location redirect");
            }
            URL url2 = new URL(url, headerField);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new ProtocolException("Unsupported protocol redirect: " + protocol);
            }
            url = url2;
            i = i2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m77901c() throws IOException {
        if (this.f70123l == this.f70121j) {
            return;
        }
        byte[] bArr = (byte[]) f70111o.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[4096];
        }
        while (true) {
            long j = this.f70123l;
            long j2 = this.f70121j;
            if (j == j2) {
                f70111o.set(bArr);
                return;
            }
            int i = this.f70119h.read(bArr, 0, (int) Math.min(j2 - j, bArr.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (i == -1) {
                throw new EOFException();
            }
            this.f70123l += (long) i;
        }
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    public final void close() {
        try {
            if (this.f70119h != null) {
                HttpURLConnection httpURLConnection = this.f70118g;
                long j = this.f70122k;
                if (j != -1) {
                    j -= this.f70124m;
                }
                m77897a(httpURLConnection, j);
                try {
                    this.f70119h.close();
                } catch (IOException e) {
                    throw new C18993s(e);
                }
            }
        } finally {
            this.f70119h = null;
            m77900b();
            if (this.f70120i) {
                this.f70120i = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo77891a(C18985k c18985k) throws C18993s {
        long j;
        long jMax;
        this.f70124m = 0L;
        this.f70123l = 0L;
        try {
            HttpURLConnection httpURLConnectionM77899b = m77899b(c18985k);
            this.f70118g = httpURLConnectionM77899b;
            try {
                int responseCode = httpURLConnectionM77899b.getResponseCode();
                if (responseCode < 200 || responseCode > 299) {
                    this.f70118g.getHeaderFields();
                    m77900b();
                    C18994t c18994t = new C18994t(responseCode);
                    if (responseCode != 416) {
                        throw c18994t;
                    }
                    c18994t.initCause(new C18984j());
                    throw c18994t;
                }
                this.f70118g.getContentType();
                if (responseCode == 200) {
                    j = c18985k.f70092c;
                    if (j == 0) {
                        j = 0;
                    }
                }
                this.f70121j = j;
                HttpURLConnection httpURLConnection = this.f70118g;
                String headerField = httpURLConnection.getHeaderField(Constants.Protocol.CONTENT_LENGTH);
                if (TextUtils.isEmpty(headerField)) {
                    jMax = -1;
                } else {
                    try {
                        jMax = Long.parseLong(headerField);
                    } catch (NumberFormatException unused) {
                        Log.e("DefaultHttpDataSource", "Unexpected Content-Length [" + headerField + "]");
                        jMax = -1;
                    }
                }
                String headerField2 = httpURLConnection.getHeaderField("Content-Range");
                if (!TextUtils.isEmpty(headerField2)) {
                    Matcher matcher = f70110n.matcher(headerField2);
                    if (matcher.find()) {
                        try {
                            long j2 = (Long.parseLong(matcher.group(2)) - Long.parseLong(matcher.group(1))) + 1;
                            if (jMax < 0) {
                                jMax = j2;
                            } else if (jMax != j2) {
                                Log.w("DefaultHttpDataSource", "Inconsistent headers [" + headerField + "] [" + headerField2 + "]");
                                jMax = Math.max(jMax, j2);
                            }
                        } catch (NumberFormatException unused2) {
                            Log.e("DefaultHttpDataSource", "Unexpected Content-Range [" + headerField2 + "]");
                        }
                    }
                }
                this.f70122k = jMax != -1 ? jMax - this.f70121j : -1L;
                try {
                    this.f70119h = this.f70118g.getInputStream();
                    this.f70120i = true;
                    return this.f70122k;
                } catch (IOException e) {
                    m77900b();
                    throw new C18993s(e);
                }
            } catch (IOException e2) {
                m77900b();
                throw new C18993s("Unable to connect to " + c18985k.f70090a.toString(), e2);
            }
        } catch (IOException e3) {
            throw new C18993s("Unable to connect to " + c18985k.f70090a.toString(), e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77900b() {
        HttpURLConnection httpURLConnection = this.f70118g;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f70118g = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b A[Catch: IOException -> 0x0021, TryCatch #0 {IOException -> 0x0021, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x0010, B:10:0x001a, B:13:0x0023, B:15:0x002b, B:18:0x0033, B:19:0x0038, B:20:0x0039), top: B:24:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039 A[Catch: IOException -> 0x0021, TRY_LEAVE, TryCatch #0 {IOException -> 0x0021, blocks: (B:2:0x0000, B:5:0x0007, B:7:0x0010, B:10:0x001a, B:13:0x0023, B:15:0x002b, B:18:0x0033, B:19:0x0038, B:20:0x0039), top: B:24:0x0000 }] */
    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo77890a(byte[] bArr, int i, int i2) throws C18993s {
        int i3;
        try {
            m77901c();
            if (i2 == 0) {
                return 0;
            }
            long j = this.f70122k;
            if (j != -1) {
                long j2 = j - this.f70124m;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    i3 = this.f70119h.read(bArr, i, i2);
                    if (i3 == -1) {
                        this.f70124m += (long) i3;
                        return i3;
                    }
                    if (this.f70122k != -1) {
                        throw new EOFException();
                    }
                }
            } else {
                i3 = this.f70119h.read(bArr, i, i2);
                if (i3 == -1) {
                }
            }
            return -1;
        } catch (IOException e) {
            throw new C18993s(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final HttpURLConnection m77898a(URL url, byte[] bArr, long j, long j2, boolean z, boolean z2) throws IOException {
        Map map;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f70113b);
        httpURLConnection.setReadTimeout(this.f70114c);
        C18995u c18995u = this.f70116e;
        if (c18995u != null) {
            synchronized (c18995u) {
                try {
                    if (c18995u.f70134b == null) {
                        c18995u.f70134b = Collections.unmodifiableMap(new HashMap(c18995u.f70133a));
                    }
                    map = c18995u.f70134b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        for (Map.Entry entry2 : this.f70117f.m77902a().entrySet()) {
            httpURLConnection.setRequestProperty((String) entry2.getKey(), (String) entry2.getValue());
        }
        if (j != 0 || j2 != -1) {
            String str = "bytes=" + j + "-";
            if (j2 != -1) {
                str = str + ((j + j2) - 1);
            }
            httpURLConnection.setRequestProperty("Range", str);
        }
        httpURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, this.f70115d);
        if (!z) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        }
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        if (bArr != null) {
            httpURLConnection.setRequestMethod("POST");
            if (bArr.length == 0) {
                httpURLConnection.connect();
            } else {
                httpURLConnection.setFixedLengthStreamingMode(bArr.length);
                httpURLConnection.connect();
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.close();
            }
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    public static void m77897a(HttpURLConnection httpURLConnection, long j) {
        int i = AbstractC19100t.f70365a;
        if (i == 19 || i == 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j <= 2048) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    Method declaredMethod = inputStream.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", null);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(inputStream, null);
                }
            } catch (Exception unused) {
            }
        }
    }
}
