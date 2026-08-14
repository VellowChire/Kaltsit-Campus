package com.anythink.core.common.p205w.p206a.p207a;

import android.text.TextUtils;
import com.anythink.core.common.p121h.C4610ai;
import com.anythink.core.common.p121h.C4611aj;
import com.anythink.core.common.p121h.C4612ak;
import com.anythink.core.common.p121h.C4613al;
import com.anythink.core.common.p205w.p206a.C5215a;
import com.anythink.core.common.p205w.p206a.p210d.C5227a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.anythink.core.common.w.a.a.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5218c {

    /* JADX INFO: renamed from: a */
    private static final String f17900a = "c";

    /* JADX INFO: renamed from: b */
    private static final long f17901b = 3600000;

    /* JADX INFO: renamed from: c */
    private static final long f17902c = 30000;

    /* JADX INFO: renamed from: d */
    private volatile List<C4611aj> f17903d;

    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14793a(C4613al c4613al, C4612ak c4612ak, C4610ai c4610ai) {
        if (this.f17903d == null) {
            synchronized (this) {
                try {
                    if (this.f17903d == null) {
                        this.f17903d = new CopyOnWriteArrayList();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String strM9003a = c4613al.m9003a();
        int iM9009d = c4613al.m9009d();
        C4611aj c4611ajM14789a = m14789a(strM9003a, this.f17903d);
        if (iM9009d != C5215a.b.f17885b) {
            if (iM9009d == C5215a.b.f17886c) {
                String strM14810a = C5227a.m14810a(c4613al.m9010e(), c4612ak);
                c4613al.m9005a(strM14810a);
                if (!TextUtils.isEmpty(strM14810a)) {
                    List<C4611aj> list = this.f17903d;
                    long j = f17902c;
                    if (c4611ajM14789a != null) {
                        long jM8991b = c4611ajM14789a.m8991b();
                        if (jM8991b > 0) {
                            j = jM8991b * 2;
                        }
                        if (j >= 3600000) {
                            j = 3600000;
                        }
                        c4611ajM14789a.m8990a(j);
                    } else {
                        C4611aj c4611ajM8988a = C4611aj.m8988a(strM9003a, C5215a.a.f17883b);
                        c4611ajM8988a.m8990a(f17902c);
                        if (list != null) {
                            list.add(c4611ajM8988a);
                        }
                    }
                }
            }
        } else {
            List<C4611aj> list2 = this.f17903d;
            if (c4611ajM14789a != null && list2 != null) {
                list2.remove(c4611ajM14789a);
            }
        }
        c4610ai.m8981b(this.f17903d);
    }

    /* JADX INFO: renamed from: a */
    public final void m14792a() {
        if (this.f17903d != null) {
            this.f17903d.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4611aj m14789a(String str, List<C4611aj> list) {
        if (list != null && !list.isEmpty()) {
            for (C4611aj c4611aj : list) {
                if (c4611aj.m8992c().equals(str)) {
                    return c4611aj;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static void m14791a(String str, C4611aj c4611aj, List<C4611aj> list) {
        long j = f17902c;
        if (c4611aj != null) {
            long jM8991b = c4611aj.m8991b();
            if (jM8991b > 0) {
                j = 2 * jM8991b;
            }
            if (j >= 3600000) {
                j = 3600000;
            }
            c4611aj.m8990a(j);
            return;
        }
        C4611aj c4611ajM8988a = C4611aj.m8988a(str, C5215a.a.f17883b);
        c4611ajM8988a.m8990a(f17902c);
        if (list != null) {
            list.add(c4611ajM8988a);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m14790a(C4611aj c4611aj, List<C4611aj> list) {
        if (c4611aj == null || list == null) {
            return;
        }
        list.remove(c4611aj);
    }
}
