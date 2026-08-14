package com.beizi.fusion;

import android.text.TextUtils;
import com.beizi.fusion.C6765xi;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: com.beizi.fusion.hl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6261hl extends AbstractRunnableC6572sa {
    public C6261hl(InterfaceC6393me interfaceC6393me, InterfaceC6628ua interfaceC6628ua) {
        super(interfaceC6393me, interfaceC6628ua);
    }

    /* JADX INFO: renamed from: a */
    private void m21862a(HttpURLConnection httpURLConnection) throws Throwable {
        Closeable closeable;
        DataOutputStream dataOutputStream;
        if (httpURLConnection == null) {
            m24475a(C6765xi.a.ERROR_UNEXPECTED);
            return;
        }
        DataOutputStream dataOutputStream2 = null;
        inputStream = null;
        InputStream inputStream = null;
        try {
            httpURLConnection.setDoOutput(true);
            dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        } catch (Throwable th) {
            th = th;
            closeable = null;
        }
        try {
            dataOutputStream.write(this.f26352a.mo22998c());
            dataOutputStream.flush();
            dataOutputStream.close();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                String contentEncoding = httpURLConnection.getContentEncoding();
                inputStream = (TextUtils.isEmpty(contentEncoding) || !contentEncoding.contains("gzip")) ? httpURLConnection.getInputStream() : new GZIPInputStream(httpURLConnection.getInputStream());
                m24474a(responseCode, inputStream);
            } else if (responseCode == 302) {
                m24477a(httpURLConnection.getHeaderField("Location"), responseCode);
            } else {
                m24475a(new C6765xi(responseCode, "request failed..."));
            }
            AbstractC6086be.m20134a((Closeable) inputStream);
            AbstractC6086be.m20134a(dataOutputStream);
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream2 = dataOutputStream;
            closeable = null;
            AbstractC6086be.m20134a(closeable);
            AbstractC6086be.m20134a(dataOutputStream2);
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC6393me interfaceC6393me = this.f26352a;
        if (interfaceC6393me == null) {
            m24475a(C6765xi.a.ERROR_INVALID_URL);
            return;
        }
        HttpURLConnection httpURLConnectionM19470a = null;
        try {
            try {
                httpURLConnectionM19470a = AbstractC5993a6.m19470a(interfaceC6393me);
                m24476a(this.f26352a.mo22996a());
                m21862a(httpURLConnectionM19470a);
                if (httpURLConnectionM19470a == null) {
                    return;
                }
            } catch (Exception e) {
                m24475a(new C6765xi(-100, e.getMessage()));
                if (httpURLConnectionM19470a == null) {
                    return;
                }
            }
            httpURLConnectionM19470a.disconnect();
        } catch (Throwable th) {
            if (httpURLConnectionM19470a != null) {
                httpURLConnectionM19470a.disconnect();
            }
            throw th;
        }
    }
}
