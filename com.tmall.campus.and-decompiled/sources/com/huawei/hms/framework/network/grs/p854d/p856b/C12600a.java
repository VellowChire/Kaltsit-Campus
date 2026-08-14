package com.huawei.hms.framework.network.grs.p854d.p856b;

import android.content.Context;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.ssl.SecureX509TrustManager;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.d.b.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12600a {
    /* JADX INFO: renamed from: a */
    public static HostnameVerifier m56644a() {
        return new StrictHostnameVerifier();
    }

    /* JADX INFO: renamed from: a */
    public static SSLSocketFactory m56645a(Context context) {
        try {
            return new SecureSSLSocketFactory(new SecureX509TrustManager(context.getAssets().open("grs_sp.bks"), ""));
        } catch (IOException | KeyManagementException | NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }
}
