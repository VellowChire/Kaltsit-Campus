package com.p1574uc.webview.internal.stats;

import com.bykv.p828vk.component.ttvideo.player.C11367C;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.webview.internal.stats.g */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public class C23827g {
    /* JADX INFO: renamed from: a */
    public static int m82342a(long j) {
        if (j < 100000) {
            if (j < 100) {
                return j < 10 ? 1 : 2;
            }
            if (j < 1000) {
                return 3;
            }
            return j < 10000 ? 4 : 5;
        }
        if (j < 10000000) {
            return j < C11367C.MICROS_PER_SECOND ? 6 : 7;
        }
        if (j < 100000000) {
            return 8;
        }
        return j < C11367C.NANOS_PER_SECOND ? 9 : 10;
    }

    /* JADX INFO: renamed from: a */
    public static String m82345a(Map<String, String> map, String str, String str2) {
        String str3 = map.get(str);
        return str3 == null ? str2 : str3;
    }

    /* JADX INFO: renamed from: a */
    public static long m82344a(Map<String, String> map, String str) {
        String str2 = map.get(str);
        if (str2 == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str2).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m82343a(String str) {
        if (str != null) {
            return str.length();
        }
        return 0;
    }
}
