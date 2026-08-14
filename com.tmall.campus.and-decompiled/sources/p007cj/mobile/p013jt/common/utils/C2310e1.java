package p007cj.mobile.p013jt.common.utils;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2310e1 {
    /* JADX INFO: renamed from: a */
    public static String m1474a(byte[] bArr) {
        String str = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            str = hexString.length() == 1 ? str + "0" + hexString : str + hexString;
        }
        return str.toUpperCase();
    }

    /* JADX INFO: renamed from: b */
    public static int m1477b(String str) {
        try {
            if (m1476a(str)) {
                return 0;
            }
            return Integer.valueOf(str).intValue();
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1476a(String str) {
        return str == null || "".equals(str) || "NULL".equalsIgnoreCase(str);
    }

    /* JADX INFO: renamed from: a */
    public static HashMap m1475a(String str, Class cls) {
        Object objM1473a;
        if (TextUtils.isEmpty(str)) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt != null && objOpt != JSONObject.NULL && (objM1473a = m1473a(objOpt, cls)) != null) {
                    map.put(next, objM1473a);
                }
            }
            return map;
        } catch (Exception e) {
            e.printStackTrace();
            return new HashMap();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m1473a(Object obj, Class cls) {
        if (obj == JSONObject.NULL) {
            return null;
        }
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (cls == String.class) {
            return String.valueOf(obj);
        }
        if (cls == Integer.class) {
            if (obj instanceof Number) {
                return Integer.valueOf(((Number) obj).intValue());
            }
            return Integer.valueOf(String.valueOf(obj));
        }
        if (cls == Long.class) {
            if (obj instanceof Number) {
                return Long.valueOf(((Number) obj).longValue());
            }
            return Long.valueOf(String.valueOf(obj));
        }
        if (cls == Double.class) {
            if (obj instanceof Number) {
                return Double.valueOf(((Number) obj).doubleValue());
            }
            return Double.valueOf(String.valueOf(obj));
        }
        if (cls == Float.class) {
            if (obj instanceof Number) {
                return Float.valueOf(((Number) obj).floatValue());
            }
            return Float.valueOf(String.valueOf(obj));
        }
        if (cls == Boolean.class) {
            return obj instanceof Boolean ? obj : Boolean.valueOf(String.valueOf(obj));
        }
        if (cls == Object.class) {
            return obj;
        }
        return null;
    }
}
