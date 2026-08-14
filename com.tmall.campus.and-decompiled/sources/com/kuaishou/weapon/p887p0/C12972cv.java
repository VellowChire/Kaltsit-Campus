package com.kuaishou.weapon.p887p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cv */
/* JADX INFO: loaded from: classes5.dex */
public class C12972cv {

    /* JADX INFO: renamed from: b */
    private static volatile C12972cv f54444b;

    /* JADX INFO: renamed from: a */
    private Context f54445a;

    private C12972cv(Context context) {
        this.f54445a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C12972cv m58460a(Context context) {
        if (f54444b == null) {
            synchronized (C12972cv.class) {
                try {
                    if (f54444b == null) {
                        f54444b = new C12972cv(context);
                    }
                } finally {
                }
            }
        }
        return f54444b;
    }

    /* JADX INFO: renamed from: a */
    public void m58461a(final int i) {
        C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.cv.1
            @Override // java.lang.Runnable
            public void run() {
                int i2;
                try {
                    C12996h c12996hM58591a = C12996h.m58591a(C12972cv.this.f54445a, "re_po_rt");
                    if (c12996hM58591a.m58601b(C12981dd.f54610y, 0) == 1) {
                        long jM58494a = C12981dd.m58492a(C12972cv.this.f54445a).m58494a(C12981dd.f54573bh);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jM58601b = ((long) c12996hM58591a.m58601b(C12981dd.f54611z, 8)) * C12930bg.f54279s;
                        int iM58601b = c12996hM58591a.m58601b(C12981dd.f54602q, 0);
                        if (jM58494a > 0 && jCurrentTimeMillis - jM58494a < ((long) WeaponHI.f54160ii) * C12930bg.f54279s && WeaponHI.isList != null) {
                            int hours = new Date(jCurrentTimeMillis).getHours();
                            List<Integer> list = WeaponHI.isList;
                            StringBuilder sb = new StringBuilder();
                            sb.append(hours);
                            if (list.contains(sb.toString())) {
                                return;
                            }
                        }
                        if (jCurrentTimeMillis - jM58494a >= jM58601b || (i2 = i) == 106 || (i2 == 100 && iM58601b == 1)) {
                            C12964cn.m58432a(C12972cv.this.f54445a, new C12956cf(C12972cv.this.f54445a, i).m58390a(C12959ci.f54363a), C12959ci.f54363a, false, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
