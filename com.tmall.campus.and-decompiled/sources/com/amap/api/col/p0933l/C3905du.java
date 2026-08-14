package com.amap.api.col.p0933l;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.3l.du */
/* JADX INFO: compiled from: StatisticsUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3905du {

    /* JADX INFO: renamed from: a */
    public static boolean f6309a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f6310b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f6311c = false;

    /* JADX INFO: renamed from: d */
    public static boolean f6312d = false;

    /* JADX INFO: renamed from: e */
    public static boolean f6313e = false;

    /* JADX INFO: renamed from: f */
    public static boolean f6314f = false;

    /* JADX INFO: renamed from: g */
    public static boolean f6315g = false;

    /* JADX INFO: renamed from: h */
    public static boolean f6316h = false;

    /* JADX INFO: renamed from: i */
    public static boolean f6317i = false;

    /* JADX INFO: renamed from: j */
    public static boolean f6318j = false;

    /* JADX INFO: renamed from: k */
    public static HashMap<String, Boolean> f6319k = new HashMap<>();

    /* JADX INFO: renamed from: l */
    public static ConcurrentHashMap<Integer, Integer> f6320l = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: m */
    public static ConcurrentHashMap<Integer, Integer> f6321m = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static void m3905a(Context context, boolean z) {
        try {
            String strM3897a = m3897a(z);
            C4028ii c4028ii = new C4028ii(context, "3dmap", "9.6.0", "O001");
            c4028ii.m5087a(strM3897a);
            C4029ij.m5093a(c4028ii, context);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m3897a(boolean z) {
        try {
            return "{\"Quest\":" + z + C3781i.f5608d;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3902a(Context context, long j) {
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_rendertime", Long.valueOf(j));
            map.put("amap_3dmap_render_background", 0L);
            m3904a(context, "O005", m3896a(map));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3908b(Context context, boolean z) {
        if (f6309a) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_stylemap", Integer.valueOf(z ? 1 : 0));
            m3904a(context, "O006", m3896a(map));
            f6309a = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3911c(Context context, boolean z) {
        if (f6310b) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_indoormap", Integer.valueOf(z ? 1 : 0));
            m3904a(context, "O007", m3896a(map));
            f6310b = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m3903a(Context context, String str) {
        try {
            if (f6319k != null && !TextUtils.isEmpty(str)) {
                if (f6319k.containsKey(str) && f6319k.get(str).booleanValue()) {
                    return;
                }
                HashMap map = new HashMap();
                map.put("amap_3dmap_coordinate", str);
                m3904a(context, "O008", m3896a(map));
                if (!f6319k.containsKey(str)) {
                    f6319k.put(str, Boolean.TRUE);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3898a(Context context) {
        if (f6311c) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_heatmap", 1);
            m3904a(context, "O009", m3896a(map));
            f6311c = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3906b(Context context) {
        if (f6312d) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_offlinemap", 1);
            m3904a(context, "O010", m3896a(map));
            f6312d = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3909c(Context context) {
        if (f6313e) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_particleoverlay", 1);
            m3904a(context, "O011", m3896a(map));
            f6313e = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m3912d(Context context) {
        if (f6315g) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_bzmapreview", 1);
            m3904a(context, "O012", m3896a(map));
            f6315g = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m3913e(Context context) {
        if (f6316h) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_wxmapreview", 1);
            m3904a(context, "O013", m3896a(map));
            f6316h = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m3914f(Context context) {
        if (f6317i) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_dxmapreview", 1);
            m3904a(context, "0016", m3896a(map));
            f6317i = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m3915g(Context context) {
        if (f6314f) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_renderfps", 1);
            m3904a(context, "O014", m3896a(map));
            f6314f = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m3916h(Context context) {
        if (f6318j) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_buildingoverlay", 1);
            m3904a(context, "O015", m3896a(map));
            f6318j = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3900a(Context context, int i, int i2, String str) {
        if (context == null) {
            return;
        }
        try {
            synchronized (f6320l) {
                try {
                    if (!f6320l.containsKey(Integer.valueOf(i)) || f6320l.get(Integer.valueOf(i)).intValue() < 2) {
                        HashMap map = new HashMap();
                        map.put("amap_3dmap_map_request_type", String.valueOf(i2));
                        map.put("amap_3dmap_map_request_info", str);
                        m3904a(context, "O019", m3896a(map));
                        if (!f6320l.containsKey(Integer.valueOf(i))) {
                            f6320l.put(Integer.valueOf(i), 0);
                        } else {
                            f6320l.put(Integer.valueOf(i), Integer.valueOf(f6320l.get(Integer.valueOf(i)).intValue() + 1));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3901a(Context context, int i, long j, long j2) {
        try {
            synchronized (f6321m) {
                try {
                    if (!f6321m.containsKey(Integer.valueOf(i)) || f6321m.get(Integer.valueOf(i)).intValue() < 2) {
                        HashMap map = new HashMap();
                        map.put("amap_3dmap_map_request_rendertime", Long.valueOf(j));
                        map.put("amap_3dmap_map_request_size", Long.valueOf(j2));
                        m3904a(context, "O020", m3896a(map));
                        if (!f6321m.containsKey(Integer.valueOf(i))) {
                            f6321m.put(Integer.valueOf(i), 0);
                        } else {
                            f6321m.put(Integer.valueOf(i), Integer.valueOf(f6321m.get(Integer.valueOf(i)).intValue() + 1));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3907b(Context context, String str) {
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_engine_init_fail", str);
            m3904a(context, "O021", m3896a(map));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3910c(Context context, String str) {
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_res_load_fail", str);
            m3904a(context, "O022", m3896a(map));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3899a(Context context, int i) {
        try {
            HashMap map = new HashMap();
            map.put("amap_3dmap_draw_fail", Integer.valueOf(i));
            m3904a(context, "O023", m3896a(map));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> String m3896a(Map<String, T> map) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("{");
            for (Map.Entry<String, T> entry : map.entrySet()) {
                sb.append("\"" + entry.getKey() + "\":");
                sb.append(entry.getValue());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(C3781i.f5608d);
            return sb.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3904a(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        try {
            C4028ii c4028ii = new C4028ii(context, "3dmap", "9.6.0", str);
            c4028ii.m5087a(str2);
            C4029ij.m5093a(c4028ii, context);
        } catch (Throwable unused) {
        }
    }
}
