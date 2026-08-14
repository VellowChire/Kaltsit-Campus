package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.p1175ad.BaseAdSlot;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.b1 */
/* JADX INFO: compiled from: RewardReportUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16068b1 {
    /* JADX INFO: renamed from: a */
    public static void m71835a(BaseAdSlot baseAdSlot, int i) {
        m71836a(baseAdSlot, i, 0, "");
    }

    /* JADX INFO: renamed from: a */
    public static void m71836a(BaseAdSlot baseAdSlot, int i, int i2, String str) {
        try {
            C16110p1.m71948a(baseAdSlot.getEventUrl(), i, i2, (i == 17 || i == 31) ? m71833a(3, 0, 0, str) : m71834a(3, str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m71834a(int i, String str) {
        return "{\"rewardType\":" + i + ",\"msg\":\"" + str + "\"}";
    }

    /* JADX INFO: renamed from: a */
    public static String m71833a(int i, int i2, int i3, String str) {
        return "{\"rewardType\":" + i + ",\"rewardCompleteType\":" + i2 + ",\"rewardTempId\":" + i3 + ",\"web_temp_id\":" + i3 + ",\"msg\":\"" + str + "\"}";
    }
}
