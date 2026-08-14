package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24166ac;
import com.xiaomi.push.C24169af;
import com.xiaomi.push.C24188ay;
import com.xiaomi.push.C24196bf;
import com.xiaomi.push.C24198bh;
import com.xiaomi.push.C24204bn;
import com.xiaomi.push.C24304fm;
import com.xiaomi.push.C24372i;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.C24422s;
import com.xiaomi.push.EnumC24417o;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.push.service.m */
/* JADX INFO: loaded from: classes8.dex */
public class C24511m {

    /* JADX INFO: renamed from: a */
    public static C24510l f78125a;

    /* JADX INFO: renamed from: a */
    public static a f78126a;

    /* JADX INFO: renamed from: com.xiaomi.push.service.m$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo86220a();
    }

    /* JADX INFO: renamed from: a */
    public static int m86282a(Context context) {
        return context.getSharedPreferences("mipush_account", 0).getInt("enc_req_fail_count", 0);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C24510l m86283a(Context context) {
        try {
            C24510l c24510l = f78125a;
            if (c24510l != null) {
                return c24510l;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_account", 0);
            String string = sharedPreferences.getString(AlipayConstant.SSO_ALIPAY_UUID_KEY, null);
            String string2 = sharedPreferences.getString("token", null);
            String string3 = sharedPreferences.getString("security", null);
            String string4 = sharedPreferences.getString("app_id", null);
            String string5 = sharedPreferences.getString("app_token", null);
            String string6 = sharedPreferences.getString("package_name", null);
            String string7 = sharedPreferences.getString("device_id", null);
            int i = sharedPreferences.getInt("env_type", 1);
            if (!TextUtils.isEmpty(string7) && C24372i.m85425a(string7)) {
                string7 = C24372i.m85446k(context);
                sharedPreferences.edit().putString("device_id", string7).commit();
            }
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                return null;
            }
            String strM85446k = C24372i.m85446k(context);
            if (!"com.xiaomi.xmsf".equals(context.getPackageName()) && !TextUtils.isEmpty(strM85446k) && !TextUtils.isEmpty(string7) && !string7.equals(strM85446k)) {
                AbstractC24090b.m83710a("read_phone_state permission changes.");
            }
            C24510l c24510l2 = new C24510l(string, string2, string3, string4, string5, string6, i);
            f78125a = c24510l2;
            return c24510l2;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0347 A[Catch: all -> 0x004d, TryCatch #7 {all -> 0x004d, blocks: (B:6:0x0009, B:9:0x0011, B:11:0x0023, B:13:0x002b, B:15:0x0042, B:19:0x0051, B:21:0x0062, B:22:0x0068, B:24:0x0072, B:25:0x0077, B:29:0x0083, B:33:0x008f, B:37:0x009b, B:38:0x00a5, B:44:0x00b9, B:46:0x00c2, B:48:0x00ea, B:50:0x00f6, B:51:0x0109, B:53:0x0113, B:55:0x0119, B:56:0x012d, B:58:0x0133, B:59:0x0138, B:61:0x015b, B:62:0x0165, B:63:0x019c, B:65:0x01a2, B:66:0x01a9, B:69:0x01b8, B:70:0x01e9, B:72:0x0209, B:75:0x0210, B:77:0x0227, B:80:0x022e, B:86:0x024c, B:88:0x0252, B:111:0x031c, B:112:0x032e, B:116:0x0347, B:118:0x0352, B:113:0x0332, B:84:0x0235, B:41:0x00b1, B:122:0x0358, B:126:0x0366), top: B:136:0x0009, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062 A[Catch: all -> 0x004d, TryCatch #7 {all -> 0x004d, blocks: (B:6:0x0009, B:9:0x0011, B:11:0x0023, B:13:0x002b, B:15:0x0042, B:19:0x0051, B:21:0x0062, B:22:0x0068, B:24:0x0072, B:25:0x0077, B:29:0x0083, B:33:0x008f, B:37:0x009b, B:38:0x00a5, B:44:0x00b9, B:46:0x00c2, B:48:0x00ea, B:50:0x00f6, B:51:0x0109, B:53:0x0113, B:55:0x0119, B:56:0x012d, B:58:0x0133, B:59:0x0138, B:61:0x015b, B:62:0x0165, B:63:0x019c, B:65:0x01a2, B:66:0x01a9, B:69:0x01b8, B:70:0x01e9, B:72:0x0209, B:75:0x0210, B:77:0x0227, B:80:0x022e, B:86:0x024c, B:88:0x0252, B:111:0x031c, B:112:0x032e, B:116:0x0347, B:118:0x0352, B:113:0x0332, B:84:0x0235, B:41:0x00b1, B:122:0x0358, B:126:0x0366), top: B:136:0x0009, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072 A[Catch: all -> 0x004d, TryCatch #7 {all -> 0x004d, blocks: (B:6:0x0009, B:9:0x0011, B:11:0x0023, B:13:0x002b, B:15:0x0042, B:19:0x0051, B:21:0x0062, B:22:0x0068, B:24:0x0072, B:25:0x0077, B:29:0x0083, B:33:0x008f, B:37:0x009b, B:38:0x00a5, B:44:0x00b9, B:46:0x00c2, B:48:0x00ea, B:50:0x00f6, B:51:0x0109, B:53:0x0113, B:55:0x0119, B:56:0x012d, B:58:0x0133, B:59:0x0138, B:61:0x015b, B:62:0x0165, B:63:0x019c, B:65:0x01a2, B:66:0x01a9, B:69:0x01b8, B:70:0x01e9, B:72:0x0209, B:75:0x0210, B:77:0x0227, B:80:0x022e, B:86:0x024c, B:88:0x0252, B:111:0x031c, B:112:0x032e, B:116:0x0347, B:118:0x0352, B:113:0x0332, B:84:0x0235, B:41:0x00b1, B:122:0x0358, B:126:0x0366), top: B:136:0x0009, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b9 A[Catch: all -> 0x004d, TryCatch #7 {all -> 0x004d, blocks: (B:6:0x0009, B:9:0x0011, B:11:0x0023, B:13:0x002b, B:15:0x0042, B:19:0x0051, B:21:0x0062, B:22:0x0068, B:24:0x0072, B:25:0x0077, B:29:0x0083, B:33:0x008f, B:37:0x009b, B:38:0x00a5, B:44:0x00b9, B:46:0x00c2, B:48:0x00ea, B:50:0x00f6, B:51:0x0109, B:53:0x0113, B:55:0x0119, B:56:0x012d, B:58:0x0133, B:59:0x0138, B:61:0x015b, B:62:0x0165, B:63:0x019c, B:65:0x01a2, B:66:0x01a9, B:69:0x01b8, B:70:0x01e9, B:72:0x0209, B:75:0x0210, B:77:0x0227, B:80:0x022e, B:86:0x024c, B:88:0x0252, B:111:0x031c, B:112:0x032e, B:116:0x0347, B:118:0x0352, B:113:0x0332, B:84:0x0235, B:41:0x00b1, B:122:0x0358, B:126:0x0366), top: B:136:0x0009, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ea A[Catch: all -> 0x004d, TryCatch #7 {all -> 0x004d, blocks: (B:6:0x0009, B:9:0x0011, B:11:0x0023, B:13:0x002b, B:15:0x0042, B:19:0x0051, B:21:0x0062, B:22:0x0068, B:24:0x0072, B:25:0x0077, B:29:0x0083, B:33:0x008f, B:37:0x009b, B:38:0x00a5, B:44:0x00b9, B:46:0x00c2, B:48:0x00ea, B:50:0x00f6, B:51:0x0109, B:53:0x0113, B:55:0x0119, B:56:0x012d, B:58:0x0133, B:59:0x0138, B:61:0x015b, B:62:0x0165, B:63:0x019c, B:65:0x01a2, B:66:0x01a9, B:69:0x01b8, B:70:0x01e9, B:72:0x0209, B:75:0x0210, B:77:0x0227, B:80:0x022e, B:86:0x024c, B:88:0x0252, B:111:0x031c, B:112:0x032e, B:116:0x0347, B:118:0x0352, B:113:0x0332, B:84:0x0235, B:41:0x00b1, B:122:0x0358, B:126:0x0366), top: B:136:0x0009, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015b A[Catch: all -> 0x004d, TryCatch #7 {all -> 0x004d, blocks: (B:6:0x0009, B:9:0x0011, B:11:0x0023, B:13:0x002b, B:15:0x0042, B:19:0x0051, B:21:0x0062, B:22:0x0068, B:24:0x0072, B:25:0x0077, B:29:0x0083, B:33:0x008f, B:37:0x009b, B:38:0x00a5, B:44:0x00b9, B:46:0x00c2, B:48:0x00ea, B:50:0x00f6, B:51:0x0109, B:53:0x0113, B:55:0x0119, B:56:0x012d, B:58:0x0133, B:59:0x0138, B:61:0x015b, B:62:0x0165, B:63:0x019c, B:65:0x01a2, B:66:0x01a9, B:69:0x01b8, B:70:0x01e9, B:72:0x0209, B:75:0x0210, B:77:0x0227, B:80:0x022e, B:86:0x024c, B:88:0x0252, B:111:0x031c, B:112:0x032e, B:116:0x0347, B:118:0x0352, B:113:0x0332, B:84:0x0235, B:41:0x00b1, B:122:0x0358, B:126:0x0366), top: B:136:0x0009, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a2 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #7 {all -> 0x004d, blocks: (B:6:0x0009, B:9:0x0011, B:11:0x0023, B:13:0x002b, B:15:0x0042, B:19:0x0051, B:21:0x0062, B:22:0x0068, B:24:0x0072, B:25:0x0077, B:29:0x0083, B:33:0x008f, B:37:0x009b, B:38:0x00a5, B:44:0x00b9, B:46:0x00c2, B:48:0x00ea, B:50:0x00f6, B:51:0x0109, B:53:0x0113, B:55:0x0119, B:56:0x012d, B:58:0x0133, B:59:0x0138, B:61:0x015b, B:62:0x0165, B:63:0x019c, B:65:0x01a2, B:66:0x01a9, B:69:0x01b8, B:70:0x01e9, B:72:0x0209, B:75:0x0210, B:77:0x0227, B:80:0x022e, B:86:0x024c, B:88:0x0252, B:111:0x031c, B:112:0x032e, B:116:0x0347, B:118:0x0352, B:113:0x0332, B:84:0x0235, B:41:0x00b1, B:122:0x0358, B:126:0x0366), top: B:136:0x0009, inners: #0, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x022d  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized C24510l m86284a(Context context, String str, String str2, String str3) {
        String strSubstring;
        String strM85428b;
        String strM85419a;
        String str4;
        PackageInfo packageInfo;
        int iM85414a;
        boolean z;
        C24196bf c24196bfM84141a;
        boolean z2;
        String string;
        String str5;
        JSONObject jSONObject;
        boolean z3 = true;
        if (context != null) {
            try {
                if (C24198bh.m84154c(context)) {
                    TreeMap treeMap = new TreeMap();
                    treeMap.put("devid", C24372i.m85420a(context, false));
                    C24510l c24510l = f78125a;
                    if (c24510l == null || TextUtils.isEmpty(c24510l.f78119a)) {
                        strSubstring = null;
                        C24188ay.m84091a(context).m84093a(treeMap);
                        strM85428b = C24372i.m85428b(context);
                        if (!TextUtils.isEmpty(strM85428b)) {
                            treeMap.put("vdevid", strM85428b);
                        }
                        strM85419a = C24372i.m85419a(context);
                        if (!TextUtils.isEmpty(strM85419a)) {
                            treeMap.put("gaid", strM85419a);
                        }
                        String str6 = !m86291a(context) ? "1000271" : str2;
                        String str7 = !m86291a(context) ? "420100086271" : str3;
                        str4 = !m86291a(context) ? "com.xiaomi.xmsf" : str;
                        treeMap.put("appid", str6);
                        treeMap.put("apptoken", str7);
                        try {
                            packageInfo = context.getPackageManager().getPackageInfo(str4, 16384);
                        } catch (Exception e) {
                            AbstractC24090b.m83713a(e);
                            packageInfo = null;
                        }
                        treeMap.put("appversion", packageInfo == null ? String.valueOf(packageInfo.versionCode) : "0");
                        treeMap.put("sdkversion", Integer.toString(30806));
                        treeMap.put("packagename", str4);
                        treeMap.put("model", Build.MODEL);
                        treeMap.put("board", Build.BOARD);
                        if (!C24414l.m85860d()) {
                            String strM85441f = C24372i.m85441f(context);
                            String str8 = TextUtils.isEmpty(strM85441f) ? "" : "" + C24204bn.m84194a(strM85441f);
                            String strM85443h = C24372i.m85443h(context);
                            if (!TextUtils.isEmpty(str8) && !TextUtils.isEmpty(strM85443h)) {
                                str8 = str8 + SymbolExpUtil.SYMBOL_COMMA + strM85443h;
                            }
                            if (!TextUtils.isEmpty(str8)) {
                                treeMap.put("imei_md5", str8);
                            }
                        }
                        treeMap.put("os", Build.VERSION.RELEASE + "-" + Build.VERSION.INCREMENTAL);
                        iM85414a = C24372i.m85414a();
                        if (iM85414a >= 0) {
                            treeMap.put("space_id", Integer.toString(iM85414a));
                        }
                        treeMap.put("brand", Build.BRAND + "");
                        treeMap.put("ram", C24372i.m85417a());
                        treeMap.put("rom", C24372i.m85427b());
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry : treeMap.entrySet()) {
                            try {
                                jSONObject2.put((String) entry.getKey(), entry.getValue());
                            } catch (JSONException e2) {
                                AbstractC24090b.m83718d("failed to add data in json format: k=" + ((String) entry.getKey()) + ",v=" + ((String) entry.getValue()) + ". " + e2);
                            }
                        }
                        String strM86177a = C24475bi.m86177a(jSONObject2.toString());
                        TreeMap treeMap2 = new TreeMap();
                        treeMap2.put("requestData", strM86177a);
                        treeMap2.put("keyPairVer", "1");
                        if (m86282a(context) < 2 || TextUtils.isEmpty(strM86177a)) {
                            z = false;
                        } else {
                            AbstractC24090b.m83710a("r.data = " + strM86177a);
                            z = true;
                        }
                        String strM86285a = m86285a(context, z);
                        if (z) {
                            treeMap = treeMap2;
                        }
                        try {
                            c24196bfM84141a = C24198bh.m84141a(context, strM86285a, treeMap);
                        } catch (IOException e3) {
                            AbstractC24090b.m83718d("device registration request failed. " + e3);
                            c24196bfM84141a = null;
                        }
                        if (c24196bfM84141a == null && c24196bfM84141a.f76149a == 200) {
                            String strM84137a = c24196bfM84141a.m84137a();
                            if (!TextUtils.isEmpty(strM84137a)) {
                                try {
                                    jSONObject = new JSONObject(strM84137a);
                                } catch (JSONException e4) {
                                    e = e4;
                                    z2 = z;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                }
                                try {
                                    if (jSONObject.getInt("code") == 0) {
                                        JSONObject jSONObject3 = jSONObject.getJSONObject("data");
                                        String string2 = jSONObject3.getString("ssecurity");
                                        String string3 = jSONObject3.getString("token");
                                        String string4 = jSONObject3.getString("userId");
                                        if (TextUtils.isEmpty(strSubstring)) {
                                            strSubstring = C3770a.f5519u + C24204bn.m84193a(6);
                                        }
                                        C24510l c24510l2 = new C24510l(string4 + "@xiaomi.com/" + strSubstring, string3, string2, str6, str7, str4, C24166ac.m84015a());
                                        m86289a(context, c24510l2);
                                        C24372i.m85421a(context, jSONObject3.optString("vdevid"));
                                        f78125a = c24510l2;
                                        m86288a(context, 0);
                                        AbstractC24090b.m83710a("device registration is successful. " + string4);
                                        return c24510l2;
                                    }
                                    z2 = z;
                                    C24514p.m86302a(context, jSONObject.getInt("code"), jSONObject.optString("description"));
                                    AbstractC24090b.m83710a("device registration resp: " + strM84137a);
                                } catch (JSONException e5) {
                                    e = e5;
                                    str5 = "failed to parse respone json data. " + e;
                                    AbstractC24090b.m83718d(str5);
                                } catch (Throwable th2) {
                                    th = th2;
                                    str5 = "unknow throwable. " + th;
                                    AbstractC24090b.m83718d(str5);
                                }
                                str5 = "failed to parse respone json data. " + e;
                                AbstractC24090b.m83718d(str5);
                            }
                            if (z2) {
                            }
                            string = "fail to register push account. meet error.";
                        } else {
                            z2 = z;
                            if (z2) {
                                m86288a(context, m86282a(context) + 1);
                            }
                            string = "fail to register push account. meet error.";
                        }
                    } else {
                        treeMap.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, f78125a.f78119a);
                        int iLastIndexOf = f78125a.f78119a.lastIndexOf("/");
                        if (iLastIndexOf != -1) {
                            strSubstring = f78125a.f78119a.substring(iLastIndexOf + 1);
                        }
                        C24188ay.m84091a(context).m84093a(treeMap);
                        strM85428b = C24372i.m85428b(context);
                        if (!TextUtils.isEmpty(strM85428b)) {
                        }
                        strM85419a = C24372i.m85419a(context);
                        if (!TextUtils.isEmpty(strM85419a)) {
                        }
                        if (!m86291a(context)) {
                        }
                        if (!m86291a(context)) {
                        }
                        if (!m86291a(context)) {
                        }
                        treeMap.put("appid", str6);
                        treeMap.put("apptoken", str7);
                        packageInfo = context.getPackageManager().getPackageInfo(str4, 16384);
                        treeMap.put("appversion", packageInfo == null ? String.valueOf(packageInfo.versionCode) : "0");
                        treeMap.put("sdkversion", Integer.toString(30806));
                        treeMap.put("packagename", str4);
                        treeMap.put("model", Build.MODEL);
                        treeMap.put("board", Build.BOARD);
                        if (!C24414l.m85860d()) {
                        }
                        treeMap.put("os", Build.VERSION.RELEASE + "-" + Build.VERSION.INCREMENTAL);
                        iM85414a = C24372i.m85414a();
                        if (iM85414a >= 0) {
                        }
                        treeMap.put("brand", Build.BRAND + "");
                        treeMap.put("ram", C24372i.m85417a());
                        treeMap.put("rom", C24372i.m85427b());
                        JSONObject jSONObject22 = new JSONObject();
                        while (r9.hasNext()) {
                        }
                        String strM86177a2 = C24475bi.m86177a(jSONObject22.toString());
                        TreeMap treeMap22 = new TreeMap();
                        treeMap22.put("requestData", strM86177a2);
                        treeMap22.put("keyPairVer", "1");
                        if (m86282a(context) < 2) {
                            z = false;
                            String strM86285a2 = m86285a(context, z);
                            if (z) {
                            }
                            c24196bfM84141a = C24198bh.m84141a(context, strM86285a2, treeMap);
                            if (c24196bfM84141a == null) {
                                z2 = z;
                                if (z2) {
                                }
                                string = "fail to register push account. meet error.";
                            }
                        }
                    }
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("fail to register push account. c=");
                    if (context == null) {
                        z3 = false;
                    }
                    sb.append(z3);
                    string = sb.toString();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("fail to register push account. c=");
            if (context == null) {
            }
            sb2.append(z3);
            string = sb2.toString();
        }
        AbstractC24090b.m83710a(string);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m86285a(Context context, boolean z) {
        StringBuilder sb;
        String str;
        if (C24169af.f76049a && C24414l.m85857b(context)) {
            String strM85874a = C24422s.m85874a("log.tag.debug.xmsf.dr", "");
            if (!TextUtils.isEmpty(strM85874a)) {
                AbstractC24090b.m83710a("[debug] device register url：" + strM85874a);
                return strM85874a;
            }
        }
        String strM85952a = C24441a.m85951a(context).m85952a();
        String str2 = z ? "/pass/v2/register/encrypt" : "/pass/v2/register";
        if (C24166ac.m84018b()) {
            sb = new StringBuilder();
            sb.append("http://");
            sb.append(C24304fm.f76691b);
            str = ":9085";
        } else if (EnumC24417o.China.name().equals(strM85952a)) {
            sb = new StringBuilder();
            str = "https://cn.register.xmpush.xiaomi.com";
        } else if (EnumC24417o.Global.name().equals(strM85952a)) {
            sb = new StringBuilder();
            str = "https://register.xmpush.global.xiaomi.com";
        } else if (EnumC24417o.Europe.name().equals(strM85952a)) {
            sb = new StringBuilder();
            str = "https://fr.register.xmpush.global.xiaomi.com";
        } else if (EnumC24417o.Russia.name().equals(strM85952a)) {
            sb = new StringBuilder();
            str = "https://ru.register.xmpush.global.xiaomi.com";
        } else if (EnumC24417o.India.name().equals(strM85952a)) {
            sb = new StringBuilder();
            str = "https://idmb.register.xmpush.global.xiaomi.com";
        } else {
            sb = new StringBuilder();
            sb.append("https://");
            str = C24166ac.m84017a() ? "sandbox.xmpush.xiaomi.com" : "register.xmpush.xiaomi.com";
        }
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m86286a() {
        a aVar = f78126a;
        if (aVar != null) {
            aVar.mo86220a();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m86287a(Context context) {
        context.getSharedPreferences("mipush_account", 0).edit().clear().commit();
        f78125a = null;
        m86286a();
    }

    /* JADX INFO: renamed from: a */
    public static void m86288a(Context context, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_account", 0).edit();
        editorEdit.putInt("enc_req_fail_count", i);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public static void m86289a(Context context, C24510l c24510l) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_account", 0).edit();
        editorEdit.putString(AlipayConstant.SSO_ALIPAY_UUID_KEY, c24510l.f78119a);
        editorEdit.putString("security", c24510l.f78121c);
        editorEdit.putString("token", c24510l.f78120b);
        editorEdit.putString("app_id", c24510l.f78122d);
        editorEdit.putString("package_name", c24510l.f78124f);
        editorEdit.putString("app_token", c24510l.f78123e);
        editorEdit.putString("device_id", C24372i.m85446k(context));
        editorEdit.putInt("env_type", c24510l.f78118a);
        editorEdit.commit();
        m86286a();
    }

    /* JADX INFO: renamed from: a */
    public static void m86290a(a aVar) {
        f78126a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m86291a(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }
}
