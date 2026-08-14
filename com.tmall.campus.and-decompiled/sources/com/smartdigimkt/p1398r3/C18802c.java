package com.smartdigimkt.p1398r3;

import android.os.SystemClock;
import com.smartdigimkt.p1435x3.AbstractRunnableC19204g;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: renamed from: com.smartdigimkt.r3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18802c extends AbstractRunnableC19204g {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18803d f68810b;

    public C18802c(AbstractC18803d abstractC18803d) {
        this.f68810b = abstractC18803d;
    }

    /* JADX INFO: renamed from: a */
    public final void m77574a(String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        int responseCode;
        AbstractC18803d abstractC18803d = this.f68810b;
        System.currentTimeMillis();
        abstractC18803d.getClass();
        AbstractC18803d abstractC18803d2 = this.f68810b;
        SystemClock.elapsedRealtime();
        abstractC18803d2.getClass();
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                this.f68810b.f68811a;
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            } catch (Throwable th) {
                th = th;
            }
        } catch (OutOfMemoryError e) {
            e = e;
        } catch (StackOverflowError e2) {
            e = e2;
        } catch (Error e3) {
            e = e3;
        } catch (SocketTimeoutException e4) {
            e = e4;
        } catch (ConnectTimeoutException e5) {
            e = e5;
        } catch (Exception e6) {
            e = e6;
        }
        try {
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f68810b.getClass();
            this.f68810b.getClass();
            this.f68810b.getClass();
            httpURLConnection.setConnectTimeout(60000);
            this.f68810b.getClass();
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.connect();
            responseCode = httpURLConnection.getResponseCode();
        } catch (Error e7) {
            e = e7;
            httpURLConnection2 = httpURLConnection;
            System.gc();
            this.f68810b.f68811a;
            e.getMessage();
            this.f68810b.mo76545a(e.getMessage());
            if (httpURLConnection2 == null) {
                return;
            } else {
                httpURLConnection = httpURLConnection2;
            }
        } catch (SocketTimeoutException e8) {
            e = e8;
            httpURLConnection2 = httpURLConnection;
            this.f68810b.mo76545a(e.getMessage());
            this.f68810b.f68811a;
            e.toString();
            if (httpURLConnection2 == null) {
                return;
            }
            httpURLConnection = httpURLConnection2;
        } catch (Exception e9) {
            e = e9;
            httpURLConnection2 = httpURLConnection;
            this.f68810b.f68811a;
            e.getMessage();
            this.f68810b.mo76545a(e.getMessage());
            if (httpURLConnection2 == null) {
                return;
            }
            httpURLConnection = httpURLConnection2;
        } catch (OutOfMemoryError e10) {
            e = e10;
            httpURLConnection2 = httpURLConnection;
            System.gc();
            this.f68810b.f68811a;
            e.getMessage();
            this.f68810b.mo76545a(e.getMessage());
            if (httpURLConnection2 == null) {
                return;
            } else {
                httpURLConnection = httpURLConnection2;
            }
        } catch (StackOverflowError e11) {
            e = e11;
            httpURLConnection2 = httpURLConnection;
            System.gc();
            this.f68810b.f68811a;
            e.getMessage();
            this.f68810b.mo76545a(e.getMessage());
            if (httpURLConnection2 == null) {
                return;
            } else {
                httpURLConnection = httpURLConnection2;
            }
        } catch (ConnectTimeoutException e12) {
            e = e12;
            httpURLConnection2 = httpURLConnection;
            this.f68810b.mo76545a(e.getMessage());
            if (httpURLConnection2 == null) {
                return;
            } else {
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
        if (responseCode == 200) {
            this.f68810b.getClass();
            this.f68810b.f68813c = httpURLConnection.getContentLength();
            InputStream inputStream = httpURLConnection.getInputStream();
            boolean zMo76546a = this.f68810b.mo76546a(inputStream);
            if (inputStream != null) {
                inputStream.close();
            }
            AbstractC18803d abstractC18803d3 = this.f68810b;
            System.currentTimeMillis();
            abstractC18803d3.getClass();
            AbstractC18803d abstractC18803d4 = this.f68810b;
            SystemClock.elapsedRealtime();
            abstractC18803d4.getClass();
            if (zMo76546a) {
                this.f68810b.f68811a;
                AbstractC18803d abstractC18803d5 = this.f68810b;
                String str2 = abstractC18803d5.f68812b;
                abstractC18803d5.mo76543a();
            } else {
                this.f68810b.f68811a;
                AbstractC18803d abstractC18803d6 = this.f68810b;
                String str3 = abstractC18803d6.f68812b;
                abstractC18803d6.mo76545a("Save fail!");
            }
            httpURLConnection.disconnect();
            return;
        }
        this.f68810b.f68811a;
        if (responseCode != 302 && responseCode != 301 && responseCode != 307) {
            this.f68810b.mo76545a("Resource download fail, status code: " + responseCode + ", " + httpURLConnection.getResponseMessage() + ", url: " + str);
            httpURLConnection.disconnect();
            return;
        }
        this.f68810b.getClass();
        String headerField = httpURLConnection.getHeaderField("Location");
        if (headerField != null) {
            if (!headerField.toLowerCase().startsWith("http")) {
                this.f68810b.mo76545a("Final url is wrong:" + headerField);
                httpURLConnection.disconnect();
                return;
            }
            m77574a(headerField);
        }
        httpURLConnection.disconnect();
    }

    @Override // com.smartdigimkt.p1435x3.AbstractRunnableC19204g
    /* JADX INFO: renamed from: b */
    public final void mo77300b() throws Throwable {
        try {
            m77574a(this.f68810b.f68812b);
        } catch (Exception e) {
            String str = this.f68810b.f68811a;
            e.getMessage();
            this.f68810b.mo76545a(e.getMessage());
        } catch (OutOfMemoryError e2) {
            e = e2;
            System.gc();
            this.f68810b.mo76545a(e.getMessage());
        } catch (StackOverflowError e3) {
            e = e3;
            System.gc();
            this.f68810b.mo76545a(e.getMessage());
        }
    }
}
