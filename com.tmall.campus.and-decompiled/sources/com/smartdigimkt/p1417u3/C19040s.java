package com.smartdigimkt.p1417u3;

import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17986j;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1367m3.C18241d;
import com.smartdigimkt.p1368m4.C18258p;
import com.smartdigimkt.p1380o4.C18414b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.u3.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C19040s {

    /* JADX INFO: renamed from: c */
    public static volatile C19040s f70228c;

    /* JADX INFO: renamed from: a */
    public final String f70229a = C19040s.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f70230b = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public static C19040s m77953a() {
        if (f70228c == null) {
            synchronized (C19040s.class) {
                try {
                    if (f70228c == null) {
                        f70228c = new C19040s();
                    }
                } finally {
                }
            }
        }
        return f70228c;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m77955b() {
        ArrayList<C18241d> arrayListM76978d;
        int iOptInt;
        if (this.f70230b.get() <= 0 && (arrayListM76978d = C17986j.m76975a(C17980d.m76955a(C19229g.m78213f().m78225d())).m76978d()) != null && arrayListM76978d.size() > 0) {
            this.f70230b.set(arrayListM76978d.size());
            this.f70230b.get();
            for (C18241d c18241d : arrayListM76978d) {
                if (System.currentTimeMillis() - c18241d.f67794f >= 604800000) {
                    this.f70230b.decrementAndGet();
                    C17986j.m76975a(C17980d.m76955a(C19229g.m78213f().m78225d())).m76976a(c18241d);
                } else {
                    try {
                        iOptInt = new JSONObject(c18241d.f67795g).optInt("business_type");
                    } catch (Throwable unused) {
                        iOptInt = 1000;
                    }
                    if (c18241d.f67790b == 3) {
                        new C18414b(c18241d.f67793e, iOptInt).m77402a(new C19038q(this, c18241d));
                    } else {
                        new C18258p(c18241d, iOptInt != 1001).mo76528a(0, (InterfaceC18021b) new C19039r(this, c18241d));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77954a(int i, String str, String str2, String str3, String str4) {
        C19202e.m78157a().m78163a(new RunnableC19037p(this, i, str, str2, str3, str4), 0L, 16);
    }
}
