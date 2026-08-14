package com.byazt.p593ps;

import com.byazt.p399gv.C8068i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.json.HTTP;

/* JADX INFO: renamed from: com.byazt.ps.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1206, 16})
public class C9520vf {

    /* JADX INFO: renamed from: com.byazt.ps.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo34885vf(int i, String str);

        /* JADX INFO: renamed from: vf */
        void mo34886vf(String str);
    }

    /* JADX INFO: renamed from: vf */
    private static SSLSocketFactory m45624vf(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (Throwable th) {
            throw new RuntimeException("No System TLS", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static X509TrustManager m45625vf() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (Throwable th) {
            C8826qa.m41123a("Https", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45628vf(String str, File file, Map<String, String> map, vf vfVar, Map<String, String> map2) {
        DataOutputStream dataOutputStream;
        HttpsURLConnection httpsURLConnection;
        String string;
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
            try {
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setReadTimeout(20000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setUseCaches(false);
                string = UUID.randomUUID().toString();
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                httpsURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + string);
                httpsURLConnection.setSSLSocketFactory(m45624vf(m45625vf()));
                httpsURLConnection.connect();
                dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
            } catch (Throwable th) {
                th = th;
                dataOutputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream = null;
        }
        try {
            dataOutputStream.writeBytes("--" + string + "\r\nContent-Disposition: form-data; name=\"logFile\"; filename=\"" + file.getName() + "\"\r\nContent-Type: multipart/form-data\r\nContent-Length: " + file.length() + "\r\n\r\n");
            dataOutputStream.flush();
            C8068i.m36159vf(dataOutputStream, file);
            dataOutputStream.writeBytes(HTTP.CRLF);
            if (map != null) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    String key = entry2.getKey();
                    String value = entry2.getValue();
                    if (value != null && key != null) {
                        m45626vf(dataOutputStream, key, value, string);
                    }
                }
            }
            dataOutputStream.writeBytes("--" + string + "--\r\n");
            dataOutputStream.flush();
            dataOutputStream.close();
            m45627vf(httpsURLConnection, vfVar);
            httpsURLConnection.disconnect();
            C8068i.m36158vf(dataOutputStream);
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection2 = httpsURLConnection;
            try {
                C8826qa.m41123a("Https", th);
                if (vfVar != null) {
                    vfVar.mo34885vf(-1, th.getMessage());
                }
            } finally {
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.disconnect();
                }
                C8068i.m36158vf(dataOutputStream);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m45626vf(DataOutputStream dataOutputStream, String str, String str2, String str3) throws IOException {
        dataOutputStream.writeBytes("\r\n--" + str3 + "\r\nContent-Disposition: form-data; name=\"" + str + "\";\r\nContent-Length: " + str2.length() + "\r\n\r\n" + str2 + HTTP.CRLF);
    }

    /* JADX INFO: renamed from: vf */
    private void m45627vf(HttpURLConnection httpURLConnection, vf vfVar) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            } else {
                sb.append(line);
            }
        }
        if (responseCode == 200) {
            if (vfVar != null) {
                vfVar.mo34886vf(sb.toString());
            }
        } else if (vfVar != null) {
            vfVar.mo34885vf(responseCode, sb.toString());
        }
    }
}
