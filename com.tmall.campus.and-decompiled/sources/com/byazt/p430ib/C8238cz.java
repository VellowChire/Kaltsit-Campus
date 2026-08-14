package com.byazt.p430ib;

import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.security.cert.Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.byazt.ib.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public final class C8238cz {

    /* JADX INFO: renamed from: a */
    public final C8264y f35995a;

    /* JADX INFO: renamed from: dt */
    public final List<Certificate> f35996dt;

    /* JADX INFO: renamed from: t */
    public final List<Certificate> f35997t;

    /* JADX INFO: renamed from: vf */
    public final EnumC8257r f35998vf;

    private C8238cz(EnumC8257r enumC8257r, C8264y c8264y, List<Certificate> list, List<Certificate> list2) {
        this.f35998vf = enumC8257r;
        this.f35995a = c8264y;
        this.f35997t = list;
        this.f35996dt = list2;
    }

    /* JADX INFO: renamed from: vf */
    public static C8238cz m37396vf(SSLSession sSLSession) {
        String cipherSuite;
        List listEmptyList;
        List listEmptyList2;
        Certificate[] peerCertificates = null;
        try {
            cipherSuite = sSLSession.getCipherSuite();
        } catch (Exception unused) {
            cipherSuite = null;
        }
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        C8264y c8264yM37676vf = C8264y.m37676vf(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        EnumC8257r enumC8257rM37582vf = EnumC8257r.m37582vf(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused2) {
        }
        if (peerCertificates != null) {
            listEmptyList = C9649t.m46154vf(peerCertificates);
        } else {
            listEmptyList = Collections.emptyList();
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            listEmptyList2 = C9649t.m46154vf(localCertificates);
        } else {
            listEmptyList2 = Collections.emptyList();
        }
        return new C8238cz(enumC8257rM37582vf, c8264yM37676vf, listEmptyList, listEmptyList2);
    }

    /* JADX INFO: renamed from: vf */
    public EnumC8257r m37400vf() {
        return this.f35998vf;
    }

    /* JADX INFO: renamed from: a */
    public C8264y m37397a() {
        return this.f35995a;
    }

    /* JADX INFO: renamed from: t */
    public List<Certificate> m37399t() {
        return this.f35997t;
    }

    /* JADX INFO: renamed from: dt */
    public List<Certificate> m37398dt() {
        return this.f35996dt;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8238cz)) {
            return false;
        }
        C8238cz c8238cz = (C8238cz) obj;
        return this.f35998vf.equals(c8238cz.f35998vf) && this.f35995a.equals(c8238cz.f35995a) && this.f35997t.equals(c8238cz.f35997t) && this.f35996dt.equals(c8238cz.f35996dt);
    }

    public int hashCode() {
        return ((((((this.f35998vf.hashCode() + 527) * 31) + this.f35995a.hashCode()) * 31) + this.f35997t.hashCode()) * 31) + this.f35996dt.hashCode();
    }
}
