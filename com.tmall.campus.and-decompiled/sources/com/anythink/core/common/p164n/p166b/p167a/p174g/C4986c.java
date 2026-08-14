package com.anythink.core.common.p164n.p166b.p167a.p174g;

import com.anythink.core.common.p164n.p166b.C4999aa;
import com.anythink.core.common.p164n.p166b.C5034z;
import com.anythink.core.common.p164n.p166b.EnumC5000ab;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p177j.AbstractC4991c;
import com.anythink.core.common.p164n.p166b.p167a.p177j.C4989a;
import com.anythink.core.common.p164n.p166b.p167a.p177j.C4990b;
import com.anythink.core.common.p164n.p166b.p167a.p177j.InterfaceC4994f;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.g.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4986c {

    /* JADX INFO: renamed from: a */
    public static final int f15992a = 4;

    /* JADX INFO: renamed from: b */
    public static final int f15993b = 5;

    /* JADX INFO: renamed from: c */
    private static final C4986c f15994c;

    /* JADX INFO: renamed from: d */
    private static final Logger f15995d;

    /* JADX INFO: renamed from: a */
    private static void m12416a() {
    }

    /* JADX INFO: renamed from: i */
    private static void m12424i() {
    }

    /* JADX INFO: renamed from: a */
    public String mo12390a(SSLSocket sSLSocket) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void mo12391a(SSLSocket sSLSocket, String str, List<EnumC5000ab> list) {
    }

    /* JADX INFO: renamed from: b */
    public boolean mo12407b(String str) {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static C4986c m12420e() {
        return f15994c;
    }

    /* JADX INFO: renamed from: f */
    public static String m12421f() {
        return C4999aa.f16108a;
    }

    /* JADX INFO: renamed from: a */
    public X509TrustManager mo12402a(SSLSocketFactory sSLSocketFactory) {
        try {
            Object objM12414a = m12414a(sSLSocketFactory, Class.forName("sun.security.ssl.SSLContextImpl"), AtomString.ATOM_EXT_context);
            if (objM12414a == null) {
                return null;
            }
            return (X509TrustManager) m12414a(objM12414a, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo12405a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    /* JADX INFO: renamed from: a */
    public void mo12403a(int i, String str, Throwable th) {
        f15995d.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* JADX INFO: renamed from: a */
    public Object mo12401a(String str) {
        if (f15995d.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void mo12404a(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        mo12403a(5, str, (Throwable) obj);
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m12415a(List<EnumC5000ab> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            EnumC5000ab enumC5000ab = list.get(i);
            if (enumC5000ab != EnumC5000ab.HTTP_1_0) {
                arrayList.add(enumC5000ab.toString());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4991c mo12400a(X509TrustManager x509TrustManager) {
        return new C4989a(mo12406b(x509TrustManager));
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC4991c m12425b(SSLSocketFactory sSLSocketFactory) {
        X509TrustManager x509TrustManagerMo12402a = mo12402a(sSLSocketFactory);
        if (x509TrustManagerMo12402a == null) {
            throw new IllegalStateException("Unable to extract the trust manager on " + f15994c + ", sslSocketFactory is " + sSLSocketFactory.getClass());
        }
        return mo12400a(x509TrustManagerMo12402a);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m12417b() {
        if ("conscrypt".equals(C4955c.m12073a("okhttp.platform", (String) null))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    /* JADX INFO: renamed from: g */
    public static boolean m12422g() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    /* JADX INFO: renamed from: h */
    private static C4986c m12423h() {
        C4986c c4986cM12388a = C4984a.m12388a();
        if (c4986cM12388a != null) {
            return c4986cM12388a;
        }
        C4986c c4986cM12397b = C4985b.m12397b();
        if (c4986cM12397b != null) {
            return c4986cM12397b;
        }
        throw new NullPointerException("No platform found on Android");
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m12418b(List<EnumC5000ab> list) {
        C5037c c5037c = new C5037c();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            EnumC5000ab enumC5000ab = list.get(i);
            if (enumC5000ab != EnumC5000ab.HTTP_1_0) {
                c5037c.mo13125l(enumC5000ab.toString().length());
                c5037c.mo13085b(enumC5000ab.toString());
            }
        }
        return c5037c.mo13145y();
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m12414a(Object obj, Class<T> cls, String str) {
        do {
            for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
                try {
                    Field declaredField = superclass.getDeclaredField(str);
                    declaredField.setAccessible(true);
                    Object obj2 = declaredField.get(obj);
                    if (cls.isInstance(obj2)) {
                        return cls.cast(obj2);
                    }
                    return null;
                } catch (IllegalAccessException unused) {
                    throw new AssertionError();
                } catch (NoSuchFieldException unused2) {
                }
            }
            if (str.equals("delegate")) {
                break;
            }
            obj = m12414a(obj, (Class<Object>) Object.class, "delegate");
        } while (obj != null);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public SSLContext mo12408c() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC4994f mo12406b(X509TrustManager x509TrustManager) {
        return new C4990b(x509TrustManager.getAcceptedIssuers());
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    /* JADX INFO: renamed from: d */
    private static C4986c m12419d() {
        C4986c c4986cM12388a = C4984a.m12388a();
        if (c4986cM12388a != null) {
            return c4986cM12388a;
        }
        C4986c c4986cM12397b = C4985b.m12397b();
        if (c4986cM12397b != null) {
            return c4986cM12397b;
        }
        throw new NullPointerException("No platform found on Android");
    }

    static {
        C4986c c4986cM12388a = C4984a.m12388a();
        if (c4986cM12388a != null || (c4986cM12388a = C4985b.m12397b()) != null) {
            f15994c = c4986cM12388a;
            f15995d = Logger.getLogger(C5034z.class.getName());
            return;
        }
        throw new NullPointerException("No platform found on Android");
    }
}
