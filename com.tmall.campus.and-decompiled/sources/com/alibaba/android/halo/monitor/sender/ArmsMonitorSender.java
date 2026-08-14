package com.alibaba.android.halo.monitor.sender;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.support.spring.FastJsonJsonView;
import com.anythink.core.common.p157m.C4902f;
import com.byazt.p545nl.PluginConstants;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes2.dex */
public class ArmsMonitorSender {
    public static final TrustManager[] trustAllCerts = {new X509TrustManager() { // from class: com.alibaba.android.halo.monitor.sender.ArmsMonitorSender.2
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }};

    public static void commit(Context context, String str, String str2, String str3) {
        if (context == null) {
            Log.d("ArmsMonitorAdapter", "请先初始化或者传入context ");
        } else {
            sendRequestToArms(buildData(context, str, str2, str3));
        }
    }

    public static String buildData(Context context, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = Uri.parse("?").buildUpon();
        builderBuildUpon.appendQueryParameter("p1", str).appendQueryParameter(C4902f.f15121X, str2).appendQueryParameter("type", "action").appendQueryParameter("app_version", Mtop.instance(context).getMtopConfig().appVersion).appendQueryParameter(PluginConstants.KEY_SDK_VERSION, "1.0.0").appendQueryParameter("uid", Mtop.instance(context).getUserId()).appendQueryParameter("sid", Mtop.instance(context).getSid()).appendQueryParameter("device_id", Mtop.instance(context).getDeviceId()).appendQueryParameter("ua", Mtop.instance(context).getTtid()).appendQueryParameter(SignConstants.MIDDLE_PARAM_ENV, "pre").appendQueryParameter("pid", Mtop.instance(context).getMtopConfig().appKey);
        try {
            JSONObject object = JSON.parseObject(str3);
            if (object != null) {
                builderBuildUpon.appendQueryParameter("p3", object.getString("action")).appendQueryParameter("p4", object.getString("type")).appendQueryParameter("p5", object.getString("status")).appendQueryParameter("p6", object.getString("code")).appendQueryParameter("p7", object.getString("description")).appendQueryParameter("p8", object.getString("duration")).appendQueryParameter("p9", object.getString("traceid")).appendQueryParameter("url", object.getString(UTDataCollectorNodeColumn.PAGE)).appendQueryParameter("title", object.getString(UTDataCollectorNodeColumn.PAGE));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("gmkey", (Object) "OTHER");
        jSONObject.put("logtype", (Object) "2");
        jSONObject.put("gokey", (Object) builderBuildUpon.build().toString());
        return jSONObject.toJSONString();
    }

    public static void sendRequestToArms(final String str) {
        new Thread(new Runnable() { // from class: com.alibaba.android.halo.monitor.sender.ArmsMonitorSender.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0 */
            /* JADX WARN: Type inference failed for: r3v1 */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.net.HttpURLConnection] */
            /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r3v5 */
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                HttpsURLConnection httpsURLConnection;
                StringBuffer stringBuffer = new StringBuffer();
                String line = "";
                ?? r3 = 0;
                HttpsURLConnection httpsURLConnection2 = null;
                try {
                    try {
                        httpsURLConnection = (HttpsURLConnection) new URL("https://s-gm.mmstat.com/arms.1.1").openConnection();
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e) {
                    e = e;
                }
                try {
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setConnectTimeout(5000);
                    httpsURLConnection.setReadTimeout(5000);
                    httpsURLConnection.setRequestProperty("Connection", "Keep-Alive");
                    httpsURLConnection.setRequestProperty("Content-Type", FastJsonJsonView.DEFAULT_CONTENT_TYPE);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpsURLConnection.getOutputStream();
                    outputStream.write(str.getBytes());
                    outputStream.flush();
                    outputStream.close();
                    if (httpsURLConnection.getResponseCode() == 200) {
                        InputStream inputStream = httpsURLConnection.getInputStream();
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                        line = bufferedReader.readLine();
                        if (line != null) {
                            stringBuffer.append(line);
                        }
                        inputStream.close();
                        bufferedReader.close();
                    } else {
                        Log.e("ArmsMonitorAdapter", "code:" + httpsURLConnection.getResponseCode());
                    }
                    httpsURLConnection.disconnect();
                } catch (Exception e2) {
                    e = e2;
                    httpsURLConnection2 = httpsURLConnection;
                    e.printStackTrace();
                    if (httpsURLConnection2 != null) {
                        httpsURLConnection2.disconnect();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r3 = httpsURLConnection;
                    if (r3 != 0) {
                        r3.disconnect();
                    }
                    throw th;
                }
                StringBuilder sb = new StringBuilder();
                r3 = "result: ";
                sb.append("result: ");
                sb.append(line);
                Log.d("ArmsMonitorAdapter", sb.toString());
            }
        }).start();
    }
}
