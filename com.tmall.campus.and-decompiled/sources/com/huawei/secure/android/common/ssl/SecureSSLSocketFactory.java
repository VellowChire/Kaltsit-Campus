package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.C12771a;
import com.huawei.secure.android.common.ssl.util.C12773c;
import com.huawei.secure.android.common.ssl.util.C12777g;
import java.io.IOException;
import java.io.InputStream;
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
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* JADX INFO: loaded from: classes5.dex */
public class SecureSSLSocketFactory extends SSLSocketFactory {

    @Deprecated
    public static final X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = new BrowserCompatHostnameVerifier();

    @Deprecated
    public static final X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = new StrictHostnameVerifier();

    /* JADX INFO: renamed from: i */
    private static final String f53836i = SecureSSLSocketFactory.class.getSimpleName();

    /* JADX INFO: renamed from: j */
    private static volatile SecureSSLSocketFactory f53837j = null;

    /* JADX INFO: renamed from: a */
    private SSLContext f53838a;

    /* JADX INFO: renamed from: b */
    private SSLSocket f53839b;

    /* JADX INFO: renamed from: c */
    private Context f53840c;

    /* JADX INFO: renamed from: d */
    private String[] f53841d;

    /* JADX INFO: renamed from: e */
    private X509TrustManager f53842e;

    /* JADX INFO: renamed from: f */
    private String[] f53843f;

    /* JADX INFO: renamed from: g */
    private String[] f53844g;

    /* JADX INFO: renamed from: h */
    private String[] f53845h;

    public SecureSSLSocketFactory(InputStream inputStream, String str) throws NoSuchAlgorithmException, IOException, KeyManagementException, CertificateException, KeyStoreException, IllegalArgumentException {
        this.f53838a = null;
        this.f53839b = null;
        this.f53838a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f53838a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m57468a(X509TrustManager x509TrustManager) {
        C12777g.m57540c(f53836i, "ssf update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f53837j = new SecureSSLSocketFactory(x509TrustManager);
        } catch (KeyManagementException unused) {
            C12777g.m57539b(f53836i, "KeyManagementException");
        } catch (NoSuchAlgorithmException unused2) {
            C12777g.m57539b(f53836i, "NoSuchAlgorithmException");
        }
        C12777g.m57537a(f53836i, "update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public static SecureSSLSocketFactory getInstance(Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C12773c.m57517a(context);
        if (f53837j == null) {
            synchronized (SecureSSLSocketFactory.class) {
                try {
                    if (f53837j == null) {
                        f53837j = new SecureSSLSocketFactory(context);
                    }
                } finally {
                }
            }
        }
        if (f53837j.f53840c == null && context != null) {
            f53837j.setContext(context);
        }
        C12777g.m57537a(f53836i, "getInstance: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return f53837j;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) throws IOException {
        C12777g.m57540c(f53836i, "createSocket: host , port");
        Socket socketCreateSocket = this.f53838a.getSocketFactory().createSocket(str, i);
        if (socketCreateSocket instanceof SSLSocket) {
            m57467a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f53839b = sSLSocket;
            this.f53841d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f53843f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f53842e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f53840c;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    public String[] getProtocols() {
        return this.f53845h;
    }

    public SSLContext getSslContext() {
        return this.f53838a;
    }

    public SSLSocket getSslSocket() {
        return this.f53839b;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f53841d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f53844g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f53842e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f53843f = strArr;
    }

    public void setContext(Context context) {
        this.f53840c = context.getApplicationContext();
    }

    public void setProtocols(String[] strArr) {
        this.f53845h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f53838a = sSLContext;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f53844g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f53842e = x509TrustManager;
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
        C12777g.m57540c(f53836i, "createSocket s host port autoClose");
        Socket socketCreateSocket = this.f53838a.getSocketFactory().createSocket(socket, str, i, z);
        if (socketCreateSocket instanceof SSLSocket) {
            m57467a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f53839b = sSLSocket;
            this.f53841d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    /* JADX INFO: renamed from: a */
    private void m57467a(Socket socket) {
        boolean z;
        boolean z2 = true;
        if (C12771a.m57505a(this.f53845h)) {
            z = false;
        } else {
            C12777g.m57540c(f53836i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f53845h);
            z = true;
        }
        if (C12771a.m57505a(this.f53844g) && C12771a.m57505a(this.f53843f)) {
            z2 = false;
        } else {
            C12777g.m57540c(f53836i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!C12771a.m57505a(this.f53844g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f53844g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f53843f);
            }
        }
        if (!z) {
            C12777g.m57540c(f53836i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z2) {
            return;
        }
        C12777g.m57540c(f53836i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    private SecureSSLSocketFactory(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException {
        this.f53838a = null;
        this.f53839b = null;
        if (context == null) {
            C12777g.m57539b(f53836i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager secureX509SingleInstance = SecureX509SingleInstance.getInstance(context);
        this.f53842e = secureX509SingleInstance;
        this.f53838a.init(null, new X509TrustManager[]{secureX509SingleInstance}, null);
    }

    public SecureSSLSocketFactory(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f53838a = null;
        this.f53839b = null;
        this.f53838a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f53838a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }
}
