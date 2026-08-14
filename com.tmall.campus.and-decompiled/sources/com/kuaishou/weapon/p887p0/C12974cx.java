package com.kuaishou.weapon.p887p0;

import android.content.Context;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cx */
/* JADX INFO: loaded from: classes5.dex */
public class C12974cx {

    /* JADX INFO: renamed from: b */
    private static volatile C12974cx f54454b;

    /* JADX INFO: renamed from: a */
    private Context f54455a;

    private C12974cx(Context context) {
        this.f54455a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C12974cx m58466a(Context context) {
        if (f54454b == null) {
            synchronized (C12974cx.class) {
                try {
                    if (f54454b == null) {
                        f54454b = new C12974cx(context);
                    }
                } finally {
                }
            }
        }
        return f54454b;
    }

    /* JADX INFO: renamed from: a */
    public void m58467a(final int i) {
        C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.cx.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C12996h c12996hM58591a = C12996h.m58591a(C12974cx.this.f54455a, "re_po_rt");
                    if (c12996hM58591a.m58601b(C12981dd.f54492G, 1) == 1) {
                        long jM58494a = C12981dd.m58492a(C12974cx.this.f54455a).m58494a(C12981dd.f54578bm);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jM58601b = ((long) c12996hM58591a.m58601b(C12981dd.f54494I, 12)) * C12930bg.f54279s;
                        if (jM58494a > 0 && jCurrentTimeMillis - jM58494a < ((long) WeaponHI.f54160ii) * C12930bg.f54279s && WeaponHI.isList != null) {
                            int hours = new Date(jCurrentTimeMillis).getHours();
                            List<Integer> list = WeaponHI.isList;
                            StringBuilder sb = new StringBuilder();
                            sb.append(hours);
                            if (list.contains(sb.toString())) {
                                return;
                            }
                        }
                        if (jCurrentTimeMillis - jM58494a >= jM58601b || i == 106) {
                            C12964cn.m58432a(C12974cx.this.f54455a, new C12958ch(C12974cx.this.f54455a).m58394a(C12959ci.f54370h), C12959ci.f54370h, true, true);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
