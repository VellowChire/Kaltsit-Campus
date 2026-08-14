package com.byazt.p538nc;

import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: renamed from: com.byazt.nc.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, 80})
public class C9119w {
    /* JADX INFO: renamed from: vf */
    public static long m42825vf(long j) {
        Date date;
        Date date2 = new Date();
        int minutes = date2.getMinutes();
        if (j >= C12930bg.f54279s || minutes <= 30) {
            date = new Date(date2.getYear(), date2.getMonth(), date2.getDate(), date2.getHours(), 0, 0);
        } else {
            date = new Date(date2.getYear(), date2.getMonth(), date2.getDate(), date2.getHours(), 30, 0);
        }
        return m42826vf(date.getTime(), j);
    }

    /* JADX INFO: renamed from: vf */
    private static long m42826vf(long j, long j2) {
        Date date = new Date(j2 + j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        long time = date.getTime();
        C8651a.m40009vf("TTMediationSDK_IntervalEffectiveTime", "old time " + j + " new time = " + simpleDateFormat.format(date) + " 毫秒 = " + time);
        return time;
    }

    /* JADX INFO: renamed from: a */
    public static String m42824a(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(j));
    }
}
