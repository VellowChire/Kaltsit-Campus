package com.smartdigimkt.p1441y3;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.smartdigimkt.p1305c4.C17619f;
import com.smartdigimkt.p1305c4.RunnableC17618e;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.smartdigimkt.y3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19232b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19233c f70902a;

    public C19232b(C19233c c19233c) {
        this.f70902a = c19233c;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C19233c c19233c = this.f70902a;
        activity.getClass();
        c19233c.getClass();
        C19233c.m78235a(this.f70902a, activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C19233c.m78236b(this.f70902a, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C19233c.m78239e(this.f70902a, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C19233c c19233c = this.f70902a;
        activity.getClass();
        c19233c.getClass();
        this.f70902a.f70906c = new WeakReference(activity);
        C19233c.m78238d(this.f70902a, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.f70902a.m78240a(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        C19233c c19233c = this.f70902a;
        int i = c19233c.f70908e + 1;
        c19233c.f70908e = i;
        if (i == 1 && c19233c.f70909f) {
            c19233c.f70909f = false;
            Context applicationContext = activity != null ? activity.getApplicationContext() : activity;
            C17619f c17619fM76584a = C17619f.m76584a();
            c17619fM76584a.getClass();
            C19202e.m78157a().m78165c(new RunnableC17618e(c17619fM76584a, applicationContext, true));
            C19229g.m78213f().f70877l = true;
        }
        C19233c c19233c2 = this.f70902a;
        c19233c2.f70910g = false;
        C19233c.m78237c(c19233c2, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        r0.f70908e--;
        this.f70902a.f70910g = activity.isChangingConfigurations();
        try {
            C19233c c19233c = this.f70902a;
            Runnable runnable = c19233c.f70911h;
            if (runnable != null) {
                c19233c.f70907d.removeCallbacks(runnable);
            }
            Context applicationContext = activity.getApplicationContext() != null ? activity.getApplicationContext() : this.f70902a.f70912i;
            C19233c c19233c2 = this.f70902a;
            RunnableC19231a runnableC19231a = new RunnableC19231a(this, applicationContext);
            c19233c2.f70911h = runnableC19231a;
            c19233c2.f70907d.postDelayed(runnableC19231a, 500L);
        } catch (Throwable unused) {
        }
        C19233c.m78234a(this.f70902a, activity);
    }
}
