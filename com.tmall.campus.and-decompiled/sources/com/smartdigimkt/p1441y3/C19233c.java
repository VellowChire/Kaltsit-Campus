package com.smartdigimkt.p1441y3;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.smartdigimkt.y3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19233c {

    /* JADX INFO: renamed from: k */
    public static volatile C19233c f70903k;

    /* JADX INFO: renamed from: b */
    public volatile boolean f70905b;

    /* JADX INFO: renamed from: c */
    public volatile WeakReference f70906c;

    /* JADX INFO: renamed from: h */
    public Runnable f70911h;

    /* JADX INFO: renamed from: i */
    public Context f70912i;

    /* JADX INFO: renamed from: d */
    public final Handler f70907d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e */
    public int f70908e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f70909f = true;

    /* JADX INFO: renamed from: g */
    public boolean f70910g = false;

    /* JADX INFO: renamed from: j */
    public final ArrayList f70913j = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final HashSet f70904a = new HashSet();

    /* JADX INFO: renamed from: a */
    public static void m78234a(C19233c c19233c, Activity activity) {
        c19233c.getClass();
        try {
            synchronized (c19233c.f70913j) {
                try {
                    if (!c19233c.f70913j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c19233c.f70913j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityStopped(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c19233c.f70904a).iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() != null) {
                    throw new ClassCastException();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m78236b(C19233c c19233c, Activity activity) {
        c19233c.getClass();
        try {
            synchronized (c19233c.f70913j) {
                try {
                    if (!c19233c.f70913j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c19233c.f70913j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityDestroyed(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c19233c.f70904a).iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() != null) {
                    throw new ClassCastException();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m78237c(C19233c c19233c, Activity activity) {
        c19233c.getClass();
        try {
            synchronized (c19233c.f70913j) {
                try {
                    if (!c19233c.f70913j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c19233c.f70913j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityStarted(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c19233c.f70904a).iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() != null) {
                    throw new ClassCastException();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m78238d(C19233c c19233c, Activity activity) {
        c19233c.getClass();
        try {
            synchronized (c19233c.f70913j) {
                try {
                    if (!c19233c.f70913j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c19233c.f70913j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityResumed(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c19233c.f70904a).iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() != null) {
                    throw new ClassCastException();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m78239e(C19233c c19233c, Activity activity) {
        c19233c.getClass();
        try {
            synchronized (c19233c.f70913j) {
                try {
                    if (!c19233c.f70913j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c19233c.f70913j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityPaused(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c19233c.f70904a).iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() != null) {
                    throw new ClassCastException();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m78235a(C19233c c19233c, Activity activity, Bundle bundle) {
        c19233c.getClass();
        try {
            synchronized (c19233c.f70913j) {
                try {
                    if (!c19233c.f70913j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c19233c.f70913j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityCreated(activity, bundle);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c19233c.f70904a).iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() != null) {
                    throw new ClassCastException();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m78241a(Application application) {
        try {
            if (this.f70905b) {
                return;
            }
            if (application != null) {
                this.f70912i = application.getApplicationContext();
            }
            if (application != null) {
                application.registerActivityLifecycleCallbacks(new C19232b(this));
            }
            this.f70905b = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C19233c m78233a() {
        if (f70903k == null) {
            synchronized (C19233c.class) {
                try {
                    if (f70903k == null) {
                        f70903k = new C19233c();
                    }
                } finally {
                }
            }
        }
        return f70903k;
    }

    /* JADX INFO: renamed from: a */
    public final void m78240a(Activity activity, Bundle bundle) {
        try {
            synchronized (this.f70913j) {
                try {
                    if (!this.f70913j.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f70913j) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
