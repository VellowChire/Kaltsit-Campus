package com.byazt.p817zn;

import com.byazt.p271az.C7060au;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.zn.ot */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 5})
public class C11134ot {
    /* JADX INFO: renamed from: vf */
    public static String m54452vf(C7088k c7088k) {
        if (c7088k == null) {
            return "";
        }
        int iM54454y = m54454y(c7088k);
        if (iM54454y == 3) {
            return C7115tn.m28863y(c7088k);
        }
        if (iM54454y != 4) {
            return "";
        }
        return C7060au.m27591i(c7088k);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54447a(C7088k c7088k) {
        return (c7088k == null || m54454y(c7088k) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    private static int m54454y(C7088k c7088k) {
        if (C7115tn.m28861vf(c7088k)) {
            return 3;
        }
        return C7060au.m27593vf(c7088k) ? 4 : 0;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m54451t(C7088k c7088k) {
        if (c7088k == null || C7086jr.m28091vf(c7088k) || m54454y(c7088k) != 3) {
            return false;
        }
        return C7115tn.m28861vf(c7088k);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m54448dt(C7088k c7088k) {
        return c7088k != null && m54454y(c7088k) == 4;
    }

    /* JADX INFO: renamed from: i */
    public static int m54449i(C7088k c7088k) {
        if (c7088k != null && m54454y(c7088k) == 3) {
            return C7115tn.m28864z(c7088k);
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public static int m54453w(C7088k c7088k) {
        if (c7088k == null) {
            return -1;
        }
        if (m54454y(c7088k) != 3) {
            return 0;
        }
        return C7115tn.m28856l(c7088k);
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m54450mj(C7088k c7088k) {
        return m54454y(c7088k) == 3;
    }
}
