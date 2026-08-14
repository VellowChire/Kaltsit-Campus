package com.mobile.auth;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
public abstract class O00O0o0 extends SSLSocketFactory {
    protected SSLSocketFactory O000000o = HttpsURLConnection.getDefaultSSLSocketFactory();
}
