package p007cj.mobile;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.Arrays;
import java.util.List;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: loaded from: classes.dex */
public final class _es extends ProxySelector {

    /* JADX INFO: renamed from: _d */
    public static final List<Proxy> f847_d = Arrays.asList(Proxy.NO_PROXY);

    /* JADX INFO: renamed from: _a */
    public final ProxySelector f848_a;

    /* JADX INFO: renamed from: _b */
    public final String f849_b = (String) _hx.m760_a(HttpProxyCacheServer.PROXY_HOST);

    /* JADX INFO: renamed from: _c */
    public final int f850_c;

    public _es(ProxySelector proxySelector, int i) {
        this.f848_a = (ProxySelector) _hx.m760_a(proxySelector);
        this.f850_c = i;
    }

    /* JADX INFO: renamed from: _a */
    public static void m631_a(int i) {
        ProxySelector.setDefault(new _es(ProxySelector.getDefault(), i));
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
        this.f848_a.connectFailed(uri, socketAddress, iOException);
    }

    @Override // java.net.ProxySelector
    public final List<Proxy> select(URI uri) {
        return (this.f849_b.equals(uri.getHost()) && this.f850_c == uri.getPort()) ? f847_d : this.f848_a.select(uri);
    }
}
