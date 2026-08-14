package com.anythink.core.common.p164n.p166b;

import com.alipay.sdk.p048m.p087u.C3781i;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.ah */
/* JADX INFO: loaded from: classes2.dex */
public final class C5006ah {

    /* JADX INFO: renamed from: a */
    final C4936a f16180a;

    /* JADX INFO: renamed from: b */
    final Proxy f16181b;

    /* JADX INFO: renamed from: c */
    final InetSocketAddress f16182c;

    public C5006ah(C4936a c4936a, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (c4936a == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f16180a = c4936a;
        this.f16181b = proxy;
        this.f16182c = inetSocketAddress;
    }

    /* JADX INFO: renamed from: a */
    public final C4936a m12606a() {
        return this.f16180a;
    }

    /* JADX INFO: renamed from: b */
    public final Proxy m12607b() {
        return this.f16181b;
    }

    /* JADX INFO: renamed from: c */
    public final InetSocketAddress m12608c() {
        return this.f16182c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12609d() {
        return this.f16180a.f15489i != null && this.f16181b.type() == Proxy.Type.HTTP;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5006ah)) {
            return false;
        }
        C5006ah c5006ah = (C5006ah) obj;
        return c5006ah.f16180a.equals(this.f16180a) && c5006ah.f16181b.equals(this.f16181b) && c5006ah.f16182c.equals(this.f16182c);
    }

    public final int hashCode() {
        return ((((this.f16180a.hashCode() + 527) * 31) + this.f16181b.hashCode()) * 31) + this.f16182c.hashCode();
    }

    public final String toString() {
        return "Route{" + this.f16182c + C3781i.f5608d;
    }
}
