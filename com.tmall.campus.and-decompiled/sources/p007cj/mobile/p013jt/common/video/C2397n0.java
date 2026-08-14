package p007cj.mobile.p013jt.common.video;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2397n0 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: d */
    public static C2397n0 f3456d;

    /* JADX INFO: renamed from: b */
    public WeakReference f3458b;

    /* JADX INFO: renamed from: a */
    public final ArrayList f3457a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public boolean f3459c = false;

    /* JADX INFO: renamed from: a */
    public static C2397n0 m1602a() {
        if (f3456d == null) {
            synchronized (C2397n0.class) {
                try {
                    if (f3456d == null) {
                        f3456d = new C2397n0();
                    }
                } finally {
                }
            }
        }
        return f3456d;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C2168a.m1336a("VideoPlayerLifecycleManager", "onActivityCreated: ".concat(activity.getClass().getSimpleName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C2168a.m1336a("VideoPlayerLifecycleManager", "onActivityDestroyed: ".concat(activity.getClass().getSimpleName()));
        synchronized (this.f3457a) {
            try {
                Iterator it = this.f3457a.iterator();
                while (it.hasNext()) {
                    C2390k c2390k = (C2390k) ((WeakReference) it.next()).get();
                    if (c2390k == null || m1603a(c2390k, activity)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        WeakReference weakReference = this.f3458b;
        if (weakReference == null || weakReference.get() != activity) {
            return;
        }
        this.f3458b = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C2168a.m1336a("VideoPlayerLifecycleManager", "onActivityPaused: ".concat(activity.getClass().getSimpleName()));
        m1604a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C2168a.m1336a("VideoPlayerLifecycleManager", "onActivityResumed: ".concat(activity.getClass().getSimpleName()));
        this.f3458b = new WeakReference(activity);
        synchronized (this.f3457a) {
            try {
                Iterator it = this.f3457a.iterator();
                while (it.hasNext()) {
                    if (((WeakReference) it.next()).get() == null) {
                        it.remove();
                    }
                }
                Iterator it2 = this.f3457a.iterator();
                while (it2.hasNext()) {
                    C2390k c2390k = (C2390k) ((WeakReference) it2.next()).get();
                    if (c2390k != null && c2390k.getConfig().f3440f && m1603a(c2390k, activity)) {
                        c2390k.m1593b();
                    }
                }
                C2168a.m1336a("VideoPlayerLifecycleManager", "Players in activity resumed: " + activity.getClass().getSimpleName());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C2168a.m1336a("VideoPlayerLifecycleManager", "onActivitySaveInstanceState: ".concat(activity.getClass().getSimpleName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C2168a.m1336a("VideoPlayerLifecycleManager", "onActivityStarted: ".concat(activity.getClass().getSimpleName()));
        this.f3458b = new WeakReference(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        C2168a.m1336a("VideoPlayerLifecycleManager", "onActivityStopped: ".concat(activity.getClass().getSimpleName()));
        m1604a(activity);
    }

    /* JADX INFO: renamed from: a */
    public final void m1605a(Application application) {
        if (this.f3459c || application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this);
        this.f3459c = true;
        C2168a.m1336a("VideoPlayerLifecycleManager", "Lifecycle manager initialized");
    }

    /* JADX INFO: renamed from: a */
    public final void m1604a(Activity activity) {
        C2385h0 c2385h0;
        if (activity == null) {
            return;
        }
        synchronized (this.f3457a) {
            try {
                Iterator it = this.f3457a.iterator();
                while (it.hasNext()) {
                    if (((WeakReference) it.next()).get() == null) {
                        it.remove();
                    }
                }
                Iterator it2 = this.f3457a.iterator();
                while (it2.hasNext()) {
                    C2390k c2390k = (C2390k) ((WeakReference) it2.next()).get();
                    if (c2390k != null && c2390k.getConfig().f3440f && m1603a(c2390k, activity)) {
                        C2168a.m1341c("JuTuiVideoPlayer", "onActivityInvisible, isCompletion=" + c2390k.f3418l);
                        c2390k.f3424r = false;
                        if (!c2390k.f3418l && (c2385h0 = c2390k.f3407a) != null && c2385h0.f3353h) {
                            c2390k.f3423q = true;
                            c2390k.m1596e();
                        }
                    }
                }
                C2168a.m1336a("VideoPlayerLifecycleManager", "Players in activity paused: " + activity.getClass().getSimpleName());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1603a(C2390k c2390k, Activity activity) {
        try {
            if (c2390k.getAttachActivity() instanceof Application) {
                return true;
            }
            return c2390k.getAttachActivity() == activity;
        } catch (Exception e) {
            C2168a.m1337a("VideoPlayerLifecycleManager", "Error checking player activity", e);
            return false;
        }
    }
}
