package com.unionpay.p1577a;

import java.io.IOException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/* JADX INFO: renamed from: com.unionpay.a.a */
/* JADX INFO: loaded from: classes8.dex */
public class C23835a {

    /* JADX INFO: renamed from: a */
    private SSLContext f75356a = null;

    /* JADX INFO: renamed from: b */
    private String f75357b;

    public C23835a(String str) {
        this.f75357b = str;
    }

    /* JADX INFO: renamed from: a */
    private static SSLContext m83175a(String str) throws IOException {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{new C23836b(str)}, null);
            return sSLContext;
        } catch (Exception e) {
            throw new IOException(e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final SSLContext m83176a() {
        if (this.f75356a == null) {
            this.f75356a = m83175a(this.f75357b);
        }
        return this.f75356a;
    }

    public boolean equals(Object obj) {
        return obj != null && obj.getClass().equals(C23835a.class);
    }

    public int hashCode() {
        return C23835a.class.hashCode();
    }
}
