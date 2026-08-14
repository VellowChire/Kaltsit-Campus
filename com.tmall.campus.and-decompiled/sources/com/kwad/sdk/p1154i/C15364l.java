package com.kwad.sdk.p1154i;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.i.l */
/* JADX INFO: loaded from: classes5.dex */
class C15364l {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static int biQ;

    /* JADX INFO: renamed from: com.kwad.sdk.i.l$a */
    public interface a {
        void onSuccess();
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static void m70044a(List<C15363k> list, a aVar) {
        if (biQ > 10) {
            C15362j.m70037an("LogReportUtil", "request error");
            return;
        }
        C15359g c15359gM70020RU = C15360h.m70001RQ().m70020RU();
        Map<String, String> requestHeader = c15359gM70020RU.getRequestHeader();
        JSONObject jSONObjectM69989RP = c15359gM70020RU.m69989RP();
        C15355c.putValue(jSONObjectM69989RP, "actionList", list);
        C15355c.putValue(jSONObjectM69989RP, "timestamp", System.currentTimeMillis());
        m70043a(c15359gM70020RU.m69988RO(), requestHeader, m70042a(requestHeader, jSONObjectM69989RP), aVar);
    }

    /* JADX INFO: renamed from: a */
    private static String m70042a(Map<String, String> map, JSONObject jSONObject) {
        if (C15360h.m70001RQ().m70020RU().m69987RN()) {
            return jSONObject.toString();
        }
        return m70046c(map, jSONObject.toString());
    }

    /* JADX INFO: renamed from: c */
    private static String m70046c(Map<String, String> map, String str) {
        C15359g c15359gM70020RU = C15360h.m70001RQ().m70020RU();
        JSONObject jSONObject = new JSONObject();
        C15355c.putValue(jSONObject, "version", c15359gM70020RU.getSdkVersion());
        C15355c.putValue(jSONObject, "appId", c15359gM70020RU.getAppId());
        C15355c.putValue(jSONObject, "message", C15353a.m69980ax(str));
        C15353a.m69979a(c15359gM70020RU.m69988RO(), map, jSONObject.toString());
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    private static void m70043a(String str, Map<String, String> map, String str2, a aVar) throws Throwable {
        Closeable closeable;
        HttpURLConnection httpURLConnection = null;
        OutputStream outputStream = null;
        httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection2.setDoInput(true);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setRequestProperty("Content-Type", "application/json");
                httpURLConnection2.setConnectTimeout(10000);
                httpURLConnection2.setReadTimeout(30000);
                httpURLConnection2.setUseCaches(false);
                setConnectionHeader(httpURLConnection2, map);
                httpURLConnection2.connect();
                if (!TextUtils.isEmpty(str2)) {
                    outputStream = httpURLConnection2.getOutputStream();
                    outputStream.write(str2.getBytes());
                    outputStream.flush();
                }
                if (httpURLConnection2.getResponseCode() == 200) {
                    String strInputStream2String = inputStream2String(httpURLConnection2.getInputStream());
                    C15362j.m70034Sb();
                    if (!TextUtils.isEmpty(strInputStream2String) && new JSONObject(strInputStream2String).optInt("result") == 1) {
                        biQ = 0;
                        aVar.onSuccess();
                    } else {
                        biQ++;
                        C15362j.m70034Sb();
                    }
                } else {
                    biQ++;
                    C15362j.m70034Sb();
                }
                C15362j.closeQuietly(httpURLConnection2);
                C15362j.closeQuietly(outputStream);
            } catch (Exception unused) {
                httpURLConnection = httpURLConnection2;
                closeable = null;
                try {
                    biQ++;
                    C15362j.m70033Sa();
                    C15362j.closeQuietly(httpURLConnection);
                    C15362j.closeQuietly(closeable);
                } catch (Throwable th) {
                    th = th;
                    C15362j.closeQuietly(httpURLConnection);
                    C15362j.closeQuietly(closeable);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = httpURLConnection2;
                closeable = null;
                C15362j.closeQuietly(httpURLConnection);
                C15362j.closeQuietly(closeable);
                throw th;
            }
        } catch (Exception unused2) {
            closeable = null;
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
        }
    }

    private static void setConnectionHeader(HttpURLConnection httpURLConnection, Map<String, String> map) {
        if (map == null || httpURLConnection == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m70045c(InputStream inputStream) throws Throwable {
        InputStreamReader inputStreamReader;
        Throwable th;
        BufferedReader bufferedReader;
        try {
            inputStreamReader = new InputStreamReader(inputStream);
            try {
                bufferedReader = new BufferedReader(inputStreamReader, 1024);
                try {
                    String strM70041a = m70041a(bufferedReader);
                    C15362j.closeQuietly(bufferedReader);
                    C15362j.closeQuietly(inputStreamReader);
                    return strM70041a;
                } catch (Throwable th2) {
                    th = th2;
                    C15362j.closeQuietly(bufferedReader);
                    C15362j.closeQuietly(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            inputStreamReader = null;
            th = th4;
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m70041a(Reader reader) throws Throwable {
        StringWriter stringWriter;
        Throwable th;
        StringWriter stringWriter2 = new StringWriter();
        try {
            stringWriter = new StringWriter();
        } catch (Throwable th2) {
            stringWriter = stringWriter2;
            th = th2;
        }
        try {
            char[] cArr = new char[1024];
            while (true) {
                int i = reader.read(cArr);
                if (i != -1) {
                    stringWriter.write(cArr, 0, i);
                } else {
                    String string = stringWriter.toString();
                    C15362j.closeQuietly(reader);
                    C15362j.closeQuietly(stringWriter);
                    return string;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            C15362j.closeQuietly(reader);
            C15362j.closeQuietly(stringWriter);
            throw th;
        }
    }

    private static String inputStream2String(InputStream inputStream) {
        try {
            try {
                return m70045c(inputStream);
            } catch (IOException unused) {
                C15362j.m70033Sa();
                C15362j.closeQuietly(inputStream);
                return null;
            }
        } finally {
            C15362j.closeQuietly(inputStream);
        }
    }
}
