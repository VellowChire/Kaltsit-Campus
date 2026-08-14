package com.byazt.p349el;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.byazt.el.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 950, 63})
public class C7645a {
    /* JADX INFO: renamed from: vf */
    public static boolean m33125vf() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
        int i = calendar.get(7);
        return i == 1 || i == 7;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33123a() {
        return Calendar.getInstance().get(11) >= 18;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m33124t() {
        int i = Calendar.getInstance().get(11);
        return i >= 6 && i < 18;
    }
}
