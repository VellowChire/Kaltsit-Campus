package com.byazt.p430ib;

import com.byazt.p492kw.C8749w;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p778xu.AbstractC10850t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.byazt.ib.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 120})
public final class C8251mj {

    /* JADX INFO: renamed from: vf */
    public static final C8251mj f36092vf = new vf().m37518vf();

    /* JADX INFO: renamed from: a */
    public final Set<a> f36093a;

    /* JADX INFO: renamed from: t */
    public final AbstractC10850t f36094t;

    public C8251mj(Set<a> set, AbstractC10850t abstractC10850t) {
        this.f36093a = set;
        this.f36094t = abstractC10850t;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8251mj)) {
            return false;
        }
        C8251mj c8251mj = (C8251mj) obj;
        return C9649t.m46161vf(this.f36094t, c8251mj.f36094t) && this.f36093a.equals(c8251mj.f36093a);
    }

    public int hashCode() {
        AbstractC10850t abstractC10850t = this.f36094t;
        return ((abstractC10850t != null ? abstractC10850t.hashCode() : 0) * 31) + this.f36093a.hashCode();
    }

    /* JADX INFO: renamed from: vf */
    public void m37516vf(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List<a> listM37515vf = m37515vf(str);
        if (listM37515vf.isEmpty()) {
            return;
        }
        AbstractC10850t abstractC10850t = this.f36094t;
        if (abstractC10850t != null) {
            list = abstractC10850t.mo52770vf(list, str);
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i);
            int size2 = listM37515vf.size();
            C8749w c8749wM37511a = null;
            C8749w c8749wM37512vf = null;
            for (int i2 = 0; i2 < size2; i2++) {
                a aVar = listM37515vf.get(i2);
                if (aVar.f36097t.equals("sha256/")) {
                    if (c8749wM37511a == null) {
                        c8749wM37511a = m37511a(x509Certificate);
                    }
                    if (aVar.f36096dt.equals(c8749wM37511a)) {
                        return;
                    }
                } else if (aVar.f36097t.equals("sha1/")) {
                    if (c8749wM37512vf == null) {
                        c8749wM37512vf = m37512vf(x509Certificate);
                    }
                    if (aVar.f36096dt.equals(c8749wM37512vf)) {
                        return;
                    }
                } else {
                    throw new AssertionError("unsupported hashAlgorithm: " + aVar.f36097t);
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            X509Certificate x509Certificate2 = (X509Certificate) list.get(i3);
            sb.append("\n    ");
            sb.append(m37513vf((Certificate) x509Certificate2));
            sb.append(ResponseProtocolType.COMMENT);
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(SymbolExpUtil.SYMBOL_COLON);
        int size4 = listM37515vf.size();
        for (int i4 = 0; i4 < size4; i4++) {
            a aVar2 = listM37515vf.get(i4);
            sb.append("\n    ");
            sb.append(aVar2);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    /* JADX INFO: renamed from: vf */
    public List<a> m37515vf(String str) {
        List<a> listEmptyList = Collections.emptyList();
        for (a aVar : this.f36093a) {
            if (aVar.m37517vf(str)) {
                if (listEmptyList.isEmpty()) {
                    listEmptyList = new ArrayList<>();
                }
                listEmptyList.add(aVar);
            }
        }
        return listEmptyList;
    }

    /* JADX INFO: renamed from: vf */
    public C8251mj m37514vf(AbstractC10850t abstractC10850t) {
        return C9649t.m46161vf(this.f36094t, abstractC10850t) ? this : new C8251mj(this.f36093a, abstractC10850t);
    }

    /* JADX INFO: renamed from: vf */
    public static String m37513vf(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + m37511a((X509Certificate) certificate).mo40519a();
    }

    /* JADX INFO: renamed from: vf */
    public static C8749w m37512vf(X509Certificate x509Certificate) {
        return C8749w.m40649vf(x509Certificate.getPublicKey().getEncoded()).mo40523t();
    }

    /* JADX INFO: renamed from: a */
    public static C8749w m37511a(X509Certificate x509Certificate) {
        return C8749w.m40649vf(x509Certificate.getPublicKey().getEncoded()).mo40520dt();
    }

    /* JADX INFO: renamed from: com.byazt.ib.mj$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 1158})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f36095a;

        /* JADX INFO: renamed from: dt */
        public final C8749w f36096dt;

        /* JADX INFO: renamed from: t */
        public final String f36097t;

        /* JADX INFO: renamed from: vf */
        public final String f36098vf;

        /* JADX INFO: renamed from: vf */
        public boolean m37517vf(String str) {
            if (this.f36098vf.startsWith("*.")) {
                int iIndexOf = str.indexOf(46);
                if ((str.length() - iIndexOf) - 1 != this.f36095a.length()) {
                    return false;
                }
                String str2 = this.f36095a;
                return str.regionMatches(false, iIndexOf + 1, str2, 0, str2.length());
            }
            return str.equals(this.f36095a);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f36098vf.equals(aVar.f36098vf) && this.f36097t.equals(aVar.f36097t) && this.f36096dt.equals(aVar.f36096dt);
        }

        public int hashCode() {
            return ((((this.f36098vf.hashCode() + 527) * 31) + this.f36097t.hashCode()) * 31) + this.f36096dt.hashCode();
        }

        public String toString() {
            return this.f36097t + this.f36096dt.mo40519a();
        }
    }

    /* JADX INFO: renamed from: com.byazt.ib.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static final class vf {

        /* JADX INFO: renamed from: vf */
        public final List<a> f36099vf = new ArrayList();

        /* JADX INFO: renamed from: vf */
        public C8251mj m37518vf() {
            return new C8251mj(new LinkedHashSet(this.f36099vf), null);
        }
    }
}
