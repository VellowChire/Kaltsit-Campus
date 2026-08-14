package com.anythink.core.common.p117d;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.d.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4557g implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    int f11250a;

    /* JADX INFO: renamed from: d */
    boolean f11253d;

    /* JADX INFO: renamed from: c */
    boolean f11252c = false;

    /* JADX INFO: renamed from: b */
    ConcurrentHashMap<String, Boolean> f11251b = new ConcurrentHashMap<>(3);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public C4557g(boolean z) {
        this.f11253d = false;
        if (z) {
            this.f11253d = true;
            m8118a();
        }
        C4569s.m8182b().m8261a(new InterfaceC4562l() { // from class: com.anythink.core.common.d.g.1
            @Override // com.anythink.core.common.p117d.InterfaceC4562l
            /* JADX INFO: renamed from: a */
            public final void mo7177a(boolean z2) {
                C4568r c4568rM8298c = C4569s.m8182b().m8298c();
                if (z2) {
                    if (c4568rM8298c == null || !c4568rM8298c.m8150a()) {
                        return;
                    }
                    c4568rM8298c.onAppForegroundStatusChanged(true);
                    return;
                }
                if (c4568rM8298c == null || !c4568rM8298c.m8150a()) {
                    return;
                }
                c4568rM8298c.onAppForegroundStatusChanged(false);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f11250a++;
        this.f11251b.put(activity.toString(), Boolean.TRUE);
        if (this.f11250a != 1 || this.f11253d) {
            return;
        }
        this.f11253d = true;
        m8118a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (this.f11253d) {
            return;
        }
        this.f11253d = true;
        m8118a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.f11250a--;
        boolean zContainsKey = this.f11251b.containsKey(activity.toString());
        if (!this.f11252c && !zContainsKey) {
            this.f11252c = true;
            this.f11250a++;
        }
        if (zContainsKey) {
            try {
                this.f11251b.remove(activity.toString());
            } catch (Throwable unused) {
            }
        }
        if (this.f11250a == 0) {
            this.f11253d = false;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m8118a() {
        C5160f.m14059a();
        C4672n c4672n = new C4672n();
        C5159e.m14054a(C4569s.m8182b().m8317g());
        C5159e.m14055a(21, c4672n);
    }
}
