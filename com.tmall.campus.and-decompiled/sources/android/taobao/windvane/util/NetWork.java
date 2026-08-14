package android.taobao.windvane.util;

import android.content.Context;
import android.text.TextUtils;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes.dex */
public class NetWork {
    public static HttpHost getHttpsProxyInfo(Context context) {
        String property = System.getProperty("https.proxyHost");
        String property2 = System.getProperty("https.proxyPort");
        if (TextUtils.isEmpty(property)) {
            return null;
        }
        return new HttpHost(property, Integer.parseInt(property2));
    }
}
