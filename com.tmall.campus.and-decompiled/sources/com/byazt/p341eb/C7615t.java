package com.byazt.p341eb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9801cz;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.eb.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 462, 15})
public class C7615t {

    /* JADX INFO: renamed from: vf */
    public static SoftReference<ConcurrentHashMap<String, Map<String, Object>>> f32452vf;

    /* JADX INFO: renamed from: t */
    private static SharedPreferences m32984t(String str) {
        return ((InterfaceC9801cz) C9619dt.getService("kv_store_factory")).get(m32982dt(str));
    }

    /* JADX INFO: renamed from: dt */
    private static String m32982dt(String str) {
        return TextUtils.isEmpty(str) ? "sphelper_ttopenadsdk" : str;
    }

    /* JADX INFO: renamed from: t */
    private static Object m32985t(String str, String str2) {
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap;
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = f32452vf;
        if (softReference == null || (concurrentHashMap = softReference.get()) == null || (map = concurrentHashMap.get(m32982dt(str))) == null) {
            return null;
        }
        return map.get(str2);
    }

    /* JADX INFO: renamed from: a */
    private static void m32981a(String str, String str2, Object obj) {
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = f32452vf;
        if (softReference == null || softReference.get() == null) {
            f32452vf = new SoftReference<>(new ConcurrentHashMap());
        }
        String strM32982dt = m32982dt(str);
        ConcurrentHashMap<String, Map<String, Object>> concurrentHashMap = f32452vf.get();
        if (concurrentHashMap.get(strM32982dt) == null) {
            concurrentHashMap.put(strM32982dt, new HashMap());
        }
        concurrentHashMap.get(strM32982dt).put(str2, obj);
    }

    /* JADX INFO: renamed from: i */
    private static void m32983i(String str) {
        Map<String, Object> map;
        SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = f32452vf;
        if (softReference == null || softReference.get() == null || (map = f32452vf.get().get(m32982dt(str))) == null) {
            return;
        }
        map.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public static synchronized <T> void m32992vf(String str, String str2, T t) {
        try {
            SharedPreferences sharedPreferencesM32984t = m32984t(str);
            if (sharedPreferencesM32984t == null) {
                return;
            }
            if (t.equals(m32985t(str, str2))) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesM32984t.edit();
            if (t instanceof Boolean) {
                editorEdit.putBoolean(str2, ((Boolean) t).booleanValue());
            }
            if (t instanceof String) {
                editorEdit.putString(str2, (String) t);
            }
            if (t instanceof Integer) {
                editorEdit.putInt(str2, ((Integer) t).intValue());
            }
            if (t instanceof Long) {
                editorEdit.putLong(str2, ((Long) t).longValue());
            }
            if (t instanceof Float) {
                editorEdit.putFloat(str2, ((Float) t).floatValue());
            }
            editorEdit.apply();
            m32981a(str, str2, t);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m32990vf(String str, String str2, String str3) {
        Object objM32985t = m32985t(str, str2);
        if (objM32985t != null) {
            return String.valueOf(objM32985t);
        }
        Object objM32978a = m32978a(str, str2, str3);
        m32981a(str, str2, objM32978a);
        return String.valueOf(objM32978a);
    }

    /* JADX INFO: renamed from: a */
    private static Object m32978a(String str, String str2, String str3) {
        String strM32982dt = m32982dt(str);
        if (!m32993vf(strM32982dt, str2)) {
            return null;
        }
        if (str3.equalsIgnoreCase("string")) {
            return m32986t(strM32982dt, str2, null);
        }
        if (str3.equalsIgnoreCase("boolean")) {
            return Boolean.valueOf(m32994vf(strM32982dt, str2, false));
        }
        if (str3.equalsIgnoreCase(IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL)) {
            return Integer.valueOf(m32988vf(strM32982dt, str2, 0));
        }
        if (str3.equalsIgnoreCase("long")) {
            return Long.valueOf(m32989vf(strM32982dt, str2, 0L));
        }
        if (str3.equalsIgnoreCase(TypedValues.Custom.S_FLOAT)) {
            return Float.valueOf(m32987vf(strM32982dt, str2, 0.0f));
        }
        if (str3.equalsIgnoreCase("string_set")) {
            return m32986t(strM32982dt, str2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private static String m32986t(String str, String str2, String str3) {
        SharedPreferences sharedPreferencesM32984t = m32984t(str);
        return sharedPreferencesM32984t == null ? str3 : sharedPreferencesM32984t.getString(str2, str3);
    }

    /* JADX INFO: renamed from: vf */
    private static int m32988vf(String str, String str2, int i) {
        SharedPreferences sharedPreferencesM32984t = m32984t(str);
        return sharedPreferencesM32984t == null ? i : sharedPreferencesM32984t.getInt(str2, i);
    }

    /* JADX INFO: renamed from: vf */
    private static float m32987vf(String str, String str2, float f) {
        SharedPreferences sharedPreferencesM32984t = m32984t(str);
        return sharedPreferencesM32984t == null ? f : sharedPreferencesM32984t.getFloat(str2, f);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m32994vf(String str, String str2, boolean z) {
        SharedPreferences sharedPreferencesM32984t = m32984t(str);
        return sharedPreferencesM32984t == null ? z : sharedPreferencesM32984t.getBoolean(str2, z);
    }

    /* JADX INFO: renamed from: vf */
    private static long m32989vf(String str, String str2, long j) {
        SharedPreferences sharedPreferencesM32984t = m32984t(str);
        return sharedPreferencesM32984t == null ? j : sharedPreferencesM32984t.getLong(str2, j);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m32993vf(String str, String str2) {
        SharedPreferences sharedPreferencesM32984t = m32984t(str);
        return sharedPreferencesM32984t != null && sharedPreferencesM32984t.contains(str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m32980a(String str, String str2) {
        Map<String, Object> map;
        try {
            SharedPreferences sharedPreferencesM32984t = m32984t(str);
            if (sharedPreferencesM32984t == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferencesM32984t.edit();
            editorEdit.remove(str2);
            editorEdit.apply();
            SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference = f32452vf;
            if (softReference == null || softReference.get() == null) {
                return;
            }
            String strM32982dt = m32982dt(str);
            if (!TextUtils.isEmpty(strM32982dt) && (map = f32452vf.get().get(strM32982dt)) != null && map.size() != 0) {
                map.remove(str2);
                SoftReference<ConcurrentHashMap<String, Map<String, Object>>> softReference2 = f32452vf;
                if (softReference2 == null || softReference2.get() == null) {
                    return;
                }
                f32452vf.get().put(strM32982dt, map);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m32991vf(String str) {
        SharedPreferences.Editor editorEdit = m32984t(str).edit();
        editorEdit.clear();
        editorEdit.apply();
        m32983i(str);
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, ?> m32979a(String str) {
        return m32984t(str).getAll();
    }
}
