package com.byazt.p430ib;

import android.os.Bundle;
import com.byazt.bdp.C7163dt;
import com.byazt.bdp.C7165mj;
import com.byazt.bdp.C7166t;
import com.byazt.p379fx.InterfaceC7915w;
import com.byazt.p430ib.AbstractC8256qa;
import com.byazt.p430ib.C8246jq;
import com.byazt.p430ib.C8250mg;
import com.byazt.p612qq.AbstractC9650vf;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p778xu.AbstractC10850t;
import com.byazt.p778xu.C10849i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.byazt.ib.p */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 751})
public class C8254p implements Cloneable {

    /* JADX INFO: renamed from: c */
    public final InterfaceC8235a f36111c;

    /* JADX INFO: renamed from: cp */
    public final InterfaceC8249lg f36112cp;

    /* JADX INFO: renamed from: cz */
    public final HostnameVerifier f36113cz;

    /* JADX INFO: renamed from: dt */
    public final Proxy f36114dt;

    /* JADX INFO: renamed from: e */
    public final boolean f36115e;

    /* JADX INFO: renamed from: fo */
    public final ProxySelector f36116fo;

    /* JADX INFO: renamed from: g */
    public final AbstractC8256qa.vf f36117g;

    /* JADX INFO: renamed from: gn */
    public Set<String> f36118gn;

    /* JADX INFO: renamed from: h */
    public final SocketFactory f36119h;

    /* JADX INFO: renamed from: i */
    public final List<EnumC8240e> f36120i;

    /* JADX INFO: renamed from: jq */
    public final C8251mj f36121jq;

    /* JADX INFO: renamed from: ju */
    public final InterfaceC7915w f36122ju;

    /* JADX INFO: renamed from: l */
    public final C8258t f36123l;

    /* JADX INFO: renamed from: lg */
    public final SSLSocketFactory f36124lg;

    /* JADX INFO: renamed from: mg */
    public final int f36125mg;

    /* JADX INFO: renamed from: mj */
    public final List<InterfaceC8236c> f36126mj;

    /* JADX INFO: renamed from: ot */
    public final C8241fo f36127ot;

    /* JADX INFO: renamed from: p */
    public final boolean f36128p;

    /* JADX INFO: renamed from: pw */
    public final boolean f36129pw;

    /* JADX INFO: renamed from: qa */
    public final AbstractC10850t f36130qa;

    /* JADX INFO: renamed from: t */
    public final C8244h f36131t;

    /* JADX INFO: renamed from: td */
    public final int f36132td;

    /* JADX INFO: renamed from: tn */
    public final InterfaceC8235a f36133tn;

    /* JADX INFO: renamed from: w */
    public final List<C8266z> f36134w;

    /* JADX INFO: renamed from: ww */
    public final int f36135ww;

    /* JADX INFO: renamed from: y */
    public final List<InterfaceC8236c> f36136y;

    /* JADX INFO: renamed from: yz */
    public final int f36137yz;

    /* JADX INFO: renamed from: z */
    public final InterfaceC8247ju f36138z;

    /* JADX INFO: renamed from: vf */
    public static final List<EnumC8240e> f36110vf = C9649t.m46154vf(EnumC8240e.HTTP_2, EnumC8240e.HTTP_1_1);

    /* JADX INFO: renamed from: a */
    public static final List<C8266z> f36109a = C9649t.m46154vf(C8266z.f36285vf, C8266z.f36284t);

    static {
        AbstractC9650vf.f43308vf = new AbstractC9650vf() { // from class: com.byazt.ib.p.1
            @Override // com.byazt.p612qq.AbstractC9650vf
            /* JADX INFO: renamed from: vf */
            public void mo37560vf(C8246jq.vf vfVar, String str) {
                vfVar.m37462vf(str);
            }

            @Override // com.byazt.p612qq.AbstractC9650vf
            /* JADX INFO: renamed from: vf */
            public void mo37561vf(C8246jq.vf vfVar, String str, String str2) {
                vfVar.m37460a(str, str2);
            }

            @Override // com.byazt.p612qq.AbstractC9650vf
            /* JADX INFO: renamed from: vf */
            public boolean mo37563vf(C8241fo c8241fo, C7166t c7166t) {
                return c8241fo.m37420a(c7166t);
            }

            @Override // com.byazt.p612qq.AbstractC9650vf
            /* JADX INFO: renamed from: vf */
            public C7166t mo37558vf(C8241fo c8241fo, C8261vf c8261vf, C7165mj c7165mj, C8252n c8252n) {
                return c8241fo.m37422vf(c8261vf, c7165mj, c8252n);
            }

            @Override // com.byazt.p612qq.AbstractC9650vf
            /* JADX INFO: renamed from: vf */
            public boolean mo37564vf(C8261vf c8261vf, C8261vf c8261vf2) {
                return c8261vf.m37650vf(c8261vf2);
            }

            @Override // com.byazt.p612qq.AbstractC9650vf
            /* JADX INFO: renamed from: vf */
            public Socket mo37559vf(C8241fo c8241fo, C8261vf c8261vf, C7165mj c7165mj) {
                return c8241fo.m37423vf(c8261vf, c7165mj);
            }

            @Override // com.byazt.p612qq.AbstractC9650vf
            /* JADX INFO: renamed from: a */
            public void mo37555a(C8241fo c8241fo, C7166t c7166t) {
                c8241fo.m37425vf(c7166t);
            }

            @Override // com.byazt.p612qq.AbstractC9650vf
            /* JADX INFO: renamed from: vf */
            public C7163dt mo37557vf(C8241fo c8241fo) {
                return c8241fo.f36035vf;
            }

            @Override // com.byazt.p612qq.AbstractC9650vf
            /* JADX INFO: renamed from: vf */
            public int mo37556vf(C8250mg.vf vfVar) {
                return vfVar.f36087t;
            }

            @Override // com.byazt.p612qq.AbstractC9650vf
            /* JADX INFO: renamed from: vf */
            public void mo37562vf(C8266z c8266z, SSLSocket sSLSocket, boolean z) {
                c8266z.m37698vf(sSLSocket, z);
            }
        };
    }

    public C8254p() {
        this(new vf());
    }

    public C8254p(vf vfVar) {
        boolean z;
        this.f36131t = vfVar.f36165vf;
        this.f36114dt = vfVar.f36139a;
        this.f36120i = vfVar.f36162t;
        List<C8266z> list = vfVar.f36143dt;
        this.f36134w = list;
        this.f36126mj = C9649t.m46153vf(vfVar.f36149i);
        this.f36136y = C9649t.m46153vf(vfVar.f36166w);
        this.f36117g = vfVar.f36155mj;
        this.f36116fo = vfVar.f36168y;
        this.f36138z = vfVar.f36146g;
        this.f36123l = vfVar.f36145fo;
        this.f36122ju = vfVar.f36170z;
        this.f36119h = vfVar.f36152l;
        this.f36118gn = vfVar.f36154mg;
        Iterator<C8266z> it = list.iterator();
        loop0: while (true) {
            z = false;
            while (it.hasNext()) {
                z = (z || it.next().m37699vf()) ? true : z;
            }
        }
        SSLSocketFactory sSLSocketFactory = vfVar.f36151ju;
        if (sSLSocketFactory != null || !z) {
            this.f36124lg = sSLSocketFactory;
            this.f36130qa = vfVar.f36148h;
        } else {
            X509TrustManager x509TrustManagerM37528pw = m37528pw();
            this.f36124lg = m37529vf(x509TrustManagerM37528pw);
            this.f36130qa = AbstractC10850t.m53003vf(x509TrustManagerM37528pw);
        }
        this.f36113cz = vfVar.f36153lg;
        this.f36121jq = vfVar.f36160qa.m37514vf(this.f36130qa);
        this.f36133tn = vfVar.f36142cz;
        this.f36111c = vfVar.f36150jq;
        C8241fo c8241fo = vfVar.f36164tn;
        this.f36127ot = c8241fo;
        if (c8241fo != null) {
            c8241fo.m37424vf(vfVar.f36169yz);
        }
        this.f36112cp = vfVar.f36140c;
        this.f36128p = vfVar.f36157ot;
        this.f36115e = vfVar.f36141cp;
        this.f36129pw = vfVar.f36158p;
        this.f36135ww = vfVar.f36144e;
        this.f36132td = vfVar.f36159pw;
        this.f36137yz = vfVar.f36167ww;
        this.f36125mg = vfVar.f36163td;
        if (this.f36126mj.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f36126mj);
        }
        if (this.f36136y.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f36136y);
        }
    }

    /* JADX INFO: renamed from: pw */
    private X509TrustManager m37528pw() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException e) {
            throw C9649t.m46147vf("No System TLS", (Exception) e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private SSLSocketFactory m37529vf(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw C9649t.m46147vf("No System TLS", (Exception) e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m37550vf() {
        return this.f36135ww;
    }

    /* JADX INFO: renamed from: a */
    public int m37530a() {
        return this.f36132td;
    }

    /* JADX INFO: renamed from: t */
    public int m37548t() {
        return this.f36137yz;
    }

    /* JADX INFO: renamed from: dt */
    public Proxy m37534dt() {
        return this.f36114dt;
    }

    /* JADX INFO: renamed from: i */
    public ProxySelector m37539i() {
        return this.f36116fo;
    }

    /* JADX INFO: renamed from: w */
    public InterfaceC8247ju m37552w() {
        return this.f36138z;
    }

    /* JADX INFO: renamed from: mj */
    public InterfaceC7915w m37544mj() {
        C8258t c8258t = this.f36123l;
        return c8258t != null ? c8258t.f36189vf : this.f36122ju;
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC8249lg m37553y() {
        return this.f36112cp;
    }

    /* JADX INFO: renamed from: g */
    public SocketFactory m37537g() {
        return this.f36119h;
    }

    /* JADX INFO: renamed from: fo */
    public SSLSocketFactory m37536fo() {
        return this.f36124lg;
    }

    /* JADX INFO: renamed from: z */
    public HostnameVerifier m37554z() {
        return this.f36113cz;
    }

    /* JADX INFO: renamed from: l */
    public C8251mj m37542l() {
        return this.f36121jq;
    }

    /* JADX INFO: renamed from: ju */
    public InterfaceC8235a m37541ju() {
        return this.f36111c;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC8235a m37538h() {
        return this.f36133tn;
    }

    /* JADX INFO: renamed from: lg */
    public C8241fo m37543lg() {
        return this.f36127ot;
    }

    /* JADX INFO: renamed from: qa */
    public boolean m37547qa() {
        return this.f36128p;
    }

    /* JADX INFO: renamed from: cz */
    public boolean m37533cz() {
        return this.f36115e;
    }

    /* JADX INFO: renamed from: jq */
    public boolean m37540jq() {
        return this.f36129pw;
    }

    /* JADX INFO: renamed from: tn */
    public C8244h m37549tn() {
        return this.f36131t;
    }

    /* JADX INFO: renamed from: c */
    public List<EnumC8240e> m37531c() {
        return this.f36120i;
    }

    /* JADX INFO: renamed from: ot */
    public List<C8266z> m37545ot() {
        return this.f36134w;
    }

    /* JADX INFO: renamed from: cp */
    public List<InterfaceC8236c> m37532cp() {
        return this.f36126mj;
    }

    /* JADX INFO: renamed from: p */
    public List<InterfaceC8236c> m37546p() {
        return this.f36136y;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC8256qa.vf m37535e() {
        return this.f36117g;
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC8245i m37551vf(C8263ww c8263ww) {
        return C8255pw.m37569vf(this, c8263ww, false);
    }

    /* JADX INFO: renamed from: com.byazt.ib.p$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 2005})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public Proxy f36139a;

        /* JADX INFO: renamed from: c */
        public InterfaceC8249lg f36140c;

        /* JADX INFO: renamed from: cp */
        public boolean f36141cp;

        /* JADX INFO: renamed from: cz */
        public InterfaceC8235a f36142cz;

        /* JADX INFO: renamed from: dt */
        public List<C8266z> f36143dt;

        /* JADX INFO: renamed from: e */
        public int f36144e;

        /* JADX INFO: renamed from: fo */
        public C8258t f36145fo;

        /* JADX INFO: renamed from: g */
        public InterfaceC8247ju f36146g;

        /* JADX INFO: renamed from: gn */
        public TimeUnit f36147gn;

        /* JADX INFO: renamed from: h */
        public AbstractC10850t f36148h;

        /* JADX INFO: renamed from: i */
        public final List<InterfaceC8236c> f36149i;

        /* JADX INFO: renamed from: jq */
        public InterfaceC8235a f36150jq;

        /* JADX INFO: renamed from: ju */
        public SSLSocketFactory f36151ju;

        /* JADX INFO: renamed from: l */
        public SocketFactory f36152l;

        /* JADX INFO: renamed from: lg */
        public HostnameVerifier f36153lg;

        /* JADX INFO: renamed from: mg */
        public Set<String> f36154mg;

        /* JADX INFO: renamed from: mj */
        public AbstractC8256qa.vf f36155mj;

        /* JADX INFO: renamed from: n */
        public TimeUnit f36156n;

        /* JADX INFO: renamed from: ot */
        public boolean f36157ot;

        /* JADX INFO: renamed from: p */
        public boolean f36158p;

        /* JADX INFO: renamed from: pw */
        public int f36159pw;

        /* JADX INFO: renamed from: qa */
        public C8251mj f36160qa;

        /* JADX INFO: renamed from: r */
        public TimeUnit f36161r;

        /* JADX INFO: renamed from: t */
        public List<EnumC8240e> f36162t;

        /* JADX INFO: renamed from: td */
        public int f36163td;

        /* JADX INFO: renamed from: tn */
        public C8241fo f36164tn;

        /* JADX INFO: renamed from: vf */
        public C8244h f36165vf;

        /* JADX INFO: renamed from: w */
        public final List<InterfaceC8236c> f36166w;

        /* JADX INFO: renamed from: ww */
        public int f36167ww;

        /* JADX INFO: renamed from: y */
        public ProxySelector f36168y;

        /* JADX INFO: renamed from: yz */
        public Bundle f36169yz;

        /* JADX INFO: renamed from: z */
        public InterfaceC7915w f36170z;

        public vf() {
            this("");
        }

        public vf(String str) {
            this.f36149i = new ArrayList();
            this.f36166w = new ArrayList();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f36147gn = timeUnit;
            this.f36156n = timeUnit;
            this.f36161r = timeUnit;
            this.f36165vf = new C8244h(str);
            this.f36162t = C8254p.f36110vf;
            this.f36143dt = C8254p.f36109a;
            this.f36155mj = AbstractC8256qa.m37578vf(AbstractC8256qa.f36179vf);
            this.f36168y = ProxySelector.getDefault();
            this.f36146g = InterfaceC8247ju.f36052vf;
            this.f36152l = SocketFactory.getDefault();
            this.f36153lg = C10849i.f49403vf;
            this.f36160qa = C8251mj.f36092vf;
            InterfaceC8235a interfaceC8235a = InterfaceC8235a.f35976vf;
            this.f36142cz = interfaceC8235a;
            this.f36150jq = interfaceC8235a;
            this.f36164tn = new C8241fo();
            this.f36140c = InterfaceC8249lg.f36066vf;
            this.f36157ot = true;
            this.f36141cp = true;
            this.f36158p = true;
            this.f36144e = 10000;
            this.f36159pw = 10000;
            this.f36167ww = 10000;
            this.f36163td = 0;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37565vf(InterfaceC8236c interfaceC8236c) {
            if (interfaceC8236c == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.f36149i.add(interfaceC8236c);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m37566vf(AbstractC8256qa abstractC8256qa) {
            if (abstractC8256qa == null) {
                throw new NullPointerException("eventListener == null");
            }
            this.f36155mj = AbstractC8256qa.m37578vf(abstractC8256qa);
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C8254p m37567vf() {
            return new C8254p(this);
        }
    }
}
