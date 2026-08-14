package com.anythink.core.common.p164n.p166b;

import com.alipay.sdk.p048m.p087u.C3781i;
import com.anythink.core.common.p164n.p166b.C5030v;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4936a {

    /* JADX INFO: renamed from: a */
    final C5030v f15481a;

    /* JADX INFO: renamed from: b */
    final InterfaceC5025q f15482b;

    /* JADX INFO: renamed from: c */
    final SocketFactory f15483c;

    /* JADX INFO: renamed from: d */
    final InterfaceC5010b f15484d;

    /* JADX INFO: renamed from: e */
    final List<EnumC5000ab> f15485e;

    /* JADX INFO: renamed from: f */
    final List<C5020l> f15486f;

    /* JADX INFO: renamed from: g */
    final ProxySelector f15487g;

    /* JADX INFO: renamed from: h */
    final Proxy f15488h;

    /* JADX INFO: renamed from: i */
    final SSLSocketFactory f15489i;

    /* JADX INFO: renamed from: j */
    final HostnameVerifier f15490j;

    /* JADX INFO: renamed from: k */
    final C5015g f15491k;

    public C4936a(String str, int i, InterfaceC5025q interfaceC5025q, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C5015g c5015g, InterfaceC5010b interfaceC5010b, Proxy proxy, List<EnumC5000ab> list, List<C5020l> list2, ProxySelector proxySelector) {
        C5030v.a aVar = new C5030v.a();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            aVar.f16472a = "http";
        } else if (str2.equalsIgnoreCase("https")) {
            aVar.f16472a = "https";
        } else {
            throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
        }
        C5030v.a aVarM12922a = aVar.m12922a(str);
        if (i <= 0 || i > 65535) {
            throw new IllegalArgumentException("unexpected port: ".concat(String.valueOf(i)));
        }
        aVarM12922a.f16476e = i;
        this.f15481a = aVarM12922a.m12924b();
        if (interfaceC5025q == null) {
            throw new NullPointerException("dns == null");
        }
        this.f15482b = interfaceC5025q;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.f15483c = socketFactory;
        if (interfaceC5010b == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.f15484d = interfaceC5010b;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.f15485e = C4955c.m12078a(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.f15486f = C4955c.m12078a(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.f15487g = proxySelector;
        this.f15488h = proxy;
        this.f15489i = sSLSocketFactory;
        this.f15490j = hostnameVerifier;
        this.f15491k = c5015g;
    }

    /* JADX INFO: renamed from: a */
    public final C5030v m11874a() {
        return this.f15481a;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC5025q m11876b() {
        return this.f15482b;
    }

    /* JADX INFO: renamed from: c */
    public final SocketFactory m11877c() {
        return this.f15483c;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC5010b m11878d() {
        return this.f15484d;
    }

    /* JADX INFO: renamed from: e */
    public final List<EnumC5000ab> m11879e() {
        return this.f15485e;
    }

    /* JADX INFO: renamed from: f */
    public final List<C5020l> m11880f() {
        return this.f15486f;
    }

    /* JADX INFO: renamed from: g */
    public final ProxySelector m11881g() {
        return this.f15487g;
    }

    /* JADX INFO: renamed from: h */
    public final Proxy m11882h() {
        return this.f15488h;
    }

    /* JADX INFO: renamed from: i */
    public final SSLSocketFactory m11883i() {
        return this.f15489i;
    }

    /* JADX INFO: renamed from: j */
    public final HostnameVerifier m11884j() {
        return this.f15490j;
    }

    /* JADX INFO: renamed from: k */
    public final C5015g m11885k() {
        return this.f15491k;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4936a)) {
            return false;
        }
        C4936a c4936a = (C4936a) obj;
        return this.f15481a.equals(c4936a.f15481a) && m11875a(c4936a);
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f15481a.hashCode() + 527) * 31) + this.f15482b.hashCode()) * 31) + this.f15484d.hashCode()) * 31) + this.f15485e.hashCode()) * 31) + this.f15486f.hashCode()) * 31) + this.f15487g.hashCode()) * 31) + Objects.hashCode(this.f15488h)) * 31) + Objects.hashCode(this.f15489i)) * 31) + Objects.hashCode(this.f15490j)) * 31) + Objects.hashCode(this.f15491k);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11875a(C4936a c4936a) {
        return this.f15482b.equals(c4936a.f15482b) && this.f15484d.equals(c4936a.f15484d) && this.f15485e.equals(c4936a.f15485e) && this.f15486f.equals(c4936a.f15486f) && this.f15487g.equals(c4936a.f15487g) && Objects.equals(this.f15488h, c4936a.f15488h) && Objects.equals(this.f15489i, c4936a.f15489i) && Objects.equals(this.f15490j, c4936a.f15490j) && Objects.equals(this.f15491k, c4936a.f15491k) && this.f15481a.f16464n == c4936a.f15481a.f16464n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.f15481a.f16463m);
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(this.f15481a.f16464n);
        if (this.f15488h != null) {
            sb.append(", proxy=");
            sb.append(this.f15488h);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f15487g);
        }
        sb.append(C3781i.f5608d);
        return sb.toString();
    }
}
