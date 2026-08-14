package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.C12771a;
import com.huawei.secure.android.common.ssl.util.C12773c;
import com.huawei.secure.android.common.ssl.util.C12777g;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
public class SSFCompatiableSystemCA extends SSLSocketFactory {

    /* JADX INFO: renamed from: i */
    private static final String f53806i = "SSFCompatiableSystemCA";

    /* JADX INFO: renamed from: j */
    private static volatile SSFCompatiableSystemCA f53807j;

    /* JADX INFO: renamed from: a */
    private SSLContext f53808a;

    /* JADX INFO: renamed from: b */
    private SSLSocket f53809b;

    /* JADX INFO: renamed from: c */
    private Context f53810c;

    /* JADX INFO: renamed from: d */
    private String[] f53811d;

    /* JADX INFO: renamed from: e */
    private X509TrustManager f53812e;

    /* JADX INFO: renamed from: f */
    private String[] f53813f;

    /* JADX INFO: renamed from: g */
    private String[] f53814g;

    /* JADX INFO: renamed from: h */
    private String[] f53815h;

    private SSFCompatiableSystemCA(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException {
        this.f53808a = null;
        this.f53809b = null;
        if (context == null) {
            C12777g.m57539b(f53806i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager sSFSecureX509SingleInstance = SSFSecureX509SingleInstance.getInstance(context);
        this.f53812e = sSFSecureX509SingleInstance;
        this.f53808a.init(null, new X509TrustManager[]{sSFSecureX509SingleInstance}, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m57464a(X509TrustManager x509TrustManager) {
        C12777g.m57540c(f53806i, "ssfc update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f53807j = new SSFCompatiableSystemCA(x509TrustManager);
        } catch (KeyManagementException unused) {
            C12777g.m57539b(f53806i, "KeyManagementException");
        } catch (NoSuchAlgorithmException unused2) {
            C12777g.m57539b(f53806i, "NoSuchAlgorithmException");
        }
        C12777g.m57537a(f53806i, "SSF system ca update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public static SSFCompatiableSystemCA getInstance(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        C12773c.m57517a(context);
        if (f53807j == null) {
            synchronized (SSFCompatiableSystemCA.class) {
                try {
                    if (f53807j == null) {
                        f53807j = new SSFCompatiableSystemCA(context);
                    }
                } finally {
                }
            }
        }
        if (f53807j.f53810c == null && context != null) {
            f53807j.setContext(context);
        }
        return f53807j;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) throws IOException {
        C12777g.m57540c(f53806i, "createSocket: host , port");
        Socket socketCreateSocket = this.f53808a.getSocketFactory().createSocket(str, i);
        if (socketCreateSocket instanceof SSLSocket) {
            m57463a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f53809b = sSLSocket;
            this.f53811d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f53813f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f53812e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f53810c;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    public String[] getProtocols() {
        return this.f53815h;
    }

    public SSLContext getSslContext() {
        return this.f53808a;
    }

    public SSLSocket getSslSocket() {
        return this.f53809b;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f53811d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f53814g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f53812e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f53813f = strArr;
    }

    public void setContext(Context context) {
        this.f53810c = context.getApplicationContext();
    }

    public void setProtocols(String[] strArr) {
        this.f53815h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f53808a = sSLContext;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f53814g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f53812e = x509TrustManager;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
        return createSocket(str, i);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        C12777g.m57540c(f53806i, "createSocket: s , host , port , autoClose");
        Socket socketCreateSocket = this.f53808a.getSocketFactory().createSocket(socket, str, i, z);
        if (socketCreateSocket instanceof SSLSocket) {
            m57463a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f53809b = sSLSocket;
            this.f53811d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    /* JADX INFO: renamed from: a */
    private void m57463a(Socket socket) {
        boolean z;
        boolean z2 = true;
        if (C12771a.m57505a(this.f53815h)) {
            z = false;
        } else {
            C12777g.m57540c(f53806i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f53815h);
            z = true;
        }
        if (C12771a.m57505a(this.f53814g) && C12771a.m57505a(this.f53813f)) {
            z2 = false;
        } else {
            C12777g.m57540c(f53806i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!C12771a.m57505a(this.f53814g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f53814g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f53813f);
            }
        }
        if (!z) {
            C12777g.m57540c(f53806i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z2) {
            return;
        }
        C12777g.m57540c(f53806i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    public SSFCompatiableSystemCA(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f53808a = null;
        this.f53809b = null;
        this.f53808a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f53808a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }
}
