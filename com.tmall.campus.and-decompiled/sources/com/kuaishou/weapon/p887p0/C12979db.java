package com.kuaishou.weapon.p887p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.db */
/* JADX INFO: loaded from: classes5.dex */
public class C12979db {

    /* JADX INFO: renamed from: b */
    private static volatile C12979db f54478b;

    /* JADX INFO: renamed from: a */
    private Context f54479a;

    private C12979db(Context context) {
        this.f54479a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C12979db m58487a(Context context) {
        if (f54478b == null) {
            synchronized (C12979db.class) {
                try {
                    if (f54478b == null) {
                        f54478b = new C12979db(context);
                    }
                } finally {
                }
            }
        }
        return f54478b;
    }

    /* JADX INFO: renamed from: a */
    public void m58488a(final int i) {
        C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.db.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C12996h c12996hM58591a = C12996h.m58591a(C12979db.this.f54479a, "re_po_rt");
                    if (c12996hM58591a.m58601b(C12981dd.f54515aC, 1) == 1) {
                        long jM58493a = C12981dd.m58492a(C12979db.this.f54479a).m58493a();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jM58601b = ((long) c12996hM58591a.m58601b(C12981dd.f54517aE, 8)) * C12930bg.f54279s;
                        if (jM58493a > 0 && jCurrentTimeMillis - jM58493a < ((long) WeaponHI.f54160ii) * C12930bg.f54279s && WeaponHI.isList != null) {
                            int hours = new Date(jCurrentTimeMillis).getHours();
                            List<Integer> list = WeaponHI.isList;
                            StringBuilder sb = new StringBuilder();
                            sb.append(hours);
                            if (list.contains(sb.toString())) {
                                return;
                            }
                        }
                        if (jCurrentTimeMillis - jM58493a >= jM58601b || i == 106) {
                            C12964cn.m58432a(C12979db.this.f54479a, new C12962cl(C12979db.this.f54479a, i).m58426a(C12959ci.f54365c), C12959ci.f54365c, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
