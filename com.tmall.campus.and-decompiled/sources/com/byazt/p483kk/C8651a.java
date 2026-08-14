package com.byazt.p483kk;

import com.byazt.p505ln.C8826qa;
import com.byazt.p551nt.C9227fo;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.kk.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1569, 63})
public class C8651a {

    /* JADX INFO: renamed from: a */
    public static boolean f38278a = false;

    /* JADX INFO: renamed from: t */
    public static int f38279t = 4;

    /* JADX INFO: renamed from: vf */
    public static boolean f38280vf = true;

    /* JADX INFO: renamed from: vf */
    public static void m40007vf(int i) {
        f38279t = i;
    }

    /* JADX INFO: renamed from: vf */
    public static void m40006vf() {
        f38278a = true;
        m40007vf(3);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m40002a() {
        return C9227fo.f41023vf || f38278a;
    }

    /* JADX INFO: renamed from: vf */
    public static void m40008vf(String str) {
        if (m40002a()) {
            m40009vf("Logger", str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m40009vf(String str, String str2) {
        m40002a();
    }

    /* JADX INFO: renamed from: vf */
    public static void m40010vf(String str, String str2, Throwable th) {
        m40002a();
    }

    /* JADX INFO: renamed from: a */
    public static void m39999a(String str) {
        if (m40002a()) {
            m40000a("Logger", str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m40000a(String str, String str2) {
        if (m40002a() && str2 != null && f38279t <= 4) {
            C8826qa.m41136vf(str, str2);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m40005t(String str, String str2) {
        if (m40002a() && str2 != null && f38279t <= 5) {
            C8826qa.m41121a(str, str2);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m40004t(String str) {
        if (m40002a()) {
            m40003dt("Logger", str);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m40003dt(String str, String str2) {
        if (m40002a() && str2 != null && f38279t <= 6) {
            C8826qa.m41125dt(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m40001a(String str, String str2, Throwable th) {
        if (m40002a()) {
            if (!(str2 == null && th == null) && f38279t <= 6) {
                C8826qa.m41128t(str, str2, th);
            }
        }
    }
}
