package com.meishu.sdk.core.service;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.core.service.c */
/* JADX INFO: compiled from: MsLifecycleUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16042c implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        try {
            List<InterfaceC16044e> list = C16043d.f60030f;
            if (!list.isEmpty()) {
                Iterator it = new ArrayList(list).iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC16044e) it.next()).onActivityDestroyed(activity);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if ("MeishuOpenDeepLinkActivity".equals(activity.getClass().getSimpleName())) {
            Runnable runnable = C16043d.f60027c;
            if (runnable != null) {
                C16043d.f60025a.removeCallbacks(runnable);
                C16043d.f60027c = null;
            }
            C16043d.f60026b = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Runnable runnable;
        boolean unused = C16043d.f60029e = false;
        try {
            List<InterfaceC16044e> list = C16043d.f60030f;
            if (!list.isEmpty()) {
                Iterator it = new ArrayList(list).iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC16044e) it.next()).onActivityPause(activity);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if (!"MeishuOpenDeepLinkActivity".equals(activity.getClass().getSimpleName()) || (runnable = C16043d.f60027c) == null) {
            return;
        }
        C16043d.f60025a.removeCallbacks(runnable);
        C16043d.f60027c = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        boolean unused = C16043d.f60029e = true;
        try {
            List<InterfaceC16044e> list = C16043d.f60030f;
            if (!list.isEmpty()) {
                Iterator it = new ArrayList(list).iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC16044e) it.next()).onActivityResume(activity);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        if ("MeishuOpenDeepLinkActivity".equals(activity.getClass().getSimpleName())) {
            Runnable runnable = C16043d.f60027c;
            if (runnable != null) {
                C16043d.f60025a.removeCallbacks(runnable);
                C16043d.f60027c = null;
            }
            C16043d.f60026b = new WeakReference<>(activity);
            RunnableC16041b runnableC16041b = new RunnableC16041b();
            C16043d.f60027c = runnableC16041b;
            C16043d.f60025a.postDelayed(runnableC16041b, 2000L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (C16043d.f60028d.incrementAndGet() == 1) {
            C16043d.m71786a(true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (C16043d.f60028d.decrementAndGet() == 0) {
            C16043d.m71786a(false);
        }
    }
}
