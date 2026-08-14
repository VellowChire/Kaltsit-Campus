package com.meizu.cloud.pushsdk.p1186c.p1194h;

import android.net.TrafficStats;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16583a;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16584b;
import com.meizu.cloud.pushsdk.p1186c.p1187a.EnumC16587e;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16599k;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.h.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C16623a {
    /* JADX INFO: renamed from: a */
    public static void m72772a(C16599k c16599k, C16584b c16584b) {
        if (c16584b.m72469f() == EnumC16587e.OK_HTTP_RESPONSE || c16599k == null || c16599k.m72667b() == null || c16599k.m72667b().mo72582a() == null) {
            return;
        }
        try {
            try {
                c16599k.m72667b().mo72582a().close();
                if (!MinSdkChecker.isSupportNotificationChannel()) {
                    return;
                }
            } catch (Exception unused) {
                C16583a.m72455a("Unable to close source data");
                if (!MinSdkChecker.isSupportNotificationChannel()) {
                    return;
                }
            }
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th) {
            if (MinSdkChecker.isSupportNotificationChannel()) {
                TrafficStats.clearThreadStatsTag();
            }
            throw th;
        }
    }
}
