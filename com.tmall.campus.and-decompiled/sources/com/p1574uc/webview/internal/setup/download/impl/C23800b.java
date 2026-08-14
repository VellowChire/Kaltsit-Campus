package com.p1574uc.webview.internal.setup.download.impl;

import android.text.TextUtils;
import com.p1574uc.webview.base.Log;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.download.impl.b */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23800b {

    /* JADX INFO: renamed from: a */
    int f74631a = 5000;

    /* JADX INFO: renamed from: b */
    int f74632b = 5000;

    /* JADX INFO: renamed from: c */
    Map<String, String> f74633c = null;

    /* JADX INFO: renamed from: d */
    int f74634d = 0;

    /* JADX INFO: renamed from: e */
    long f74635e = 0;

    /* JADX INFO: renamed from: f */
    long f74636f = 0;

    /* JADX INFO: renamed from: g */
    private String f74637g;

    /* JADX INFO: renamed from: h */
    private a f74638h;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.download.impl.b$a */
    /* JADX INFO: compiled from: U4Source */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo82090a(InputStream inputStream);
    }

    public C23800b(String str, a aVar) {
        this.f74637g = str;
        this.f74638h = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m82094a() {
        return this.f74638h == null ? m82093a(this.f74637g, null) : m82092a(this.f74637g);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m82095b() {
        int i = this.f74634d;
        return i >= 200 && i <= 303;
    }

    /* JADX INFO: renamed from: a */
    private boolean m82093a(String str, URL url) {
        HttpURLConnection httpURLConnectionM82091a;
        Log.m81515d("UpdRequest", "startHead url:" + str + ", ref:" + url);
        try {
            httpURLConnectionM82091a = m82091a(str, url, true);
        } catch (Throwable th) {
            th = th;
            httpURLConnectionM82091a = null;
        }
        try {
            httpURLConnectionM82091a.connect();
            this.f74634d = httpURLConnectionM82091a.getResponseCode();
            if (!m82095b()) {
                Log.m81515d("UpdRequest", "startHead failed, httpCode:" + this.f74634d);
                try {
                    httpURLConnectionM82091a.disconnect();
                } catch (Throwable unused) {
                }
                return false;
            }
            switch (this.f74634d) {
                case 300:
                case 301:
                case 302:
                case 303:
                    String headerField = httpURLConnectionM82091a.getHeaderField("Location");
                    if (TextUtils.isEmpty(headerField)) {
                        Log.m81515d("UpdRequest", "startHead failed, location is empty");
                        try {
                            httpURLConnectionM82091a.disconnect();
                            break;
                        } catch (Throwable unused2) {
                        }
                        return false;
                    }
                    boolean zM82093a = m82093a(headerField, new URL(url, str));
                    try {
                        httpURLConnectionM82091a.disconnect();
                        break;
                    } catch (Throwable unused3) {
                    }
                    return zM82093a;
                default:
                    long contentLength = httpURLConnectionM82091a.getContentLength();
                    this.f74635e = contentLength;
                    if (contentLength > 0) {
                        this.f74636f = httpURLConnectionM82091a.getLastModified();
                        try {
                            httpURLConnectionM82091a.disconnect();
                            break;
                        } catch (Throwable unused4) {
                        }
                        return true;
                    }
                    Log.m81515d("UpdRequest", "startHead failed, invalid size:" + this.f74635e);
                    try {
                        httpURLConnectionM82091a.disconnect();
                        break;
                    } catch (Throwable unused5) {
                    }
                    return false;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                Log.m81516d("UpdRequest", "startHead failed", th);
                if (httpURLConnectionM82091a != null) {
                    try {
                        httpURLConnectionM82091a.disconnect();
                    } catch (Throwable unused6) {
                    }
                }
                return false;
            } catch (Throwable th3) {
                if (httpURLConnectionM82091a != null) {
                    try {
                        httpURLConnectionM82091a.disconnect();
                    } catch (Throwable unused7) {
                    }
                }
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m82092a(String str) {
        Log.m81515d("UpdRequest", "start url:".concat(String.valueOf(str)));
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnectionM82091a = m82091a(str, null, false);
            httpURLConnectionM82091a.connect();
            this.f74634d = httpURLConnectionM82091a.getResponseCode();
            if (!m82095b()) {
                Log.m81515d("UpdRequest", "start failed, error httpCode:" + this.f74634d);
                try {
                    httpURLConnectionM82091a.disconnect();
                } catch (Throwable unused) {
                }
                return false;
            }
            this.f74635e = httpURLConnectionM82091a.getContentLength();
            this.f74636f = httpURLConnectionM82091a.getLastModified();
            this.f74638h.mo82090a(httpURLConnectionM82091a.getInputStream());
            try {
                httpURLConnectionM82091a.disconnect();
                return true;
            } catch (Throwable unused2) {
                return true;
            }
        } catch (Throwable th) {
            try {
                Log.m81516d("UpdRequest", "start failed", th);
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused3) {
                    }
                }
                return false;
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused4) {
                    }
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m82091a(String str, URL url, boolean z) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(url, str).openConnection();
        if (z) {
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestMethod("HEAD");
        } else {
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestMethod("GET");
        }
        httpURLConnection.setConnectTimeout(this.f74631a);
        httpURLConnection.setReadTimeout(this.f74632b);
        Map<String, String> map = this.f74633c;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        return httpURLConnection;
    }
}
