package com.byazt.p771xl;

import android.net.ssl.SSLSockets;
import android.os.Build;
import android.util.Log;
import com.byazt.p430ib.EnumC8240e;
import com.byazt.p505ln.C8826qa;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p778xu.AbstractC10850t;
import com.byazt.p778xu.InterfaceC10852w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.byazt.xl.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, 16})
public class C10746vf extends C10744i {

    /* JADX INFO: renamed from: a */
    public final C10743dt<Socket> f49170a;

    /* JADX INFO: renamed from: dt */
    public final C10743dt<Socket> f49171dt;

    /* JADX INFO: renamed from: i */
    public final C10743dt<Socket> f49172i;

    /* JADX INFO: renamed from: t */
    public final C10743dt<Socket> f49173t;

    /* JADX INFO: renamed from: vf */
    public final Class<?> f49174vf;

    /* JADX INFO: renamed from: w */
    public final t f49175w = t.m52767vf();

    public C10746vf(Class<?> cls, C10743dt<Socket> c10743dt, C10743dt<Socket> c10743dt2, C10743dt<Socket> c10743dt3, C10743dt<Socket> c10743dt4) {
        this.f49174vf = cls;
        this.f49170a = c10743dt;
        this.f49173t = c10743dt2;
        this.f49171dt = c10743dt3;
        this.f49172i = c10743dt4;
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public void mo52760vf(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (!C9649t.m46160vf(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT == 26) {
                IOException iOException = new IOException("Exception in connect");
                iOException.initCause(e2);
                throw iOException;
            }
            throw e2;
        } catch (SecurityException e3) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e3);
            throw iOException2;
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public void mo52740vf(SSLSocket sSLSocket, String str, List<EnumC8240e> list) {
        if (str != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    SSLSockets.setUseSessionTickets(sSLSocket, true);
                    SNIHostName sNIHostName = new SNIHostName(str);
                    SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                    sSLParameters.setServerNames(Collections.singletonList(sNIHostName));
                    sSLSocket.setSSLParameters(sSLParameters);
                } catch (Throwable unused) {
                }
            } else {
                this.f49170a.m52743a(sSLSocket, Boolean.TRUE);
                this.f49173t.m52743a(sSLSocket, str);
            }
        }
        C10743dt<Socket> c10743dt = this.f49172i;
        if (c10743dt == null || !c10743dt.m52747vf(sSLSocket)) {
            return;
        }
        this.f49172i.m52744dt(sSLSocket, C10744i.m52749a(list));
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public String mo52739vf(SSLSocket sSLSocket) {
        byte[] bArr;
        C10743dt<Socket> c10743dt = this.f49171dt;
        if (c10743dt == null || !c10743dt.m52747vf(sSLSocket) || (bArr = (byte[]) this.f49171dt.m52744dt(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, C9649t.f43294i);
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public void mo52758vf(int i, String str, Throwable th) {
        int iMin;
        int i2 = i != 5 ? 3 : 5;
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int iIndexOf = str.indexOf(10, i3);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i3 + 4000);
                C8826qa.m41133vf(i2, "OkHttp", str.substring(i3, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i3 = iMin;
                }
            }
            i3 = iMin + 1;
        }
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public Object mo52757vf(String str) {
        return this.f49175w.m52768vf(str);
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public void mo52759vf(String str, Object obj) {
        if (this.f49175w.m52769vf(obj)) {
            return;
        }
        mo52758vf(5, str, (Throwable) null);
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: a */
    public boolean mo52754a(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return m52765vf(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.mo52754a(str);
        } catch (IllegalAccessException e) {
            e = e;
            throw C9649t.m46147vf("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw C9649t.m46147vf("unable to determine cleartext support", e);
        } catch (NoClassDefFoundError unused2) {
            return false;
        } catch (InvocationTargetException e3) {
            e = e3;
            throw C9649t.m46147vf("unable to determine cleartext support", e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m52765vf(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return m52762a(str, cls, obj);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m52762a(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.mo52754a(str);
        }
    }

    /* JADX INFO: renamed from: dt */
    private static boolean m52763dt() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: vf */
    public AbstractC10850t mo52756vf(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new vf(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.mo52756vf(x509TrustManager);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C10744i m52764vf() {
        Class<?> cls;
        C10743dt c10743dt;
        C10743dt c10743dt2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            Class<?> cls2 = cls;
            C10743dt c10743dt3 = new C10743dt(null, "setUseSessionTickets", Boolean.TYPE);
            C10743dt c10743dt4 = new C10743dt(null, "setHostname", String.class);
            if (m52763dt()) {
                C10743dt c10743dt5 = new C10743dt(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                c10743dt2 = new C10743dt(null, "setAlpnProtocols", byte[].class);
                c10743dt = c10743dt5;
            } else {
                c10743dt = null;
                c10743dt2 = null;
            }
            return new C10746vf(cls2, c10743dt3, c10743dt4, c10743dt, c10743dt2);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    @Override // com.byazt.p771xl.C10744i
    /* JADX INFO: renamed from: a */
    public InterfaceC10852w mo52752a(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new a(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo52752a(x509TrustManager);
        }
    }

    /* JADX INFO: renamed from: com.byazt.xl.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, 303})
    public static final class vf extends AbstractC10850t {

        /* JADX INFO: renamed from: a */
        public final Method f49181a;

        /* JADX INFO: renamed from: vf */
        public final Object f49182vf;

        public int hashCode() {
            return 0;
        }

        public vf(Object obj, Method method) {
            this.f49182vf = obj;
            this.f49181a = method;
        }

        @Override // com.byazt.p778xu.AbstractC10850t
        /* JADX INFO: renamed from: vf */
        public List<Certificate> mo52770vf(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f49181a.invoke(this.f49182vf, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof vf;
        }
    }

    /* JADX INFO: renamed from: com.byazt.xl.vf$t */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE})
    public static final class t {

        /* JADX INFO: renamed from: a */
        public final Method f49178a;

        /* JADX INFO: renamed from: t */
        public final Method f49179t;

        /* JADX INFO: renamed from: vf */
        public final Method f49180vf;

        public t(Method method, Method method2, Method method3) {
            this.f49180vf = method;
            this.f49178a = method2;
            this.f49179t = method3;
        }

        /* JADX INFO: renamed from: vf */
        public Object m52768vf(String str) {
            Method method = this.f49180vf;
            if (method != null) {
                try {
                    Object objInvoke = method.invoke(null, new Object[0]);
                    this.f49178a.invoke(objInvoke, str);
                    return objInvoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m52769vf(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.f49179t.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        /* JADX INFO: renamed from: vf */
        public static t m52767vf() {
            Method method;
            Method method2;
            Method method3;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method = cls.getMethod("get", new Class[0]);
                method3 = cls.getMethod("open", String.class);
                method2 = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception unused) {
                method = null;
                method2 = null;
                method3 = null;
            }
            return new t(method, method3, method2);
        }
    }

    /* JADX INFO: renamed from: com.byazt.xl.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static final class a implements InterfaceC10852w {

        /* JADX INFO: renamed from: a */
        public final Method f49176a;

        /* JADX INFO: renamed from: vf */
        public final X509TrustManager f49177vf;

        public a(X509TrustManager x509TrustManager, Method method) {
            this.f49176a = method;
            this.f49177vf = x509TrustManager;
        }

        @Override // com.byazt.p778xu.InterfaceC10852w
        /* JADX INFO: renamed from: vf */
        public X509Certificate mo52766vf(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f49176a.invoke(this.f49177vf, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
            } catch (IllegalAccessException e) {
                throw C9649t.m46147vf("unable to get issues and signature", (Exception) e);
            } catch (InvocationTargetException unused) {
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f49177vf.equals(aVar.f49177vf) && this.f49176a.equals(aVar.f49176a);
        }

        public int hashCode() {
            return this.f49177vf.hashCode() + (this.f49176a.hashCode() * 31);
        }
    }
}
