package com.kuaishou.weapon.p887p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cz */
/* JADX INFO: loaded from: classes5.dex */
public class C12976cz {

    /* JADX INFO: renamed from: b */
    private static volatile C12976cz f54467b;

    /* JADX INFO: renamed from: a */
    private Context f54468a;

    private C12976cz(Context context) {
        this.f54468a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C12976cz m58477a(Context context) {
        if (f54467b == null) {
            synchronized (C12976cz.class) {
                try {
                    if (f54467b == null) {
                        f54467b = new C12976cz(context);
                    }
                } finally {
                }
            }
        }
        return f54467b;
    }

    /* JADX INFO: renamed from: a */
    public void m58478a(final int i, final int i2) {
        C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.cz.1
            @Override // java.lang.Runnable
            public void run() {
                long j;
                int i3;
                try {
                    C12996h c12996hM58591a = C12996h.m58591a(C12976cz.this.f54468a, "re_po_rt");
                    if (c12996hM58591a.m58601b(C12981dd.f54501P, 1) == 1) {
                        long jM58494a = C12981dd.m58492a(C12976cz.this.f54468a).m58494a(C12981dd.f54575bj);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jM58601b = ((long) c12996hM58591a.m58601b(C12981dd.f54503R, 1)) * C12930bg.f54279s;
                        long jM58601b2 = ((long) c12996hM58591a.m58601b(C12981dd.f54504S, 5)) * 60000;
                        int iM58601b = c12996hM58591a.m58601b(C12981dd.f54505T, 0);
                        if (jM58494a > 0) {
                            j = jM58494a;
                            if (jCurrentTimeMillis - jM58494a < ((long) WeaponHI.f54160ii) * C12930bg.f54279s && WeaponHI.isList != null) {
                                int hours = new Date(jCurrentTimeMillis).getHours();
                                List<Integer> list = WeaponHI.isList;
                                StringBuilder sb = new StringBuilder();
                                sb.append(hours);
                                if (list.contains(sb.toString())) {
                                    return;
                                }
                            }
                        } else {
                            j = jM58494a;
                        }
                        long j2 = jCurrentTimeMillis - j;
                        if (j2 >= jM58601b || (((i3 = i) == 100 && iM58601b == 1) || i3 == 106 || (i3 != 100 && i3 > 0 && j2 >= jM58601b2))) {
                            C12964cn.m58432a(C12976cz.this.f54468a, new C12960cj(C12976cz.this.f54468a, i, i2).m58396a(C12959ci.f54366d), C12959ci.f54366d, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
