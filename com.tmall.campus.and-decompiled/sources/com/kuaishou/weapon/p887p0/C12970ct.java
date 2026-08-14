package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ct */
/* JADX INFO: loaded from: classes5.dex */
public class C12970ct {

    /* JADX INFO: renamed from: a */
    public static String f54435a = "appkey";

    /* JADX INFO: renamed from: b */
    public static String f54436b = "secretkey";

    /* JADX INFO: renamed from: c */
    public static String f54437c = "pver";

    /* JADX INFO: renamed from: d */
    public static String f54438d = "sdkver";

    /* JADX INFO: renamed from: e */
    public static String f54439e = "ksid";

    /* JADX INFO: renamed from: f */
    public static String f54440f = "timestamp";

    /* JADX INFO: renamed from: g */
    public static String f54441g = "sign";

    /* JADX INFO: renamed from: a */
    public static String m58451a(Map<String, String> map) {
        String str = "";
        for (Map.Entry<String, String> entry : map.entrySet()) {
            str = str + "&" + entry.getKey() + "=" + entry.getValue();
        }
        return str.substring(1);
    }

    /* JADX INFO: renamed from: a */
    public static String m58450a(Context context) {
        Map mapM58456d = m58456d(context);
        if (mapM58456d == null || mapM58456d.size() <= 0) {
            return null;
        }
        String str = "";
        for (Map.Entry entry : mapM58456d.entrySet()) {
            str = str + "&" + ((String) entry.getKey()) + "=" + ((String) entry.getValue());
        }
        return str.substring(1);
    }

    /* JADX INFO: renamed from: d */
    private static Map m58456d(Context context) {
        try {
            String str = WeaponHI.sKSAppkey;
            String str2 = WeaponHI.sKSSecKey;
            HashMap map = new HashMap();
            map.put(f54435a, str);
            map.put(f54436b, str2);
            map.put(f54440f, String.valueOf(System.currentTimeMillis() / 1000));
            map.put(f54441g, m58453b(map));
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m58452a(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(C13009t.f54740a, C12941br.m58347a(context));
            jSONObject.put("hp", context.getPackageName());
            jSONObject.put("hv", C12929bf.m58247q(context));
            jSONObject.put("dpver", C12996h.m58591a(context, "re_po_rt").m58603b(C12981dd.f54592g, C12938bo.f54297e));
            jSONObject.put("platform", 1);
            jSONObject.put(PushConstants.URI_PACKAGE_NAME, C12938bo.f54299g);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m58454b(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            m58452a(context, jSONObject);
            jSONObject.put("sdkver", WeaponHI.sKSSdkver);
            jSONObject.put("pluginver", "5.4.3");
            jSONObject.put("device_id", C12961ck.m58398b(context));
            jSONObject.put("iv", AbstractC3792c.f5671c);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m58455c(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C13009t.f54740a, C12941br.m58347a(context));
            jSONObject.put("hp", context.getPackageName());
            jSONObject.put("hv", C12929bf.m58247q(context));
            try {
                String strM58603b = C12996h.m58591a(context, "re_po_rt").m58603b(C12981dd.f54594i, C12938bo.f54297e);
                if (TextUtils.isEmpty(strM58603b)) {
                    strM58603b = C12938bo.f54297e;
                }
                jSONObject.put("pver", strM58603b);
            } catch (Exception unused) {
                jSONObject.put("pver", C12938bo.f54297e);
            }
            jSONObject.put("platform", 1);
            jSONObject.put(PushConstants.URI_PACKAGE_NAME, C12938bo.f54299g);
            jSONObject.put("sdkver", WeaponHI.sKSSdkver);
            jSONObject.put("pluginver", "5.4.3");
            jSONObject.put("device_id", C12961ck.m58398b(context));
            jSONObject.put("iv", AbstractC3792c.f5671c);
            return jSONObject;
        } catch (Exception unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m58453b(Map map) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(map.get(f54435a));
            sb.append(map.get(f54436b));
            sb.append(map.get(f54440f));
            return C12994f.m58583a(sb.toString());
        } catch (Exception unused) {
            return null;
        }
    }
}
