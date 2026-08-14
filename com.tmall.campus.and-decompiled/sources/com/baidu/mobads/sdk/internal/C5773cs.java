package com.baidu.mobads.sdk.internal;

import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.text.TextUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cs */
/* JADX INFO: loaded from: classes2.dex */
public class C5773cs {

    /* JADX INFO: renamed from: a */
    private static volatile C5773cs f21509a;

    /* JADX INFO: renamed from: b */
    private boolean f21510b;

    private C5773cs() {
    }

    /* JADX INFO: renamed from: a */
    public static C5773cs m18423a() {
        if (f21509a == null) {
            synchronized (C5773cs.class) {
                try {
                    if (f21509a == null) {
                        f21509a = new C5773cs();
                    }
                } finally {
                }
            }
        }
        return f21509a;
    }

    /* JADX INFO: renamed from: a */
    public void m18429a(boolean z) {
        this.f21510b = z;
    }

    /* JADX INFO: renamed from: b */
    public boolean m18431b() {
        return this.f21510b;
    }

    /* JADX INFO: renamed from: a */
    public Boolean m18425a(String str) {
        return m18424a(str, "http:");
    }

    /* JADX INFO: renamed from: b */
    public Boolean m18430b(String str) {
        return m18424a(str, "https:");
    }

    /* JADX INFO: renamed from: c */
    public String m18432c(String str) {
        return m18425a(str).booleanValue() ? str.replaceFirst("(?i)http", "https") : str;
    }

    /* JADX INFO: renamed from: d */
    public Boolean m18433d(String str) {
        return Boolean.valueOf(m18424a(str, WVUCWebViewClient.SCHEME_SMS).booleanValue() || m18424a(str, "smsto:").booleanValue() || m18424a(str, "mms:").booleanValue());
    }

    /* JADX INFO: renamed from: a */
    private Boolean m18424a(String str, String str2) {
        boolean z = false;
        if (str != null && str.trim().toLowerCase(Locale.getDefault()).indexOf(str2) == 0) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: e */
    public String m18434e(String str) {
        try {
            String path = new URI(str).getPath();
            return path.substring(path.lastIndexOf(47) + 1, path.length());
        } catch (URISyntaxException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public HttpURLConnection m18427a(URL url) throws IOException {
        if (url.getProtocol().toLowerCase().equals("https")) {
            return (HttpsURLConnection) url.openConnection();
        }
        return (HttpURLConnection) url.openConnection();
    }

    /* JADX INFO: renamed from: f */
    public boolean m18435f(String str) {
        return TextUtils.isEmpty(str) || !str.contains("/thefatherofsalmon.com");
    }

    /* JADX INFO: renamed from: g */
    public String m18436g(String str) {
        if (str == null) {
            return null;
        }
        return (m18425a(str).booleanValue() || m18430b(str).booleanValue()) ? str.split("\\?")[0] : str;
    }

    /* JADX INFO: renamed from: h */
    public String m18437h(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = (m18425a(str).booleanValue() || m18430b(str).booleanValue()) ? str.split("\\?") : null;
        if (strArrSplit == null || strArrSplit.length < 2) {
            return null;
        }
        return strArrSplit[1];
    }

    /* JADX INFO: renamed from: i */
    public void m18438i(String str) {
        new C5707an(str).m17989b();
    }

    /* JADX INFO: renamed from: a */
    public String m18426a(String str, HashMap<String, String> map) {
        StringBuilder sb = new StringBuilder(str);
        if (map == null || map.isEmpty()) {
            return sb.toString();
        }
        sb.append("?");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                sb.append("&");
            } catch (Exception e) {
                C5743bv.m18291a().m18307c(e);
            }
        }
        return sb.toString().substring(0, r3.length() - 1);
    }

    /* JADX INFO: renamed from: a */
    public void m18428a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.getInputStream().close();
            } catch (Throwable unused) {
            }
            try {
                httpURLConnection.getOutputStream().close();
            } catch (Throwable unused2) {
            }
            try {
                httpURLConnection.disconnect();
            } catch (Throwable unused3) {
            }
        }
    }
}
