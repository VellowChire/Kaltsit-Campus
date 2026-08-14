package com.p1574uc.webview.internal.stats;

import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.internal.interfaces.ICoreStatsHandler;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.webview.internal.stats.e */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23825e {
    /* JADX INFO: renamed from: a */
    public static void m82340a(String str, Map<String, String> map) {
        C23826f.f74843b.contains(str);
        m82341a(!C23826f.f74842a.contains(str), C23826f.f74844c.contains(str), str, map);
    }

    /* JADX INFO: renamed from: a */
    public static void m82341a(boolean z, boolean z2, String str, Map<String, String> map) {
        if (z || z2) {
            if (z2) {
                Log.m81514b();
                C23829i.m82347a().m82363a(str, map);
            }
            if (z) {
                ICoreStatsHandler iCoreStatsHandler = ICoreStatsHandler.Instance.get();
                if (iCoreStatsHandler != null) {
                    Log.m81514b();
                    C23829i.m82347a();
                    C23829i.m82353b(map);
                    iCoreStatsHandler.stat(ICoreStatsHandler.CATEGORY, ICoreStatsHandler.EVENT_CATEGORY, str, map);
                    return;
                }
                Log.m81514b();
            }
        }
    }
}
