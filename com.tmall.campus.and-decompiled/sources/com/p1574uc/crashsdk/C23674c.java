package com.p1574uc.crashsdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.p1574uc.crashsdk.p1575a.C23665a;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.uc.crashsdk.c */
/* JADX INFO: compiled from: ProGuard */
/* JADX INFO: loaded from: classes8.dex */
final class C23674c implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private boolean f73938a = false;

    /* JADX INFO: renamed from: b */
    private boolean f73939b = false;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m81232a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m81232a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m81232a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m81232a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m81232a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (C23678g.m81426J()) {
            C23673b.m81172O();
            synchronized (C23673b.f73903ab) {
                C23673b.f73903ab.remove(activity);
                m81231a(2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m81232a(Activity activity, int i) {
        if (1 == i) {
            String unused = C23673b.f73905ad = activity.getComponentName().flattenToShortString();
        } else {
            String unused2 = C23673b.f73905ad = "";
        }
        C23673b.m81161D();
        if (C23678g.m81426J()) {
            C23673b.m81172O();
            synchronized (C23673b.f73903ab) {
                C23673b.f73903ab.put(activity, Integer.valueOf(i));
                m81231a(i);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m81231a(int i) {
        if (C23676e.m81369u()) {
            C23665a.m81030a("crashsdk", "[LifeCycle] ignore state change while crashing");
            return;
        }
        boolean z = true;
        boolean z2 = 1 == i;
        if (z2) {
            z = z2;
        } else {
            Iterator it = C23673b.f73903ab.entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                if (value != null && ((Integer) value).intValue() == 1) {
                    break;
                }
            }
            z = z2;
        }
        if (this.f73938a != z) {
            C23673b.m81201b(z);
            this.f73938a = z;
        }
        boolean zIsEmpty = C23673b.f73903ab.isEmpty();
        if (this.f73939b != zIsEmpty) {
            if (zIsEmpty) {
                C23673b.m81227w();
            }
            this.f73939b = zIsEmpty;
        }
    }
}
