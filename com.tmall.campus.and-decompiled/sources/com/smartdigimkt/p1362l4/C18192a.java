package com.smartdigimkt.p1362l4;

import android.text.TextUtils;
import com.smartdigimkt.p1356k4.C18148a;
import com.smartdigimkt.p1356k4.C18150c;
import com.smartdigimkt.p1356k4.C18151d;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.smartdigimkt.l4.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18192a {

    /* JADX INFO: renamed from: a */
    public final C18148a f67610a;

    public C18192a(C18148a c18148a) {
        this.f67610a = c18148a;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x011d A[Catch: all -> 0x0120, TRY_LEAVE, TryCatch #0 {all -> 0x0120, blocks: (B:65:0x0118, B:67:0x011d), top: B:72:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C18151d m77267a(C18150c c18150c) {
        int i;
        Map<String, List<String>> map;
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        Throwable th;
        Map<String, List<String>> headerFields;
        int responseCode;
        C18193b c18193b;
        HttpURLConnection httpURLConnection2;
        byte[] bArr;
        Throwable th2 = null;
        try {
            httpURLConnection2 = (HttpURLConnection) new URL(c18150c.f67485a).openConnection();
            try {
                String str = c18150c.f67486b;
                if (TextUtils.isEmpty(str)) {
                    str = "GET";
                }
                httpURLConnection2.setRequestMethod(str);
                if ("POST".equals(str)) {
                    httpURLConnection2.setDoInput(true);
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setUseCaches(false);
                } else if ("GET".equals(str)) {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                }
                httpURLConnection2.setConnectTimeout((int) this.f67610a.f67478b);
                httpURLConnection2.setReadTimeout((int) this.f67610a.f67477a);
                Map map2 = c18150c.f67488d;
                if (map2 != null && !map2.isEmpty()) {
                    for (Map.Entry entry : c18150c.f67488d.entrySet()) {
                        httpURLConnection2.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                httpURLConnection2.connect();
                if ("POST".equals(str) && (bArr = c18150c.f67487c) != null) {
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    outputStream.write(bArr);
                    outputStream.flush();
                    outputStream.close();
                }
                responseCode = httpURLConnection2.getResponseCode();
            } catch (Throwable th3) {
                th = th3;
                i = 0;
                map = null;
                httpURLConnection = httpURLConnection2;
                inputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            i = 0;
            map = null;
            inputStream = null;
            httpURLConnection = null;
        }
        if (responseCode == 200) {
            InputStream inputStreamM77266a = m77266a(httpURLConnection2);
            try {
                c18193b = new C18193b(httpURLConnection2, inputStreamM77266a);
                headerFields = null;
            } catch (Throwable th5) {
                httpURLConnection = httpURLConnection2;
                inputStream = inputStreamM77266a;
                th = th5;
                i = responseCode;
                map = null;
                int i2 = i;
                th = th;
                headerFields = map;
                responseCode = i2;
                if (inputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                Throwable th6 = th;
                c18193b = null;
                th2 = th6;
            }
            C18151d c18151d = new C18151d();
            c18151d.f67490a = c18150c;
            c18151d.f67491b = responseCode;
            c18151d.f67492c = th2;
            c18151d.f67493d = c18193b;
            c18151d.f67494e = headerFields;
            return c18151d;
        }
        if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
            headerFields = httpURLConnection2.getHeaderFields();
        } else if (c18150c.f67489e) {
            String headerField = httpURLConnection2.getHeaderField("Location");
            if (headerField != null && headerField.toLowerCase().startsWith("http")) {
                c18150c.f67485a = headerField;
                httpURLConnection2.disconnect();
                return m77267a(c18150c);
            }
            headerFields = null;
        } else {
            headerFields = httpURLConnection2.getHeaderFields();
        }
        try {
            httpURLConnection2.disconnect();
            try {
                C18151d c18151d2 = new C18151d();
                c18151d2.f67490a = c18150c;
                c18151d2.f67491b = responseCode;
                c18151d2.f67492c = null;
                c18151d2.f67493d = null;
                c18151d2.f67494e = headerFields;
                return c18151d2;
            } catch (Throwable th7) {
                th = th7;
                httpURLConnection = httpURLConnection2;
                inputStream = null;
            }
        } catch (Throwable th8) {
            httpURLConnection = httpURLConnection2;
            inputStream = null;
            map = headerFields;
            th = th8;
            i = responseCode;
            int i22 = i;
            th = th;
            headerFields = map;
            responseCode = i22;
        }
        int i222 = i;
        th = th;
        headerFields = map;
        responseCode = i222;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Throwable unused) {
            }
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        Throwable th62 = th;
        c18193b = null;
        th2 = th62;
        C18151d c18151d3 = new C18151d();
        c18151d3.f67490a = c18150c;
        c18151d3.f67491b = responseCode;
        c18151d3.f67492c = th2;
        c18151d3.f67493d = c18193b;
        c18151d3.f67494e = headerFields;
        return c18151d3;
    }

    /* JADX INFO: renamed from: a */
    public static InputStream m77266a(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
        } catch (Exception unused) {
            inputStream = null;
        }
        if (!"gzip".equalsIgnoreCase(httpURLConnection.getHeaderField(Constants.Protocol.CONTENT_ENCODING))) {
            return inputStream;
        }
        try {
            byte[] bArr = new byte[2];
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            bufferedInputStream.mark(2);
            int i = bufferedInputStream.read(bArr);
            bufferedInputStream.reset();
            return (i == -1 || (((bArr[1] & 255) << 8) | (bArr[0] & 255)) != 35615) ? bufferedInputStream : new GZIPInputStream(bufferedInputStream);
        } catch (Exception unused2) {
            return inputStream;
        }
    }
}
