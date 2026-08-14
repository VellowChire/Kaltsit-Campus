package p007cj.mobile.p013jt.common.video;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2396n {
    /* JADX INFO: renamed from: a */
    public static C2390k m1601a(Context context, String str) {
        C2394m c2394m = new C2392l().f3434a;
        c2394m.f3435a = 1;
        c2394m.f3436b = true;
        c2394m.f3438d = true;
        c2394m.f3437c = false;
        c2394m.f3439e = false;
        c2394m.f3446l = 1;
        c2394m.f3440f = true;
        c2394m.f3447m = true;
        C2390k c2390k = new C2390k(context, str, c2394m);
        if (c2394m.f3440f) {
            C2397n0 c2397n0M1602a = C2397n0.m1602a();
            synchronized (c2397n0M1602a.f3457a) {
                try {
                    Iterator it = c2397n0M1602a.f3457a.iterator();
                    while (it.hasNext()) {
                        if (((WeakReference) it.next()).get() == null) {
                            it.remove();
                        }
                    }
                    Iterator it2 = c2397n0M1602a.f3457a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            c2397n0M1602a.f3457a.add(new WeakReference(c2390k));
                            C2168a.m1336a("VideoPlayerLifecycleManager", "Player registered, total: " + c2397n0M1602a.f3457a.size());
                        } else if (((C2390k) ((WeakReference) it2.next()).get()) == c2390k) {
                            C2168a.m1336a("VideoPlayerLifecycleManager", "Player already registered");
                        }
                    }
                } finally {
                }
            }
        }
        return c2390k;
    }
}
