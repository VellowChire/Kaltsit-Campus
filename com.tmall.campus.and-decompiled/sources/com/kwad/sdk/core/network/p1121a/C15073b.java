package com.kwad.sdk.core.network.p1121a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.core.network.C15081c;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.network.C15100p;
import com.kwad.sdk.core.network.C15102r;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.export.proxy.AdHttpResponseHelper;
import com.kwad.sdk.export.proxy.AdHttpResponseListener;
import com.kwad.sdk.utils.C15599by;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15073b {
    public static C15081c doGet(String str, Map<String, String> map) {
        return m68567a(str, map, true, true);
    }

    /* JADX INFO: renamed from: a */
    public static C15081c m68567a(String str, Map<String, String> map, boolean z, boolean z2) throws Throwable {
        InputStream inputStream;
        C15081c c15081c = new C15081c();
        HttpURLConnection httpURLConnection = null;
        inputStream = null;
        inputStream = null;
        InputStream inputStream2 = null;
        httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                C15102r.wrapHttpURLConnection(httpURLConnection2);
                setConnectionHeader(httpURLConnection2, map);
                httpURLConnection2.setRequestMethod("GET");
                httpURLConnection2.setRequestProperty("Accept", "application/json");
                if (z2) {
                    C15100p.m68672b(httpURLConnection2);
                }
                int responseCode = httpURLConnection2.getResponseCode();
                c15081c.code = responseCode;
                c15081c.aSW = responseCode;
                StringBuilder sb = new StringBuilder();
                if (z) {
                    inputStream2 = httpURLConnection2.getInputStream();
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStream2.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        sb.append(new String(bArr, 0, i));
                    }
                }
                c15081c.aSY = sb.toString();
                C15320b.closeQuietly(httpURLConnection2);
                C15320b.closeQuietly(inputStream2);
            } catch (Exception e) {
                e = e;
                InputStream inputStream3 = inputStream2;
                httpURLConnection = httpURLConnection2;
                inputStream = inputStream3;
                try {
                    m68568a(c15081c, e);
                    C15320b.closeQuietly(httpURLConnection);
                    C15320b.closeQuietly(inputStream);
                } catch (Throwable th) {
                    th = th;
                    C15320b.closeQuietly(httpURLConnection);
                    C15320b.closeQuietly(inputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                InputStream inputStream4 = inputStream2;
                httpURLConnection = httpURLConnection2;
                inputStream = inputStream4;
                C15320b.closeQuietly(httpURLConnection);
                C15320b.closeQuietly(inputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
        return c15081c;
    }

    private static void setConnectionHeader(HttpURLConnection httpURLConnection, Map<String, String> map) {
        if (map == null || httpURLConnection == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    public static C15081c doPost(String str, Map<String, String> map, Map<String, String> map2) {
        String strSubstring;
        if (map2 != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String strEncode = encode(entry.getValue());
                sb.append(entry.getKey());
                sb.append("=");
                sb.append(strEncode);
                sb.append("&");
            }
            strSubstring = sb.substring(0, sb.length() - 1);
        } else {
            strSubstring = null;
        }
        return m68566a(str, map, strSubstring, false);
    }

    private static String encode(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            C14994c.printStackTrace(e);
            return "";
        }
    }

    public static C15081c doPost(String str, Map<String, String> map, JSONObject jSONObject) {
        return m68566a(str, map, jSONObject != null ? jSONObject.toString() : null, true);
    }

    /* JADX INFO: renamed from: a */
    private static C15081c m68566a(String str, Map<String, String> map, String str2, boolean z) throws Throwable {
        OutputStream outputStream;
        C15081c c15081c = new C15081c();
        HttpURLConnection httpURLConnection = null;
        outputStream = null;
        outputStream = null;
        OutputStream outputStream2 = null;
        httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                C15102r.wrapHttpURLConnection(httpURLConnection2);
                httpURLConnection2.setDoInput(true);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setRequestMethod("POST");
                if (z) {
                    httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                } else {
                    httpURLConnection2.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                }
                C15100p.m68672b(httpURLConnection2);
                setConnectionHeader(httpURLConnection2, map);
                httpURLConnection2.setConnectTimeout(5000);
                httpURLConnection2.setReadTimeout(5000);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.connect();
                if (!TextUtils.isEmpty(str2)) {
                    outputStream2 = httpURLConnection2.getOutputStream();
                    outputStream2.write(str2.getBytes());
                    outputStream2.flush();
                }
                int responseCode = httpURLConnection2.getResponseCode();
                c15081c.code = responseCode;
                c15081c.aSW = responseCode;
                if (responseCode == 200) {
                    c15081c.aSY = inputStream2String(httpURLConnection2.getInputStream());
                }
                C15320b.closeQuietly(httpURLConnection2);
                C15320b.closeQuietly(outputStream2);
            } catch (Exception e) {
                e = e;
                OutputStream outputStream3 = outputStream2;
                httpURLConnection = httpURLConnection2;
                outputStream = outputStream3;
                try {
                    m68568a(c15081c, e);
                    C15320b.closeQuietly(httpURLConnection);
                    C15320b.closeQuietly(outputStream);
                } catch (Throwable th) {
                    th = th;
                    C15320b.closeQuietly(httpURLConnection);
                    C15320b.closeQuietly(outputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                OutputStream outputStream4 = outputStream2;
                httpURLConnection = httpURLConnection2;
                outputStream = outputStream4;
                C15320b.closeQuietly(httpURLConnection);
                C15320b.closeQuietly(outputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            outputStream = null;
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
        }
        return c15081c;
    }

    /* JADX INFO: renamed from: a */
    private static void m68568a(@NonNull C15081c c15081c, Exception exc) {
        int i = c15081c.code;
        if (i == 0) {
            i = -1;
        }
        c15081c.aSW = i;
        c15081c.aSX = exc;
        if (exc instanceof SocketTimeoutException) {
            C15085e c15085e = C15085e.aSZ;
            c15081c.code = c15085e.errorCode;
            c15081c.aSY = c15085e.msg;
        } else {
            c15081c.code = C15085e.aTa.errorCode;
            c15081c.aSY = C15085e.aTa.msg + "/" + C15599by.m71284y(exc);
        }
        if (C14250a.f59543pe.booleanValue()) {
            C14994c.printStackTraceOnly(exc);
        }
    }

    private static String inputStream2String(InputStream inputStream) {
        try {
            try {
                return C15326h.m69883c(inputStream);
            } catch (IOException e) {
                C14994c.printStackTraceOnly(e);
                C15320b.closeQuietly(inputStream);
                return null;
            }
        } finally {
            C15320b.closeQuietly(inputStream);
        }
    }

    /* JADX INFO: renamed from: c */
    private static long m68569c(HttpURLConnection httpURLConnection) {
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            String key = entry.getKey();
            if (key != null && HttpHeaderConstant.CONTENT_LENGTH.equals(key.toLowerCase())) {
                try {
                    return Long.parseLong(entry.getValue().get(0));
                } catch (Throwable unused) {
                    continue;
                }
            }
        }
        return -1L;
    }

    public static boolean downloadUrlToStream(String str, OutputStream outputStream, long j, boolean z, AdHttpResponseListener adHttpResponseListener) throws Throwable {
        HttpURLConnection httpURLConnection;
        BufferedInputStream bufferedInputStream;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                C15102r.wrapHttpURLConnection(httpURLConnection);
                AdHttpResponseHelper.notifyResponseStart(adHttpResponseListener);
                httpURLConnection.setRequestProperty("Accept-Language", "zh-CN");
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(120000);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setDoInput(true);
                if (z) {
                    httpURLConnection.setRequestProperty("Connection", "keep-alive");
                } else {
                    httpURLConnection.setRequestProperty("Connection", "close");
                }
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                C15100p.m68672b(httpURLConnection);
                long jM68569c = m68569c(httpURLConnection);
                bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    byte[] bArr = new byte[1024];
                    long j2 = 0;
                    if (j > 0) {
                        do {
                            int i = bufferedInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            j2 += (long) i;
                            AdHttpResponseHelper.notifyResponseProgress(adHttpResponseListener, j2, jM68569c);
                        } while (j2 <= j);
                    } else if (j < 0) {
                        bufferedOutputStream = outputStream != null ? new BufferedOutputStream(outputStream) : null;
                        do {
                            int i2 = bufferedInputStream.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.write(bArr, 0, i2);
                            }
                            j2 += (long) i2;
                        } while (!AdHttpResponseHelper.notifyResponseProgress(adHttpResponseListener, j2, jM68569c));
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.flush();
                        }
                    }
                    AdHttpResponseHelper.notifyResponseEnd(adHttpResponseListener);
                    C15320b.closeQuietly(bufferedOutputStream);
                    C15320b.closeQuietly(bufferedInputStream);
                    httpURLConnection.disconnect();
                    return true;
                } catch (Throwable th) {
                    th = th;
                    C15320b.closeQuietly(bufferedOutputStream);
                    C15320b.closeQuietly(bufferedInputStream);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            bufferedInputStream = null;
        }
    }
}
