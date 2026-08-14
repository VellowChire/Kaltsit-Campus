package com.meishu.sdk.core.utils;

import com.alipay.sdk.p048m.p087u.C3781i;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.l1 */
/* JADX INFO: compiled from: SplashResReportUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16098l1 {
    /* JADX INFO: renamed from: a */
    public static void m71928a(BaseAdSlot baseAdSlot, int i, boolean z) {
        try {
            int i2 = 2;
            if (baseAdSlot.getAdPatternType() != 2) {
                i2 = 1;
            }
            C16110p1.m71948a(baseAdSlot.getEventUrl(), 24, 0, "{\"type\":" + i2 + ",\"source\":" + i + ",\"cache\":" + (z ? 1 : 0) + C3781i.f5608d);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
