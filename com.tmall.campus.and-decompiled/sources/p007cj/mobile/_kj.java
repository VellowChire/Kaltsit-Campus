package p007cj.mobile;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Calendar;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public final class _kj {

    /* JADX INFO: renamed from: _a */
    public static final ConcurrentHashMap<String, SharedPreferences> f1635_a = new ConcurrentHashMap<>(4);

    /* JADX INFO: renamed from: _b */
    public static final ConcurrentHashMap f1636_b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: _c */
    public static final Object f1637_c = new Object();

    /* JADX INFO: renamed from: _a */
    public static void m840_a(Context context, String str, long j) {
        if (context == null || str == null) {
            return;
        }
        m847_b(Long.valueOf(j), str);
        C1976_d.m1230_b(new _ki(context, str, j));
    }

    /* JADX INFO: renamed from: _a */
    public static void m841_a(Context context, String str, String str2) {
        if (context != null) {
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            m847_b(str2, str);
            C1976_d.m1230_b(new _kg(context, str, str2));
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m842_a(SharedPreferences.Editor editor) {
        try {
            editor.apply();
        } catch (Exception e) {
            e.getMessage();
            try {
                editor.commit();
            } catch (Exception e2) {
                e2.getMessage();
            }
        }
    }

    /* JADX INFO: renamed from: _c */
    public static SharedPreferences m848_c(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, SharedPreferences> concurrentHashMap = f1635_a;
        SharedPreferences sharedPreferences = concurrentHashMap.get(str);
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        try {
            sharedPreferences = context.getApplicationContext().getSharedPreferences(str, 0);
            if (sharedPreferences != null) {
                concurrentHashMap.put(str, sharedPreferences);
            }
        } catch (SecurityException | Exception e) {
            e.getMessage();
        }
        return sharedPreferences;
    }

    /* JADX INFO: renamed from: _d */
    public static String m849_d(Context context, String str) {
        if (context == null) {
            return "";
        }
        String str2 = (String) m839_a((Object) "", str);
        if (!TextUtils.isEmpty(str2) && !str2.equals("")) {
            return str2;
        }
        SharedPreferences sharedPreferencesM848_c = m848_c(context, "fw_sdk_config");
        if (sharedPreferencesM848_c == null) {
            return "";
        }
        try {
            String string = sharedPreferencesM848_c.getString(str, "");
            m847_b(string, str);
            return string;
        } catch (Exception e) {
            e.getMessage();
            return "";
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m844_a(boolean z, boolean z2) {
        if (z) {
            m843_a("sdk_local_enhance_limit", "enhanceLimit", m838_a("sdk_local_enhance_limit", "enhanceLimit") + 1);
            m843_a("sdk_local_enhance_last_time", "enhanceLastTime", System.currentTimeMillis());
            if (z2) {
                m843_a("sdk_local_enhance_f_click_limit", "fClickLimit", m838_a("sdk_local_enhance_f_click_limit", "fClickLimit") + 1);
            }
        }
    }

    /* JADX INFO: renamed from: _b */
    public static long m846_b(Context context, String str) {
        if (context != null && str != null) {
            Long l = (Long) m839_a((Object) 0L, str);
            if (l != null && l.longValue() != 0) {
                return l.longValue();
            }
            SharedPreferences sharedPreferencesM848_c = m848_c(context, "fw_sdk_config");
            if (sharedPreferencesM848_c == null) {
                return 0L;
            }
            try {
                long j = sharedPreferencesM848_c.getLong(str, 0L);
                m847_b(Long.valueOf(j), str);
                return j;
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return 0L;
    }

    /* JADX INFO: renamed from: _b */
    public static void m847_b(Object obj, String str) {
        ConcurrentHashMap concurrentHashMap = f1636_b;
        if (!concurrentHashMap.containsKey("fw_sdk_config")) {
            synchronized (f1637_c) {
                try {
                    if (!concurrentHashMap.containsKey("fw_sdk_config")) {
                        concurrentHashMap.put("fw_sdk_config", new ConcurrentHashMap());
                    }
                } finally {
                }
            }
        }
        Map concurrentHashMap2 = (Map) concurrentHashMap.get("fw_sdk_config");
        if (concurrentHashMap2 == null) {
            synchronized (f1637_c) {
                try {
                    concurrentHashMap2 = (Map) concurrentHashMap.get("fw_sdk_config");
                    if (concurrentHashMap2 == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                        concurrentHashMap.put("fw_sdk_config", concurrentHashMap2);
                    }
                } finally {
                }
            }
        }
        concurrentHashMap2.put(str, obj);
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m845_a(Context context, String str) {
        if (context != null) {
            Boolean bool = (Boolean) m839_a(Boolean.TRUE, str);
            if (bool != null) {
                return bool.booleanValue();
            }
            SharedPreferences sharedPreferencesM848_c = m848_c(context, "fw_sdk_config");
            if (sharedPreferencesM848_c == null) {
                return true;
            }
            try {
                boolean z = sharedPreferencesM848_c.getBoolean(str, true);
                m847_b(Boolean.valueOf(z), str);
                return z;
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: _a */
    public static long m838_a(String str, String str2) {
        Context context = PtgAdSdk.getContext();
        String str3 = "{}";
        if (context != null) {
            String str4 = (String) m839_a((Object) "{}", str);
            if (TextUtils.isEmpty(str4) || str4.equals("{}")) {
                SharedPreferences sharedPreferencesM848_c = m848_c(context, "fw_sdk_config");
                if (sharedPreferencesM848_c != null) {
                    try {
                        String string = sharedPreferencesM848_c.getString(str, "{}");
                        m847_b(string, str);
                        str3 = string;
                    } catch (Exception e) {
                        e.getMessage();
                    }
                }
            } else {
                str3 = str4;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            String strOptString = jSONObject.optString("dataTime");
            Calendar calendar = Calendar.getInstance();
            if ((calendar.get(1) + "_" + (calendar.get(2) + 1) + "_" + calendar.get(5)).equals(strOptString)) {
                return jSONObject.optLong(str2);
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static Object m839_a(Object obj, String str) {
        Map map;
        if (str == null || (map = (Map) f1636_b.get("fw_sdk_config")) == null) {
            return obj;
        }
        try {
            if (!map.containsKey(str)) {
                return null;
            }
            Object obj2 = map.get(str);
            if (obj2 != null && obj != null) {
                if (obj.getClass().isInstance(obj2)) {
                    return obj2;
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return obj;
    }

    /* JADX INFO: renamed from: _a */
    public static void m843_a(String str, String str2, long j) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            Calendar calendar = Calendar.getInstance();
            jSONObject.put("dataTime", calendar.get(1) + "_" + (calendar.get(2) + 1) + "_" + calendar.get(5));
            jSONObject.put(str2, j);
            string = jSONObject.toString();
        } catch (Exception unused) {
            string = "";
        }
        m841_a(PtgAdSdk.getContext(), str, string);
    }
}
