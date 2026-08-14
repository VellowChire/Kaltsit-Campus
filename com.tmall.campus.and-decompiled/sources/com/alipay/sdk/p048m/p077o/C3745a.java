package com.alipay.sdk.p048m.p077o;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p089w.C3789b;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.accs.utl.UtilityImpl;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.CookieManager;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.alipay.sdk.m.o.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3745a {

    /* JADX INFO: renamed from: a */
    public static final String f5386a = "msp";

    /* JADX INFO: renamed from: b */
    public static final String f5387b = "application/octet-stream;binary/octet-stream";

    /* JADX INFO: renamed from: c */
    public static final CookieManager f5388c = new CookieManager();

    /* JADX INFO: renamed from: com.alipay.sdk.m.o.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f5389a;

        /* JADX INFO: renamed from: b */
        public final byte[] f5390b;

        /* JADX INFO: renamed from: c */
        public final Map<String, String> f5391c;

        public a(String str, Map<String, String> map, byte[] bArr) {
            this.f5389a = str;
            this.f5390b = bArr;
            this.f5391c = map;
        }

        public String toString() {
            return String.format("<UrlConnectionConfigure url=%s headers=%s>", this.f5389a, this.f5391c);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.o.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Map<String, List<String>> f5392a;

        /* JADX INFO: renamed from: b */
        public final String f5393b;

        /* JADX INFO: renamed from: c */
        public final byte[] f5394c;

        public b(Map<String, List<String>> map, String str, byte[] bArr) {
            this.f5392a = map;
            this.f5393b = str;
            this.f5394c = bArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b m2781a(Context context, a aVar) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Throwable th2;
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        URL url;
        if (context == null) {
            return null;
        }
        try {
            C3777e.m2959d(C3721a.f5176A, "conn config: " + aVar);
            url = new URL(aVar.f5389a);
            Proxy proxyM2784b = m2784b(context);
            C3777e.m2959d(C3721a.f5176A, "conn proxy: " + proxyM2784b);
            httpURLConnection = proxyM2784b != null ? (HttpURLConnection) url.openConnection(proxyM2784b) : (HttpURLConnection) url.openConnection();
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
        try {
            System.setProperty("http.keepAlive", "false");
            if (httpURLConnection instanceof HttpsURLConnection) {
            }
            CookieManager cookieManager = f5388c;
            if (cookieManager.getCookieStore().getCookies().size() > 0) {
                httpURLConnection.setRequestProperty("Cookie", TextUtils.join(";", cookieManager.getCookieStore().getCookies()));
            }
            httpURLConnection.setConnectTimeout(20000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, f5386a);
            byte[] bArr = aVar.f5390b;
            if (bArr == null || bArr.length <= 0) {
                httpURLConnection.setRequestMethod("GET");
            } else {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", f5387b);
                httpURLConnection.setRequestProperty("Accept-Charset", "UTF-8");
                httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                httpURLConnection.setRequestProperty("Keep-Alive", "timeout=180, max=100");
            }
            Map<String, String> map = aVar.f5391c;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
            }
            httpURLConnection.setDoInput(true);
            if ("POST".equals(httpURLConnection.getRequestMethod())) {
                httpURLConnection.setDoOutput(true);
            }
            if ("POST".equals(httpURLConnection.getRequestMethod())) {
                bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                try {
                    bufferedOutputStream.write(aVar.f5390b);
                    bufferedOutputStream.flush();
                } catch (Throwable th4) {
                    th2 = th4;
                    bufferedInputStream = null;
                    try {
                        C3777e.m2955a(th2);
                        if (httpURLConnection != null) {
                        }
                        if (bufferedInputStream != null) {
                        }
                        if (bufferedOutputStream != null) {
                        }
                        return null;
                    } finally {
                    }
                }
            } else {
                bufferedOutputStream = null;
            }
            bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
            try {
                byte[] bArrM2783a = m2783a(bufferedInputStream);
                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                String strJoin = (headerFields == null || headerFields.get(null) == null) ? null : TextUtils.join(SymbolExpUtil.SYMBOL_COMMA, headerFields.get(null));
                List<String> list = headerFields.get("Set-Cookie");
                if (list != null) {
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        List<HttpCookie> list2 = HttpCookie.parse(it.next());
                        if (list2 != null && !list2.isEmpty()) {
                            f5388c.getCookieStore().add(url.toURI(), list2.get(0));
                        }
                    }
                }
                b bVar = new b(headerFields, strJoin, bArrM2783a);
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused) {
                }
                try {
                    bufferedInputStream.close();
                } catch (Throwable unused2) {
                }
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                }
                return bVar;
            } catch (Throwable th5) {
                th2 = th5;
                C3777e.m2955a(th2);
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused4) {
                    }
                }
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable unused5) {
                    }
                }
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (Throwable unused6) {
                    }
                }
                return null;
            }
        } catch (Throwable th6) {
            th = th6;
            th2 = th;
            bufferedInputStream = null;
            bufferedOutputStream = null;
            C3777e.m2955a(th2);
            if (httpURLConnection != null) {
            }
            if (bufferedInputStream != null) {
            }
            if (bufferedOutputStream != null) {
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Proxy m2784b(Context context) {
        String strM2782a = m2782a(context);
        if (strM2782a != null && !strM2782a.contains("wap")) {
            return null;
        }
        try {
            String property = System.getProperty("https.proxyHost");
            String property2 = System.getProperty("https.proxyPort");
            if (TextUtils.isEmpty(property)) {
                return null;
            }
            return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(property, Integer.parseInt(property2)));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m2782a(Context context) {
        try {
            NetworkInfo networkInfoM3062a = C3789b.m3062a(null, context);
            if (networkInfoM3062a != null && networkInfoM3062a.isAvailable()) {
                return networkInfoM3062a.getType() == 1 ? UtilityImpl.NET_TYPE_WIFI : networkInfoM3062a.getExtraInfo().toLowerCase();
            }
        } catch (Exception unused) {
        }
        return "none";
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2783a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr, 0, 1024);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }
}
