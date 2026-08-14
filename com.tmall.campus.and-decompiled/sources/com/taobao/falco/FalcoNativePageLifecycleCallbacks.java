package com.taobao.falco;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import anet.channel.util.ALog;
import com.taobao.application.common.Apm$OnActivityLifecycleCallbacks;
import com.taobao.application.common.ApmManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoNativePageLifecycleCallbacks extends FragmentManager.FragmentLifecycleCallbacks implements Apm$OnActivityLifecycleCallbacks, ComponentCallbacks2 {
    public static final FalcoNativePageLifecycleCallbacks INSTANCE = new FalcoNativePageLifecycleCallbacks();
    public WeakReference<Activity> mFirstActivityRef;
    public final CopyOnWriteArrayList<ActivityLifeCycleCallback> mActivityLifeCycleCallbacks = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<FragmentLifeCycleCallback> mFragmentLifeCycleCallbacks = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<ComponentCallbacks2> mComponentCallbacks = new CopyOnWriteArrayList<>();

    public interface ActivityLifeCycleCallback {
        void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle);

        void onActivityDestroyed(@NonNull Activity activity);

        void onActivityPaused(@NonNull Activity activity);

        void onActivityResumed(@NonNull Activity activity);

        void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle);

        void onActivityStarted(@NonNull Activity activity);

        void onActivityStopped(@NonNull Activity activity);
    }

    public interface FragmentLifeCycleCallback {
        void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle);

        void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment);

        void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment);

        void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context);

        void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment);

        void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle);

        void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment);

        void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
    }

    public static FalcoNativePageLifecycleCallbacks getInstance() {
        return INSTANCE;
    }

    public void init(Context context) {
        try {
            if (context instanceof Application) {
                ((Application) context).registerActivityLifecycleCallbacks(this);
            } else {
                ApmManager.addActivityLifecycle(this, true);
            }
            Activity topActivity = ApmManager.getTopActivity();
            if (topActivity != null) {
                registerFragmentLifeCycle(topActivity);
                this.mFirstActivityRef = new WeakReference<>(topActivity);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[init] init error", null, th, new Object[0]);
        }
    }

    public void registerActivityLifeCycleCallback(ActivityLifeCycleCallback activityLifeCycleCallback) {
        if (activityLifeCycleCallback != null) {
            this.mActivityLifeCycleCallbacks.add(activityLifeCycleCallback);
        }
    }

    public void registerFragmentLifeCycleCallback(FragmentLifeCycleCallback fragmentLifeCycleCallback) {
        if (fragmentLifeCycleCallback != null) {
            this.mFragmentLifeCycleCallbacks.add(fragmentLifeCycleCallback);
        }
    }

    public final void registerFragmentLifeCycle(Activity activity) {
        if (activity instanceof FragmentActivity) {
            WeakReference<Activity> weakReference = this.mFirstActivityRef;
            if (weakReference == null || weakReference.get() != activity) {
                ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this, true);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        try {
            registerFragmentLifeCycle(activity);
            Iterator<ActivityLifeCycleCallback> it = this.mActivityLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onActivityCreated(activity, bundle);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onActivityCreated] error", null, th, new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        try {
            Iterator<ActivityLifeCycleCallback> it = this.mActivityLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onActivityStarted(activity);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onActivityStarted] error", null, th, new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        try {
            Iterator<ActivityLifeCycleCallback> it = this.mActivityLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onActivityResumed(activity);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onActivityResumed] error", null, th, new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
        try {
            Iterator<ActivityLifeCycleCallback> it = this.mActivityLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onActivityPaused(activity);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onActivityPaused] error", null, th, new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        try {
            Iterator<ActivityLifeCycleCallback> it = this.mActivityLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onActivityStopped(activity);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onActivityStopped] error", null, th, new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        try {
            Iterator<ActivityLifeCycleCallback> it = this.mActivityLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onActivitySaveInstanceState(activity, bundle);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onActivitySaveInstanceState] error", null, th, new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        try {
            Iterator<ActivityLifeCycleCallback> it = this.mActivityLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onActivityDestroyed(activity);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onActivityDestroyed] error", null, th, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        super.onFragmentPreAttached(fragmentManager, fragment, context);
        try {
            Iterator<FragmentLifeCycleCallback> it = this.mFragmentLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onFragmentPreAttached(fragmentManager, fragment, context);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onFragmentCreated] error", null, th, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        super.onFragmentCreated(fragmentManager, fragment, bundle);
        try {
            Iterator<FragmentLifeCycleCallback> it = this.mFragmentLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onFragmentCreated(fragmentManager, fragment, bundle);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onFragmentCreated] error", null, th, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentStarted(fragmentManager, fragment);
        try {
            Iterator<FragmentLifeCycleCallback> it = this.mFragmentLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onFragmentStarted(fragmentManager, fragment);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onFragmentStarted] error", null, th, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentResumed(fragmentManager, fragment);
        try {
            Iterator<FragmentLifeCycleCallback> it = this.mFragmentLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onFragmentResumed(fragmentManager, fragment);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onFragmentResumed] error", null, th, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentPaused(fragmentManager, fragment);
        try {
            Iterator<FragmentLifeCycleCallback> it = this.mFragmentLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onFragmentPaused(fragmentManager, fragment);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onFragmentPaused] error", null, th, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentStopped(fragmentManager, fragment);
        try {
            Iterator<FragmentLifeCycleCallback> it = this.mFragmentLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onFragmentStopped(fragmentManager, fragment);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onFragmentStopped] error", null, th, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        super.onFragmentSaveInstanceState(fragmentManager, fragment, bundle);
        try {
            Iterator<FragmentLifeCycleCallback> it = this.mFragmentLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onFragmentSaveInstanceState(fragmentManager, fragment, bundle);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onFragmentSaveInstanceState] error", null, th, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentDestroyed(fragmentManager, fragment);
        try {
            Iterator<FragmentLifeCycleCallback> it = this.mFragmentLifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onFragmentDestroyed(fragmentManager, fragment);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onFragmentDestroyed] error", null, th, new Object[0]);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        try {
            Iterator<ComponentCallbacks2> it = this.mComponentCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onTrimMemory(i);
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onTrimMemory] error", null, th, new Object[0]);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        try {
            Iterator<ComponentCallbacks2> it = this.mComponentCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onLowMemory();
            }
        } catch (Throwable th) {
            ALog.m355e("falco.PageLifecycle", "[onTrimMemory] error", null, th, new Object[0]);
        }
    }
}
