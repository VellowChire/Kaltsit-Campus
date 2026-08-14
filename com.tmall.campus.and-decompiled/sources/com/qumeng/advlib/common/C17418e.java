package com.qumeng.advlib.common;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* JADX INFO: renamed from: com.qumeng.advlib.common.e */
/* JADX INFO: loaded from: classes6.dex */
public class C17418e {

    /* JADX INFO: renamed from: a */
    public static String f64891a = "https://tracelog-debug.yunxish.com";

    /* JADX INFO: renamed from: c */
    public static String f64893c = "";

    /* JADX INFO: renamed from: e */
    private static long f64895e = 0;

    /* JADX INFO: renamed from: f */
    private static long f64896f = 0;

    /* JADX INFO: renamed from: g */
    private static int f64897g = -1;

    /* JADX INFO: renamed from: h */
    private static boolean f64898h = false;

    /* JADX INFO: renamed from: j */
    private static Handler f64900j;

    /* JADX INFO: renamed from: d */
    private static final StringBuilder f64894d = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public static String f64892b = "";

    /* JADX INFO: renamed from: i */
    private static final HandlerThread f64899i = new HandlerThread("cpc/sdk-remote-" + f64892b);

    /* JADX INFO: renamed from: com.qumeng.advlib.common.e$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f64901a;

        public a(String str) {
            this.f64901a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C17418e.m76353a(this.f64901a);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static Handler m76342a() {
        if (f64900j == null) {
            synchronized (C17418e.class) {
                try {
                    if (f64900j == null) {
                        HandlerThread handlerThread = f64899i;
                        handlerThread.start();
                        f64900j = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
        return f64900j;
    }

    /* JADX INFO: renamed from: b */
    public static void m76354b(Context context, String str, Map<String, String> map) {
        m76349a(context, m76343a(context), str, map);
    }

    /* JADX INFO: renamed from: c */
    public static void m76356c() {
        f64896f = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m76355b() {
        if (f64897g == -1) {
            f64897g = new Random().nextInt(10);
        }
        return f64897g == 1;
    }

    /* JADX INFO: renamed from: c */
    public static void m76357c(Context context, String str, Map<String, String> map) {
        if (context != null) {
            HashMap map2 = new HashMap();
            map2.put("op1", "LOAD_ERROR");
            map2.put("opt_error", str);
            try {
                map2.put("opt_process", C17419f.m76369c(context));
            } catch (Throwable unused) {
            }
            if (map != null && map.size() > 0) {
                map2.putAll(map);
            }
            m76354b(context, "LoadSdk", map2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76351a(Runnable runnable) {
        Handler handlerM76342a = m76342a();
        if (handlerM76342a != null) {
            handlerM76342a.post(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76352a(Runnable runnable, long j) {
        Handler handlerM76342a = m76342a();
        if (handlerM76342a != null) {
            handlerM76342a.postDelayed(runnable, j);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76347a(Context context, String str, String str2, long j) {
        try {
            if (m76355b()) {
                HashMap map = new HashMap();
                map.put("op1", str);
                map.put("opt_download", "sdk");
                map.put("opt_url", str2 + "");
                if (j > 0) {
                    map.put("opt_block_time", j + "");
                }
                m76354b(context, "Download", map);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76348a(Context context, String str, String str2, String str3, long j) {
        try {
            HashMap map = new HashMap();
            map.put("op1", str);
            map.put("op2", str2);
            map.put("opt_download", "sdk");
            map.put("opt_url", str3 + "");
            if (j > 0) {
                map.put("opt_block_time", j + "");
            }
            m76354b(context, "DownloadError", map);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76346a(Context context, int i) {
        if (context == null || !m76355b()) {
            return;
        }
        HashMap map = new HashMap();
        map.put("op1", "Loading");
        map.put("opt_loadId", f64896f + "");
        map.put("opt_step", i + "");
        StringBuilder sb = f64894d;
        sb.append(i + "-");
        map.put("opt_path", sb.toString());
        long jCurrentTimeMillis = f64895e != 0 ? System.currentTimeMillis() - f64895e : 0L;
        f64895e = System.currentTimeMillis();
        map.put("opt_loadTime", jCurrentTimeMillis + "");
        m76354b(context, "LoadSdk", map);
        Log.i("reportLoadsdkLoading", "step = " + i + " , time = " + jCurrentTimeMillis);
    }

    /* JADX INFO: renamed from: a */
    public static void m76350a(Context context, String str, String str2, Map map, boolean z, boolean z2) {
        if (context != null) {
            HashMap map2 = new HashMap();
            map2.put("op1", str);
            map2.put("op2", str2);
            map2.put("opt_unzip", (z ? 1 : 0) + "");
            map2.put("opt_checkonline", (z2 ? 1 : 0) + "");
            map2.put(CrashHianalyticsData.THREAD_NAME, Thread.currentThread().getName());
            if (map != null && map.size() > 0) {
                map2.putAll(map);
            }
            m76354b(context, "SDKError", map2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m76349a(Context context, String str, String str2, Map<String, String> map) {
        a aVar = new a(m76344a(str, (Map<String, String>) m76345a(context, str2, map)));
        Handler handlerM76342a = m76342a();
        if (handlerM76342a != null) {
            handlerM76342a.post(aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m76344a(String str, Map<String, String> map) {
        return str + C17419f.m76363a(map);
    }

    /* JADX INFO: renamed from: a */
    private static Map m76345a(Context context, String str, Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("os", MUSConfig.ANDROID);
        map2.put("timestamp", String.valueOf(System.currentTimeMillis()));
        map2.put("opt_bootstrap_v", f64892b);
        map2.put("opt_lib_v", f64893c);
        map2.put("t", str + "");
        if (context != null) {
            map2.put("opt_app_pkgid", context.getPackageName());
            map2.put("opt_app_vn", C17419f.m76368b(context));
            map2.put("opt_app_vc", C17419f.m76358a(context) + "");
        }
        map2.put("opt_os_version", Build.VERSION.RELEASE + "");
        if (map != null) {
            try {
                Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    map2.put(key, map.get(key));
                }
            } catch (Throwable unused) {
            }
        }
        try {
            String str2 = Build.BRAND;
            if (str2 != null) {
                map2.put("opt_brand", str2);
            }
            String str3 = Build.MODEL;
            if (str3 != null) {
                map2.put("opt_model", str3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public static void m76353a(String str) throws Throwable {
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("http://") || str.startsWith("https://")) {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            try {
                uRLConnectionOpenConnection.connect();
                int responseCode = ((HttpURLConnection) uRLConnectionOpenConnection).getResponseCode();
                if (responseCode != 200) {
                    Log.e("NetUtils", "ERROR " + String.valueOf(responseCode) + " on url \"" + str + "\"");
                }
                try {
                    ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Throwable th) {
                try {
                    ((HttpURLConnection) uRLConnectionOpenConnection).disconnect();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m76343a(Context context) {
        if (context == null) {
            return f64891a;
        }
        if (f64898h) {
            return f64891a;
        }
        String strM76305a = C17416c.m76305a(context, f64891a, "trace_log");
        f64891a = strM76305a;
        f64898h = true;
        return strM76305a;
    }
}
