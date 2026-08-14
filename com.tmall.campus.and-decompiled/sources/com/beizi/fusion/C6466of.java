package com.beizi.fusion;

import android.text.TextUtils;
import com.beizi.fusion.C6765xi;
import java.io.Closeable;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: com.beizi.fusion.of */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6466of extends AbstractRunnableC6572sa {
    public C6466of(InterfaceC6393me interfaceC6393me, InterfaceC6628ua interfaceC6628ua) {
        super(interfaceC6393me, interfaceC6628ua);
    }

    /* JADX INFO: renamed from: a */
    private void m23501a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            m24475a(C6765xi.a.ERROR_UNEXPECTED);
            return;
        }
        InputStream inputStream = null;
        try {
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
        } catch (Throwable th) {
            AbstractC6086be.m20134a((Closeable) null);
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
                httpURLConnectionM19470a.setConnectTimeout(5000);
                httpURLConnectionM19470a.setReadTimeout(5000);
                m23501a(httpURLConnectionM19470a);
                httpURLConnectionM19470a.disconnect();
            } catch (Exception e) {
                m24475a(new C6765xi(-100, e.getMessage()));
                if (httpURLConnectionM19470a != null) {
                    httpURLConnectionM19470a.disconnect();
                }
            }
        } catch (Throwable th) {
            if (httpURLConnectionM19470a != null) {
                httpURLConnectionM19470a.disconnect();
            }
            throw th;
        }
    }
}
