package com.anythink.core.common.p164n.p166b.p167a.p174g;

import android.os.Build;
import android.util.Log;
import com.anythink.core.common.p164n.p166b.C4999aa;
import com.anythink.core.common.p164n.p166b.EnumC5000ab;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p177j.AbstractC4991c;
import com.anythink.core.common.p164n.p166b.p167a.p177j.InterfaceC4994f;
import com.anythink.core.common.p164n.p179c.C5037c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.g.b */
/* JADX INFO: loaded from: classes2.dex */
class C4985b extends C4986c {

    /* JADX INFO: renamed from: c */
    private static final int f15977c = 4000;

    /* JADX INFO: renamed from: d */
    private final Class<?> f15978d;

    /* JADX INFO: renamed from: e */
    private final Class<?> f15979e;

    /* JADX INFO: renamed from: f */
    private final Method f15980f;

    /* JADX INFO: renamed from: g */
    private final Method f15981g;

    /* JADX INFO: renamed from: h */
    private final Method f15982h;

    /* JADX INFO: renamed from: i */
    private final Method f15983i;

    /* JADX INFO: renamed from: j */
    private final b f15984j = b.m12410a();

    public C4985b(Class<?> cls, Class<?> cls2, Method method, Method method2, Method method3, Method method4) {
        this.f15978d = cls;
        this.f15979e = cls2;
        this.f15980f = method;
        this.f15981g = method2;
        this.f15982h = method3;
        this.f15983i = method4;
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: a */
    public final void mo12405a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (!C4955c.m12091a(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT == 26) {
                throw new IOException("Exception in connect", e2);
            }
            throw e2;
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: a */
    public final X509TrustManager mo12402a(SSLSocketFactory sSLSocketFactory) {
        Object objM12414a = C4986c.m12414a(sSLSocketFactory, this.f15978d, "sslParameters");
        if (objM12414a == null) {
            try {
                objM12414a = C4986c.m12414a(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException unused) {
                return super.mo12402a(sSLSocketFactory);
            }
        }
        X509TrustManager x509TrustManager = (X509TrustManager) C4986c.m12414a(objM12414a, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) C4986c.m12414a(objM12414a, X509TrustManager.class, "trustManager");
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: a */
    public void mo12391a(SSLSocket sSLSocket, String str, List<EnumC5000ab> list) {
        if (this.f15979e.isInstance(sSLSocket)) {
            if (str != null) {
                try {
                    this.f15980f.invoke(sSLSocket, Boolean.TRUE);
                    this.f15981g.invoke(sSLSocket, str);
                } catch (IllegalAccessException e) {
                    e = e;
                    throw new AssertionError(e);
                } catch (InvocationTargetException e2) {
                    e = e2;
                    throw new AssertionError(e);
                }
            }
            Method method = this.f15983i;
            Object[] objArr = new Object[1];
            C5037c c5037c = new C5037c();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                EnumC5000ab enumC5000ab = list.get(i);
                if (enumC5000ab != EnumC5000ab.HTTP_1_0) {
                    c5037c.mo13125l(enumC5000ab.toString().length());
                    c5037c.mo13085b(enumC5000ab.toString());
                }
            }
            objArr[0] = c5037c.mo13145y();
            method.invoke(sSLSocket, objArr);
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: a */
    public String mo12390a(SSLSocket sSLSocket) {
        if (!this.f15979e.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f15982h.invoke(sSLSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, StandardCharsets.UTF_8);
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: a */
    public final void mo12403a(int i, String str, Throwable th) {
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
                Log.println(i2, C4999aa.f16108a, str.substring(i3, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i3 = iMin;
                }
            }
            i3 = iMin + 1;
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: a */
    public final Object mo12401a(String str) {
        return this.f15984j.m12411a(str);
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: a */
    public final void mo12404a(String str, Object obj) {
        if (this.f15984j.m12412a(obj)) {
            return;
        }
        mo12403a(5, str, (Throwable) null);
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: b */
    public final boolean mo12407b(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return m12396a(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.mo12407b(str);
        } catch (IllegalAccessException e) {
            e = e;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (InvocationTargetException e3) {
            e = e3;
            throw new AssertionError("unable to determine cleartext support", e);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m12396a(String str, Class<?> cls, Object obj) {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return m12398b(str, cls, obj);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m12398b(String str, Class<?> cls, Object obj) {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.mo12407b(str);
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: a */
    public final AbstractC4991c mo12400a(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.mo12400a(x509TrustManager);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C4986c m12397b() {
        if (!C4986c.m12422g()) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            Class<?> cls2 = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            try {
                return new C4985b(cls, cls2, cls2.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE), cls2.getMethod("setHostname", String.class), cls2.getMethod("getAlpnSelectedProtocol", new Class[0]), cls2.getMethod("setAlpnProtocols", byte[].class));
            } catch (NoSuchMethodException unused) {
                throw new IllegalStateException("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT);
            }
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: b */
    public final InterfaceC4994f mo12406b(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new c(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo12406b(x509TrustManager);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.g.b$a */
    public static final class a extends AbstractC4991c {

        /* JADX INFO: renamed from: a */
        private final Object f15985a;

        /* JADX INFO: renamed from: b */
        private final Method f15986b;

        public final int hashCode() {
            return 0;
        }

        public a(Object obj, Method method) {
            this.f15985a = obj;
            this.f15986b = method;
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p177j.AbstractC4991c
        /* JADX INFO: renamed from: a */
        public final List<Certificate> mo12409a(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f15986b.invoke(this.f15985a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public final boolean equals(Object obj) {
            return obj instanceof a;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.g.b$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final Method f15987a;

        /* JADX INFO: renamed from: b */
        private final Method f15988b;

        /* JADX INFO: renamed from: c */
        private final Method f15989c;

        private b(Method method, Method method2, Method method3) {
            this.f15987a = method;
            this.f15988b = method2;
            this.f15989c = method3;
        }

        /* JADX INFO: renamed from: a */
        public final Object m12411a(String str) {
            Method method = this.f15987a;
            if (method != null) {
                try {
                    Object objInvoke = method.invoke(null, new Object[0]);
                    this.f15988b.invoke(objInvoke, str);
                    return objInvoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m12412a(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.f15989c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        /* JADX INFO: renamed from: a */
        public static b m12410a() {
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
            return new b(method, method3, method2);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.g.b$c */
    public static final class c implements InterfaceC4994f {

        /* JADX INFO: renamed from: a */
        private final X509TrustManager f15990a;

        /* JADX INFO: renamed from: b */
        private final Method f15991b;

        public c(X509TrustManager x509TrustManager, Method method) {
            this.f15991b = method;
            this.f15990a = x509TrustManager;
        }

        @Override // com.anythink.core.common.p164n.p166b.p167a.p177j.InterfaceC4994f
        /* JADX INFO: renamed from: a */
        public final X509Certificate mo12413a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f15991b.invoke(this.f15990a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
            } catch (IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
            }
            return null;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f15990a.equals(cVar.f15990a) && this.f15991b.equals(cVar.f15991b);
        }

        public final int hashCode() {
            return this.f15990a.hashCode() + (this.f15991b.hashCode() * 31);
        }
    }

    @Override // com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c
    /* JADX INFO: renamed from: c */
    public final SSLContext mo12408c() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m12399d() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (NoClassDefFoundError unused) {
            return 0;
        }
    }
}
