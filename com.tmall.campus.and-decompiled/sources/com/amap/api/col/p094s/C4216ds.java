package com.amap.api.col.p094s;

import android.content.Context;
import android.net.SSLSessionCache;
import android.os.Build;
import com.amap.api.col.p094s.C4162bs;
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

/* JADX INFO: renamed from: com.amap.api.col.s.ds */
/* JADX INFO: compiled from: MySSLSocketFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4216ds extends SSLSocketFactory {

    /* JADX INFO: renamed from: a */
    public SSLSocketFactory f8838a;

    /* JADX INFO: renamed from: b */
    public Context f8839b;

    /* JADX INFO: renamed from: c */
    public SSLContext f8840c;

    public C4216ds(Context context, SSLContext sSLContext) {
        if (context != null) {
            try {
                this.f8839b = context.getApplicationContext();
            } catch (Throwable th) {
                try {
                    C4198da.m6321c(th, "myssl", "<init>");
                    try {
                        if (this.f8840c == null) {
                            this.f8840c = SSLContext.getDefault();
                        }
                    } catch (Throwable th2) {
                        C4198da.m6321c(th2, "myssl", "<init2>");
                    }
                    try {
                        if (this.f8838a == null) {
                            this.f8838a = (SSLSocketFactory) SSLSocketFactory.getDefault();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        C4198da.m6321c(th3, "myssl", "<init3>");
                        return;
                    }
                } finally {
                }
            }
        }
        this.f8840c = sSLContext;
        if (sSLContext != null) {
            this.f8838a = sSLContext.getSocketFactory();
        }
        try {
            if (this.f8840c == null) {
                this.f8840c = SSLContext.getDefault();
            }
        } catch (Throwable th4) {
            C4198da.m6321c(th4, "myssl", "<init2>");
        }
        try {
            if (this.f8838a == null) {
                this.f8838a = (SSLSocketFactory) SSLSocketFactory.getDefault();
            }
        } catch (Throwable th5) {
            C4198da.m6321c(th5, "myssl", "<init3>");
        }
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        try {
            SSLSocketFactory sSLSocketFactory = this.f8838a;
            if (sSLSocketFactory != null) {
                return sSLSocketFactory.getDefaultCipherSuites();
            }
        } catch (Throwable th) {
            C4198da.m6321c(th, "myssl", "gdcs");
        }
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        try {
            SSLSocketFactory sSLSocketFactory = this.f8838a;
            if (sSLSocketFactory != null) {
                return sSLSocketFactory.getSupportedCipherSuites();
            }
        } catch (Throwable th) {
            C4198da.m6321c(th, "myssl", "gscs");
        }
        return new String[0];
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() throws IOException {
        boolean z;
        IOException iOException;
        try {
            SSLSocketFactory sSLSocketFactory = this.f8838a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM6483a = m6483a(sSLSocketFactory.createSocket());
            m6484b(socketM6483a);
            return socketM6483a;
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
            SSLSocketFactory sSLSocketFactory = this.f8838a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM6483a = m6483a(sSLSocketFactory.createSocket(socket, str, i, z));
            m6484b(socketM6483a);
            return socketM6483a;
        } finally {
            if (!z2) {
            }
        }
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i) throws IOException {
        try {
            SSLSocketFactory sSLSocketFactory = this.f8838a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM6483a = m6483a(sSLSocketFactory.createSocket(str, i));
            m6484b(socketM6483a);
            return socketM6483a;
        } catch (Throwable th) {
            C4198da.m6321c(th, "myssl", "cs3");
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
            SSLSocketFactory sSLSocketFactory = this.f8838a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM6483a = m6483a(sSLSocketFactory.createSocket(str, i, inetAddress, i2));
            m6484b(socketM6483a);
            return socketM6483a;
        } catch (Throwable th) {
            C4198da.m6321c(th, "myssl", "cs4");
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
            SSLSocketFactory sSLSocketFactory = this.f8838a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM6483a = m6483a(sSLSocketFactory.createSocket(inetAddress, i));
            m6484b(socketM6483a);
            return socketM6483a;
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
            SSLSocketFactory sSLSocketFactory = this.f8838a;
            if (sSLSocketFactory == null) {
                return null;
            }
            Socket socketM6483a = m6483a(sSLSocketFactory.createSocket(inetAddress, i, inetAddress2, i2));
            m6484b(socketM6483a);
            return socketM6483a;
        } finally {
            if (!z) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Socket m6483a(Socket socket) {
        try {
            if (C4162bs.f.f8389b && (socket instanceof SSLSocket)) {
                ((SSLSocket) socket).setEnabledProtocols(new String[]{"TLSv1.2"});
            }
        } catch (Throwable th) {
            C4198da.m6321c(th, "myssl", "stlv2");
        }
        return socket;
    }

    /* JADX INFO: renamed from: b */
    public static void m6484b(Socket socket) {
        int i = Build.VERSION.SDK_INT;
        if (C4162bs.f.f8390c && C4162bs.f.f8392e && (socket instanceof SSLSocket)) {
            int i2 = C4162bs.f.f8393f;
            int i3 = C4162bs.f.f8391d;
            if (i2 <= i3) {
                i3 = C4162bs.f.f8393f;
            }
            if (i3 <= 17 || i <= i3) {
                try {
                    socket.getClass().getMethod(C4174cd.m6167c("Cc2V0VXNlU2Vzc2lvblRpY2tldHM"), Boolean.TYPE).invoke(socket, Boolean.TRUE);
                } catch (Throwable th) {
                    C4198da.m6321c(th, "myssl", "sust");
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6485a() {
        int i = Build.VERSION.SDK_INT;
        if (!C4162bs.f.f8390c || this.f8839b == null || this.f8840c == null) {
            return;
        }
        int i2 = C4162bs.f.f8391d;
        if (i2 <= 17 || i <= i2) {
            SSLSessionCache sSLSessionCache = new SSLSessionCache(this.f8839b);
            if (i >= 28) {
                m6486a(sSLSessionCache);
                return;
            }
            try {
                sSLSessionCache.getClass().getMethod(C4174cd.m6167c("MaW5zdGFsbA"), SSLSessionCache.class, SSLContext.class).invoke(sSLSessionCache, sSLSessionCache, this.f8840c);
            } catch (Throwable th) {
                C4198da.m6321c(th, "myssl", "isc1");
                m6486a(sSLSessionCache);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m6486a(SSLSessionCache sSLSessionCache) {
        SSLContext sSLContext = this.f8840c;
        if (sSLContext == null) {
            return;
        }
        try {
            SSLSessionContext clientSessionContext = sSLContext.getClientSessionContext();
            Field declaredField = sSLSessionCache.getClass().getDeclaredField(C4174cd.m6167c("UbVNlc3Npb25DYWNoZQ"));
            declaredField.setAccessible(true);
            Object obj = declaredField.get(sSLSessionCache);
            Method[] methods = clientSessionContext.getClass().getMethods();
            String strM6167c = C4174cd.m6167c("Yc2V0UGVyc2lzdGVudENhY2hl");
            for (Method method : methods) {
                if (method.getName().equals(strM6167c)) {
                    method.invoke(clientSessionContext, obj);
                    return;
                }
            }
        } catch (Throwable th) {
            C4198da.m6321c(th, "myssl", "isc2");
        }
    }
}
