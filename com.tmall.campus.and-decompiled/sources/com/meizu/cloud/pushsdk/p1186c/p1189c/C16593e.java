package com.meizu.cloud.pushsdk.p1186c.p1189c;

import android.net.TrafficStats;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16583a;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16599k;
import com.meizu.cloud.pushsdk.p1186c.p1193g.C16614g;
import com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c;
import com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16611d;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.e */
/* JADX INFO: loaded from: classes5.dex */
public class C16593e implements InterfaceC16589a {
    /* JADX INFO: renamed from: a */
    public static AbstractC16600l m72576a(final HttpURLConnection httpURLConnection) throws IOException {
        if (!httpURLConnection.getDoInput()) {
            return null;
        }
        final InterfaceC16611d interfaceC16611dM72750a = C16614g.m72750a(C16614g.m72754a(m72578a(httpURLConnection.getResponseCode()) ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream()));
        return new AbstractC16600l() { // from class: com.meizu.cloud.pushsdk.c.c.e.1
            @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.AbstractC16600l
            /* JADX INFO: renamed from: a */
            public InterfaceC16611d mo72582a() {
                return interfaceC16611dM72750a;
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static void m72577a(HttpURLConnection httpURLConnection, C16597i c16597i) throws IOException {
        String str;
        String str2;
        int iM72642c = c16597i.m72642c();
        if (iM72642c != 0) {
            if (iM72642c == 1) {
                str2 = "POST";
            } else if (iM72642c == 2) {
                str2 = "PUT";
            } else if (iM72642c == 3) {
                str = "DELETE";
            } else if (iM72642c == 4) {
                str = "HEAD";
            } else {
                if (iM72642c != 5) {
                    throw new IllegalStateException("Unknown method type.");
                }
                str2 = "PATCH";
            }
            httpURLConnection.setRequestMethod(str2);
            m72579b(httpURLConnection, c16597i);
            return;
        }
        str = "GET";
        httpURLConnection.setRequestMethod(str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m72578a(int i) {
        return i >= 200 && i < 300;
    }

    /* JADX INFO: renamed from: b */
    public static void m72579b(HttpURLConnection httpURLConnection, C16597i c16597i) throws IOException {
        AbstractC16598j abstractC16598jM72644e = c16597i.m72644e();
        if (abstractC16598jM72644e != null) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.addRequestProperty("Content-Type", abstractC16598jM72644e.mo72555a().toString());
            InterfaceC16610c interfaceC16610cM72749a = C16614g.m72749a(C16614g.m72751a(httpURLConnection.getOutputStream()));
            abstractC16598jM72644e.mo72556a(interfaceC16610cM72749a);
            interfaceC16610cM72749a.close();
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1189c.InterfaceC16589a
    /* JADX INFO: renamed from: a */
    public C16599k mo72553a(C16597i c16597i) throws IOException {
        HttpURLConnection httpURLConnectionM72581b = m72581b(c16597i);
        for (String str : c16597i.m72643d().m72567b()) {
            String strM72640a = c16597i.m72640a(str);
            C16583a.m72456b("current header name " + str + " value " + strM72640a);
            httpURLConnectionM72581b.addRequestProperty(str, strM72640a);
        }
        m72577a(httpURLConnectionM72581b, c16597i);
        return new C16599k.a().m72676a(httpURLConnectionM72581b.getResponseCode()).m72677a(c16597i.m72643d()).m72680a(httpURLConnectionM72581b.getResponseMessage()).m72678a(c16597i).m72679a(m72576a(httpURLConnectionM72581b)).m72681a();
    }

    /* JADX INFO: renamed from: a */
    public HttpURLConnection m72580a(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: b */
    public final HttpURLConnection m72581b(C16597i c16597i) throws IOException {
        URL url = new URL(c16597i.m72639a().toString());
        if (MinSdkChecker.isSupportNotificationChannel()) {
            TrafficStats.setThreadStatsTag(2006537699);
        }
        HttpURLConnection httpURLConnectionM72580a = m72580a(url);
        httpURLConnectionM72580a.setConnectTimeout(60000);
        httpURLConnectionM72580a.setReadTimeout(60000);
        httpURLConnectionM72580a.setUseCaches(false);
        httpURLConnectionM72580a.setDoInput(true);
        return httpURLConnectionM72580a;
    }
}
