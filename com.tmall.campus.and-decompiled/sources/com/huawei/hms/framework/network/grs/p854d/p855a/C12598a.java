package com.huawei.hms.framework.network.grs.p854d.p855a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.p854d.C12597a;
import com.huawei.hms.framework.network.grs.p854d.p856b.C12600a;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.d.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12598a {
    /* JADX INFO: renamed from: a */
    public static HttpsURLConnection m56639a(String str, Context context, String str2) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpsURLConnection)) {
            Logger.m56461w("URLConnectionHelper", "urlConnection is not an instance of HttpsURLConnection");
            return null;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        try {
            httpsURLConnection.setSSLSocketFactory(C12600a.m56645a(context));
            httpsURLConnection.setHostnameVerifier(C12600a.m56644a());
        } catch (IllegalArgumentException unused) {
            Logger.m56461w("URLConnectionHelper", "init https ssl socket failed.");
        }
        httpsURLConnection.setConnectTimeout(10000);
        httpsURLConnection.setReadTimeout(10000);
        String strM56638b = C12597a.m56638b(context, "NetworkKit-grs", str2);
        Logger.m56452d("URLConnectionHelper", "request to grs server with a User-Agent header is:" + strM56638b);
        httpsURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, strM56638b);
        return httpsURLConnection;
    }
}
