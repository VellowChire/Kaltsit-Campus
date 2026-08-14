package com.byazt.p656sl;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import com.byakv.p250z.TTEncryptUtils;
import com.byazt.p303cj.C7381y;
import com.byazt.p479kg.C8607vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p600qa.C9548dt;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p775xr.C10823vf;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import mtopsdk.network.util.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sl.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 78, 16})
public class C9948vf {

    /* JADX INFO: renamed from: g */
    public static volatile boolean f44800g;

    /* JADX INFO: renamed from: vf */
    public static JSONObject f44804vf;

    /* JADX INFO: renamed from: w */
    public static volatile boolean f44805w;

    /* JADX INFO: renamed from: y */
    public static volatile int f44806y;

    /* JADX INFO: renamed from: dt */
    public static final String[] f44799dt = {"GET", "POST"};

    /* JADX INFO: renamed from: i */
    public static final String[] f44801i = {oO00OOOo.OooO0OO, "app_version", "tt_data"};

    /* JADX INFO: renamed from: a */
    public static final String[] f44798a = {oO00OOOo.OooO0OO, "version_code", "ab_client", "ab_version", "ab_feature", "ab_group", "iid", "device_platform"};

    /* JADX INFO: renamed from: t */
    public static final String[] f44803t = {"tt_data", "device_platform"};

    /* JADX INFO: renamed from: mj */
    public static Object f44802mj = new Object();

    /* JADX INFO: renamed from: vf */
    public static boolean m48034vf(int i) {
        return i >= 500 && i < 600;
    }

    /* JADX INFO: renamed from: vf */
    private static String m48030vf(String str) {
        if (TextUtils.isEmpty(str) || !C8607vf.m39853y()) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String query = uri.getQuery();
        ArrayList<Pair> arrayList = new ArrayList();
        for (String str2 : f44801i) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                arrayList.add(new Pair(str2, queryParameter));
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (Pair pair : arrayList) {
            builderBuildUpon.appendQueryParameter((String) pair.first, (String) pair.second);
        }
        builderBuildUpon.appendQueryParameter("tt_info", new String(Base64.encode(C9548dt.m45780vf(query), 8)));
        return builderBuildUpon.build().toString();
    }

    /* JADX INFO: renamed from: vf */
    public static String m48031vf(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        HashMap map = new HashMap(strArr.length);
        for (String str2 : strArr) {
            String queryParameter = uri.getQueryParameter(str2);
            if (!TextUtils.isEmpty(queryParameter)) {
                map.put(str2, queryParameter);
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str3 : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str3, (String) map.get(str3));
        }
        return builderBuildUpon.build().toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:54|(1:56)(1:57)|(2:127|58)|(11:59|(1:61)(1:136)|33|106|85|(2:114|87)|(2:108|81)|90|(1:92)|93|94)|64|116|65|(1:67)) */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0187, code lost:
    
        r11 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01df A[EXC_TOP_SPLITTER, PHI: r1 r12
  0x01df: PHI (r1v3 java.io.BufferedReader) = (r1v2 java.io.BufferedReader), (r1v11 java.io.BufferedReader) binds: [B:88:0x0204, B:80:0x01dd] A[DONT_GENERATE, DONT_INLINE]
  0x01df: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v12 java.lang.String) binds: [B:88:0x0204, B:80:0x01dd] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0201 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x020b  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9947t m48027vf(int i, String str, HashMap<String, String> map, byte[] bArr) {
        DataOutputStream dataOutputStream;
        String string;
        BufferedReader bufferedReader;
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream2;
        int responseCode;
        StringBuilder sb;
        C9947t c9947t = new C9947t(null, null);
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            if (i == 0) {
                httpURLConnection.setDoOutput(false);
            } else if (i == 1) {
                httpURLConnection.setDoOutput(true);
            } else {
                C9549fo.m45783a((Throwable) null);
            }
            httpURLConnection.setRequestMethod(f44799dt[i]);
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    } else {
                        C9549fo.m45783a((Throwable) null);
                    }
                }
            }
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
            if (bArr == null || bArr.length <= 0) {
                dataOutputStream2 = null;
            } else {
                dataOutputStream2 = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    dataOutputStream2.write(bArr);
                    dataOutputStream2.flush();
                    dataOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    string = null;
                    bufferedReader = null;
                }
            }
            responseCode = httpURLConnection.getResponseCode();
            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
            if (str != null) {
                try {
                    if (str.contains("device_register_only")) {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, List<String>> entry2 : headerFields.entrySet()) {
                            String key = entry2.getKey();
                            List<String> value = entry2.getValue();
                            if (key != null) {
                                jSONObject.put(key, m48032vf(value));
                            }
                        }
                        c9947t.m48022vf(jSONObject);
                    }
                } catch (Exception e) {
                    C8826qa.m41125dt("csj_log", "error:" + e.getMessage());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream = null;
            string = null;
            bufferedReader = null;
        }
        if (responseCode == 200) {
            if (httpURLConnection.getContentLength() < 10240) {
                InputStream inputStream = httpURLConnection.getInputStream();
                if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                    bufferedReader = new BufferedReader(new InputStreamReader(new GZIPInputStream(inputStream)));
                } else {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                }
                try {
                    sb = new StringBuilder(inputStream.available());
                } catch (Throwable th3) {
                    th = th3;
                    string = null;
                }
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append("\n");
                    Throwable th4 = th;
                    dataOutputStream = dataOutputStream2;
                    th = th4;
                    try {
                        C10823vf.m52891t("__kite", "error:" + th.getMessage());
                        C9549fo.m45783a(th);
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        if (C9549fo.f42876a) {
                            C9549fo.m45787vf("http response: " + string, null);
                        }
                        c9947t.m48021vf(string);
                        return c9947t;
                    } finally {
                    }
                }
                string = sb.toString();
                JSONObject jSONObject2 = new JSONObject(string);
                jSONObject2.put("http_code", 200);
                string = jSONObject2.toString();
                if (C10823vf.m52889a()) {
                    C10823vf.m52894vf("__kite", "response:" + string + " X-Tt-Logid:" + httpURLConnection.getHeaderField("X-Tt-Logid"));
                }
            } else {
                C9549fo.m45783a((Throwable) null);
                string = null;
                bufferedReader = null;
            }
        } else {
            if (C10823vf.m52889a()) {
                C10823vf.m52894vf("__kite", "error code:" + responseCode + " id:" + httpURLConnection.getHeaderField("X-Tt-Logid"));
            }
            String string2 = new JSONObject().put("http_code", responseCode).toString();
            try {
                C8826qa.m41139vf(new RuntimeException("HttpCode:" + responseCode));
                string = string2;
                bufferedReader = null;
            } catch (Throwable th5) {
                bufferedReader = null;
                dataOutputStream = dataOutputStream2;
                th = th5;
                string = string2;
                C10823vf.m52891t("__kite", "error:" + th.getMessage());
                C9549fo.m45783a(th);
                if (dataOutputStream != null) {
                }
                if (bufferedReader != null) {
                }
            }
        }
        if (dataOutputStream2 != null) {
            try {
                dataOutputStream2.close();
            } catch (IOException unused3) {
            }
        }
        if (bufferedReader != null) {
        }
        if (C9549fo.f42876a) {
        }
        c9947t.m48021vf(string);
        return c9947t;
    }

    /* JADX INFO: renamed from: vf */
    private static String m48032vf(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int size = list.size();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            if (str == null) {
                str = "null";
            }
            if (i == 0) {
                sb.append(str);
            } else {
                sb.append(", ");
                sb.append(str);
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    public static C9947t m48028vf(String str, JSONObject jSONObject) {
        HashMap map = new HashMap(2);
        if (C8607vf.m39853y()) {
            map.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            map.put("Content-Type", "application/json; charset=utf-8");
        }
        return m48027vf(1, m48030vf(str), map, C9548dt.m45780vf(jSONObject.toString()));
    }

    /* JADX INFO: renamed from: vf */
    public static String m48029vf(Context context, String str, byte[] bArr, String str2, boolean z, boolean z2) {
        byte[] bArrM48036vf;
        try {
            try {
                HashMap map = new HashMap();
                if (z) {
                    try {
                        bArrM48036vf = m48036vf(bArr);
                        map.put(Constants.Protocol.CONTENT_ENCODING, "gzip");
                    } catch (Exception unused) {
                        return null;
                    }
                } else {
                    bArrM48036vf = m48035vf(context, bArr);
                    map.put("log-encode-type", "gzip");
                    str = str + "&tt_data=a";
                    if (z2) {
                        str = str + "&config_retry=b";
                    }
                    map.remove(Constants.Protocol.CONTENT_ENCODING);
                    map.put("Content-Type", "application/octet-stream;tt-data=a");
                }
                if (!TextUtils.isEmpty(str2)) {
                    map.put("Content-Type", str2);
                }
                C9947t c9947tM48027vf = m48027vf(1, str, map, bArrM48036vf);
                if (c9947tM48027vf != null) {
                    return c9947tM48027vf.m48020vf();
                }
                return null;
            } catch (RuntimeException e) {
                C10823vf.m52891t("__kite", e.getMessage());
            }
        } catch (Exception e2) {
            C10823vf.m52891t("__kite", e2.getMessage());
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public static byte[] m48036vf(byte[] bArr) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream(8192);
            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        } catch (Throwable th) {
            th = th;
        }
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static byte[] m48035vf(Context context, byte[] bArr) throws Exception {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (context != null) {
                m48033vf(context);
                if (f44806y >= 3) {
                    return null;
                }
                byte[] bArrM26483vf = TTEncryptUtils.m26483vf(byteArray, byteArray.length);
                m48024a(context);
                return bArrM26483vf;
            }
            return TTEncryptUtils.m26483vf(byteArray, byteArray.length);
        } catch (Throwable th) {
            try {
                C10823vf.m52891t("__kite", "gzip " + th);
                return null;
            } finally {
                gZIPOutputStream.close();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m48033vf(Context context) {
        if (f44805w || context == null) {
            return;
        }
        synchronized (f44802mj) {
            try {
                SharedPreferences sharedPreferencesM45792a = C9552ju.m45792a(context);
                f44806y = sharedPreferencesM45792a.getInt("app_log_encrypt_faild_count", 0);
                SharedPreferences.Editor editorEdit = sharedPreferencesM45792a.edit();
                editorEdit.putInt("app_log_encrypt_faild_count", f44806y + 1);
                editorEdit.apply();
                f44805w = true;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m48024a(Context context) {
        if (f44800g || context == null) {
            return;
        }
        synchronized (f44802mj) {
            try {
                SharedPreferences.Editor editorEdit = C9552ju.m45792a(context).edit();
                if (f44806y > 2) {
                    f44806y -= 2;
                } else {
                    f44806y = 0;
                }
                editorEdit.putInt("app_log_encrypt_faild_count", f44806y);
                editorEdit.apply();
                f44800g = true;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m48026vf(String[] strArr, byte[] bArr, C7381y c7381y) {
        JSONObject jSONObject;
        int iOptInt;
        HashMap map = new HashMap(2);
        if (C8607vf.m39853y()) {
            map.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            map.put("Content-Type", "application/json; charset=utf-8");
        }
        String strM48020vf = null;
        for (String str : strArr) {
            C9947t c9947tM48027vf = m48027vf(1, str, map, bArr);
            strM48020vf = c9947tM48027vf != null ? c9947tM48027vf.m48020vf() : null;
            if (!TextUtils.isEmpty(strM48020vf)) {
                break;
            }
        }
        try {
        } catch (JSONException e) {
            e = e;
            jSONObject = null;
        }
        if (TextUtils.isEmpty(strM48020vf)) {
            jSONObject = null;
            iOptInt = 0;
            if (iOptInt == 200) {
            }
            return iOptInt;
        }
        jSONObject = new JSONObject(strM48020vf);
        try {
            iOptInt = jSONObject.optInt("http_code");
            if (iOptInt == 200) {
                if ("ss_app_log".equals(jSONObject.optString("magic_tag"))) {
                    iOptInt = "success".equals(jSONObject.optString("message")) ? 200 : Integer.valueOf("101").intValue();
                } else {
                    iOptInt = Integer.valueOf("102").intValue();
                }
            }
        } catch (JSONException e2) {
            e = e2;
            C9549fo.m45783a(e);
            iOptInt = 0;
        }
        if (iOptInt == 200) {
            try {
                long jOptLong = jSONObject.optLong("server_time");
                if (jOptLong > 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("server_time", jOptLong);
                    jSONObject2.put("local_time", System.currentTimeMillis() / 1000);
                    f44804vf = jSONObject2;
                }
            } catch (Exception e3) {
                C9549fo.m45783a(e3);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("blacklist");
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(AbstractC3792c.f5671c);
                int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
                HashSet hashSet = new HashSet(length);
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i, null);
                    if (!TextUtils.isEmpty(strOptString)) {
                        hashSet.add(strOptString);
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("v3");
                int length2 = jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.length() : 0;
                HashSet hashSet2 = new HashSet(length2);
                for (int i2 = 0; i2 < length2; i2++) {
                    String strOptString2 = jSONArrayOptJSONArray2.optString(i2, null);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        hashSet2.add(strOptString2);
                    }
                }
            }
        }
        return iOptInt;
        C9549fo.m45783a(e);
        iOptInt = 0;
        if (iOptInt == 200) {
        }
        return iOptInt;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m48023a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        HashMap map = new HashMap(2);
        if (C8607vf.m39853y()) {
            map.put("Content-Type", "application/octet-stream;tt-data=a");
        } else {
            map.put("Content-Type", "application/json; charset=utf-8");
        }
        C9947t c9947tM48027vf = m48027vf(1, str, map, C9548dt.m45780vf(jSONObject.toString()));
        if (c9947tM48027vf == null || c9947tM48027vf.m48020vf() == null) {
            jSONObject2 = null;
        } else {
            try {
                jSONObject2 = new JSONObject(c9947tM48027vf.m48020vf());
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
                jSONObject2 = null;
            }
        }
        if (jSONObject2 == null || !"ss_app_log".equals(jSONObject2.optString("magic_tag", ""))) {
            return null;
        }
        return jSONObject2.optJSONObject(WeexContainerFragment.KEY_CONFIG);
    }

    /* JADX INFO: renamed from: t */
    public static JSONObject m48025t(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        C9947t c9947tM48027vf = m48027vf(1, str, null, C9548dt.m45780vf(jSONObject.toString()));
        if (c9947tM48027vf == null || c9947tM48027vf.m48020vf() == null) {
            jSONObject2 = null;
        } else {
            try {
                jSONObject2 = new JSONObject(c9947tM48027vf.m48020vf());
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
                jSONObject2 = null;
            }
        }
        if (jSONObject2 == null || !"success".equals(jSONObject2.optString("message", ""))) {
            return null;
        }
        return jSONObject2.optJSONObject("data");
    }
}
