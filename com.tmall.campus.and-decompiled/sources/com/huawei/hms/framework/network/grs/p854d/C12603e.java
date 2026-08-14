package com.huawei.hms.framework.network.grs.p854d;

import com.huawei.hms.framework.common.Logger;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.d.e */
/* JADX INFO: loaded from: classes5.dex */
public class C12603e {

    /* JADX INFO: renamed from: a */
    private static final String f53255a = "e";

    /* JADX INFO: renamed from: a */
    public static boolean m56650a(Long l) {
        if (l == null) {
            Logger.m56459v(f53255a, "Method isTimeExpire input param expireTime is null.");
            return true;
        }
        try {
        } catch (NumberFormatException unused) {
            Logger.m56459v(f53255a, "isSpExpire spValue NumberFormatException.");
        }
        if (l.longValue() - System.currentTimeMillis() >= 0) {
            Logger.m56459v(f53255a, "isSpExpire false.");
            return false;
        }
        Logger.m56459v(f53255a, "isSpExpire true.");
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56651a(Long l, long j) {
        if (l == null) {
            Logger.m56459v(f53255a, "Method isTimeWillExpire input param expireTime is null.");
            return true;
        }
        try {
            if (l.longValue() - (System.currentTimeMillis() + j) >= 0) {
                Logger.m56459v(f53255a, "isSpExpire false.");
                return false;
            }
        } catch (NumberFormatException unused) {
            Logger.m56459v(f53255a, "isSpExpire spValue NumberFormatException.");
        }
        return true;
    }
}
