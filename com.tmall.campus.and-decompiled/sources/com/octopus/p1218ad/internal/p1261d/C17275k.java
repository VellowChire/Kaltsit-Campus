package com.octopus.p1218ad.internal.p1261d;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.k */
/* JADX INFO: compiled from: IgnoreHostProxySelector.java */
/* JADX INFO: loaded from: classes6.dex */
class C17275k extends ProxySelector {

    /* JADX INFO: renamed from: a */
    private static final List<Proxy> f63866a = Arrays.asList(Proxy.NO_PROXY);

    /* JADX INFO: renamed from: b */
    private final ProxySelector f63867b;

    /* JADX INFO: renamed from: c */
    private final String f63868c;

    /* JADX INFO: renamed from: d */
    private final int f63869d;

    public C17275k(ProxySelector proxySelector, String str, int i) {
        this.f63867b = (ProxySelector) C17278n.m75292a(proxySelector);
        this.f63868c = (String) C17278n.m75292a(str);
        this.f63869d = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m75283a(String str, int i) {
        ProxySelector.setDefault(new C17275k(ProxySelector.getDefault(), str, i));
    }

    @Override // java.net.ProxySelector
    public List<Proxy> select(URI uri) {
        try {
            return (this.f63868c.equals(uri.getHost()) && this.f63869d == uri.getPort()) ? f63866a : this.f63867b.select(uri);
        } catch (Exception unused) {
            return f63866a;
        }
    }

    @Override // java.net.ProxySelector
    public void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f63867b.connectFailed(uri, socketAddress, iOException);
    }
}
