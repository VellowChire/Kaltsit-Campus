package com.vivo.push.util;

import com.vivo.push.p1582b.C23979c;

/* JADX INFO: renamed from: com.vivo.push.util.r */
/* JADX INFO: compiled from: OperateUtil.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24080r {
    /* JADX INFO: renamed from: a */
    public static int m83651a(C23979c c23979c) {
        C24085w c24085wM83669b = C24085w.m83669b();
        int iM83566b = c23979c.m83566b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iM83590a = c24085wM83669b.m83590a("com.vivo.push_preferences.operate." + iM83566b + "OPERATE_COUNT");
        long jM83596b = jCurrentTimeMillis - c24085wM83669b.m83596b("com.vivo.push_preferences.operate." + iM83566b + "START_TIME", 0L);
        if (jM83596b > 86400000 || jM83596b < 0) {
            c24085wM83669b.m83594a("com.vivo.push_preferences.operate." + iM83566b + "START_TIME", System.currentTimeMillis());
            c24085wM83669b.m83593a("com.vivo.push_preferences.operate." + iM83566b + "OPERATE_COUNT", 1);
            return 0;
        }
        if (iM83590a >= c23979c.m83404f()) {
            return 1001;
        }
        c24085wM83669b.m83593a("com.vivo.push_preferences.operate." + iM83566b + "OPERATE_COUNT", iM83590a + 1);
        return 0;
    }
}
