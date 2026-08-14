package com.kwad.sdk.core.p1106c;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.sdk.core.c.a */
/* JADX INFO: loaded from: classes5.dex */
final class C14961a implements Application.ActivityLifecycleCallbacks {
    private final List<WeakReference<Activity>> aSH;
    private WeakReference<Activity> currentActivity;
    private Application mApplication;
    private boolean mEnable;
    private boolean mIsInBackground;
    private final List<InterfaceC14963c> mListeners;

    /* JADX INFO: renamed from: com.kwad.sdk.core.c.a$a */
    public static final class a {
        static final C14961a aSI = new C14961a(0);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public /* synthetic */ C14961a(byte b) {
        this();
    }

    private C14961a() {
        this.mIsInBackground = true;
        this.mListeners = new CopyOnWriteArrayList();
        this.aSH = new ArrayList();
        this.mEnable = false;
    }

    /* JADX INFO: renamed from: LU */
    public static C14961a m68041LU() {
        return a.aSI;
    }

    public final void init(@NonNull Context context) {
        try {
            Application application = (Application) context;
            this.mApplication = application;
            application.registerActivityLifecycleCallbacks(this);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final boolean isEnable() {
        return this.mEnable;
    }

    /* JADX INFO: renamed from: LV */
    private boolean m68042LV() {
        return C14962b.m68047LX() || !this.mEnable;
    }

    public final Activity getCurrentActivity() {
        WeakReference<Activity> weakReference = this.currentActivity;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final boolean isAppOnForeground() {
        return !this.mIsInBackground;
    }

    /* JADX INFO: renamed from: a */
    public final void m68045a(InterfaceC14963c interfaceC14963c) {
        this.mListeners.add(interfaceC14963c);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.mEnable = true;
        if (m68042LV()) {
            return;
        }
        try {
            Iterator<InterfaceC14963c> it = this.mListeners.iterator();
            while (it.hasNext()) {
                it.next().mo63425a(activity, bundle);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (m68042LV()) {
            return;
        }
        try {
            m68043m(activity);
            if (this.aSH.size() == 1) {
                this.mIsInBackground = false;
                Iterator<InterfaceC14963c> it = this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().onBackToForeground();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (m68042LV()) {
            return;
        }
        try {
            this.currentActivity = new WeakReference<>(activity);
            Iterator<InterfaceC14963c> it = this.mListeners.iterator();
            while (it.hasNext()) {
                it.next().mo60123d(activity);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (m68042LV()) {
            return;
        }
        try {
            Iterator<InterfaceC14963c> it = this.mListeners.iterator();
            while (it.hasNext()) {
                it.next().mo60122c(activity);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (m68042LV()) {
            return;
        }
        try {
            m68044n(activity);
            if (this.aSH.size() == 0) {
                this.mIsInBackground = true;
                Iterator<InterfaceC14963c> it = this.mListeners.iterator();
                while (it.hasNext()) {
                    it.next().onBackToBackground();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (m68042LV()) {
            return;
        }
        try {
            Iterator<InterfaceC14963c> it = this.mListeners.iterator();
            while (it.hasNext()) {
                it.next().mo59445b(activity);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m68043m(Activity activity) {
        Iterator<WeakReference<Activity>> it = this.aSH.iterator();
        while (it.hasNext()) {
            if (it.next().get() == activity) {
                return;
            }
        }
        this.aSH.add(new WeakReference<>(activity));
    }

    /* JADX INFO: renamed from: n */
    private void m68044n(Activity activity) {
        Activity activity2;
        if (activity == null) {
            return;
        }
        Iterator<WeakReference<Activity>> it = this.aSH.iterator();
        while (it.hasNext()) {
            WeakReference<Activity> next = it.next();
            if (next != null && ((activity2 = next.get()) == activity || activity2 == null)) {
                it.remove();
            }
        }
    }
}
