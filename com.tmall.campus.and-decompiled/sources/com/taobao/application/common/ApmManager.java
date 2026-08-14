package com.taobao.application.common;

import android.app.Activity;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ApmManager {
    public static IApplicationMonitor apmDelegate;
    public static final Map<Apm$OnActivityLifecycleCallbacks, Boolean> ADDED_LIFECYCLE_MAP = new HashMap();
    public static final List<Apm$OnActivityLifecycleCallbacks> REMOVED_LIFECYCLE_LIST = new ArrayList();
    public static final List<Apm$OnPageListener> ADDED_PAGE_LISTENER_LIST = new ArrayList();
    public static final List<Apm$OnPageListener> REMOVED_PAGE_LISTENER_LIST = new ArrayList();
    public static final List<Apm$OnAppLaunchListener> APP_LAUNCH_LISTENER_LIST = new ArrayList();
    public static final List<Apm$OnAppLaunchListener> REMOVED_LAUNCH_LISTENER_LIST = new ArrayList();
    public static final List<IApmEventListener> ADDED_EVENT_LISTENER_LIST = new ArrayList();
    public static final List<IApmEventListener> REMOVED_EVENT_LISTENER_LIST = new ArrayList();
    public static final List<IBlockListener> ADDED_BLOCK_LISTENER_LIST = new ArrayList();
    public static final List<IBlockListener> REMOVE_BLOCK_LISTENER_LIST = new ArrayList();
    public static final List<IScrollListener> ADDED_SCROLL_LISTENER = new ArrayList();
    public static final List<IScrollListener> REMOVE_SCROLL_LISTENER = new ArrayList();

    public static void addActivityLifecycle(Apm$OnActivityLifecycleCallbacks apm$OnActivityLifecycleCallbacks, boolean z) {
        IApplicationMonitor iApplicationMonitor = apmDelegate;
        if (iApplicationMonitor != null) {
            iApplicationMonitor.addActivityLifecycle(apm$OnActivityLifecycleCallbacks, z);
            return;
        }
        synchronized (ApmManager.class) {
            ADDED_LIFECYCLE_MAP.put(apm$OnActivityLifecycleCallbacks, Boolean.valueOf(z));
            REMOVED_LIFECYCLE_LIST.remove(apm$OnActivityLifecycleCallbacks);
        }
    }

    public static void addPageListener(Apm$OnPageListener apm$OnPageListener) {
        IApplicationMonitor iApplicationMonitor = apmDelegate;
        if (iApplicationMonitor != null) {
            iApplicationMonitor.addPageListener(apm$OnPageListener);
            return;
        }
        synchronized (ApmManager.class) {
            ADDED_PAGE_LISTENER_LIST.add(apm$OnPageListener);
            REMOVED_PAGE_LISTENER_LIST.remove(apm$OnPageListener);
        }
    }

    public static void removePageListener(Apm$OnPageListener apm$OnPageListener) {
        IApplicationMonitor iApplicationMonitor = apmDelegate;
        if (iApplicationMonitor != null) {
            iApplicationMonitor.removePageListener(apm$OnPageListener);
            return;
        }
        synchronized (ApmManager.class) {
            REMOVED_PAGE_LISTENER_LIST.add(apm$OnPageListener);
            ADDED_PAGE_LISTENER_LIST.remove(apm$OnPageListener);
        }
    }

    public static void addAppLaunchListener(Apm$OnAppLaunchListener apm$OnAppLaunchListener) {
        IApplicationMonitor iApplicationMonitor = apmDelegate;
        if (iApplicationMonitor != null) {
            iApplicationMonitor.addAppLaunchListener(apm$OnAppLaunchListener);
            return;
        }
        synchronized (ApmManager.class) {
            APP_LAUNCH_LISTENER_LIST.add(apm$OnAppLaunchListener);
            REMOVED_LAUNCH_LISTENER_LIST.remove(apm$OnAppLaunchListener);
        }
    }

    public static void removeAppLaunchListener(Apm$OnAppLaunchListener apm$OnAppLaunchListener) {
        IApplicationMonitor iApplicationMonitor = apmDelegate;
        if (iApplicationMonitor != null) {
            iApplicationMonitor.removeAppLaunchListener(apm$OnAppLaunchListener);
            return;
        }
        synchronized (ApmManager.class) {
            REMOVED_LAUNCH_LISTENER_LIST.add(apm$OnAppLaunchListener);
            APP_LAUNCH_LISTENER_LIST.remove(apm$OnAppLaunchListener);
        }
    }

    public static IAppPreferences getAppPreferences() {
        IApplicationMonitor iApplicationMonitor = apmDelegate;
        if (iApplicationMonitor != null) {
            return iApplicationMonitor.getAppPreferences();
        }
        return IAppPreferences.DEFAULT;
    }

    public static Activity getTopActivity() {
        IApplicationMonitor iApplicationMonitor = apmDelegate;
        if (iApplicationMonitor != null) {
            return iApplicationMonitor.getTopActivity();
        }
        return null;
    }

    public static void addApmEventListener(IApmEventListener iApmEventListener) {
        IApplicationMonitor iApplicationMonitor = apmDelegate;
        if (iApplicationMonitor != null) {
            iApplicationMonitor.addApmEventListener(iApmEventListener);
            return;
        }
        synchronized (ApmManager.class) {
            ADDED_EVENT_LISTENER_LIST.add(iApmEventListener);
            REMOVED_EVENT_LISTENER_LIST.remove(iApmEventListener);
        }
    }

    public static void removeApmEventListener(IApmEventListener iApmEventListener) {
        IApplicationMonitor iApplicationMonitor = apmDelegate;
        if (iApplicationMonitor != null) {
            iApplicationMonitor.removeApmEventListener(iApmEventListener);
            return;
        }
        synchronized (ApmManager.class) {
            REMOVED_EVENT_LISTENER_LIST.add(iApmEventListener);
            ADDED_EVENT_LISTENER_LIST.remove(iApmEventListener);
        }
    }

    public static void addScrollListener(@NonNull IScrollListener iScrollListener) {
        IApplicationMonitor iApplicationMonitor = apmDelegate;
        if (iApplicationMonitor != null) {
            iApplicationMonitor.addScrollListener(iScrollListener);
            return;
        }
        synchronized (ApmManager.class) {
            ADDED_SCROLL_LISTENER.add(iScrollListener);
            REMOVE_SCROLL_LISTENER.remove(iScrollListener);
        }
    }

    public static void setApmDelegate(IApplicationMonitor iApplicationMonitor) {
        apmDelegate = iApplicationMonitor;
        synchronized (ApmManager.class) {
            try {
                for (Map.Entry<Apm$OnActivityLifecycleCallbacks, Boolean> entry : ADDED_LIFECYCLE_MAP.entrySet()) {
                    iApplicationMonitor.addActivityLifecycle(entry.getKey(), entry.getValue().booleanValue());
                }
                ADDED_LIFECYCLE_MAP.clear();
                Iterator<Apm$OnActivityLifecycleCallbacks> it = REMOVED_LIFECYCLE_LIST.iterator();
                while (it.hasNext()) {
                    iApplicationMonitor.removeActivityLifecycle(it.next());
                }
                REMOVED_LIFECYCLE_LIST.clear();
                Iterator<Apm$OnPageListener> it2 = ADDED_PAGE_LISTENER_LIST.iterator();
                while (it2.hasNext()) {
                    iApplicationMonitor.addPageListener(it2.next());
                }
                ADDED_PAGE_LISTENER_LIST.clear();
                Iterator<Apm$OnPageListener> it3 = REMOVED_PAGE_LISTENER_LIST.iterator();
                while (it3.hasNext()) {
                    iApplicationMonitor.removePageListener(it3.next());
                }
                REMOVED_PAGE_LISTENER_LIST.clear();
                Iterator<Apm$OnAppLaunchListener> it4 = APP_LAUNCH_LISTENER_LIST.iterator();
                while (it4.hasNext()) {
                    iApplicationMonitor.addAppLaunchListener(it4.next());
                }
                APP_LAUNCH_LISTENER_LIST.clear();
                Iterator<Apm$OnAppLaunchListener> it5 = REMOVED_LAUNCH_LISTENER_LIST.iterator();
                while (it5.hasNext()) {
                    iApplicationMonitor.removeAppLaunchListener(it5.next());
                }
                REMOVED_LAUNCH_LISTENER_LIST.clear();
                Iterator<IApmEventListener> it6 = ADDED_EVENT_LISTENER_LIST.iterator();
                while (it6.hasNext()) {
                    iApplicationMonitor.addApmEventListener(it6.next());
                }
                ADDED_EVENT_LISTENER_LIST.clear();
                Iterator<IApmEventListener> it7 = REMOVED_EVENT_LISTENER_LIST.iterator();
                while (it7.hasNext()) {
                    iApplicationMonitor.removeApmEventListener(it7.next());
                }
                REMOVED_EVENT_LISTENER_LIST.clear();
                Iterator<IBlockListener> it8 = ADDED_BLOCK_LISTENER_LIST.iterator();
                while (it8.hasNext()) {
                    iApplicationMonitor.addApmBlockListener(it8.next());
                }
                ADDED_BLOCK_LISTENER_LIST.clear();
                Iterator<IBlockListener> it9 = REMOVE_BLOCK_LISTENER_LIST.iterator();
                while (it9.hasNext()) {
                    iApplicationMonitor.removeApmBlockListener(it9.next());
                }
                REMOVE_BLOCK_LISTENER_LIST.clear();
                Iterator<IScrollListener> it10 = ADDED_SCROLL_LISTENER.iterator();
                while (it10.hasNext()) {
                    iApplicationMonitor.addScrollListener(it10.next());
                }
                ADDED_SCROLL_LISTENER.clear();
                Iterator<IScrollListener> it11 = REMOVE_SCROLL_LISTENER.iterator();
                while (it11.hasNext()) {
                    iApplicationMonitor.removeScrollListener(it11.next());
                }
                REMOVE_SCROLL_LISTENER.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
