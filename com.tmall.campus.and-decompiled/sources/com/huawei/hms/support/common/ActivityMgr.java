package com.huawei.hms.support.common;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.huawei.hms.support.log.HMSLog;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ActivityMgr implements Application.ActivityLifecycleCallbacks {
    public static final ActivityMgr INST = new ActivityMgr();

    /* JADX INFO: renamed from: a */
    public WeakReference<Activity> f53650a;

    /* JADX INFO: renamed from: a */
    public static String m57327a(Object obj) {
        if (obj == null) {
            return "null";
        }
        return obj.getClass().getName() + DinamicTokenizer.TokenDLR + Integer.toHexString(obj.hashCode());
    }

    public Activity getCurrentActivity() {
        if (this.f53650a == null) {
            HMSLog.m57339i("ActivityMgr", "mCurrentActivity is " + this.f53650a);
            return null;
        }
        HMSLog.m57339i("ActivityMgr", "mCurrentActivity.get() is " + this.f53650a.get());
        return this.f53650a.get();
    }

    public void init(Application application) {
        HMSLog.m57334d("ActivityMgr", "init");
        if (application == null) {
            HMSLog.m57340w("ActivityMgr", "init failed for app is null");
            return;
        }
        ActivityMgr activityMgr = INST;
        application.unregisterActivityLifecycleCallbacks(activityMgr);
        application.registerActivityLifecycleCallbacks(activityMgr);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        HMSLog.m57334d("ActivityMgr", "onCreated:" + m57327a(activity));
        this.f53650a = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        HMSLog.m57334d("ActivityMgr", "onResumed:" + m57327a(activity));
        this.f53650a = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        HMSLog.m57334d("ActivityMgr", "onStarted:" + m57327a(activity));
        this.f53650a = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
