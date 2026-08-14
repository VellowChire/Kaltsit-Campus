package com.kwad.framework.filedownloader.p1063a;

import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.sdk.api.core.TLSConnectionUtils;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15532j;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14256c implements InterfaceC14255b {
    protected URLConnection aAq;

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    /* JADX INFO: renamed from: BQ */
    public final void mo65605BQ() {
    }

    public C14256c(String str, a aVar) {
        this(new URL(str), aVar);
    }

    private C14256c(URL url, a aVar) {
        if (aVar == null || aVar.aAr == null) {
            this.aAq = url.openConnection();
        } else {
            this.aAq = url.openConnection(aVar.aAr);
        }
        try {
            TLSConnectionUtils.wrapHttpURLConnection(this.aAq);
        } catch (Throwable unused) {
        }
        if (aVar != null) {
            if (aVar.aAs != null) {
                this.aAq.setReadTimeout(aVar.aAs.intValue());
            }
            if (aVar.aAt != null) {
                this.aAq.setConnectTimeout(aVar.aAt.intValue());
            }
        }
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    public final void addHeader(String str, String str2) {
        this.aAq.addRequestProperty(str, str2);
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    public final InputStream getInputStream() throws IOException {
        return ((InterfaceC15532j) ServiceProvider.get(InterfaceC15532j.class)).wrapInputStream(this.aAq.getInputStream());
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    /* JADX INFO: renamed from: BO */
    public final Map<String, List<String>> mo65603BO() {
        return this.aAq.getRequestProperties();
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    /* JADX INFO: renamed from: BP */
    public final Map<String, List<String>> mo65604BP() {
        return this.aAq.getHeaderFields();
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    /* JADX INFO: renamed from: bW */
    public final String mo65606bW(String str) {
        return this.aAq.getHeaderField(str);
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    public final void execute() throws IOException {
        this.aAq.connect();
    }

    @Override // com.kwad.framework.filedownloader.p1063a.InterfaceC14255b
    public final int getResponseCode() throws IOException {
        URLConnection uRLConnection = this.aAq;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return 0;
        }
        try {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.a.c$b */
    public static class b implements C14291c.b {
        private final a aAu;

        public b() {
            this(null);
        }

        private b(a aVar) {
            this.aAu = null;
        }

        @Override // com.kwad.framework.filedownloader.p1068f.C14291c.b
        /* JADX INFO: renamed from: bX */
        public final InterfaceC14255b mo65610bX(String str) {
            return new C14256c(str, this.aAu);
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.a.c$a */
    public static class a {
        private Proxy aAr;
        private Integer aAs;
        private Integer aAt;
    }
}
