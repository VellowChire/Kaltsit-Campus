package com.taobao.falco;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import anet.channel.util.ALog;
import com.taobao.application.common.Apm$OnAppLaunchListener;
import com.taobao.falco.FalcoNativePageLifecycleCallbacks;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoExceptionReporterImpl {
    public static volatile boolean justLaunched = true;
    public static boolean reporterEnabled = false;

    /* JADX INFO: renamed from: com.taobao.falco.FalcoExceptionReporterImpl$1 */
    public class RunnableC205591 implements Runnable {
    }

    public static final class Record {
    }

    public static /* synthetic */ Record access$1302(Record record) {
        return record;
    }

    public static Record getCurrentExceptionRecord() {
        return null;
    }

    public static void init(boolean z) {
        reporterEnabled = z;
        RunnableC205591 runnableC205591 = null;
        if (!z) {
            ALog.m356e("falco.reporter", "[init] report not enabled", null, new Object[0]);
            return;
        }
        try {
            PageLifeCycleListener pageLifeCycleListener = new PageLifeCycleListener(runnableC205591);
            FalcoNativePageLifecycleCallbacks.getInstance().registerActivityLifeCycleCallback(pageLifeCycleListener);
            FalcoNativePageLifecycleCallbacks.getInstance().registerFragmentLifeCycleCallback(pageLifeCycleListener);
        } catch (Throwable th) {
            ALog.m355e("falco.reporter", "[init] error", null, th, new Object[0]);
        }
    }

    public static final class PageLifeCycleListener implements Apm$OnAppLaunchListener, FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback, FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback {
        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
        public void onActivityDestroyed(@NonNull Activity activity) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
        public void onActivityPaused(@NonNull Activity activity) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
        public void onActivityStarted(@NonNull Activity activity) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
        public void onActivityStopped(@NonNull Activity activity) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        }

        public PageLifeCycleListener() {
        }

        public /* synthetic */ PageLifeCycleListener(RunnableC205591 runnableC205591) {
            this();
        }

        @Override // com.taobao.application.common.IAppLaunchListener
        public void onLaunchChanged(int i, int i2) {
            if (i2 == 1) {
                boolean unused = FalcoExceptionReporterImpl.justLaunched = true;
            }
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.ActivityLifeCycleCallback
        public void onActivityResumed(@NonNull Activity activity) {
            boolean unused = FalcoExceptionReporterImpl.justLaunched = false;
            FalcoExceptionReporterImpl.access$1302(null);
        }

        @Override // com.taobao.falco.FalcoNativePageLifecycleCallbacks.FragmentLifeCycleCallback
        public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
            boolean unused = FalcoExceptionReporterImpl.justLaunched = false;
            FalcoExceptionReporterImpl.access$1302(null);
        }
    }
}
