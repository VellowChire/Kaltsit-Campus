package com.octopus.p1218ad.internal.p1260c;

import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.p1219a.C17091g;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.r */
/* JADX INFO: compiled from: UserEnvInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17250r {

    /* JADX INFO: renamed from: d */
    private static C17250r f63788d;

    /* JADX INFO: renamed from: a */
    public C17091g.d f63789a;

    /* JADX INFO: renamed from: b */
    public C17091g.c f63790b = C17091g.c.ISP_OTHER;

    /* JADX INFO: renamed from: c */
    public String f63791c;

    /* JADX INFO: renamed from: a */
    public static C17250r m75156a() {
        C17250r c17250r;
        synchronized (C17250r.class) {
            try {
                if (f63788d == null) {
                    f63788d = new C17250r();
                    C17238f.m75095a(C17238f.f63732a, C17238f.m75089a(C17080R.string.init));
                }
                c17250r = f63788d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17250r;
    }

    private C17250r() {
    }
}
