package p007cj.mobile;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public final class _fl {

    /* JADX INFO: renamed from: _c */
    public static final _fl f1020_c = new _fl();

    /* JADX INFO: renamed from: _d */
    public static int f1021_d = 0;

    /* JADX INFO: renamed from: _a */
    public final C1531_a f1022_a = new C1531_a();

    /* JADX INFO: renamed from: _b */
    public volatile boolean f1023_b;

    /* JADX INFO: renamed from: cj.mobile._fl$_a */
    public static final class C1531_a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: _a */
        public C1538_g f1024_a;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPostCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPostDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPostPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPostResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPostStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPostStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPreDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPrePaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPreResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPreStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPreStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (_fl.f1021_d == 0) {
                C1538_g c1538_g = this.f1024_a;
                if (c1538_g != null) {
                    c1538_g.mo380_a();
                }
                ActionTrackManager actionTrackManagerM1198_a = ActionTrackManager.m1198_a();
                actionTrackManagerM1198_a.getClass();
                C1976_d.m1230_b(new RunnableC1495_d(actionTrackManagerM1198_a));
            }
            _fl.f1021_d++;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            int i = _fl.f1021_d;
            if (i > 0) {
                _fl.f1021_d = i - 1;
            }
            if (_fl.f1021_d <= 0) {
                C1538_g c1538_g = this.f1024_a;
                if (c1538_g != null) {
                    c1538_g.mo381_b();
                }
                ActionTrackManager actionTrackManagerM1198_a = ActionTrackManager.m1198_a();
                actionTrackManagerM1198_a.getClass();
                C1976_d.m1230_b(new RunnableC1506_e(actionTrackManagerM1198_a));
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m682_a(Context context) {
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return true;
        }
        String packageName = context.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.processName.equals(packageName)) {
                int i = runningAppProcessInfo.importance;
                return (i == 100 || i == 200) ? false : true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: _a */
    public final void m683_a(Context context, C1538_g c1538_g) {
        synchronized (_fl.class) {
            try {
                if (!this.f1023_b) {
                    int i = 0;
                    try {
                        Class<?> cls = Class.forName("android.app.ActivityThread");
                        Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                        Field declaredField = cls.getDeclaredField("mActivities");
                        declaredField.setAccessible(true);
                        Map map = (Map) declaredField.get(objInvoke);
                        if (map != null) {
                            if (map.size() > 0) {
                                i = 1;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    f1021_d = i;
                    Application application = (Application) context.getApplicationContext();
                    C1531_a c1531_a = this.f1022_a;
                    c1531_a.f1024_a = c1538_g;
                    application.registerActivityLifecycleCallbacks(c1531_a);
                }
                this.f1023_b = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
