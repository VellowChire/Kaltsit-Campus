package anet.channel.util;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes.dex */
public class HttpSslUtil {
    public static SSLSocketFactory sslSocketFactory;
    public static HostnameVerifier verifier;

    public static SSLSocketFactory getSSLSocketFactory() {
        return sslSocketFactory;
    }

    public static HostnameVerifier getHostnameVerifier() {
        return verifier;
    }
}
