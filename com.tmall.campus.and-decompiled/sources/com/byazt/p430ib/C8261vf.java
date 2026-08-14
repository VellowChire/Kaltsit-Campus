package com.byazt.p430ib;

import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p430ib.C8260tn;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.ib.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 16})
public final class C8261vf {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8249lg f36234a;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC8235a f36235dt;

    /* JADX INFO: renamed from: fo */
    public final HostnameVerifier f36236fo;

    /* JADX INFO: renamed from: g */
    public final SSLSocketFactory f36237g;

    /* JADX INFO: renamed from: i */
    public final List<EnumC8240e> f36238i;

    /* JADX INFO: renamed from: mj */
    public final ProxySelector f36239mj;

    /* JADX INFO: renamed from: t */
    public final SocketFactory f36240t;

    /* JADX INFO: renamed from: vf */
    public final C8260tn f36241vf;

    /* JADX INFO: renamed from: w */
    public final List<C8266z> f36242w;

    /* JADX INFO: renamed from: y */
    public final Proxy f36243y;

    /* JADX INFO: renamed from: z */
    public final C8251mj f36244z;

    public C8261vf(String str, int i, InterfaceC8249lg interfaceC8249lg, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C8251mj c8251mj, InterfaceC8235a interfaceC8235a, Proxy proxy, List<EnumC8240e> list, List<C8266z> list2, ProxySelector proxySelector) {
        this.f36241vf = new C8260tn.vf().m37641vf(sSLSocketFactory != null ? "https" : "http").m37634dt(str).m37640vf(i).m37637t();
        if (interfaceC8249lg == null) {
            throw new NullPointerException("dns == null");
        }
        this.f36234a = interfaceC8249lg;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.f36240t = socketFactory;
        if (interfaceC8235a == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.f36235dt = interfaceC8235a;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.f36238i = C9649t.m46153vf(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.f36242w = C9649t.m46153vf(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.f36239mj = proxySelector;
        this.f36243y = proxy;
        this.f36237g = sSLSocketFactory;
        this.f36236fo = hostnameVerifier;
        this.f36244z = c8251mj;
    }

    /* JADX INFO: renamed from: vf */
    public C8260tn m37649vf() {
        return this.f36241vf;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC8249lg m37642a() {
        return this.f36234a;
    }

    /* JADX INFO: renamed from: t */
    public SocketFactory m37648t() {
        return this.f36240t;
    }

    /* JADX INFO: renamed from: dt */
    public InterfaceC8235a m37643dt() {
        return this.f36235dt;
    }

    /* JADX INFO: renamed from: i */
    public List<EnumC8240e> m37646i() {
        return this.f36238i;
    }

    /* JADX INFO: renamed from: w */
    public List<C8266z> m37651w() {
        return this.f36242w;
    }

    /* JADX INFO: renamed from: mj */
    public ProxySelector m37647mj() {
        return this.f36239mj;
    }

    /* JADX INFO: renamed from: y */
    public Proxy m37652y() {
        return this.f36243y;
    }

    /* JADX INFO: renamed from: g */
    public SSLSocketFactory m37645g() {
        return this.f36237g;
    }

    /* JADX INFO: renamed from: fo */
    public HostnameVerifier m37644fo() {
        return this.f36236fo;
    }

    /* JADX INFO: renamed from: z */
    public C8251mj m37653z() {
        return this.f36244z;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8261vf)) {
            return false;
        }
        C8261vf c8261vf = (C8261vf) obj;
        return this.f36241vf.equals(c8261vf.f36241vf) && m37650vf(c8261vf);
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.f36241vf.hashCode() + 527) * 31) + this.f36234a.hashCode()) * 31) + this.f36235dt.hashCode()) * 31) + this.f36238i.hashCode()) * 31) + this.f36242w.hashCode()) * 31) + this.f36239mj.hashCode()) * 31;
        Proxy proxy = this.f36243y;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f36237g;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f36236fo;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        C8251mj c8251mj = this.f36244z;
        return iHashCode4 + (c8251mj != null ? c8251mj.hashCode() : 0);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m37650vf(C8261vf c8261vf) {
        return this.f36234a.equals(c8261vf.f36234a) && this.f36235dt.equals(c8261vf.f36235dt) && this.f36238i.equals(c8261vf.f36238i) && this.f36242w.equals(c8261vf.f36242w) && this.f36239mj.equals(c8261vf.f36239mj) && C9649t.m46161vf(this.f36243y, c8261vf.f36243y) && C9649t.m46161vf(this.f36237g, c8261vf.f36237g) && C9649t.m46161vf(this.f36236fo, c8261vf.f36236fo) && C9649t.m46161vf(this.f36244z, c8261vf.f36244z) && m37649vf().m37620y() == c8261vf.m37649vf().m37620y();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.f36241vf.m37615mj());
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        sb.append(this.f36241vf.m37620y());
        if (this.f36243y != null) {
            sb.append(", proxy=");
            sb.append(this.f36243y);
        } else {
            sb.append(", proxySelector=");
            sb.append(this.f36239mj);
        }
        sb.append(C3781i.f5608d);
        return sb.toString();
    }
}
