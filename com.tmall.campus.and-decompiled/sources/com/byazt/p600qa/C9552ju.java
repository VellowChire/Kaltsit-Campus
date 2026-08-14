package com.byazt.p600qa;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.byakv.p250z.TTEncryptUtils;
import com.byazt.p303cj.C7381y;
import com.byazt.p479kg.C8607vf;
import com.byazt.p479kg.C8609y;
import com.byazt.p479kg.InterfaceC8605mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p554nw.C9254vf;
import com.byazt.p659sp.C9973mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p775xr.C10823vf;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qa.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 50, 3})
public class C9552ju {

    /* JADX INFO: renamed from: vf */
    public static String f42880vf = ":push";

    /* JADX INFO: renamed from: vf */
    public static boolean m45814vf(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m45815vf(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            return jSONObject.toString().equals(jSONObject2.toString());
        }
        return m45814vf((Object) jSONObject, (Object) jSONObject2);
    }

    /* JADX INFO: renamed from: vf */
    public static String m45805vf(Context context) {
        InterfaceC8605mj interfaceC8605mjM39877n;
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        if (c8609yM39837ju != null && (interfaceC8605mjM39877n = c8609yM39837ju.m39877n()) != null) {
            return interfaceC8605mjM39877n.mo39820vf(context);
        }
        return "";
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m45813vf() {
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        if (c8609yM39837ju != null) {
            return c8609yM39837ju.m39884td();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45796a() {
        InterfaceC8605mj interfaceC8605mjM39877n;
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        if (c8609yM39837ju == null || (interfaceC8605mjM39877n = c8609yM39837ju.m39877n()) == null) {
            return false;
        }
        return interfaceC8605mjM39877n.mo39825vf();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m45802t() {
        InterfaceC8605mj interfaceC8605mjM39877n;
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        if (c8609yM39837ju == null || (interfaceC8605mjM39877n = c8609yM39837ju.m39877n()) == null) {
            return false;
        }
        return interfaceC8605mjM39877n.mo39817a();
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m45809vf(JSONObject jSONObject) {
        InterfaceC8605mj interfaceC8605mjM39877n;
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        return (c8609yM39837ju == null || (interfaceC8605mjM39877n = c8609yM39837ju.m39877n()) == null) ? jSONObject : interfaceC8605mjM39877n.mo39822vf(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public static void m45795a(JSONObject jSONObject, JSONObject jSONObject2) {
        InterfaceC8605mj interfaceC8605mjM39877n;
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        if (c8609yM39837ju == null || (interfaceC8605mjM39877n = c8609yM39837ju.m39877n()) == null) {
            return;
        }
        interfaceC8605mjM39877n.mo39823vf(jSONObject, jSONObject2);
    }

    /* JADX INFO: renamed from: a */
    public static String m45794a(JSONObject jSONObject) {
        try {
            byte[] bytes = jSONObject.toString().getBytes("UTF-8");
            if (bytes.length == 0) {
                return "";
            }
            return TTEncryptUtils.clientPackedBase64(bytes, bytes.length);
        } catch (Exception e) {
            C10823vf.m52887a("parseEncrypt#parse error: " + e.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m45810vf(JSONObject jSONObject, String str) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt(oO00OOOo.OooO0OO, C8607vf.m39840mj());
            jSONObject2.putOpt("os", "android");
            jSONObject2.putOpt("os_version", Build.VERSION.RELEASE);
            jSONObject2.putOpt("device_brand", Build.BRAND);
            jSONObject2.putOpt("device_type", Build.MODEL);
            jSONObject2.putOpt("device_platform", "android");
            if (jSONObject != null) {
                jSONObject2.putOpt("app_version", jSONObject.optString("app_version"));
                if (TextUtils.isEmpty(str)) {
                    jSONObject2.putOpt("device_id", jSONObject.optString("device_id"));
                } else {
                    jSONObject2.putOpt("device_id", str);
                }
                jSONObject2.putOpt("device_model", jSONObject.optString("device_model"));
                jSONObject2.putOpt("os_api", Integer.valueOf(jSONObject.optInt("os_api")));
                jSONObject2.putOpt("display_name", jSONObject.optString("display_name"));
                jSONObject2.putOpt("package", jSONObject.optString("package"));
                jSONObject2.putOpt("rom", jSONObject.optString("rom"));
                jSONObject2.putOpt("rom_version", C9254vf.m43648a());
                jSONObject2.putOpt(PluginConstants.KEY_SDK_VERSION, jSONObject.optString("sdk_version_name"));
                jSONObject2.putOpt("version_code", jSONObject.optString("version_code"));
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m45792a(Context context) {
        return C9151a.m42942a(context, C7381y.m31074vf(), 0);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m45797dt() {
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        if (c8609yM39837ju == null) {
            return false;
        }
        return c8609yM39837ju.m39864e();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m45798i() {
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        if (c8609yM39837ju == null) {
            return false;
        }
        return c8609yM39837ju.m39861cz();
    }

    /* JADX INFO: renamed from: w */
    public static InterfaceC8605mj m45816w() {
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        if (c8609yM39837ju == null) {
            return null;
        }
        return c8609yM39837ju.m39877n();
    }

    /* JADX INFO: renamed from: mj */
    public static Looper m45799mj() {
        InterfaceC8605mj interfaceC8605mjM39877n;
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        if (c8609yM39837ju == null || (interfaceC8605mjM39877n = c8609yM39837ju.m39877n()) == null) {
            return null;
        }
        return interfaceC8605mjM39877n.mo39818dt();
    }

    /* JADX INFO: renamed from: vf */
    public static Looper m45804vf(C7381y c7381y) {
        C8609y c8609yM31101oi;
        InterfaceC8605mj interfaceC8605mjM39877n;
        if (c7381y == null || (c8609yM31101oi = c7381y.m31101oi()) == null || (interfaceC8605mjM39877n = c8609yM31101oi.m39877n()) == null) {
            return null;
        }
        return interfaceC8605mjM39877n.mo39819t();
    }

    /* JADX INFO: renamed from: a */
    public static Looper m45793a(C7381y c7381y) {
        C8609y c8609yM31101oi;
        InterfaceC8605mj interfaceC8605mjM39877n;
        if (c7381y == null || (c8609yM31101oi = c7381y.m31101oi()) == null || (interfaceC8605mjM39877n = c8609yM31101oi.m39877n()) == null) {
            return null;
        }
        return interfaceC8605mjM39877n.mo39818dt();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m45803t(Context context) {
        String strM45805vf = m45805vf(context);
        return strM45805vf != null && strM45805vf.endsWith(f42880vf);
    }

    /* JADX INFO: renamed from: t */
    public static JSONObject m45801t(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.opt(next));
            }
        } catch (JSONException e) {
            C9549fo.m45783a(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static String m45808vf(String str, HashMap<String, String> map, String str2) {
        StringBuilder sb = new StringBuilder(str);
        for (String str3 : map.keySet()) {
            String strM45807vf = m45807vf(str3, str2);
            String str4 = map.get(str3);
            String strM45807vf2 = str4 != null ? m45807vf(str4, str2) : "";
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(strM45807vf);
            sb.append("=");
            sb.append(strM45807vf2);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private static String m45807vf(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45811vf(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable th) {
                C9549fo.m45788vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m45812vf(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable th) {
                C9549fo.m45783a(th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m45806vf(String str) {
        InterfaceC8605mj interfaceC8605mjM39877n;
        C8609y c8609yM39837ju = C8607vf.m39837ju();
        if (c8609yM39837ju != null && (interfaceC8605mjM39877n = c8609yM39837ju.m39877n()) != null) {
            return interfaceC8605mjM39877n.mo39821vf(str);
        }
        return "";
    }

    /* JADX INFO: renamed from: t */
    public static JSONObject m45800t(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject();
        m45801t(jSONObject2, jSONObject);
        try {
            String strM48127vf = C9973mj.m48127vf(jSONObject2.optJSONObject("oaid"));
            if (TextUtils.isEmpty(strM48127vf)) {
                return jSONObject2;
            }
            jSONObject2.put("oaid", strM48127vf);
            return jSONObject2;
        } catch (Exception e) {
            C9549fo.m45783a(e);
            return jSONObject2;
        }
    }
}
