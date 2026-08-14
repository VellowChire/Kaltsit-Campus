package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: renamed from: com.beizi.fusion.rm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6556rm {

    /* JADX INFO: renamed from: a */
    private static int f26120a;

    /* JADX INFO: renamed from: com.beizi.fusion.rm$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum a {
        LOG_LEVEL_ERROR(2),
        LOG_LEVEL_WARN(4),
        LOG_LEVEL_DEBUG(8),
        LOG_LEVEL_STACK(16),
        LOG_LEVEL_RENDER(32),
        LOG_LEVEL_ALL(268435455);


        /* JADX INFO: renamed from: a */
        private final int f26128a;

        a(int i) {
            this.f26128a = i;
        }

        /* JADX INFO: renamed from: b */
        public int m24201b() {
            return this.f26128a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m24191a(Context context) {
        C6472ol.m23534a().m23535a(context, "Scope_LogConfig.properties");
        int iM23536b = C6472ol.m23534a().m23536b();
        if (iM23536b > 0) {
            if (iM23536b > 5) {
                f26120a = a.LOG_LEVEL_ALL.m24201b();
            } else {
                f26120a = 1 << iM23536b;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m24195b(String str, String str2) {
        if (m24194a(a.LOG_LEVEL_ERROR)) {
            Log.e("biz_beizi_adn_log", m24196c(str, str2));
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m24196c(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "biz_beizi_adn_log";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return String.format("tag: %s msg: %s", str, str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m24197d(String str, String str2) {
        Log.i("biz_beizi_adn_log", m24196c(str, str2));
    }

    /* JADX INFO: renamed from: e */
    public static void m24198e(String str, String str2) {
        if (m24194a(a.LOG_LEVEL_RENDER)) {
            Log.e("biz_beizi_adn_log", m24196c(str, str2));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m24199f(String str, String str2) {
        if (m24194a(a.LOG_LEVEL_RENDER)) {
            Log.d("biz_beizi_adn_log", m24196c(str, str2));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m24194a(a aVar) {
        int i = f26120a;
        return i != 0 && i >= aVar.m24201b();
    }

    /* JADX INFO: renamed from: a */
    public static void m24193a(Throwable th) {
        if (!m24194a(a.LOG_LEVEL_STACK) || th == null) {
            return;
        }
        th.printStackTrace();
    }

    /* JADX INFO: renamed from: a */
    public static void m24192a(String str, String str2) {
        if (m24194a(a.LOG_LEVEL_DEBUG)) {
            Log.d("biz_beizi_adn_log", m24196c(str, str2));
        }
    }
}
