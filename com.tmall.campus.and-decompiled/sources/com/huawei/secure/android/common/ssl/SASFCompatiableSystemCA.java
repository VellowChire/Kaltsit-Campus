package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.C12771a;
import com.huawei.secure.android.common.ssl.util.C12773c;
import com.huawei.secure.android.common.ssl.util.C12777g;
import java.io.IOException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
public class SASFCompatiableSystemCA extends SSLSocketFactory {

    /* JADX INFO: renamed from: i */
    private static final String f53796i = "SASFCompatiableSystemCA";

    /* JADX INFO: renamed from: j */
    private static volatile SASFCompatiableSystemCA f53797j;

    /* JADX INFO: renamed from: a */
    private SSLContext f53798a;

    /* JADX INFO: renamed from: b */
    private SSLSocket f53799b;

    /* JADX INFO: renamed from: c */
    private Context f53800c;

    /* JADX INFO: renamed from: d */
    private String[] f53801d;

    /* JADX INFO: renamed from: e */
    private X509TrustManager f53802e;

    /* JADX INFO: renamed from: f */
    private String[] f53803f;

    /* JADX INFO: renamed from: g */
    private String[] f53804g;

    /* JADX INFO: renamed from: h */
    private String[] f53805h;

    private SASFCompatiableSystemCA(KeyStore keyStore) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException {
        super(keyStore);
        this.f53799b = null;
    }

    /* JADX INFO: renamed from: a */
    public static void m57462a(X509TrustManager x509TrustManager) {
        C12777g.m57540c(f53796i, "sasfc update socket factory trust manager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            f53797j = new SASFCompatiableSystemCA((KeyStore) null, x509TrustManager);
        } catch (KeyManagementException unused) {
            C12777g.m57539b(f53796i, "KeyManagementException");
        } catch (KeyStoreException unused2) {
            C12777g.m57539b(f53796i, "KeyStoreException");
        } catch (NoSuchAlgorithmException unused3) {
            C12777g.m57539b(f53796i, "NoSuchAlgorithmException");
        } catch (UnrecoverableKeyException unused4) {
            C12777g.m57539b(f53796i, "UnrecoverableKeyException");
        }
        C12777g.m57537a(f53796i, "sasf system ca update: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
    }

    public static SASFCompatiableSystemCA getInstance(KeyStore keyStore, Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        C12773c.m57517a(context);
        if (f53797j == null) {
            synchronized (SecureApacheSSLSocketFactory.class) {
                try {
                    if (f53797j == null) {
                        f53797j = new SASFCompatiableSystemCA(keyStore, context);
                    }
                } finally {
                }
            }
        }
        return f53797j;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        C12777g.m57540c(f53796i, "createSocket: socket host port autoClose");
        Socket socketCreateSocket = this.f53798a.getSocketFactory().createSocket(socket, str, i, z);
        if (socketCreateSocket instanceof SSLSocket) {
            m57461a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f53799b = sSLSocket;
            this.f53801d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f53803f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f53802e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f53800c;
    }

    public String[] getProtocols() {
        return this.f53805h;
    }

    public SSLContext getSslContext() {
        return this.f53798a;
    }

    public SSLSocket getSslSocket() {
        return this.f53799b;
    }

    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f53801d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f53804g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f53802e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f53803f = strArr;
    }

    public void setContext(Context context) {
        this.f53800c = context.getApplicationContext();
    }

    public void setProtocols(String[] strArr) {
        this.f53805h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f53798a = sSLContext;
    }

    public void setSslSocket(SSLSocket sSLSocket) {
        this.f53799b = sSLSocket;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f53804g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f53802e = x509TrustManager;
    }

    private SASFCompatiableSystemCA(KeyStore keyStore, Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        super(keyStore);
        this.f53799b = null;
        if (context == null) {
            C12777g.m57539b(f53796i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager sSFSecureX509SingleInstance = SSFSecureX509SingleInstance.getInstance(context);
        this.f53802e = sSFSecureX509SingleInstance;
        this.f53798a.init(null, new X509TrustManager[]{sSFSecureX509SingleInstance}, null);
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        C12777g.m57540c(f53796i, "createSocket: ");
        Socket socketCreateSocket = this.f53798a.getSocketFactory().createSocket();
        if (socketCreateSocket instanceof SSLSocket) {
            m57461a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f53799b = sSLSocket;
            this.f53801d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    /* JADX INFO: renamed from: a */
    private void m57461a(Socket socket) {
        boolean z;
        boolean z2 = true;
        if (C12771a.m57505a(this.f53805h)) {
            z = false;
        } else {
            C12777g.m57540c(f53796i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f53805h);
            z = true;
        }
        if (C12771a.m57505a(this.f53804g) && C12771a.m57505a(this.f53803f)) {
            z2 = false;
        } else {
            C12777g.m57540c(f53796i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!C12771a.m57505a(this.f53804g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f53804g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f53803f);
            }
        }
        if (!z) {
            C12777g.m57540c(f53796i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z2) {
            return;
        }
        C12777g.m57540c(f53796i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    public SASFCompatiableSystemCA(KeyStore keyStore, X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException, IllegalArgumentException {
        super(keyStore);
        this.f53799b = null;
        this.f53798a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f53798a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }
}
