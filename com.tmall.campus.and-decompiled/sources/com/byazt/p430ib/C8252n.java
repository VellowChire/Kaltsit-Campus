package com.byazt.p430ib;

import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: renamed from: com.byazt.ib.n */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 48})
public final class C8252n {

    /* JADX INFO: renamed from: a */
    public final Proxy f36100a;

    /* JADX INFO: renamed from: t */
    public final InetSocketAddress f36101t;

    /* JADX INFO: renamed from: vf */
    public final C8261vf f36102vf;

    public C8252n(C8261vf c8261vf, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (c8261vf == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f36102vf = c8261vf;
        this.f36100a = proxy;
        this.f36101t = inetSocketAddress;
    }

    /* JADX INFO: renamed from: vf */
    public C8261vf m37522vf() {
        return this.f36102vf;
    }

    /* JADX INFO: renamed from: a */
    public Proxy m37519a() {
        return this.f36100a;
    }

    /* JADX INFO: renamed from: t */
    public InetSocketAddress m37521t() {
        return this.f36101t;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m37520dt() {
        return this.f36102vf.f36237g != null && this.f36100a.type() == Proxy.Type.HTTP;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8252n)) {
            return false;
        }
        C8252n c8252n = (C8252n) obj;
        return c8252n.f36102vf.equals(this.f36102vf) && c8252n.f36100a.equals(this.f36100a) && c8252n.f36101t.equals(this.f36101t);
    }

    public int hashCode() {
        return ((((this.f36102vf.hashCode() + 527) * 31) + this.f36100a.hashCode()) * 31) + this.f36101t.hashCode();
    }

    public String toString() {
        return "Route{" + this.f36101t + C3781i.f5608d;
    }
}
