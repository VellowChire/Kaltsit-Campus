package com.beizi.fusion;

import android.text.TextUtils;
import com.beizi.fusion.C6765xi;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: com.beizi.fusion.jh */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6312jh extends AbstractRunnableC6572sa {

    /* JADX INFO: renamed from: e */
    private File f24793e;

    public C6312jh(InterfaceC6393me interfaceC6393me, InterfaceC6628ua interfaceC6628ua) {
        super(interfaceC6393me, interfaceC6628ua);
    }

    /* JADX INFO: renamed from: a */
    public void m22425a(File file) {
        this.f24793e = file;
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
                m22424a(httpURLConnectionM19470a);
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

    /* JADX INFO: renamed from: a */
    private void m22424a(HttpURLConnection httpURLConnection) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        InputStream inputStream;
        Throwable th;
        if (httpURLConnection == null) {
            m24475a(C6765xi.a.ERROR_UNEXPECTED);
            return;
        }
        InputStream inputStream2 = null;
        fileOutputStream = null;
        FileOutputStream fileOutputStream3 = null;
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                String contentEncoding = httpURLConnection.getContentEncoding();
                inputStream = (TextUtils.isEmpty(contentEncoding) || !contentEncoding.contains("gzip")) ? httpURLConnection.getInputStream() : new GZIPInputStream(httpURLConnection.getInputStream());
                try {
                    File file = this.f24793e;
                    if (file != null) {
                        if (!file.exists()) {
                            this.f24793e.createNewFile();
                        }
                        if (this.f24793e.canWrite()) {
                            fileOutputStream2 = new FileOutputStream(this.f24793e);
                            try {
                                m22423a(inputStream, fileOutputStream2);
                            } catch (Throwable th2) {
                                th = th2;
                                AbstractC6086be.m20134a((Closeable) inputStream);
                                AbstractC6086be.m20134a(fileOutputStream2);
                                throw th;
                            }
                        } else {
                            fileOutputStream2 = null;
                        }
                        try {
                            m24474a(responseCode, (InputStream) null);
                            fileOutputStream3 = fileOutputStream2;
                        } catch (Throwable th3) {
                            fileOutputStream = fileOutputStream2;
                            th = th3;
                            inputStream2 = inputStream;
                            inputStream = inputStream2;
                            th = th;
                            fileOutputStream2 = fileOutputStream;
                            AbstractC6086be.m20134a((Closeable) inputStream);
                            AbstractC6086be.m20134a(fileOutputStream2);
                            throw th;
                        }
                    } else {
                        m24475a(C6765xi.a.ERROR_UNEXPECTED);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
            } else {
                if (responseCode == 302) {
                    m24477a(httpURLConnection.getHeaderField("Location"), responseCode);
                } else {
                    m24475a(new C6765xi(responseCode, "request failed..."));
                }
                inputStream = null;
            }
            AbstractC6086be.m20134a((Closeable) inputStream);
            AbstractC6086be.m20134a(fileOutputStream3);
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m22423a(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream == null || outputStream == null) {
            return;
        }
        AbstractC6086be.m20135a(inputStream, outputStream);
    }
}
