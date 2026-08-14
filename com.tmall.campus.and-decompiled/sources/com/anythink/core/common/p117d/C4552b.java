package com.anythink.core.common.p117d;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.anythink.core.common.p118e.C4573a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.anythink.core.common.d.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4552b {

    /* JADX INFO: renamed from: a */
    private static final String f11197a = "AdLifecycleManager";

    /* JADX INFO: renamed from: c */
    private static volatile C4552b f11198c = null;

    /* JADX INFO: renamed from: f */
    private static final long f11199f = 500;

    /* JADX INFO: renamed from: d */
    private volatile boolean f11201d;

    /* JADX INFO: renamed from: e */
    private String f11202e;

    /* JADX INFO: renamed from: k */
    private Runnable f11207k;

    /* JADX INFO: renamed from: g */
    private final Handler f11203g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h */
    private int f11204h = 0;

    /* JADX INFO: renamed from: i */
    private boolean f11205i = true;

    /* JADX INFO: renamed from: j */
    private boolean f11206j = false;

    /* JADX INFO: renamed from: l */
    private final List<Application.ActivityLifecycleCallbacks> f11208l = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final Set<WeakReference<a>> f11200b = new HashSet();

    /* JADX INFO: renamed from: com.anythink.core.common.d.b$a */
    public interface a {
        void onCreate(Activity activity);

        void onDestroy(Activity activity);

        void onPause(Activity activity);

        void onResume(Activity activity);

        void onStart(Activity activity);

        void onStop(Activity activity);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m8072a(C4552b c4552b) {
        int i = c4552b.f11204h;
        c4552b.f11204h = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ int m8090d(C4552b c4552b) {
        int i = c4552b.f11204h;
        c4552b.f11204h = i - 1;
        return i;
    }

    /* JADX INFO: renamed from: a */
    public final String m8099a() {
        return this.f11202e;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8105b() {
        return this.f11205i;
    }

    /* JADX INFO: renamed from: a */
    public final void m8102a(Application application) {
        try {
            if (this.f11201d) {
                return;
            }
            if (application != null) {
                application.registerActivityLifecycleCallbacks(new AnonymousClass1());
            }
            this.f11201d = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static C4552b m8085c() {
        if (f11198c == null) {
            synchronized (C4552b.class) {
                try {
                    if (f11198c == null) {
                        f11198c = new C4552b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f11198c;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.d.b$1, reason: invalid class name */
    public class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        public AnonymousClass1() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            C4552b.m8072a(C4552b.this);
            if (C4552b.this.f11204h == 1 && C4552b.this.f11205i) {
                C4552b.this.f11205i = false;
                C4569s.m8182b().m8314e(true);
            }
            C4552b.this.f11206j = false;
            C4569s.m8182b().m8253a(activity);
            C4552b.m8076a(C4552b.this, activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            C4552b.this.f11202e = activity.getClass().getName();
            C4552b.m8077a(C4552b.this, activity, bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            C4552b.this.f11202e = activity.getClass().getName();
            C4552b.m8083b(C4552b.this, activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            C4552b.m8087c(C4552b.this, activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            C4552b.m8090d(C4552b.this);
            C4552b.this.f11206j = activity.isChangingConfigurations();
            try {
                if (C4552b.this.f11207k != null) {
                    C4552b.this.f11203g.removeCallbacks(C4552b.this.f11207k);
                }
                C4552b.this.f11207k = new Runnable() { // from class: com.anythink.core.common.d.b.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C4552b.this.f11204h != 0 || C4552b.this.f11206j) {
                            return;
                        }
                        C4552b.this.f11205i = true;
                        C4569s.m8182b().m8314e(false);
                    }
                };
                C4552b.this.f11203g.postDelayed(C4552b.this.f11207k, 500L);
            } catch (Throwable unused) {
            }
            C4552b.m8093d(C4552b.this, activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            C4552b.this.m8100a(activity, bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            C4552b.m8096e(C4552b.this, activity);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m8082b(Application application) {
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: a */
    public final void m8103a(a aVar) {
        try {
            synchronized (this.f11200b) {
                try {
                    if (!m8088c(aVar)) {
                        this.f11200b.add(new WeakReference<>(aVar));
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m8088c(a aVar) {
        try {
            Iterator it = new CopyOnWriteArraySet(this.f11200b).iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == aVar) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private WeakReference<a> m8091d(a aVar) {
        for (WeakReference<a> weakReference : new CopyOnWriteArraySet(this.f11200b)) {
            if (weakReference.get() == aVar) {
                return weakReference;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m8104b(a aVar) {
        try {
            synchronized (this.f11200b) {
                try {
                    Iterator<WeakReference<a>> it = this.f11200b.iterator();
                    while (it.hasNext()) {
                        if (it.next().get() == aVar) {
                            it.remove();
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

    /* JADX INFO: renamed from: b */
    private void m8081b(Activity activity, Bundle bundle) {
        try {
            synchronized (this.f11208l) {
                try {
                    if (!this.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityCreated(activity, bundle);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onCreate(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8075a(Activity activity) {
        try {
            synchronized (this.f11208l) {
                try {
                    if (!this.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityStarted(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onStart(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m8080b(Activity activity) {
        try {
            synchronized (this.f11208l) {
                try {
                    if (!this.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityPaused(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onPause(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m8086c(Activity activity) {
        try {
            synchronized (this.f11208l) {
                try {
                    if (!this.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityResumed(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onResume(activity);
                }
            }
            C4573a.m8374a().m8377a(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m8092d(Activity activity) {
        try {
            synchronized (this.f11208l) {
                try {
                    if (!this.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityStopped(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onStop(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8100a(Activity activity, Bundle bundle) {
        try {
            synchronized (this.f11208l) {
                try {
                    if (!this.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
                            }
                        }
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m8095e(Activity activity) {
        try {
            synchronized (this.f11208l) {
                try {
                    if (!this.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityDestroyed(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(this.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onDestroy(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8101a(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        try {
            synchronized (this.f11208l) {
                try {
                    if (!this.f11208l.contains(activityLifecycleCallbacks)) {
                        this.f11208l.add(activityLifecycleCallbacks);
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8076a(C4552b c4552b, Activity activity) {
        try {
            synchronized (c4552b.f11208l) {
                try {
                    if (!c4552b.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c4552b.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityStarted(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c4552b.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onStart(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8077a(C4552b c4552b, Activity activity, Bundle bundle) {
        try {
            synchronized (c4552b.f11208l) {
                try {
                    if (!c4552b.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c4552b.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityCreated(activity, bundle);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c4552b.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onCreate(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m8083b(C4552b c4552b, Activity activity) {
        try {
            synchronized (c4552b.f11208l) {
                try {
                    if (!c4552b.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c4552b.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityResumed(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c4552b.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onResume(activity);
                }
            }
            C4573a.m8374a().m8377a(activity);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m8087c(C4552b c4552b, Activity activity) {
        try {
            synchronized (c4552b.f11208l) {
                try {
                    if (!c4552b.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c4552b.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityPaused(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c4552b.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onPause(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m8093d(C4552b c4552b, Activity activity) {
        try {
            synchronized (c4552b.f11208l) {
                try {
                    if (!c4552b.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c4552b.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityStopped(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c4552b.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onStop(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m8096e(C4552b c4552b, Activity activity) {
        try {
            synchronized (c4552b.f11208l) {
                try {
                    if (!c4552b.f11208l.isEmpty()) {
                        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : c4552b.f11208l) {
                            if (activityLifecycleCallbacks != null) {
                                activityLifecycleCallbacks.onActivityDestroyed(activity);
                            }
                        }
                    }
                } finally {
                }
            }
            Iterator it = new CopyOnWriteArraySet(c4552b.f11200b).iterator();
            while (it.hasNext()) {
                a aVar = (a) ((WeakReference) it.next()).get();
                if (aVar != null) {
                    aVar.onDestroy(activity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
