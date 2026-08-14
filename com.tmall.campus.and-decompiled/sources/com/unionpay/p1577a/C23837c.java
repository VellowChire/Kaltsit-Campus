package com.unionpay.p1577a;

import com.unionpay.utils.C23892b;
import com.unionpay.utils.C23900j;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: renamed from: com.unionpay.a.c */
/* JADX INFO: loaded from: classes8.dex */
public final class C23837c {

    /* JADX INFO: renamed from: a */
    private String f75361a = null;

    /* JADX INFO: renamed from: b */
    private InputStream f75362b = null;

    /* JADX INFO: renamed from: c */
    private C23838d f75363c;

    /* JADX INFO: renamed from: d */
    private String f75364d;

    public C23837c(C23838d c23838d, String str) {
        this.f75363c = c23838d;
        this.f75364d = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m83177a() {
        InputStream inputStream;
        HttpURLConnection httpURLConnection;
        C23900j.m83304a("uppay", "HttpConn.connect() +++");
        C23838d c23838d = this.f75363c;
        int i = 1;
        try {
            try {
            } catch (IllegalStateException e) {
                e.printStackTrace();
                inputStream = this.f75362b;
                if (inputStream != null) {
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                inputStream = this.f75362b;
                if (inputStream != null) {
                }
            } catch (SSLHandshakeException e3) {
                e3.printStackTrace();
                try {
                    InputStream inputStream2 = this.f75362b;
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                } catch (Exception unused) {
                }
                i = 4;
            } catch (IOException e4) {
                e4.printStackTrace();
                inputStream = this.f75362b;
                if (inputStream != null) {
                }
            } finally {
                try {
                    InputStream inputStream3 = this.f75362b;
                    if (inputStream3 != null) {
                        inputStream3.close();
                    }
                } catch (Exception unused2) {
                }
            }
        } catch (Exception unused3) {
        }
        if (c23838d == null) {
            C23900j.m83306c("uppay", "params==null!!!");
            return 1;
        }
        URL urlM83179a = c23838d.m83179a();
        if ("https".equals(urlM83179a.getProtocol().toLowerCase())) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) urlM83179a.openConnection();
            httpsURLConnection.setSSLSocketFactory(new C23835a(this.f75364d).m83176a().getSocketFactory());
            httpURLConnection = httpsURLConnection;
        } else {
            httpURLConnection = (HttpURLConnection) urlM83179a.openConnection();
        }
        httpURLConnection.setRequestMethod(this.f75363c.m83181b());
        httpURLConnection.setReadTimeout(60000);
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setUseCaches(false);
        HashMap mapM83184d = this.f75363c.m83184d();
        if (mapM83184d != null) {
            for (String str : mapM83184d.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) mapM83184d.get(str));
            }
        }
        String strM83181b = this.f75363c.m83181b();
        int iHashCode = strM83181b.hashCode();
        if (iHashCode == 70454) {
            strM83181b.equals("GET");
        } else if (iHashCode == 2461856 && strM83181b.equals("POST")) {
            httpURLConnection.setDoOutput(true);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            outputStreamWriter.write(this.f75363c.m83183c());
            outputStreamWriter.flush();
            outputStreamWriter.close();
        }
        httpURLConnection.connect();
        if (httpURLConnection.getResponseCode() == 200) {
            InputStream inputStream4 = httpURLConnection.getInputStream();
            this.f75362b = inputStream4;
            if (inputStream4 != null) {
                this.f75361a = C23892b.m83268a(inputStream4, "UTF-8");
                i = 0;
            }
        } else if (httpURLConnection.getResponseCode() == 401) {
            i = 8;
        } else if (httpURLConnection.getResponseCode() == 404) {
            i = 22;
        } else {
            C23900j.m83306c("uppay", "http status code:" + httpURLConnection.getResponseCode());
        }
        inputStream = this.f75362b;
        if (inputStream != null) {
            inputStream.close();
        }
        C23900j.m83304a("uppay", "HttpConn.connect() ---");
        return i;
    }

    /* JADX INFO: renamed from: b */
    public final String m83178b() {
        return this.f75361a;
    }
}
