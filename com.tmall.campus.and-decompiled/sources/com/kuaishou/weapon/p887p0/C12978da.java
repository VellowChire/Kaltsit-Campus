package com.kuaishou.weapon.p887p0;

import android.content.Context;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.da */
/* JADX INFO: loaded from: classes5.dex */
public class C12978da {

    /* JADX INFO: renamed from: b */
    private static volatile C12978da f54474b;

    /* JADX INFO: renamed from: a */
    private Context f54475a;

    private C12978da(Context context) {
        this.f54475a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C12978da m58484a(Context context) {
        if (f54474b == null) {
            synchronized (C12978da.class) {
                try {
                    if (f54474b == null) {
                        f54474b = new C12978da(context);
                    }
                } finally {
                }
            }
        }
        return f54474b;
    }

    /* JADX INFO: renamed from: a */
    public void m58485a(final int i) {
        C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.da.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C12996h c12996hM58591a = C12996h.m58591a(C12978da.this.f54475a, "re_po_rt");
                    if (c12996hM58591a.m58601b(C12981dd.f54554ap, 1) == 1) {
                        long jM58494a = C12981dd.m58492a(C12978da.this.f54475a).m58494a(C12981dd.f54577bl);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int iM58601b = c12996hM58591a.m58601b(C12981dd.f54557as, 0);
                        long j = jCurrentTimeMillis - jM58494a;
                        if (j >= ((long) c12996hM58591a.m58601b(C12981dd.f54556ar, 6)) * C12930bg.f54279s || (i == 100 && iM58601b == 1 && j >= 14400000)) {
                            C12955ce.m58387a(C12978da.this.f54475a, new C12944bu(C12978da.this.f54475a, i, false).m58355a(C12959ci.f54368f), C12959ci.f54368f, true);
                            C12981dd.m58492a(C12978da.this.f54475a).m58496a(C12981dd.f54577bl, jCurrentTimeMillis);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }
}
