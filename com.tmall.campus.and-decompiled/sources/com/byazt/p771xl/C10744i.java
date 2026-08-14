package com.byazt.p771xl;

import com.byazt.p430ib.C8254p;
import com.byazt.p430ib.EnumC8240e;
import com.byazt.p492kw.C8746t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p778xu.AbstractC10850t;
import com.byazt.p778xu.C10847a;
import com.byazt.p778xu.C10851vf;
import com.byazt.p778xu.InterfaceC10852w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.byazt.xl.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, 73})
public class C10744i {

    /* JADX INFO: renamed from: vf */
    public static final C10744i f49161vf = m52750vf();

    /* JADX INFO: renamed from: a */
    public static final Logger f49160a = Logger.getLogger(C8254p.class.getName());

    /* JADX INFO: renamed from: a */
    public void mo52753a(SSLSocket sSLSocket) {
    }

    /* JADX INFO: renamed from: a */
    public boolean mo52754a(String str) {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public String mo52739vf(SSLSocket sSLSocket) {
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void mo52740vf(SSLSocket sSLSocket, String str, List<EnumC8240e> list) {
    }

    /* JADX INFO: renamed from: a */
    public static C10744i m52748a() {
        return f49161vf;
    }

    /* JADX INFO: renamed from: t */
    public String m52755t() {
        return "OkHttp";
    }

    /* JADX INFO: renamed from: vf */
    public void mo52760vf(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    /* JADX INFO: renamed from: vf */
    public void mo52758vf(int i, String str, Throwable th) {
        f49160a.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* JADX INFO: renamed from: vf */
    public Object mo52757vf(String str) {
        if (f49160a.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void mo52759vf(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        mo52758vf(5, str, (Throwable) obj);
    }

    /* JADX INFO: renamed from: vf */
    public static List<String> m52751vf(List<EnumC8240e> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            EnumC8240e enumC8240e = list.get(i);
            if (enumC8240e != EnumC8240e.HTTP_1_0) {
                arrayList.add(enumC8240e.toString());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public AbstractC10850t mo52756vf(X509TrustManager x509TrustManager) {
        return new C10851vf(mo52752a(x509TrustManager));
    }

    /* JADX INFO: renamed from: vf */
    private static C10744i m52750vf() {
        C10744i c10744iM52764vf = C10746vf.m52764vf();
        if (c10744iM52764vf != null) {
            return c10744iM52764vf;
        }
        C10742a c10742aM52738vf = C10742a.m52738vf();
        if (c10742aM52738vf != null) {
            return c10742aM52738vf;
        }
        C10744i c10744iM52761vf = C10745t.m52761vf();
        return c10744iM52761vf != null ? c10744iM52761vf : new C10744i();
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m52749a(List<EnumC8240e> list) {
        C8746t c8746t = new C8746t();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            EnumC8240e enumC8240e = list.get(i);
            if (enumC8240e != EnumC8240e.HTTP_1_0) {
                c8746t.mo40534g(enumC8240e.toString().length());
                c8746t.mo40533a(enumC8240e.toString());
            }
        }
        try {
            return c8746t.mo40550cz();
        } catch (IOException e) {
            C8826qa.m41139vf(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC10852w mo52752a(X509TrustManager x509TrustManager) {
        return new C10847a(x509TrustManager.getAcceptedIssuers());
    }
}
