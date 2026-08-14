package com.byazt.p555nx;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.nx.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 466, 16})
public class C9259vf implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f41075vf = false;

    /* JADX INFO: renamed from: a */
    public int f41076a = 0;

    /* JADX INFO: renamed from: dt */
    public vf f41077dt;

    /* JADX INFO: renamed from: t */
    public volatile WeakReference<Activity> f41078t;

    /* JADX INFO: renamed from: com.byazt.nx.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo43679a();

        /* JADX INFO: renamed from: vf */
        void mo43680vf();
    }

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
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    /* JADX INFO: renamed from: vf */
    public Boolean m43685vf() {
        return Boolean.valueOf(f41075vf);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f41076a++;
        f41075vf = false;
        vf vfVar = this.f41077dt;
        if (vfVar != null) {
            vfVar.mo43679a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f41078t = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.f41076a - 1;
        this.f41076a = i;
        if (i == 0) {
            f41075vf = true;
            vf vfVar = this.f41077dt;
            if (vfVar != null) {
                vfVar.mo43680vf();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43686vf(vf vfVar) {
        this.f41077dt = vfVar;
    }

    /* JADX INFO: renamed from: a */
    public Activity m43684a() {
        if (this.f41078t == null) {
            return null;
        }
        return this.f41078t.get();
    }
}
