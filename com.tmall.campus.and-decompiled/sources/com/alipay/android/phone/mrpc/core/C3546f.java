package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C3546f implements ConnectionKeepAliveStrategy {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3544d f4717a;

    public C3546f(C3544d c3544d) {
        this.f4717a = c3544d;
    }

    @Override // org.apache.http.conn.ConnectionKeepAliveStrategy
    public final long getKeepAliveDuration(HttpResponse httpResponse, HttpContext httpContext) {
        return 180000L;
    }
}
