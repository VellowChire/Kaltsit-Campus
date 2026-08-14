package com.huawei.hms.availableupdate;

import android.content.Context;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.j */
/* JADX INFO: compiled from: HttpRequestHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12513j implements InterfaceC12514k {

    /* JADX INFO: renamed from: a */
    public HttpURLConnection f53064a;

    /* JADX INFO: renamed from: b */
    public volatile int f53065b = -1;

    @Override // com.huawei.hms.availableupdate.InterfaceC12514k
    /* JADX INFO: renamed from: a */
    public void mo56342a() {
        this.f53065b = 1;
    }

    @Override // com.huawei.hms.availableupdate.InterfaceC12514k
    public void close() {
        this.f53065b = -1;
        HttpURLConnection httpURLConnection = this.f53064a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // com.huawei.hms.availableupdate.InterfaceC12514k
    /* JADX INFO: renamed from: a */
    public int mo56341a(String str, OutputStream outputStream, int i, int i2, Context context) throws IOException, C12512i {
        InputStream inputStream = null;
        try {
            m56344a(str, context);
            this.f53064a.setRequestMethod("GET");
            if (i > 0) {
                this.f53064a.addRequestProperty("Range", "bytes=" + i + "-" + i2);
            }
            int responseCode = this.f53064a.getResponseCode();
            if ((i > 0 && responseCode == 206) || (i <= 0 && responseCode == 200)) {
                inputStream = this.f53064a.getInputStream();
                m56343a(new BufferedInputStream(inputStream, 4096), outputStream);
                outputStream.flush();
            }
            IOUtils.closeQuietly(inputStream);
            return responseCode;
        } catch (Throwable th) {
            IOUtils.closeQuietly(inputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m56344a(String str, Context context) throws IOException {
        if (this.f53065b == 0) {
            HMSLog.m57337e("HttpRequestHelper", "Not allowed to repeat open http(s) connection.");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        this.f53064a = httpURLConnection;
        if (httpURLConnection instanceof HttpsURLConnection) {
            try {
                SecureSSLSocketFactory secureSSLSocketFactory = SecureSSLSocketFactory.getInstance(context);
                if (secureSSLSocketFactory != null) {
                    ((HttpsURLConnection) this.f53064a).setSSLSocketFactory(secureSSLSocketFactory);
                }
                ((HttpsURLConnection) this.f53064a).setSSLSocketFactory(secureSSLSocketFactory);
            } catch (IOException e) {
                e = e;
                HMSLog.m57337e("HttpRequestHelper", "Failed to new TLSSocketFactory instance." + e.getMessage());
                throw new IOException("Failed to create SSLSocketFactory.");
            } catch (IllegalAccessException e2) {
                e = e2;
                HMSLog.m57337e("HttpRequestHelper", "Failed to new TLSSocketFactory instance." + e.getMessage());
                throw new IOException("Failed to create SSLSocketFactory.");
            } catch (IllegalArgumentException e3) {
                e = e3;
                HMSLog.m57337e("HttpRequestHelper", "Failed to new TLSSocketFactory instance." + e.getMessage());
                throw new IOException("Failed to create SSLSocketFactory.");
            } catch (KeyManagementException e4) {
                e = e4;
                HMSLog.m57337e("HttpRequestHelper", "Failed to new TLSSocketFactory instance." + e.getMessage());
                throw new IOException("Failed to create SSLSocketFactory.");
            } catch (KeyStoreException e5) {
                e = e5;
                HMSLog.m57337e("HttpRequestHelper", "Failed to new TLSSocketFactory instance." + e.getMessage());
                throw new IOException("Failed to create SSLSocketFactory.");
            } catch (NoSuchAlgorithmException e6) {
                e = e6;
                HMSLog.m57337e("HttpRequestHelper", "Failed to new TLSSocketFactory instance." + e.getMessage());
                throw new IOException("Failed to create SSLSocketFactory.");
            } catch (CertificateException e7) {
                e = e7;
                HMSLog.m57337e("HttpRequestHelper", "Failed to new TLSSocketFactory instance." + e.getMessage());
                throw new IOException("Failed to create SSLSocketFactory.");
            }
        }
        this.f53064a.setConnectTimeout(30000);
        this.f53064a.setReadTimeout(30000);
        this.f53064a.setDoInput(true);
        this.f53064a.setDoOutput(true);
        this.f53064a.setUseCaches(false);
        this.f53064a.setInstanceFollowRedirects(true);
        this.f53065b = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m56343a(InputStream inputStream, OutputStream outputStream) throws IOException, C12512i {
        byte[] bArr = new byte[4096];
        do {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        } while (this.f53065b != 1);
        throw new C12512i("HTTP(s) request was canceled.");
    }
}
