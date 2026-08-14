package com.byazt.ski;

import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Random;

/* JADX INFO: renamed from: com.byazt.ski.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 312, 63})
public class C9944a {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f44781a = false;

    /* JADX INFO: renamed from: vf */
    public static volatile Random f44782vf;

    /* JADX INFO: renamed from: vf */
    public static boolean m48003vf() {
        return f44781a;
    }

    /* JADX INFO: renamed from: a */
    public static void m48001a() {
        m48004vf(C9390c.m44357a().m52423xp(), true);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m48004vf(float f, boolean z) {
        if (f <= 0.0f) {
            if (z) {
                f44781a = false;
            }
            return false;
        }
        int iNextInt = m48002t().nextInt(10000);
        int i = (int) (f * 10000.0f);
        if (z) {
            f44781a = iNextInt < i;
        }
        return iNextInt < i;
    }

    /* JADX INFO: renamed from: t */
    private static Random m48002t() {
        if (f44782vf != null) {
            return f44782vf;
        }
        Random randomM41162t = C8831vf.m41162t();
        f44782vf = randomM41162t;
        return randomM41162t;
    }
}
