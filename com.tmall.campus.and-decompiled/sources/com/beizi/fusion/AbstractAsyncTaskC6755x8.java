package com.beizi.fusion;

import android.os.AsyncTask;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;

/* JADX INFO: renamed from: com.beizi.fusion.x8 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractAsyncTaskC6755x8 extends AsyncTask {

    /* JADX INFO: renamed from: c */
    private static String f27569c = "HTTPGet";

    /* JADX INFO: renamed from: a */
    private boolean f27570a;

    /* JADX INFO: renamed from: b */
    private boolean f27571b;

    public AbstractAsyncTaskC6755x8(boolean z, boolean z2) {
        this.f27570a = z;
        this.f27571b = z2;
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m25699a(URL url) throws ProtocolException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setDoOutput(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod("GET");
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo19566a();

    @Override // android.os.AsyncTask
    public C6783y8 doInBackground(Void... voidArr) {
        C6783y8 c6783y8 = new C6783y8();
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    URL url = new URL(mo19566a());
                    if (url.getHost() == null) {
                        c6783y8.m26134a(false);
                        return c6783y8;
                    }
                    HttpURLConnection httpURLConnectionM25699a = m25699a(url);
                    m25700a(httpURLConnectionM25699a);
                    httpURLConnectionM25699a.connect();
                    int responseCode = httpURLConnectionM25699a.getResponseCode();
                    AbstractC6440nh.m23342a(f27569c, "HTTPGet code:" + responseCode);
                    c6783y8.m26133a(httpURLConnectionM25699a.getHeaderFields());
                    c6783y8.m26134a(responseCode == 200 || responseCode == 302);
                    if (responseCode == 302) {
                        c6783y8.m26129a(responseCode);
                        c6783y8.m26132a(httpURLConnectionM25699a.getHeaderField("Location"));
                    }
                    if (this.f27571b) {
                        InputStream inputStream = httpURLConnectionM25699a.getInputStream();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                        inputStream.close();
                        if (this.f27570a) {
                            c6783y8.m26131a(byteArrayOutputStream);
                        } else {
                            c6783y8.m26136b(byteArrayOutputStream.toString("UTF-8"));
                        }
                    }
                    httpURLConnectionM25699a.disconnect();
                    return c6783y8;
                } catch (MalformedURLException unused) {
                    c6783y8.m26134a(false);
                    c6783y8.m26130a(EnumC6332k9.URL_FORMAT_ERROR);
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return c6783y8;
                }
            } catch (IOException unused2) {
                c6783y8.m26134a(false);
                c6783y8.m26130a(EnumC6332k9.TRANSPORT_ERROR);
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                return c6783y8;
            } catch (Exception unused3) {
                c6783y8.m26134a(false);
                c6783y8.m26130a(EnumC6332k9.TRANSPORT_ERROR);
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                return c6783y8;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled(C6783y8 c6783y8) {
        super.onCancelled((Object) null);
    }

    /* JADX INFO: renamed from: a */
    private void m25700a(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, C6076b4.m20076j().f23171g);
    }
}
