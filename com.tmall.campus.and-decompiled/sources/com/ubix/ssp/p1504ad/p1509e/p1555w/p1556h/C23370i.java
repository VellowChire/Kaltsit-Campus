package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.i */
/* JADX INFO: loaded from: classes7.dex */
class C23370i extends ProxySelector {

    /* JADX INFO: renamed from: a */
    private static final List<Proxy> f73229a = Arrays.asList(Proxy.NO_PROXY);

    /* JADX INFO: renamed from: b */
    private final ProxySelector f73230b;

    /* JADX INFO: renamed from: c */
    private final String f73231c;

    /* JADX INFO: renamed from: d */
    private final int f73232d;

    public C23370i(ProxySelector proxySelector, String str, int i) {
        this.f73230b = (ProxySelector) C23373l.m80458a(proxySelector);
        this.f73231c = (String) C23373l.m80458a(str);
        this.f73232d = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m80449a(String str, int i) {
        ProxySelector.setDefault(new C23370i(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f73230b.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        return (this.f73231c.equals(uri.getHost()) && this.f73232d == uri.getPort()) ? f73229a : this.f73230b.select(uri);
    }
}
