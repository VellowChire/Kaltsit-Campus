package p007cj.mobile.p013jt.common.track;

import android.content.Context;
import android.util.Log;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.p013jt.common.utils.C2310e1;

/* JADX INFO: renamed from: cj.mobile.jt.common.track.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2283b {

    /* JADX INFO: renamed from: a */
    public static volatile C2283b f3192a;

    /* JADX INFO: renamed from: b */
    public static C2286e f3193b;

    /* JADX INFO: renamed from: c */
    public static final AtomicBoolean f3194c = new AtomicBoolean(false);

    public C2283b(Context context) {
        f3193b = new C2286e(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: a */
    public static void m1455a(Context context) {
        if (context == null) {
            Log.e("TrackingManager", "Context cannot be null");
        } else if (f3194c.compareAndSet(false, true)) {
            synchronized (C2283b.class) {
                try {
                    if (f3192a == null) {
                        f3192a = new C2283b(context);
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1456a(List list, C2282a c2282a) {
        if (!f3194c.get()) {
            Log.e("TrackingManager", "TrackingManager not initialized");
            return;
        }
        if (c2282a != null) {
            c2282a.mo1454a();
        } else {
            Log.e("TrackingManager", "Invalid tracking event is null");
        }
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            if (C2310e1.m1476a(str) || C2310e1.m1476a(str) || (!str.startsWith("http") && !str.startsWith("https"))) {
                Log.e("TrackingManager", "Invalid tracking parameters: url=" + str);
            } else {
                C2286e c2286e = f3193b;
                if (c2286e != null) {
                    c2286e.f3204b.submit(new RunnableC2285d(c2286e, str, c2282a));
                }
            }
        }
    }
}
