package com.tmall.campus.utils.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import com.taobao.android.tlog.protocol.Constants;
import com.tmall.campus.utils.AppLifecycle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppLifecycleObserver.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b=\u0010\u0015J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u000bJ\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\rR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010 R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\"\u0010)\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010(\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010/R*\u00102\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u0017088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006>"}, m86443d2 = {"Lcom/tmall/campus/utils/lifecycle/AppLifecycleObserver;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "", "isAppForeground", "()Z", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_CREATED, "(Landroid/app/Activity;Landroid/os/Bundle;)V", Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_STARTED, "(Landroid/app/Activity;)V", Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_RESUMED, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_PAUSED, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_STOPPED, "outState", Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_SAVEINSTANCESTATE, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_DESTROYED, "onEnterBackground", "()V", "onEnterForeground", "Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;", "callback", "callBackground", "(Lcom/tmall/campus/utils/AppLifecycle$LifecycleCallback;)V", "callForeground", "callResume", "updateTopActivityReference", "", "switchTimes", "I", "getSwitchTimes", "()I", "setSwitchTimes", "(I)V", "activeCount", "", "enterBackgroundTime", "J", "backgroundInterval", "getBackgroundInterval", "()J", "setBackgroundInterval", "(J)V", "isBackground", "Z", "pendingResumeCallback", "Ljava/lang/ref/WeakReference;", "topActivity", "Ljava/lang/ref/WeakReference;", "getTopActivity", "()Ljava/lang/ref/WeakReference;", "setTopActivity", "(Ljava/lang/ref/WeakReference;)V", "Ljava/util/concurrent/CopyOnWriteArraySet;", "lifeCycleCallbacks", "Ljava/util/concurrent/CopyOnWriteArraySet;", "getLifeCycleCallbacks", "()Ljava/util/concurrent/CopyOnWriteArraySet;", "<init>", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAppLifecycleObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppLifecycleObserver.kt\ncom/tmall/campus/utils/lifecycle/AppLifecycleObserver\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n1855#2,2:124\n1855#2,2:126\n1855#2,2:128\n*S KotlinDebug\n*F\n+ 1 AppLifecycleObserver.kt\ncom/tmall/campus/utils/lifecycle/AppLifecycleObserver\n*L\n58#1:124,2\n80#1:126,2\n89#1:128,2\n*E\n"})
public final class AppLifecycleObserver implements Application.ActivityLifecycleCallbacks {
    public static volatile int activeCount;
    public static volatile long backgroundInterval;
    public static long enterBackgroundTime;
    public static boolean isBackground;
    public static boolean pendingResumeCallback;
    public static volatile int switchTimes;

    @Nullable
    public static volatile WeakReference<Activity> topActivity;

    @NotNull
    public static final AppLifecycleObserver INSTANCE = new AppLifecycleObserver();

    @NotNull
    public static final CopyOnWriteArraySet<AppLifecycle.LifecycleCallback> lifeCycleCallbacks = new CopyOnWriteArraySet<>();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    public final int getSwitchTimes() {
        return switchTimes;
    }

    public final long getBackgroundInterval() {
        return backgroundInterval;
    }

    @NotNull
    public final CopyOnWriteArraySet<AppLifecycle.LifecycleCallback> getLifeCycleCallbacks() {
        return lifeCycleCallbacks;
    }

    public final boolean isAppForeground() {
        return activeCount > 0 && !isBackground;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        updateTopActivityReference(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activeCount++;
        if (isBackground && activeCount == 1) {
            onEnterForeground();
        }
        updateTopActivityReference(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (pendingResumeCallback) {
            pendingResumeCallback = false;
            Iterator<T> it = lifeCycleCallbacks.iterator();
            while (it.hasNext()) {
                INSTANCE.callResume((AppLifecycle.LifecycleCallback) it.next());
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activeCount--;
        if (activeCount == 0) {
            onEnterBackground();
        }
    }

    public final void onEnterBackground() {
        isBackground = true;
        enterBackgroundTime = SystemClock.elapsedRealtime();
        Iterator<T> it = lifeCycleCallbacks.iterator();
        while (it.hasNext()) {
            INSTANCE.callBackground((AppLifecycle.LifecycleCallback) it.next());
        }
        Log.d("AppLifecycleObserver", "onEnterBackground");
    }

    public final void onEnterForeground() {
        isBackground = false;
        switchTimes++;
        pendingResumeCallback = true;
        backgroundInterval = SystemClock.elapsedRealtime() - enterBackgroundTime;
        Iterator<T> it = lifeCycleCallbacks.iterator();
        while (it.hasNext()) {
            INSTANCE.callForeground((AppLifecycle.LifecycleCallback) it.next());
        }
        Log.d("AppLifecycleObserver", "onEnterForeground");
    }

    public final void callBackground(AppLifecycle.LifecycleCallback callback) {
        if (callback != null) {
            try {
                callback.onBackground();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void callForeground(AppLifecycle.LifecycleCallback callback) {
        if (callback != null) {
            try {
                callback.onForeground();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void callResume(AppLifecycle.LifecycleCallback callback) {
        if (callback != null) {
            try {
                callback.onForegroundResume();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void updateTopActivityReference(Activity activity) {
        WeakReference<Activity> weakReference = topActivity;
        if (Intrinsics.areEqual(activity, weakReference != null ? weakReference.get() : null)) {
            topActivity = new WeakReference<>(activity);
        }
    }
}
