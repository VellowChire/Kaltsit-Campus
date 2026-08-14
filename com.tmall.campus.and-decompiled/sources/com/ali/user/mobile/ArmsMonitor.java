package com.ali.user.mobile;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.ali.user.mobile.utils.BackgroundExecutor;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.support.spring.FastJsonJsonView;
import com.anythink.core.common.p157m.C4902f;
import com.byazt.p545nl.PluginConstants;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.login4android.config.LoginSwitch;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes.dex */
public class ArmsMonitor {
    private static final String TAG = "ArmsMonitorAdapter";
    private static Context context;

    public static void init(Context context2) {
        context = context2;
    }

    public static void commitSuccess(String str, String str2, String str3) {
        commitSuccess(context, str, str2, str3);
    }

    public static void commitSuccess(Context context2, String str, String str2, String str3) {
        if (context2 == null) {
            Log.d(TAG, "请先初始化或者传入context ");
        } else if (LoginSwitch.isInABTestRegion("armsMonitor", -1)) {
            sendRequestToArms(buildData(context2, str, str2, str3));
        }
    }

    private static String buildData(Context context2, String str, String str2, String str3) {
        Uri.Builder builderBuildUpon = Uri.parse("?").buildUpon();
        try {
            builderBuildUpon.appendQueryParameter("p1", str).appendQueryParameter(C4902f.f15121X, str2).appendQueryParameter("type", "action").appendQueryParameter("app_version", Mtop.instance(context2).getMtopConfig().appVersion).appendQueryParameter(PluginConstants.KEY_SDK_VERSION, "5.6.8.5").appendQueryParameter("uid", Mtop.instance(context2).getUserId()).appendQueryParameter("sid", Mtop.instance(context2).getSid()).appendQueryParameter("device_id", Mtop.instance(context2).getDeviceId()).appendQueryParameter("ua", Mtop.instance(context2).getTtid()).appendQueryParameter(SignConstants.MIDDLE_PARAM_ENV, "pre").appendQueryParameter("pid", Mtop.instance(context2).getMtopConfig().appKey);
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

    private static void sendRequestToArms(final String str) {
        BackgroundExecutor.execute(new Runnable() { // from class: com.ali.user.mobile.ArmsMonitor.1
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
                        Log.e(ArmsMonitor.TAG, "code:" + httpsURLConnection.getResponseCode());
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
                Log.d(ArmsMonitor.TAG, sb.toString());
            }
        });
    }
}
