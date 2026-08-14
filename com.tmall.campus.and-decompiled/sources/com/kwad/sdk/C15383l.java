package com.kwad.sdk;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.kwad.framework.filedownloader.p1063a.InterfaceC14255b;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.p1156j.C15372a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15532j;
import com.kwad.sdk.utils.C15637y;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;

/* JADX INFO: renamed from: com.kwad.sdk.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C15383l implements InterfaceC14255b {
    private final OkHttpClient aGi;
    private final Request.Builder aGj;
    private Request aGk;
    private Response aGl;

    public /* synthetic */ C15383l(String str, OkHttpClient okHttpClient, byte b) {
        this(str, okHttpClient);
    }

    private C15383l(Request.Builder builder, OkHttpClient okHttpClient) {
        this.aGj = builder;
        this.aGi = okHttpClient;
    }

    private C15383l(String str, OkHttpClient okHttpClient) {
        this(new Request.Builder().url(str), okHttpClient);
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    public final void addHeader(String str, String str2) {
        this.aGj.addHeader(str, str2);
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    public final InputStream getInputStream() {
        Response response = this.aGl;
        if (response == null) {
            throw new IllegalStateException("Please invoke #execute first!");
        }
        return ((InterfaceC15532j) ServiceProvider.get(InterfaceC15532j.class)).wrapInputStream(response.body().byteStream());
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    /* JADX INFO: renamed from: BO */
    public final Map<String, List<String>> mo65603BO() {
        if (this.aGk == null) {
            this.aGk = this.aGj.build();
        }
        return this.aGk.headers().toMultimap();
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    /* JADX INFO: renamed from: BP */
    public final Map<String, List<String>> mo65604BP() {
        Response response = this.aGl;
        if (response == null) {
            return null;
        }
        return response.headers().toMultimap();
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    /* JADX INFO: renamed from: bW */
    public final String mo65606bW(String str) {
        String str2;
        if ("Content-Disposition".equals(str)) {
            try {
            } catch (Exception unused) {
                str2 = "";
            }
            if (TextUtils.isEmpty(C14294f.m65910cn(this.aGl.header(str)))) {
                str2 = this.aGl.request().url().pathSegments().get(r3.size() - 1);
                return "attachment; filename=\"" + m70203cS(str2) + "\"";
            }
            return this.aGl.header(str);
        }
        Response response = this.aGl;
        if (response == null) {
            return null;
        }
        return response.header(str);
    }

    /* JADX INFO: renamed from: cS */
    private String m70203cS(String str) {
        String strMo65606bW = mo65606bW("Content-Type");
        String extension = C15637y.getExtension(str);
        String str2 = ".apk";
        if (TextUtils.isEmpty(strMo65606bW) || !TextUtils.isEmpty(extension)) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            return System.currentTimeMillis() + ".apk";
        }
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(strMo65606bW);
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        if (!TextUtils.isEmpty(extensionFromMimeType)) {
            str2 = "." + extensionFromMimeType;
        }
        sb.append(str2);
        return sb.toString();
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    public final void execute() {
        if (this.aGk == null) {
            this.aGk = this.aGj.build();
        }
        this.aGl = this.aGi.newCall(this.aGk).execute();
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    public final int getResponseCode() {
        Response response = this.aGl;
        if (response == null) {
            throw new IllegalStateException("Please invoke #execute first!");
        }
        return response.code();
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    /* JADX INFO: renamed from: BQ */
    public final void mo65605BQ() {
        this.aGk = null;
        Response response = this.aGl;
        if (response != null && response.body() != null) {
            C15320b.closeQuietly(this.aGl.body());
        }
        this.aGl = null;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.l$a */
    public static class a implements C14291c.b {
        private volatile OkHttpClient aGi;
        private OkHttpClient.Builder aGm;

        public a() {
        }

        public a(boolean z) {
            if (z) {
                this.aGm = C15383l.m70200Go();
            } else {
                this.aGm = C15383l.m70199Gn();
            }
        }

        @Override // com.kwad.framework.filedownloader.p1068f.C14291c.b
        /* JADX INFO: renamed from: bX */
        public final InterfaceC14255b mo65610bX(String str) {
            if (this.aGi == null) {
                synchronized (a.class) {
                    try {
                        if (this.aGi == null) {
                            OkHttpClient.Builder builder = this.aGm;
                            this.aGi = builder != null ? builder.build() : new OkHttpClient();
                            this.aGm = null;
                        }
                    } finally {
                    }
                }
            }
            return new C15383l(str, this.aGi, (byte) 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Gn */
    public static OkHttpClient.Builder m70199Gn() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return builder.connectTimeout(10000L, timeUnit).addInterceptor(new C15372a()).readTimeout(0L, timeUnit).connectionPool(new ConnectionPool(6, 60000L, timeUnit)).retryOnConnectionFailure(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Go */
    public static OkHttpClient.Builder m70200Go() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return builder.connectTimeout(10000L, timeUnit).addInterceptor(new C15372a()).protocols(Util.immutableList(Protocol.HTTP_1_1)).readTimeout(0L, timeUnit).connectionPool(new ConnectionPool(6, 60000L, timeUnit)).retryOnConnectionFailure(true);
    }
}
