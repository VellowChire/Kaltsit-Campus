package org.android.adapter;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import anet.channel.GlobalAppRuntimeInfo;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.concurrent.CopyOnWriteArraySet;
import org.android.spdy.spduLog;

/* JADX INFO: loaded from: classes8.dex */
public class AppLifecycle {
    public static volatile boolean isBackground = false;
    public static volatile long lastEnterBackgroundTime = 0;
    public static Context mContext = null;
    public static boolean mInit = false;
    public static final CopyOnWriteArraySet<AppLifecycleListener> listeners = new CopyOnWriteArraySet<>();
    public static Application.ActivityLifecycleCallbacks mLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: org.android.adapter.AppLifecycle.1
        public volatile int activityNumber = 0;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            this.activityNumber++;
            if (AppLifecycle.isAppBackground()) {
                AppLifecycle.onForeground();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            this.activityNumber--;
            if (this.activityNumber > 0 || AppLifecycle.isAppBackground()) {
                return;
            }
            this.activityNumber = 0;
            AppLifecycle.onBackground();
        }
    };

    public interface AppLifecycleListener {
        void background();

        void foreground();
    }

    public static void initialize(Context context) {
        Application application;
        if (context == null) {
            return;
        }
        try {
            mContext = context;
            if (mInit) {
                return;
            }
            Context context2 = mContext;
            if (context2 instanceof Application) {
                application = (Application) context2;
            } else {
                application = (Application) context2.getApplicationContext();
            }
            if (application != null) {
                application.registerActivityLifecycleCallbacks(mLifecycleCallbacks);
                mInit = true;
            } else {
                spduLog.Tloge("tnetsdk.AppLifeCycle", null, "AppLifecycle initialize fail", AtomString.ATOM_EXT_context, context);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isAppBackground() {
        if (mInit) {
            return mContext == null || isBackground;
        }
        try {
            Context context = GlobalAppRuntimeInfo.context;
            return ((Boolean) GlobalAppRuntimeInfo.class.getMethod("isAppBackground", new Class[0]).invoke(GlobalAppRuntimeInfo.class, new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isLastEnterBackgroundLong() {
        return isAppBackground() && lastEnterBackgroundTime > 0 && System.currentTimeMillis() - lastEnterBackgroundTime > 60000;
    }

    public static long getLastEnterBackgroundTime() {
        return lastEnterBackgroundTime;
    }

    public static void onForeground() {
        if (isAppBackground()) {
            spduLog.Tloge("tnetsdk.AppLifeCycle", null, "[onForeground]", new Object[0]);
            isBackground = false;
            notifyAppLifecycleListener(true);
        }
    }

    public static void onBackground() {
        if (isAppBackground()) {
            return;
        }
        spduLog.Tloge("tnetsdk.AppLifeCycle", null, "[onBackground]", new Object[0]);
        isBackground = true;
        lastEnterBackgroundTime = System.currentTimeMillis();
        notifyAppLifecycleListener(false);
    }

    public static void notifyAppLifecycleListener(final boolean z) {
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: org.android.adapter.AppLifecycle.2
            @Override // java.lang.Runnable
            public void run() {
                for (AppLifecycleListener appLifecycleListener : AppLifecycle.listeners) {
                    try {
                        if (z) {
                            appLifecycleListener.foreground();
                        } else {
                            appLifecycleListener.background();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        });
    }
}
