package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.C12771a;
import com.huawei.secure.android.common.ssl.util.C12773c;
import com.huawei.secure.android.common.ssl.util.C12777g;
import java.io.IOException;
import java.io.InputStream;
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
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* JADX INFO: loaded from: classes5.dex */
public class SecureApacheSSLSocketFactory extends SSLSocketFactory {
    public static final X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER = new BrowserCompatHostnameVerifier();
    public static final X509HostnameVerifier STRICT_HOSTNAME_VERIFIER = new StrictHostnameVerifier();

    /* JADX INFO: renamed from: i */
    private static final String f53826i = SecureApacheSSLSocketFactory.class.getSimpleName();

    /* JADX INFO: renamed from: j */
    private static volatile SecureApacheSSLSocketFactory f53827j = null;

    /* JADX INFO: renamed from: a */
    private SSLContext f53828a;

    /* JADX INFO: renamed from: b */
    private SSLSocket f53829b;

    /* JADX INFO: renamed from: c */
    private Context f53830c;

    /* JADX INFO: renamed from: d */
    private String[] f53831d;

    /* JADX INFO: renamed from: e */
    private X509TrustManager f53832e;

    /* JADX INFO: renamed from: f */
    private String[] f53833f;

    /* JADX INFO: renamed from: g */
    private String[] f53834g;

    /* JADX INFO: renamed from: h */
    private String[] f53835h;

    private SecureApacheSSLSocketFactory(KeyStore keyStore) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException {
        super(keyStore);
        this.f53829b = null;
    }

    /* JADX INFO: renamed from: a */
    public static void m57466a(X509TrustManager x509TrustManager) {
        C12777g.m57540c(f53826i, "sasf update socket factory trust manager");
        try {
            f53827j = new SecureApacheSSLSocketFactory((KeyStore) null, x509TrustManager);
        } catch (IOException unused) {
            C12777g.m57539b(f53826i, "IOException");
        } catch (KeyManagementException unused2) {
            C12777g.m57539b(f53826i, "KeyManagementException");
        } catch (KeyStoreException unused3) {
            C12777g.m57539b(f53826i, "KeyStoreException");
        } catch (NoSuchAlgorithmException unused4) {
            C12777g.m57539b(f53826i, "NoSuchAlgorithmException");
        } catch (UnrecoverableKeyException unused5) {
            C12777g.m57539b(f53826i, "UnrecoverableKeyException");
        } catch (CertificateException unused6) {
            C12777g.m57539b(f53826i, "CertificateException");
        }
    }

    public static SecureApacheSSLSocketFactory getInstance(KeyStore keyStore, Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        C12773c.m57517a(context);
        if (f53827j == null) {
            synchronized (SecureApacheSSLSocketFactory.class) {
                try {
                    if (f53827j == null) {
                        f53827j = new SecureApacheSSLSocketFactory(keyStore, context);
                    }
                } finally {
                }
            }
        }
        return f53827j;
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        C12777g.m57540c(f53826i, "createSocket: socket host port autoClose");
        Socket socketCreateSocket = this.f53828a.getSocketFactory().createSocket(socket, str, i, z);
        if (socketCreateSocket instanceof SSLSocket) {
            m57465a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f53829b = sSLSocket;
            this.f53831d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public String[] getBlackCiphers() {
        return this.f53833f;
    }

    public X509Certificate[] getChain() {
        X509TrustManager x509TrustManager = this.f53832e;
        return x509TrustManager instanceof SecureX509TrustManager ? ((SecureX509TrustManager) x509TrustManager).getChain() : new X509Certificate[0];
    }

    public Context getContext() {
        return this.f53830c;
    }

    public String[] getProtocols() {
        return this.f53835h;
    }

    public SSLContext getSslContext() {
        return this.f53828a;
    }

    public SSLSocket getSslSocket() {
        return this.f53829b;
    }

    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f53831d;
        return strArr != null ? strArr : new String[0];
    }

    public String[] getWhiteCiphers() {
        return this.f53834g;
    }

    public X509TrustManager getX509TrustManager() {
        return this.f53832e;
    }

    public void setBlackCiphers(String[] strArr) {
        this.f53833f = strArr;
    }

    public void setContext(Context context) {
        this.f53830c = context.getApplicationContext();
    }

    public void setProtocols(String[] strArr) {
        this.f53835h = strArr;
    }

    public void setSslContext(SSLContext sSLContext) {
        this.f53828a = sSLContext;
    }

    public void setSslSocket(SSLSocket sSLSocket) {
        this.f53829b = sSLSocket;
    }

    public void setWhiteCiphers(String[] strArr) {
        this.f53834g = strArr;
    }

    public void setX509TrustManager(X509TrustManager x509TrustManager) {
        this.f53832e = x509TrustManager;
    }

    private SecureApacheSSLSocketFactory(KeyStore keyStore, Context context) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        super(keyStore);
        this.f53829b = null;
        if (context == null) {
            C12777g.m57539b(f53826i, "SecureSSLSocketFactory: context is null");
            return;
        }
        setContext(context);
        setSslContext(SSLUtil.setSSLContext());
        SecureX509TrustManager secureX509SingleInstance = SecureX509SingleInstance.getInstance(context);
        this.f53832e = secureX509SingleInstance;
        this.f53828a.init(null, new X509TrustManager[]{secureX509SingleInstance}, null);
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        C12777g.m57540c(f53826i, "createSocket: ");
        Socket socketCreateSocket = this.f53828a.getSocketFactory().createSocket();
        if (socketCreateSocket instanceof SSLSocket) {
            m57465a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f53829b = sSLSocket;
            this.f53831d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    /* JADX INFO: renamed from: a */
    private void m57465a(Socket socket) {
        boolean z;
        boolean z2 = true;
        if (C12771a.m57505a(this.f53835h)) {
            z = false;
        } else {
            C12777g.m57540c(f53826i, "set protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket, this.f53835h);
            z = true;
        }
        if (C12771a.m57505a(this.f53834g) && C12771a.m57505a(this.f53833f)) {
            z2 = false;
        } else {
            C12777g.m57540c(f53826i, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.setEnabledProtocols(sSLSocket);
            if (!C12771a.m57505a(this.f53834g)) {
                SSLUtil.setWhiteListCipherSuites(sSLSocket, this.f53834g);
            } else {
                SSLUtil.setBlackListCipherSuites(sSLSocket, this.f53833f);
            }
        }
        if (!z) {
            C12777g.m57540c(f53826i, "set default protocols");
            SSLUtil.setEnabledProtocols((SSLSocket) socket);
        }
        if (z2) {
            return;
        }
        C12777g.m57540c(f53826i, "set default cipher suites");
        SSLUtil.setEnableSafeCipherSuites((SSLSocket) socket);
    }

    public SecureApacheSSLSocketFactory(KeyStore keyStore, InputStream inputStream, String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        super(keyStore);
        this.f53829b = null;
        this.f53828a = SSLUtil.setSSLContext();
        HiCloudX509TrustManager hiCloudX509TrustManager = new HiCloudX509TrustManager(inputStream, str);
        setX509TrustManager(hiCloudX509TrustManager);
        this.f53828a.init(null, new X509TrustManager[]{hiCloudX509TrustManager}, null);
    }

    public SecureApacheSSLSocketFactory(KeyStore keyStore, X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyManagementException, KeyStoreException, CertificateException, IllegalArgumentException {
        super(keyStore);
        this.f53829b = null;
        this.f53828a = SSLUtil.setSSLContext();
        setX509TrustManager(x509TrustManager);
        this.f53828a.init(null, new X509TrustManager[]{x509TrustManager}, null);
    }
}
