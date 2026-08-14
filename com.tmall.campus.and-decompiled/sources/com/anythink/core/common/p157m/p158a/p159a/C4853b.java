package com.anythink.core.common.p157m.p158a.p159a;

import android.text.TextUtils;
import com.anythink.core.common.p157m.p158a.AbstractC4851a;
import com.anythink.core.common.p157m.p158a.C4862f;
import com.anythink.core.common.p157m.p158a.C4865i;
import com.anythink.core.common.p157m.p158a.C4866j;
import com.anythink.core.common.p157m.p158a.InterfaceC4859c;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.anythink.core.common.m.a.a.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4853b extends AbstractC4851a {

    /* JADX INFO: renamed from: b */
    private static final String f14872b = "POST";

    /* JADX INFO: renamed from: c */
    private static final String f14873c = "GET";

    /* JADX INFO: renamed from: d */
    private boolean f14874d;

    @Override // com.anythink.core.common.p157m.p158a.InterfaceC4858b
    /* JADX INFO: renamed from: a */
    public final void mo11560a(C4865i c4865i, InterfaceC4859c interfaceC4859c) {
    }

    public C4853b(C4862f c4862f) {
        super(c4862f);
    }

    @Override // com.anythink.core.common.p157m.p158a.InterfaceC4858b
    /* JADX INFO: renamed from: a */
    public final C4866j mo11558a(C4865i c4865i) {
        return m11557b(c4865i);
    }

    @Override // com.anythink.core.common.p157m.p158a.InterfaceC4858b
    /* JADX INFO: renamed from: a */
    public final void mo11559a() {
        this.f14874d = true;
    }

    /* JADX INFO: renamed from: b */
    private C4866j m11557b(C4865i c4865i) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        byte[] bArr;
        C4866j.a aVarM11600a = new C4866j.a().m11600a(c4865i);
        InputStream inputStream = null;
        try {
        } catch (Throwable th) {
            th = th;
            httpURLConnection = null;
        }
        if (this.f14874d) {
            aVarM11600a.m11603a(new InterruptedException("canceled"));
            return aVarM11600a.m11605a();
        }
        httpURLConnection = (HttpURLConnection) new URL(c4865i.f14912a).openConnection();
        try {
            String str = c4865i.f14913b;
            if (TextUtils.isEmpty(str)) {
                str = "GET";
            }
            httpURLConnection.setRequestMethod(str);
            if ("POST".equals(str)) {
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
            } else if ("GET".equals(str)) {
                httpURLConnection.setInstanceFollowRedirects(false);
            }
            httpURLConnection.setConnectTimeout((int) this.f14865a.f14896e);
            httpURLConnection.setReadTimeout((int) this.f14865a.f14892a);
            Map<String, String> map = c4865i.f14916e;
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : c4865i.f14916e.entrySet()) {
                    httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            httpURLConnection.connect();
            if ("POST".equals(str) && (bArr = c4865i.f14914c) != null) {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.flush();
                outputStream.close();
            }
            responseCode = httpURLConnection.getResponseCode();
            aVarM11600a.m11599a(responseCode);
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (Throwable unused) {
                    aVarM11600a.m11603a(th);
                    return aVarM11600a.m11605a();
                }
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            aVarM11600a.m11603a(th);
        }
        if (responseCode != 200) {
            if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                if (!this.f14874d) {
                    String headerField = httpURLConnection.getHeaderField("Location");
                    if (headerField != null && headerField.toLowerCase().startsWith("http")) {
                        c4865i.f14912a = headerField;
                        httpURLConnection.disconnect();
                        return m11557b(c4865i);
                    }
                } else {
                    aVarM11600a.m11603a(new InterruptedException("canceled"));
                }
            } else {
                aVarM11600a.m11604a(httpURLConnection.getHeaderFields());
            }
            httpURLConnection.disconnect();
            return aVarM11600a.m11605a();
        }
        if (this.f14874d) {
            aVarM11600a.m11603a(new InterruptedException("canceled"));
            httpURLConnection.disconnect();
            return aVarM11600a.m11605a();
        }
        aVarM11600a.m11601a(new C4854c(httpURLConnection, m11556a(httpURLConnection)));
        return aVarM11600a.m11605a();
    }

    /* JADX INFO: renamed from: a */
    private static InputStream m11556a(HttpURLConnection httpURLConnection) {
        InputStream inputStream = null;
        if (httpURLConnection == null) {
            return null;
        }
        try {
            inputStream = httpURLConnection.getInputStream();
        } catch (Exception unused) {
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
