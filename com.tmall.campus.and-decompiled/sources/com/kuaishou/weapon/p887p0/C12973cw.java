package com.kuaishou.weapon.p887p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cw */
/* JADX INFO: loaded from: classes5.dex */
public class C12973cw {

    /* JADX INFO: renamed from: b */
    private static volatile C12973cw f54448b;

    /* JADX INFO: renamed from: a */
    private Context f54449a;

    private C12973cw(Context context) {
        this.f54449a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C12973cw m58463a(Context context) {
        if (f54448b == null) {
            synchronized (C12973cw.class) {
                try {
                    if (f54448b == null) {
                        f54448b = new C12973cw(context);
                    }
                } finally {
                }
            }
        }
        return f54448b;
    }

    /* JADX INFO: renamed from: a */
    public void m58464a(final int i) {
        try {
            C12996h c12996hM58591a = C12996h.m58591a(this.f54449a, "re_po_rt");
            final boolean zM58613e = c12996hM58591a.m58613e("a1_p_s_p_s");
            final boolean zM58613e2 = c12996hM58591a.m58613e("a1_p_s_p_s_c_b");
            if ((zM58613e || zM58613e2) && WeaponHI.f54159as) {
                C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.cw.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int i2;
                        try {
                            C12996h c12996hM58591a2 = C12996h.m58591a(C12973cw.this.f54449a, "re_po_rt");
                            if (c12996hM58591a2.m58601b(C12981dd.f54600o, 0) == 1) {
                                if (zM58613e || zM58613e2) {
                                    long jM58494a = C12981dd.m58492a(C12973cw.this.f54449a).m58494a(C12981dd.f54574bi);
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    long jM58601b = ((long) c12996hM58591a2.m58601b(C12981dd.f54601p, 8)) * C12930bg.f54279s;
                                    int iM58601b = c12996hM58591a2.m58601b(C12981dd.f54602q, 0);
                                    if (jM58494a > 0 && jCurrentTimeMillis - jM58494a < ((long) WeaponHI.f54160ii) * C12930bg.f54279s && WeaponHI.isList != null) {
                                        int hours = new Date(jCurrentTimeMillis).getHours();
                                        List<Integer> list = WeaponHI.isList;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(hours);
                                        if (list.contains(sb.toString())) {
                                            return;
                                        }
                                    }
                                    if (jCurrentTimeMillis - jM58494a >= jM58601b || (((i2 = i) == 100 && iM58601b == 1) || i2 == 106)) {
                                        C12964cn.m58432a(C12973cw.this.f54449a, new C12957cg(C12973cw.this.f54449a, i).m58392a(C12959ci.f54367e), C12959ci.f54367e, true, true);
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }
}
