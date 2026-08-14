package com.kwad.sdk.core.network.p1121a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.kwad.sdk.core.network.C15081c;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.network.C15100p;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.export.proxy.AdHttpBodyBuilder;
import com.kwad.sdk.export.proxy.AdHttpFormDataBuilder;
import com.kwad.sdk.export.proxy.AdHttpResponseHelper;
import com.kwad.sdk.export.proxy.AdHttpResponseListener;
import com.kwad.sdk.utils.C15599by;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.network.util.Constants;
import okhttp3.ConnectionSpec;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15074c {
    private static final Pattern aUb = Pattern.compile("Unexpected response code for CONNECT: ([0-9]+)", 2);
    public static String aUc = "UTF-8";
    private static OkHttpClient aUd = null;
    public static OkHttpClient aUe = m68571Mn();

    /* JADX INFO: renamed from: Mm */
    public static OkHttpClient m68570Mm() {
        if (C14250a.f59543pe.booleanValue()) {
            if (aUd == null) {
                aUd = aUe.newBuilder().build();
            }
            return aUd;
        }
        return aUe;
    }

    /* JADX INFO: renamed from: Mn */
    private static OkHttpClient m68571Mn() {
        if (aUe == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            OkHttpClient.Builder builderConnectionSpecs = builder.connectTimeout(C3774b.f5560a, timeUnit).readTimeout(6000L, timeUnit).connectionSpecs(Arrays.asList(ConnectionSpec.MODERN_TLS, ConnectionSpec.COMPATIBLE_TLS, ConnectionSpec.CLEARTEXT));
            try {
                builderConnectionSpecs.dns(new C15075d());
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
            aUe = builderConnectionSpecs.build();
        }
        return aUe;
    }

    public static C15081c doGet(String str, @Nullable Map<String, String> map) {
        return m68572a(str, map, true, true);
    }

    /* JADX INFO: renamed from: a */
    public static C15081c m68572a(String str, @Nullable Map<String, String> map, boolean z, boolean z2) {
        C15081c c15081c = new C15081c();
        try {
            Request.Builder builderUrl = new Request.Builder().url(str);
            if (z2) {
                m68575a(builderUrl);
            }
            m68576a(builderUrl, map);
            Response responseExecute = m68570Mm().newCall(builderUrl.build()).execute();
            int iCode = responseExecute.code();
            c15081c.code = iCode;
            c15081c.aSW = iCode;
            c15081c.aSY = z ? m68573a(responseExecute) : "";
        } catch (Exception e) {
            m68574a(c15081c, e);
        }
        return c15081c;
    }

    /* JADX INFO: renamed from: a */
    private static void m68575a(Request.Builder builder) {
        builder.addHeader(RequestParamsUtils.USER_AGENT_KEY, C15100p.getUserAgent());
        builder.addHeader("BrowserUa", C15100p.m68671Mi());
        builder.addHeader("SystemUa", C15100p.m68670Mh());
    }

    public static C15081c doPost(String str, Map<String, String> map, JSONObject jSONObject) {
        C15081c c15081c = new C15081c();
        try {
            Request.Builder builderUrl = new Request.Builder().url(str);
            m68575a(builderUrl);
            m68576a(builderUrl, map);
            m68577a(builderUrl, jSONObject);
            Response responseExecute = m68570Mm().newCall(builderUrl.build()).execute();
            int iCode = responseExecute.code();
            c15081c.code = iCode;
            c15081c.aSW = iCode;
            c15081c.aSY = m68573a(responseExecute);
        } catch (Exception e) {
            m68574a(c15081c, e);
        }
        return c15081c;
    }

    public static C15081c doPost(String str, Map<String, String> map, Map<String, String> map2) {
        C15081c c15081c = new C15081c();
        try {
            Request.Builder builderUrl = new Request.Builder().url(str);
            m68575a(builderUrl);
            m68576a(builderUrl, map);
            m68580b(builderUrl, map2);
            Response responseExecute = m68570Mm().newCall(builderUrl.build()).execute();
            int iCode = responseExecute.code();
            c15081c.code = iCode;
            c15081c.aSW = iCode;
            c15081c.aSY = m68573a(responseExecute);
        } catch (Exception e) {
            m68574a(c15081c, e);
        }
        return c15081c;
    }

    public static C15081c doPost(String str, Map<String, String> map, AdHttpBodyBuilder adHttpBodyBuilder) {
        C15081c c15081c = new C15081c();
        try {
            final MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
            if (adHttpBodyBuilder != null) {
                adHttpBodyBuilder.buildFormData(new AdHttpFormDataBuilder() { // from class: com.kwad.sdk.core.network.a.c.1
                    @Override // com.kwad.sdk.export.proxy.AdHttpFormDataBuilder
                    public final void addFormDataPart(String str2, String str3) {
                        type.addFormDataPart(str2, str3);
                    }

                    @Override // com.kwad.sdk.export.proxy.AdHttpFormDataBuilder
                    public final void addFormDataPart(String str2, String str3, String str4, byte[] bArr) {
                        type.addFormDataPart(str2, str3, RequestBody.create(MediaType.parse(str4), bArr));
                    }
                });
            }
            Request.Builder builderPost = new Request.Builder().url(str).post(type.build());
            m68576a(builderPost, map);
            Response responseExecute = m68570Mm().newCall(builderPost.build()).execute();
            int iCode = responseExecute.code();
            c15081c.code = iCode;
            c15081c.aSW = iCode;
            c15081c.aSY = m68573a(responseExecute);
        } catch (Exception e) {
            m68574a(c15081c, e);
        }
        return c15081c;
    }

    public static boolean downloadUrlToStream(String str, OutputStream outputStream, long j, boolean z, @Nullable AdHttpResponseListener adHttpResponseListener) throws Throwable {
        C15081c c15081c = new C15081c();
        Request.Builder builderUrl = new Request.Builder().url(str);
        HashMap map = new HashMap();
        map.put("Accept-Language", "zh-CN");
        if (z) {
            map.put("Connection", "keep-alive");
        } else {
            map.put("Connection", "close");
        }
        map.put("Charset", "UTF-8");
        m68575a(builderUrl);
        m68576a(builderUrl, map);
        Response responseExecute = m68570Mm().newCall(builderUrl.build()).execute();
        int iCode = responseExecute.code();
        c15081c.code = iCode;
        c15081c.aSW = iCode;
        if (responseExecute.code() != 200) {
            throw new FileNotFoundException(str);
        }
        m68578a(responseExecute, outputStream, j, adHttpResponseListener);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static void m68574a(@NonNull C15081c c15081c, Exception exc) {
        String message;
        c15081c.aSX = exc;
        if (c15081c.aSW == -1 && (exc instanceof IOException) && (message = exc.getMessage()) != null) {
            Matcher matcher = aUb.matcher(message);
            if (matcher.find()) {
                try {
                    c15081c.aSW = Integer.parseInt(matcher.group(1));
                } catch (Exception unused) {
                }
            }
        }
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

    /* JADX INFO: renamed from: a */
    private static void m68576a(Request.Builder builder, @Nullable Map<String, String> map) {
        if (builder == null || map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                try {
                    builder.removeHeader(entry.getKey());
                    builder.addHeader(entry.getKey(), entry.getValue());
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m68577a(Request.Builder builder, JSONObject jSONObject) {
        builder.post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), jSONObject.toString()));
    }

    /* JADX INFO: renamed from: b */
    private static void m68580b(Request.Builder builder, Map<String, String> map) {
        FormBody formBodyBuild;
        if (map == null || map.isEmpty()) {
            formBodyBuild = null;
        } else {
            FormBody.Builder builder2 = new FormBody.Builder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    try {
                        builder2.addEncoded(entry.getKey(), encode(entry.getValue()));
                    } catch (Exception unused) {
                    }
                }
            }
            formBodyBuild = builder2.build();
        }
        if (builder == null || formBodyBuild == null) {
            return;
        }
        builder.post(formBodyBuild);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f A[Catch: all -> 0x0053, LOOP:1: B:35:0x0049->B:21:0x004f, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:19:0x0049, B:21:0x004f), top: B:35:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable, java.io.InputStreamReader, java.io.Reader] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m68573a(Response response) throws Throwable {
        InputStream inputStreamByteStream;
        InputStream inputStream;
        ?? inputStreamReader;
        InputStream gZIPInputStream;
        BufferedReader bufferedReader;
        String line;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            inputStreamByteStream = response.body().byteStream();
            try {
                List<String> listHeaders = response.headers(Constants.Protocol.CONTENT_ENCODING);
                if (listHeaders != null) {
                    Iterator<String> it = listHeaders.iterator();
                    while (it.hasNext()) {
                        if ("gzip".equalsIgnoreCase(it.next())) {
                            gZIPInputStream = new GZIPInputStream(inputStreamByteStream);
                            inputStream = gZIPInputStream;
                            break;
                        }
                    }
                    inputStream = null;
                    gZIPInputStream = inputStreamByteStream;
                    try {
                        inputStreamReader = new InputStreamReader(gZIPInputStream, aUc);
                        try {
                            bufferedReader = new BufferedReader(inputStreamReader, 8);
                            while (true) {
                                try {
                                    line = bufferedReader.readLine();
                                    if (line == null) {
                                        sb.append(line);
                                    } else {
                                        C15320b.closeQuietly(bufferedReader);
                                        C15320b.closeQuietly((Closeable) inputStreamReader);
                                        C15320b.closeQuietly(inputStream);
                                        C15320b.closeQuietly(inputStreamByteStream);
                                        return sb.toString();
                                    }
                                } catch (Throwable th) {
                                    bufferedReader2 = bufferedReader;
                                    th = th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamReader = 0;
                    }
                } else {
                    inputStream = null;
                    gZIPInputStream = inputStreamByteStream;
                    inputStreamReader = new InputStreamReader(gZIPInputStream, aUc);
                    bufferedReader = new BufferedReader(inputStreamReader, 8);
                    while (true) {
                        line = bufferedReader.readLine();
                        if (line == null) {
                        }
                        sb.append(line);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                inputStreamReader = inputStream;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStreamByteStream = null;
            inputStream = null;
        }
        C15320b.closeQuietly(bufferedReader2);
        C15320b.closeQuietly((Closeable) inputStreamReader);
        C15320b.closeQuietly(inputStream);
        C15320b.closeQuietly(inputStreamByteStream);
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054 A[Catch: all -> 0x0064, LOOP:1: B:20:0x0054->B:59:?, LOOP_START, PHI: r9
  0x0054: PHI (r9v3 long) = (r9v0 long), (r9v4 long) binds: [B:19:0x0052, B:59:?] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0064, blocks: (B:18:0x004b, B:20:0x0054, B:22:0x005a, B:29:0x006d, B:30:0x0073, B:33:0x007b, B:34:0x007f, B:38:0x008a), top: B:47:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m68578a(Response response, OutputStream outputStream, long j, AdHttpResponseListener adHttpResponseListener) throws Throwable {
        Throwable th;
        Closeable closeable;
        InputStream inputStreamByteStream;
        InputStream inputStream;
        InputStream gZIPInputStream;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        bufferedOutputStream = null;
        bufferedOutputStream = null;
        BufferedOutputStream bufferedOutputStream = null;
        bufferedInputStream2 = null;
        bufferedInputStream2 = null;
        try {
            AdHttpResponseHelper.notifyResponseStart(adHttpResponseListener);
            inputStreamByteStream = response.body().byteStream();
            try {
                List<String> listHeaders = response.headers(Constants.Protocol.CONTENT_ENCODING);
                long jM68579b = m68579b(response);
                if (listHeaders != null) {
                    Iterator<String> it = listHeaders.iterator();
                    while (it.hasNext()) {
                        if ("gzip".equalsIgnoreCase(it.next())) {
                            gZIPInputStream = new GZIPInputStream(inputStreamByteStream);
                            inputStream = gZIPInputStream;
                            break;
                        }
                    }
                    inputStream = null;
                    gZIPInputStream = inputStreamByteStream;
                    try {
                        bufferedInputStream = new BufferedInputStream(gZIPInputStream);
                        try {
                            byte[] bArr = new byte[1024];
                            long j2 = 0;
                            if (j <= 0) {
                                do {
                                    int i = bufferedInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    j2 += (long) i;
                                    AdHttpResponseHelper.notifyResponseProgress(adHttpResponseListener, j2, jM68579b);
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
                                } while (!AdHttpResponseHelper.notifyResponseProgress(adHttpResponseListener, j2, jM68579b));
                                if (bufferedOutputStream != null) {
                                    bufferedOutputStream.flush();
                                }
                            }
                            C15320b.closeQuietly(bufferedInputStream);
                            C15320b.closeQuietly(bufferedOutputStream);
                            C15320b.closeQuietly(inputStream);
                            C15320b.closeQuietly(inputStreamByteStream);
                            return true;
                        } catch (Throwable th2) {
                            th = th2;
                            closeable = null;
                            bufferedInputStream2 = bufferedInputStream;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        closeable = null;
                    }
                } else {
                    inputStream = null;
                    gZIPInputStream = inputStreamByteStream;
                    bufferedInputStream = new BufferedInputStream(gZIPInputStream);
                    byte[] bArr2 = new byte[1024];
                    long j22 = 0;
                    if (j <= 0) {
                    }
                    C15320b.closeQuietly(bufferedInputStream);
                    C15320b.closeQuietly(bufferedOutputStream);
                    C15320b.closeQuietly(inputStream);
                    C15320b.closeQuietly(inputStreamByteStream);
                    return true;
                }
            } catch (Throwable th4) {
                th = th4;
                closeable = null;
                inputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            closeable = null;
            inputStreamByteStream = null;
            inputStream = null;
        }
        C15320b.closeQuietly(bufferedInputStream2);
        C15320b.closeQuietly(closeable);
        C15320b.closeQuietly(inputStream);
        C15320b.closeQuietly(inputStreamByteStream);
        throw th;
    }

    /* JADX INFO: renamed from: b */
    private static long m68579b(Response response) {
        try {
            return Long.parseLong(response.header(HttpHeaderConstant.CONTENT_LENGTH));
        } catch (Throwable unused) {
            return -1L;
        }
    }
}
