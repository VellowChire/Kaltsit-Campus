package com.kwad.sdk.crash.report.upload;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.kwad.sdk.core.network.C15081c;
import com.kwad.sdk.core.network.C15100p;
import com.kwad.sdk.core.network.idc.C15090a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.utils.C15537a;
import com.kwad.sdk.utils.C15637y;
import com.taobao.android.weex_ability.connection.MUSConnectionModule;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.HTTP;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.upload.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15314b {
    /* JADX INFO: renamed from: a */
    private static void m69812a(@NonNull File file, @NonNull String str, String str2, @NonNull Map<String, String> map, @NonNull InterfaceC15313a interfaceC15313a) throws Throwable {
        DataInputStream dataInputStream;
        OutputStream outputStream;
        C14994c.m68247d("AnrAndNativeAdExceptionCollector", "uploadLogFile " + Thread.currentThread());
        C15081c c15081c = new C15081c();
        String string = UUID.randomUUID().toString();
        String name = file.getName();
        String str3 = "https://" + C15090a.m68628Mo().m68645Z("ulog", "ulog-sdk.gifshow.com") + "/rest/log/sdk/file/upload";
        int i = -1;
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str3).openConnection();
            try {
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setDoInput(true);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setConnectTimeout(5000);
                httpURLConnection2.setReadTimeout(5000);
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setRequestProperty(MUSConnectionModule.NAME, "Keep-Alive");
                httpURLConnection2.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, C15100p.getUserAgent());
                httpURLConnection2.setRequestProperty("Charset", "UTF-8");
                httpURLConnection2.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + string);
                httpURLConnection2.setRequestProperty("Content-MD5", Base64.encodeToString(C15537a.m70679hD(file.getPath()), 2));
                httpURLConnection2.setRequestProperty("file-type", "." + C15637y.getExtension(file.getName()));
                httpURLConnection2.setRequestProperty("origin-name", name);
                httpURLConnection2.setRequestProperty("Cookie", "did=" + str);
                httpURLConnection2.connect();
                outputStream = httpURLConnection2.getOutputStream();
                try {
                    for (String str4 : map.keySet()) {
                        outputStream.write(m69813f(str4, map.get(str4), string));
                    }
                    byte[] bytes = ("\r\n--" + string + "--\r\n").getBytes();
                    StringBuilder sb = new StringBuilder();
                    sb.append("--");
                    sb.append(string);
                    sb.append(HTTP.CRLF);
                    sb.append("Content-Disposition: form-data;name=\"file\";filename=\"" + name + "\"\r\n");
                    sb.append("Content-Type: application/octet-stream\r\n\r\n");
                    outputStream.write(sb.toString().getBytes());
                    dataInputStream = new DataInputStream(new FileInputStream(file));
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i2 = dataInputStream.read(bArr);
                            if (i2 == -1) {
                                break;
                            } else {
                                outputStream.write(bArr, 0, i2);
                            }
                        }
                        outputStream.write(HTTP.CRLF.getBytes());
                        outputStream.write(bytes);
                        outputStream.flush();
                        int responseCode = httpURLConnection2.getResponseCode();
                        c15081c.code = responseCode;
                        c15081c.aSW = responseCode;
                        if (responseCode == 200) {
                            c15081c.aSY = C15326h.inputStream2String(httpURLConnection2.getInputStream());
                            try {
                                if (new JSONObject(c15081c.aSY).optInt("result", -1) == 1) {
                                    interfaceC15313a.mo69809QK();
                                } else {
                                    C15317e c15317e = C15317e.bfU;
                                    interfaceC15313a.mo69808QJ();
                                }
                            } catch (JSONException unused) {
                                C15317e c15317e2 = C15317e.bfU;
                                interfaceC15313a.mo69808QJ();
                            }
                            C14994c.m68247d("AnrAndNativeAdExceptionCollector", "response.body= " + c15081c.aSY);
                        } else {
                            C15317e c15317e3 = C15317e.bfU;
                            C15317e.bga.m69819CZ();
                            interfaceC15313a.mo69808QJ();
                            C15090a c15090aM68628Mo = C15090a.m68628Mo();
                            int i3 = c15081c.code;
                            if (i3 == 0) {
                                i3 = -1;
                            }
                            c15090aM68628Mo.m68647a(str3, i3, (Throwable) null);
                        }
                        C15320b.closeQuietly(httpURLConnection2);
                    } catch (Exception e) {
                        e = e;
                        httpURLConnection = httpURLConnection2;
                        try {
                            C15317e c15317e4 = C15317e.bfU;
                            e.getCause();
                            interfaceC15313a.mo69808QJ();
                            C15090a c15090aM68628Mo2 = C15090a.m68628Mo();
                            int i4 = c15081c.code;
                            if (i4 != 0) {
                                i = i4;
                            }
                            c15090aM68628Mo2.m68647a(str3, i, e);
                            C14994c.printStackTrace(e);
                            C15320b.closeQuietly(httpURLConnection);
                        } catch (Throwable th) {
                            th = th;
                            C15320b.closeQuietly(httpURLConnection);
                            C15320b.closeQuietly(dataInputStream);
                            C15320b.closeQuietly(outputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = httpURLConnection2;
                        C15320b.closeQuietly(httpURLConnection);
                        C15320b.closeQuietly(dataInputStream);
                        C15320b.closeQuietly(outputStream);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    dataInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    dataInputStream = null;
                }
            } catch (Exception e3) {
                e = e3;
                dataInputStream = null;
                outputStream = null;
            } catch (Throwable th4) {
                th = th4;
                dataInputStream = null;
                outputStream = null;
            }
        } catch (Exception e4) {
            e = e4;
            dataInputStream = null;
            outputStream = null;
        } catch (Throwable th5) {
            th = th5;
            dataInputStream = null;
            outputStream = null;
        }
        C15320b.closeQuietly(dataInputStream);
        C15320b.closeQuietly(outputStream);
    }

    /* JADX INFO: renamed from: f */
    private static byte[] m69813f(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("--");
        sb.append(str3);
        sb.append(HTTP.CRLF);
        sb.append("Content-Disposition: form-data; name=\"" + str + "\"");
        sb.append(HTTP.CRLF);
        sb.append("Content-Length: " + str2.length());
        sb.append(HTTP.CRLF);
        sb.append(HTTP.CRLF);
        sb.append(str2);
        sb.append(HTTP.CRLF);
        return sb.toString().getBytes();
    }

    /* JADX INFO: renamed from: a */
    private static Map<String, String> m69810a(C15318f c15318f) {
        HashMap map = new HashMap();
        if (c15318f == null) {
            return map;
        }
        if (!TextUtils.isEmpty(c15318f.bgl)) {
            map.put("uploadToken", c15318f.bgl);
        }
        if (!TextUtils.isEmpty(c15318f.bgi)) {
            map.put(NotificationCompat.CATEGORY_SYSTEM, c15318f.bgi);
        }
        if (!TextUtils.isEmpty(c15318f.bgh)) {
            map.put("did", c15318f.bgh);
        }
        if (!TextUtils.isEmpty(c15318f.bgg)) {
            map.put("sid", c15318f.bgg);
        }
        if (!TextUtils.isEmpty(c15318f.beC)) {
            map.put("appver", c15318f.beC);
        }
        if (!TextUtils.isEmpty(c15318f.mTaskId)) {
            map.put("taskId", c15318f.mTaskId);
        }
        if (!TextUtils.isEmpty(c15318f.mToken)) {
            map.put("token", c15318f.mToken);
        }
        if (!TextUtils.isEmpty(c15318f.bgf)) {
            map.put("uid", c15318f.bgf);
        }
        if (!TextUtils.isEmpty(c15318f.bgj)) {
            map.put(MediationConstant.KEY_EXTRA_INFO, c15318f.bgj);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static void m69811a(File file, C15318f c15318f, InterfaceC15313a interfaceC15313a) throws Throwable {
        m69812a(file, c15318f.bgh, c15318f.mToken, m69810a(c15318f), interfaceC15313a);
    }
}
