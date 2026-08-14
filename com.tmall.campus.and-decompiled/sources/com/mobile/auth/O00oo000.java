package com.mobile.auth;

import android.net.Network;
import android.net.SSLCertificateSocketFactory;
import com.cmic.sso.sdk.C11513a;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
public class O00oo000 extends O00O0o0 {
    private static final String[] O00000o0 = {"TLSv1.2"};
    private final HttpsURLConnection O00000oO;
    private final Network O00000oo;
    private final C11513a O0000O0o;
    private final String O00000o = O00oo000.class.getSimpleName();
    HostnameVerifier O00000Oo = HttpsURLConnection.getDefaultHostnameVerifier();

    public O00oo000(HttpsURLConnection httpsURLConnection, Network network, C11513a c11513a) {
        this.O00000oO = httpsURLConnection;
        this.O00000oo = network;
        this.O0000O0o = c11513a;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) throws IOException {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        String requestProperty = this.O00000oO.getRequestProperty("Host");
        if (requestProperty != null) {
            str = requestProperty;
        }
        O0O0O.O00000Oo(this.O00000o, "customized createSocket. host: " + str);
        O0O0O.O00000Oo(this.O00000o, "plainSocket localAddress: " + socket.getLocalAddress().getHostAddress());
        if (z) {
            O0O0O.O00000Oo(this.O00000o, "plainSocket close");
            socket.close();
        }
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        SSLSocket sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket();
        Network network = this.O00000oo;
        if (network != null) {
            network.bindSocket(sSLSocket);
        }
        sSLSocket.connect(socket.getRemoteSocketAddress());
        this.O0000O0o.m55682a("socketip", sSLSocket.getLocalAddress().getHostAddress());
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        O0O0O.O00000Oo(this.O00000o, "Setting SNI hostname");
        sSLCertificateSocketFactory.setHostname(sSLSocket, str);
        SSLSession session = sSLSocket.getSession();
        if (!this.O00000Oo.verify(str, session)) {
            throw new SSLPeerUnverifiedException("Cannot verify hostname: " + str);
        }
        O0O0O.O00000Oo(this.O00000o, "Established " + session.getProtocol() + " connection with " + session.getPeerHost() + " using " + session.getCipherSuite());
        return sSLSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return new String[0];
    }
}
