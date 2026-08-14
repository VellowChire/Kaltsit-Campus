package com.amap.api.col.p0933l;

import android.content.Context;
import android.net.SSLSessionCache;
import android.os.Build;
import com.amap.api.col.p0933l.C3946fh;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: com.amap.api.col.3l.hy */
/* JADX INFO: compiled from: MySSLSocketFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4017hy extends SSLSocketFactory {

    /* JADX INFO: renamed from: a */
    public SSLSocketFactory f7333a;

    /* JADX INFO: renamed from: b */
    public Context f7334b;

    /* JADX INFO: renamed from: c */
    public SSLContext f7335c;

    public C4017hy(Context context, SSLContext sSLContext) {
        if (context != null) {
            try {
                this.f7334b = context.getApplicationContext();
            } catch (Throwable th) {
                try {
                    C3987gv.m4789b(th, "myssl", "<init>");
                    try {
                        if (this.f7335c == null) {
                            this.f7335c = SSLContext.getDefault();
                        }
                    } catch (Throwable th2) {
                        C3987gv.m4789b(th2, "myssl", "<init2>");
                    }
                    try {
                        if (this.f7333a == null) {
                            this.f7333a = (SSLSocketFactory) SSLSocketFactory.getDefault();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        C3987gv.m4789b(th3, "myssl", "<init3>");
                        return;
                    }
                } finally {
                }
            }
        }
        this.f7335c = sSLContext;
        if (sSLContext != null) {
            this.f7333a = sSLContext.getSocketFactory();
        }
        try {
            if (this.f7335c == null) {
                this.f7335c = SSLContext.getDefault();
            }
        } catch (Throwable th4) {
            C3987gv.m4789b(th4, "myssl", "<init2>");
        }
        try {
            if (this.f7333a == null) {
                this.f7333a = (SSLSocketFactory) SSLSocketFactory.getDefault();
            }
        } catch (Throwable th5) {
            C3987gv.m4789b(th5, "myssl", "<init3>");
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        try {
            SSLSocketFactory sSLSocketFactory = this.f7333a;
            if (sSLSocketFactory != null) {
                return sSLSocketFactory.getDefaultCipherSuites();
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "myssl", "gdcs");
        }
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        try {
            SSLSocketFactory sSLSocketFactory = this.f7333a;
            if (sSLSocketFactory != null) {
                return sSLSocketFactory.getSupportedCipherSuites();
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "myssl", "gscs");
        }
        return new String[0];
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() throws IOException {
        boolean z;
        IOException iOException;
        try {
            SSLSocketFactory sSLSocketFactory = this.f7333a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM5044a = m5044a(sSLSocketFactory.createSocket());
            m5045b(socketM5044a);
            return socketM5044a;
        } finally {
            if (!z) {
            }
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        boolean z2;
        IOException iOException;
        try {
            SSLSocketFactory sSLSocketFactory = this.f7333a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM5044a = m5044a(sSLSocketFactory.createSocket(socket, str, i, z));
            m5045b(socketM5044a);
            return socketM5044a;
        } finally {
            if (!z2) {
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i) throws IOException {
        try {
            SSLSocketFactory sSLSocketFactory = this.f7333a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM5044a = m5044a(sSLSocketFactory.createSocket(str, i));
            m5045b(socketM5044a);
            return socketM5044a;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "myssl", "cs3");
            if (th instanceof UnknownHostException) {
                throw th;
            }
            if (th instanceof IOException) {
                throw th;
            }
            return null;
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
        try {
            SSLSocketFactory sSLSocketFactory = this.f7333a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM5044a = m5044a(sSLSocketFactory.createSocket(str, i, inetAddress, i2));
            m5045b(socketM5044a);
            return socketM5044a;
        } catch (Throwable th) {
            C3987gv.m4789b(th, "myssl", "cs4");
            if (th instanceof UnknownHostException) {
                throw th;
            }
            if (th instanceof IOException) {
                throw th;
            }
            return null;
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        boolean z;
        IOException iOException;
        try {
            SSLSocketFactory sSLSocketFactory = this.f7333a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM5044a = m5044a(sSLSocketFactory.createSocket(inetAddress, i));
            m5045b(socketM5044a);
            return socketM5044a;
        } finally {
            if (!z) {
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        boolean z;
        IOException iOException;
        try {
            SSLSocketFactory sSLSocketFactory = this.f7333a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM5044a = m5044a(sSLSocketFactory.createSocket(inetAddress, i, inetAddress2, i2));
            m5045b(socketM5044a);
            return socketM5044a;
        } finally {
            if (!z) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Socket m5044a(Socket socket) {
        try {
            if (C3946fh.f.f6749b && (socket instanceof SSLSocket)) {
                ((SSLSocket) socket).setEnabledProtocols(new String[]{"TLSv1.2"});
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "myssl", "stlv2");
        }
        return socket;
    }

    /* JADX INFO: renamed from: b */
    public static void m5045b(Socket socket) {
        int i = Build.VERSION.SDK_INT;
        if (C3946fh.f.f6750c && C3946fh.f.f6752e && (socket instanceof SSLSocket)) {
            int i2 = C3946fh.f.f6753f;
            int i3 = C3946fh.f.f6751d;
            if (i2 <= i3) {
                i3 = C3946fh.f.f6753f;
            }
            if (i3 <= 17 || i <= i3) {
                try {
                    socket.getClass().getMethod(C3957fs.m4543c("Cc2V0VXNlU2Vzc2lvblRpY2tldHM"), Boolean.TYPE).invoke(socket, Boolean.TRUE);
                } catch (Throwable th) {
                    C3987gv.m4789b(th, "myssl", "sust");
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5046a() {
        int i = Build.VERSION.SDK_INT;
        if (!C3946fh.f.f6750c || this.f7334b == null || this.f7335c == null) {
            return;
        }
        int i2 = C3946fh.f.f6751d;
        if (i2 <= 17 || i <= i2) {
            SSLSessionCache sSLSessionCache = new SSLSessionCache(this.f7334b);
            if (i >= 28) {
                m5047a(sSLSessionCache);
                return;
            }
            try {
                sSLSessionCache.getClass().getMethod(C3957fs.m4543c("MaW5zdGFsbA"), SSLSessionCache.class, SSLContext.class).invoke(sSLSessionCache, sSLSessionCache, this.f7335c);
            } catch (Throwable th) {
                C3987gv.m4789b(th, "myssl", "isc1");
                m5047a(sSLSessionCache);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5047a(SSLSessionCache sSLSessionCache) {
        SSLContext sSLContext = this.f7335c;
        if (sSLContext == null) {
            return;
        }
        try {
            SSLSessionContext clientSessionContext = sSLContext.getClientSessionContext();
            Field declaredField = sSLSessionCache.getClass().getDeclaredField(C3957fs.m4543c("UbVNlc3Npb25DYWNoZQ"));
            declaredField.setAccessible(true);
            Object obj = declaredField.get(sSLSessionCache);
            Method[] methods = clientSessionContext.getClass().getMethods();
            String strM4543c = C3957fs.m4543c("Yc2V0UGVyc2lzdGVudENhY2hl");
            for (Method method : methods) {
                if (method.getName().equals(strM4543c)) {
                    method.invoke(clientSessionContext, obj);
                    return;
                }
            }
        } catch (Throwable th) {
            C3987gv.m4789b(th, "myssl", "isc2");
        }
    }
}
