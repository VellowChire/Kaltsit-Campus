package com.kwad.sdk.core.videocache;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.kwad.sdk.core.network.p1121a.C15075d;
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
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import mtopsdk.network.util.Constants;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C15201j extends AbstractC15207p {
    private final InterfaceC15194c aZN;
    private final InterfaceC15188b aZO;
    private C15205n bal;
    private InputStream ban;
    private OkHttpClient bas = new OkHttpClient();

    public C15201j(String str, InterfaceC15194c interfaceC15194c, InterfaceC15188b interfaceC15188b) {
        this.aZN = (InterfaceC15194c) C15571az.checkNotNull(interfaceC15194c);
        this.aZO = (InterfaceC15188b) C15571az.checkNotNull(interfaceC15188b);
        C15205n c15205nMo69358fG = interfaceC15194c.mo69358fG(str);
        this.bal = c15205nMo69358fG == null ? new C15205n(str, -2147483648L, C15203l.m69423fE(str)) : c15205nMo69358fG;
    }

    public C15201j(C15201j c15201j) {
        this.bal = c15201j.bal;
        this.aZN = c15201j.aZN;
        this.aZO = c15201j.aZO;
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15204m
    public final synchronized long length() {
        try {
            if (this.bal.baB == -2147483648L) {
                m69407Pg();
            }
            if (this.bal.baB == -2147483648L) {
                m69406Pe();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.bal.baB;
    }

    /* JADX INFO: renamed from: Pg */
    private void m69407Pg() {
        C15205n c15205nMo69358fG;
        InterfaceC15194c interfaceC15194c = this.aZN;
        if (interfaceC15194c == null || !(interfaceC15194c instanceof C15193b) || (c15205nMo69358fG = interfaceC15194c.mo69358fG(getUrl())) == null || TextUtils.isEmpty(c15205nMo69358fG.baC) || c15205nMo69358fG.baB == -2147483648L) {
            return;
        }
        this.bal = c15205nMo69358fG;
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15204m
    /* JADX INFO: renamed from: aP */
    public final void mo69405aP(long j) throws ProxyCacheException {
        try {
            Response responseM69411f = m69411f(j, -1);
            String string = responseM69411f.body().contentType().toString();
            long jM69408a = m69408a(responseM69411f, j);
            this.ban = new BufferedInputStream(responseM69411f.body().byteStream(), 1024);
            C15205n c15205n = new C15205n(this.bal.url, jM69408a, string);
            this.bal = c15205n;
            this.aZN.mo69357a(c15205n.url, c15205n);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + getUrl() + " with offset " + j, e);
        }
    }

    /* JADX INFO: renamed from: a */
    private long m69408a(Response response, long j) {
        int iCode = response.code();
        long jContentLength = response.body().contentLength();
        return iCode == 200 ? jContentLength : iCode == 206 ? jContentLength + j : this.bal.baB;
    }

    @Override // com.kwad.sdk.core.videocache.InterfaceC15204m
    public final void close() {
        C15320b.closeQuietly(this.ban);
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

    /* JADX INFO: renamed from: Pe */
    private void m69406Pe() {
        Response responseM69410eP = null;
        try {
            try {
                responseM69410eP = m69410eP(10000);
            } catch (IOException unused) {
                C14994c.m68249e("HttpUrlSource", "Error fetching info from " + this.bal.url);
                if (0 == 0 || responseM69410eP.body() == null) {
                    return;
                }
            }
            if (responseM69410eP == null || !responseM69410eP.isSuccessful()) {
                throw new ProxyCacheException("Fail to fetchContentInfo: " + getUrl());
            }
            C15205n c15205n = new C15205n(this.bal.url, m69409c(responseM69410eP), responseM69410eP.header("Content-Type"));
            this.bal = c15205n;
            this.aZN.mo69357a(c15205n.url, c15205n);
            C14994c.m68247d("HttpUrlSource", "Source info fetched: " + this.bal);
            if (responseM69410eP.body() == null) {
                return;
            }
            C15320b.closeQuietly(responseM69410eP.body());
        } catch (Throwable th) {
            if (0 != 0 && responseM69410eP.body() != null) {
                C15320b.closeQuietly(responseM69410eP.body());
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private static long m69409c(Response response) {
        String strHeader = response.header(Constants.Protocol.CONTENT_LENGTH);
        if (strHeader == null) {
            return -1L;
        }
        return Long.parseLong(strHeader);
    }

    /* JADX INFO: renamed from: f */
    private Response m69411f(long j, int i) throws IOException, ProxyCacheException {
        Response responseExecute;
        OkHttpClient.Builder builderNewBuilder = this.bas.newBuilder();
        builderNewBuilder.connectionSpecs(Arrays.asList(ConnectionSpec.MODERN_TLS, ConnectionSpec.COMPATIBLE_TLS, ConnectionSpec.CLEARTEXT));
        try {
            builderNewBuilder.dns(new C15075d());
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
        this.bas = builderNewBuilder.build();
        String url = getUrl();
        int i2 = 0;
        boolean zIsRedirect = false;
        do {
            Request.Builder builder = new Request.Builder();
            builder.get();
            builder.url(url);
            if (j > 0) {
                builder.addHeader("Range", "bytes=" + j + "-");
            }
            responseExecute = this.bas.newCall(builder.build()).execute();
            if (responseExecute.isRedirect()) {
                url = responseExecute.header("Location");
                zIsRedirect = responseExecute.isRedirect();
                i2++;
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (zIsRedirect);
        return responseExecute;
    }

    /* JADX INFO: renamed from: eP */
    private Response m69410eP(int i) throws IOException, ProxyCacheException {
        Response responseExecute;
        OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builderNewBuilder.connectTimeout(10000L, timeUnit);
        builderNewBuilder.readTimeout(10000L, timeUnit);
        builderNewBuilder.writeTimeout(10000L, timeUnit);
        builderNewBuilder.connectionSpecs(Arrays.asList(ConnectionSpec.MODERN_TLS, ConnectionSpec.COMPATIBLE_TLS, ConnectionSpec.CLEARTEXT));
        try {
            builderNewBuilder.dns(new C15075d());
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
        this.bas = builderNewBuilder.build();
        String url = getUrl();
        int i2 = 0;
        boolean zIsRedirect = false;
        do {
            Request.Builder builder = new Request.Builder();
            builder.head();
            builder.url(url);
            responseExecute = this.bas.newCall(builder.build()).execute();
            if (responseExecute.isRedirect()) {
                url = responseExecute.header("Location");
                zIsRedirect = responseExecute.isRedirect();
                i2++;
            }
            if (i2 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i2);
            }
        } while (zIsRedirect);
        return responseExecute;
    }

    @Override // com.kwad.sdk.core.videocache.AbstractC15207p
    /* JADX INFO: renamed from: Pf */
    public final synchronized String mo69404Pf() {
        try {
            if (TextUtils.isEmpty(this.bal.baC)) {
                m69407Pg();
            }
            if (TextUtils.isEmpty(this.bal.baC)) {
                m69406Pe();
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

    @Override // com.kwad.sdk.core.videocache.AbstractC15207p
    public final String toString() {
        return "HttpUrlSource{sourceInfo='" + this.bal + C3781i.f5608d;
    }
}
