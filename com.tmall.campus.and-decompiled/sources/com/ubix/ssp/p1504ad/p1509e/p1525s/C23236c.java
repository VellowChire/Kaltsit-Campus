package com.ubix.ssp.p1504ad.p1509e.p1525s;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Base64;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.s.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23236c {

    /* JADX INFO: renamed from: a */
    private static int f72539a = 10000;

    /* JADX INFO: renamed from: a */
    private C23237d m79624a(HttpURLConnection httpURLConnection) throws IOException {
        C23237d c23237d = new C23237d();
        c23237d.f72542c = httpURLConnection.getResponseCode();
        c23237d.f72543d = httpURLConnection.getContentLength();
        c23237d.f72540a = httpURLConnection.getInputStream();
        c23237d.f72541b = httpURLConnection.getErrorStream();
        String contentEncoding = httpURLConnection.getContentEncoding();
        c23237d.f72546g = contentEncoding;
        if (TextUtils.isEmpty(contentEncoding) || !c23237d.f72546g.toLowerCase().equals("gzip")) {
            c23237d.f72545f = m79630a(httpURLConnection.getInputStream());
        } else {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(c23237d.f72540a);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = gZIPInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            c23237d.f72545f = byteArrayOutputStream.toByteArray();
        }
        try {
            if (httpURLConnection.getInputStream() != null) {
                httpURLConnection.getInputStream().close();
            }
            if (httpURLConnection.getErrorStream() != null) {
                httpURLConnection.getErrorStream().close();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return c23237d;
    }

    /* JADX INFO: renamed from: a */
    private C23237d m79625a(HttpURLConnection httpURLConnection, Exception exc) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        C23237d c23237d = new C23237d();
        c23237d.f72544e = exc;
        return c23237d;
    }

    /* JADX INFO: renamed from: a */
    public static HttpURLConnection m79626a(String str) {
        return m79627a(str, "GET", f72539a, null, true);
    }

    /* JADX INFO: renamed from: a */
    public static HttpURLConnection m79627a(String str, String str2, int i, Map<String, String> map, boolean z) throws ProtocolException {
        URL url = new URL(str);
        try {
            if (TrafficStats.getThreadStatsTag() == -1) {
                TrafficStats.setThreadStatsTag(1);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (str.startsWith("https")) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                httpsURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, C23158b.f71791j);
                httpsURLConnection.setHostnameVerifier(new C23238e());
                httpsURLConnection.setInstanceFollowRedirects(true);
                httpsURLConnection.setConnectTimeout(i);
                httpsURLConnection.setReadTimeout(i);
                httpsURLConnection.setRequestMethod(str2);
                if (str2 == "POST") {
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setUseCaches(false);
                }
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        httpsURLConnection.setRequestProperty(str3, map.get(str3));
                    }
                }
                return z ? (HttpsURLConnection) m79631b(httpsURLConnection) : httpsURLConnection;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, C23158b.f71791j);
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setReadTimeout(i);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setRequestMethod(str2);
        if (str2 == "POST") {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
        }
        if (map != null) {
            for (String str4 : map.keySet()) {
                httpURLConnection.setRequestProperty(str4, map.get(str4));
            }
        }
        return z ? m79631b(httpURLConnection) : httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    public static HttpURLConnection m79628a(String str, String str2, Map<String, String> map) {
        return m79627a(str, str2, f72539a, map, true);
    }

    /* JADX INFO: renamed from: a */
    public static HttpURLConnection m79629a(HttpURLConnection httpURLConnection, HashMap<String, String> map) {
        HttpURLConnection httpURLConnection2;
        Exception e;
        while (true) {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode < 300 || responseCode >= 400) {
                    return httpURLConnection;
                }
                httpURLConnection2 = (HttpURLConnection) new URL(httpURLConnection.getHeaderField("Location")).openConnection();
                if (map != null) {
                    try {
                        for (String str : map.keySet()) {
                            httpURLConnection2.setRequestProperty(str, map.get(str));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        return httpURLConnection2;
                    }
                }
                httpURLConnection = httpURLConnection2;
            } catch (Exception e3) {
                httpURLConnection2 = httpURLConnection;
                e = e3;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m79630a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static HttpURLConnection m79631b(HttpURLConnection httpURLConnection) {
        return m79629a(httpURLConnection, (HashMap<String, String>) null);
    }

    /* JADX INFO: renamed from: a */
    public C23237d m79632a(String str, Map<String, String> map) {
        HttpURLConnection httpURLConnectionM79628a = null;
        try {
            C23329t.m80216b("requestURL=" + str);
            httpURLConnectionM79628a = m79628a(str, "GET", map);
            return m79624a(httpURLConnectionM79628a);
        } catch (Exception e) {
            return m79625a(httpURLConnectionM79628a, e);
        }
    }

    /* JADX INFO: renamed from: a */
    public C23237d m79633a(String str, byte[] bArr, Map<String, String> map) {
        HttpURLConnection httpURLConnectionM79627a = null;
        try {
            httpURLConnectionM79627a = m79627a(str, "POST", 10000, map, false);
            httpURLConnectionM79627a.setRequestProperty(Constants.Protocol.CONTENT_ENCODING, "gzip");
            httpURLConnectionM79627a.setRequestProperty("Accept-Encoding", "gzip");
            httpURLConnectionM79627a.setRequestProperty("U-SEC-Encoding", "base64");
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(httpURLConnectionM79627a.getOutputStream());
            try {
                gZIPOutputStream.write(Base64.encode(bArr, 0));
                gZIPOutputStream.flush();
                gZIPOutputStream.finish();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return m79624a(httpURLConnectionM79627a);
        } catch (Exception e) {
            e.printStackTrace();
            return m79625a(httpURLConnectionM79627a, e);
        }
    }
}
