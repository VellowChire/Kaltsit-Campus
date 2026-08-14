package com.autonavi.aps.amapapi.utils;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.utils.c */
/* JADX INFO: compiled from: DateUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5629c {
    /* JADX INFO: renamed from: a */
    public static long m17663a(long j, long j2, int i) {
        if (i <= 0) {
            return j;
        }
        try {
            return Math.abs(j - j2) > ((long) i) * 31536000000L ? m17662a(j, j2) : j;
        } catch (Throwable unused) {
            return j;
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m17662a(long j, long j2) {
        long jM17664b = m17664b(j2) + m17661a(j);
        long jAbs = Math.abs(jM17664b - j2);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jM17664b));
        int i = calendar.get(11);
        if (i == 23 && jAbs >= 82800000) {
            jM17664b -= 86400000;
        }
        return (i != 0 || jAbs < 82800000) ? jM17664b : jM17664b + 86400000;
    }

    /* JADX INFO: renamed from: a */
    private static long m17661a(long j) {
        return j - m17664b(j);
    }

    /* JADX INFO: renamed from: b */
    private static long m17664b(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }
}
