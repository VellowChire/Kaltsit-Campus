package com.beizi.fusion;

import java.util.Calendar;

/* JADX INFO: renamed from: com.beizi.fusion.n6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6429n6 {
    /* JADX INFO: renamed from: a */
    public static long m23284a(int i) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, -i);
            return calendar.getTimeInMillis();
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m23285a(long j, int i) {
        return System.currentTimeMillis() - j < ((long) i) * 86400000;
    }
}
