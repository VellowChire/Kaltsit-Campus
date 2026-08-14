package p007cj.mobile.p013jt.core.reward;

import p007cj.mobile.p013jt.common.cryptor.C2145a;

/* JADX INFO: renamed from: cj.mobile.jt.core.reward.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2533f {

    /* JADX INFO: renamed from: a */
    public static final String f3883a;

    /* JADX INFO: renamed from: b */
    public static final String f3884b;

    /* JADX INFO: renamed from: c */
    public static final String f3885c;

    /* JADX INFO: renamed from: d */
    public static final String f3886d;

    /* JADX INFO: renamed from: e */
    public static final String f3887e;

    /* JADX INFO: renamed from: f */
    public static final String f3888f;

    /* JADX INFO: renamed from: g */
    public static final String f3889g;

    /* JADX INFO: renamed from: h */
    public static final String f3890h;

    /* JADX INFO: renamed from: i */
    public static final String f3891i;

    /* JADX INFO: renamed from: j */
    public static final String f3892j;

    static {
        String str;
        try {
            str = C2145a.m1311a("bok3D7vZNfs86epfSI6_rvRnK-t4eLRxHl60qz4KFBhsQdYIKsHPhYibiZ9v_44g") + "/image/reward/";
        } catch (Exception unused) {
            str = "";
        }
        f3883a = str;
        f3884b = m1734a("second_confirm.png");
        f3885c = m1734a("success.png");
        f3886d = m1734a("fail.png");
        f3887e = m1734a("task_bg.png");
        f3888f = m1734a("task_tip.png");
        f3889g = m1734a("tap.png");
        f3890h = m1734a("hand.png");
        f3891i = m1734a("task_confirm.png");
        f3892j = m1734a("confirm.png");
    }

    /* JADX INFO: renamed from: a */
    public static String m1734a(String str) {
        return f3883a + str;
    }
}
