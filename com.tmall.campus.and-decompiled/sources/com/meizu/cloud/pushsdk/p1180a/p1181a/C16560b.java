package com.meizu.cloud.pushsdk.p1180a.p1181a;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import mtopsdk.network.util.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.a.a.b */
/* JADX INFO: loaded from: classes5.dex */
public class C16560b {

    /* JADX INFO: renamed from: a */
    public static final String f61511a = "b";

    /* JADX INFO: renamed from: b */
    public static final Object f61512b = new Object();

    /* JADX INFO: renamed from: c */
    public static C16560b f61513c;

    public C16560b(Context context) {
        try {
            System.setProperty("sun.net.http.allowRestrictedHeaders", "true");
        } catch (Exception e) {
            e.printStackTrace();
        }
        C16559a.m72333a(context);
    }

    /* JADX INFO: renamed from: a */
    public static C16560b m72347a(Context context) {
        if (f61513c == null) {
            synchronized (f61512b) {
                try {
                    if (f61513c == null) {
                        f61513c = new C16560b(context);
                    }
                } finally {
                }
            }
        }
        return f61513c;
    }

    /* JADX INFO: renamed from: a */
    public C16561c m72348a(String str, Map<String, String> map, String str2) {
        try {
            return m72353b(str, m72349a(map), str2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m72349a(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>(2);
        }
        byte[] bArrM72341c = C16559a.m72332a().m72341c();
        if (bArrM72341c == null || bArrM72341c.length <= 0) {
            byte[] bArrM72339b = C16559a.m72332a().m72339b();
            if (bArrM72339b != null && bArrM72339b.length > 0) {
                String str = new String(C16559a.m72332a().m72339b());
                DebugLogger.m72304d(f61511a, "attach x_a_key: " + str);
                map.put("X-A-Key", str);
            }
        } else {
            String str2 = new String(bArrM72341c);
            DebugLogger.m72304d(f61511a, "attach x_s_key: " + str2);
            map.put("X-S-Key", str2);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public final void m72350a(HttpURLConnection httpURLConnection, byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(httpURLConnection.getOutputStream());
            try {
                gZIPOutputStream2.write(bArr);
                gZIPOutputStream2.flush();
                try {
                    gZIPOutputStream2.close();
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                th = th;
                gZIPOutputStream = gZIPOutputStream2;
                if (gZIPOutputStream != null) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m72351a(URLConnection uRLConnection) {
        try {
            String headerField = uRLConnection.getHeaderField("X-S-Key");
            DebugLogger.m72304d(f61511a, "get x_s_key = " + headerField);
            if (TextUtils.isEmpty(headerField)) {
                return;
            }
            C16559a.m72332a().m72335a(headerField);
        } catch (NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m72352a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int i = inputStream.read();
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(i);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused2) {
        }
        return byteArray;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010a A[EXC_TOP_SPLITTER, PHI: r0 r1
  0x010a: PHI (r0v4 com.meizu.cloud.pushsdk.a.a.c) = (r0v10 com.meizu.cloud.pushsdk.a.a.c), (r0v6 com.meizu.cloud.pushsdk.a.a.c) binds: [B:46:0x012b, B:42:0x0108] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r1v5 java.io.InputStream) = (r1v4 java.io.InputStream), (r1v8 java.io.InputStream) binds: [B:46:0x012b, B:42:0x0108] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C16561c m72353b(String str, Map<String, String> map, String str2) throws Exception {
        InputStream inputStream;
        byte[] bArrM72352a;
        C16561c c16561c = null;
        c16561c = null;
        c16561c = null;
        ?? r0 = 0;
        c16561c = null;
        if (str2 != null) {
            byte[] bArrM72336a = C16559a.m72332a().m72336a(str2.getBytes());
            String str3 = bArrM72336a != null ? new String(Base64.encode(bArrM72336a, 2)) : null;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(PushConstants.URL_UPLOAD_DATA).openConnection();
                httpURLConnection.setRequestMethod(str);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(30000);
                httpURLConnection.setRequestProperty("Connection", "keep-alive");
                httpURLConnection.setRequestProperty("Charset", "UTF-8");
                httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                httpURLConnection.setRequestProperty(Constants.Protocol.CONTENT_ENCODING, "gzip");
                if (map != null && map.size() > 0) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                try {
                    if (str3 != null) {
                        try {
                            m72350a(httpURLConnection, str3.getBytes());
                        } catch (Exception e) {
                            e = e;
                            inputStream = null;
                            DebugLogger.m72305e(f61511a, "realStringPartRequest error " + e.getMessage());
                            if (inputStream != null) {
                            }
                            httpURLConnection.disconnect();
                            return c16561c;
                        } catch (Throwable th) {
                            th = th;
                            if (r0 != 0) {
                                try {
                                    r0.close();
                                } catch (IOException unused) {
                                }
                            }
                            httpURLConnection.disconnect();
                            throw th;
                        }
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    String str4 = f61511a;
                    DebugLogger.m72304d(str4, "code = " + responseCode);
                    m72351a(httpURLConnection);
                    m72354b(httpURLConnection);
                    inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        try {
                            bArrM72352a = m72352a(inputStream);
                            if (bArrM72352a != null) {
                                String str5 = new String(bArrM72352a);
                                DebugLogger.m72304d(str4, "body = " + str5);
                                try {
                                    new JSONObject(str5).getInt("code");
                                } catch (JSONException e2) {
                                    e2.printStackTrace();
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            DebugLogger.m72305e(f61511a, "realStringPartRequest error " + e.getMessage());
                            if (inputStream != null) {
                            }
                        }
                    } else {
                        bArrM72352a = null;
                    }
                    c16561c = bArrM72352a != null ? new C16561c(responseCode, new String(bArrM72352a)) : new C16561c(responseCode, null);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    httpURLConnection.disconnect();
                } catch (Throwable th2) {
                    th = th2;
                    r0 = str3;
                }
            } catch (MalformedURLException e4) {
                e4.printStackTrace();
            }
        }
        return c16561c;
    }

    /* JADX INFO: renamed from: b */
    public final void m72354b(URLConnection uRLConnection) {
        try {
            String headerField = uRLConnection.getHeaderField("Key-Timeout");
            DebugLogger.m72304d(f61511a, "get keyTimeout = " + headerField);
        } catch (NullPointerException unused) {
        }
    }
}
