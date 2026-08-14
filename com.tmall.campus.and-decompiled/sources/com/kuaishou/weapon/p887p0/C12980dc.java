package com.kuaishou.weapon.p887p0;

import android.content.Context;
import com.taobao.android.weex_framework.MUSAppMonitor;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.dc */
/* JADX INFO: loaded from: classes5.dex */
public class C12980dc {

    /* JADX INFO: renamed from: b */
    private static volatile C12980dc f54482b;

    /* JADX INFO: renamed from: a */
    private Context f54483a;

    private C12980dc(Context context) {
        this.f54483a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C12980dc m58490a(Context context) {
        if (f54482b == null) {
            synchronized (C12980dc.class) {
                try {
                    if (f54482b == null) {
                        f54482b = new C12980dc(context);
                    }
                } finally {
                }
            }
        }
        return f54482b;
    }

    /* JADX INFO: renamed from: a */
    public void m58491a(final int i) {
        C13003n.m58645a().m58647a(new Runnable() { // from class: com.kuaishou.weapon.p0.dc.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C12996h c12996hM58591a = C12996h.m58591a(C12980dc.this.f54483a, "re_po_rt");
                    if (c12996hM58591a.m58601b(C12981dd.f54487B, 0) == 1) {
                        long jM58494a = C12981dd.m58492a(C12980dc.this.f54483a).m58494a(C12981dd.f54579bn);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - jM58494a >= ((long) c12996hM58591a.m58601b(C12981dd.f54490E, 2)) * C12930bg.f54279s || i == 106) {
                            try {
                                String strM58429a = new C12963cm(C12980dc.this.f54483a).m58429a(C12959ci.f54371i);
                                int iIntValue = Integer.valueOf(C12959ci.f54371i).intValue();
                                if (strM58429a != null && strM58429a.length() > 10) {
                                    new C12924ba(C12980dc.this.f54483a, strM58429a, iIntValue).m58187a(MUSAppMonitor.AvailErrorCode.TEMPLATE_ERROR);
                                }
                            } catch (Throwable unused) {
                            }
                            C12981dd.m58492a(C12980dc.this.f54483a).m58496a(C12981dd.f54579bn, jCurrentTimeMillis);
                        }
                    }
                } catch (Throwable unused2) {
                }
            }
        });
    }
}
