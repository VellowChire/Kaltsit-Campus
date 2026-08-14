package com.smartdigimkt.p1419v;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1407t.C18932l;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1425w.C19135i;
import com.smartdigimkt.p1425w.C19136j;
import com.smartdigimkt.p1425w.C19137k;
import com.smartdigimkt.p1429w3.C19175c;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.v.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C19055e implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: c */
    public int f70260c;

    /* JADX INFO: renamed from: b */
    public boolean f70259b = false;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f70258a = new ConcurrentHashMap(3);

    /* JADX INFO: renamed from: a */
    public final void m77970a(int i, Activity activity) {
        if (i == 2) {
            int i2 = this.f70260c;
            this.f70260c = activity != null ? activity.hashCode() : i2;
            if (i2 == 0) {
                C18932l.m77862a().m77868b(true);
                return;
            }
            return;
        }
        if (i == 3) {
            if (this.f70260c != 0 || activity == null) {
                return;
            }
            this.f70260c = activity.hashCode();
            return;
        }
        if (i == 4 && activity != null && activity.hashCode() == this.f70260c) {
            this.f70260c = 0;
            C18932l.m77862a().m77868b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C18932l.m77862a().f69948m = true;
        m77970a(3, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AbstractC18075d abstractC18075d;
        C18932l c18932lM77862a = C18932l.m77862a();
        int iM77098a = 1;
        boolean z = !c18932lM77862a.f69947l && c18932lM77862a.f69948m;
        C19136j c19136j = c18932lM77862a.f69946k;
        if (c19136j != null) {
            C19137k c19137k = c19136j.f70481d;
            String str = c19137k.f70454a;
            if (z) {
                WeakReference weakReference = c19137k.f70484j;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (view == null) {
                    String str2 = c19136j.f70481d.f70454a;
                } else {
                    C19175c c19175c = c19136j.f70481d.f70482h;
                    if (c19175c != null) {
                        c19175c.m78107a();
                        c19136j.f70481d.f70482h = null;
                    }
                    C19135i c19135i = new C19135i(c19136j);
                    AbstractC18074c abstractC18074c = c19136j.f70481d.f70456c;
                    if (abstractC18074c != null && (abstractC18075d = abstractC18074c.f66791w) != null) {
                        iM77098a = abstractC18075d.m77098a();
                    }
                    C19137k c19137k2 = c19136j.f70481d;
                    view.getContext();
                    c19137k2.f70482h = new C19175c(iM77098a, 0);
                    c19136j.f70481d.f70482h.m78108a(view, c19135i);
                }
            } else {
                AbstractC19029h.m77916a(c19137k.f70457d, c19137k.f70456c, c19136j.f70479b, c19136j.f70478a, 3);
            }
            c18932lM77862a.f69946k = null;
        }
        c18932lM77862a.f69948m = false;
        c18932lM77862a.f69947l = false;
        C18932l.m77862a().m77864a(activity);
        m77970a(2, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int iHashCode;
        ConcurrentHashMap concurrentHashMap = this.f70258a;
        if (activity == null) {
            iHashCode = 0;
        } else {
            try {
                try {
                    iHashCode = System.identityHashCode(activity);
                } catch (Throwable unused) {
                    iHashCode = activity.hashCode();
                }
            } catch (Throwable unused2) {
                iHashCode = 0;
            }
        }
        concurrentHashMap.put(Integer.valueOf(iHashCode), Boolean.TRUE);
        m77970a(1, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int iHashCode;
        int iHashCode2;
        C18932l.m77862a().f69947l = true;
        ConcurrentHashMap concurrentHashMap = this.f70258a;
        int i = 0;
        if (activity == null) {
            iHashCode = 0;
        } else {
            try {
                try {
                    iHashCode = System.identityHashCode(activity);
                } catch (Throwable unused) {
                    iHashCode = activity.hashCode();
                }
            } catch (Throwable unused2) {
                iHashCode = 0;
            }
        }
        boolean zContainsKey = concurrentHashMap.containsKey(Integer.valueOf(iHashCode));
        if (!this.f70259b && !zContainsKey) {
            this.f70259b = true;
        }
        if (zContainsKey) {
            try {
                ConcurrentHashMap concurrentHashMap2 = this.f70258a;
                if (activity != null) {
                    try {
                        try {
                            iHashCode2 = System.identityHashCode(activity);
                        } catch (Throwable unused3) {
                            iHashCode2 = activity.hashCode();
                        }
                        i = iHashCode2;
                    } catch (Throwable unused4) {
                    }
                }
                concurrentHashMap2.remove(Integer.valueOf(i));
            } catch (Throwable unused5) {
            }
        }
        m77970a(4, activity);
    }
}
