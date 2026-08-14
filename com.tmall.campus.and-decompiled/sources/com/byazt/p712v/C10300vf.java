package com.byazt.p712v;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import com.byazt.p356et.C7703w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.v.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 320, 16})
public class C10300vf {

    /* JADX INFO: renamed from: a */
    public t f46829a;

    /* JADX INFO: renamed from: dt */
    public int f46830dt;

    /* JADX INFO: renamed from: i */
    public WeakReference<Activity> f46831i;

    /* JADX INFO: renamed from: mj */
    public volatile boolean f46832mj;

    /* JADX INFO: renamed from: t */
    public final List<vf> f46833t;

    /* JADX INFO: renamed from: vf */
    public Application f46834vf;

    /* JADX INFO: renamed from: w */
    public volatile int f46835w;

    /* JADX INFO: renamed from: y */
    public final Application.ActivityLifecycleCallbacks f46836y;

    /* JADX INFO: renamed from: com.byazt.v.vf$t */
    public interface t {
    }

    /* JADX INFO: renamed from: com.byazt.v.vf$vf */
    public interface vf {
        @MainThread
        /* JADX INFO: renamed from: a */
        void mo32766a();

        @MainThread
        /* JADX INFO: renamed from: t */
        void mo32769t();
    }

    /* JADX INFO: renamed from: vf */
    public static C10300vf m50370vf() {
        return a.f46838vf;
    }

    /* JADX INFO: renamed from: com.byazt.v.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 320, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static class a {

        /* JADX INFO: renamed from: vf */
        public static final C10300vf f46838vf = new C10300vf();
    }

    private C10300vf() {
        this.f46833t = new ArrayList();
        this.f46835w = -1;
        this.f46832mj = false;
        this.f46836y = new Application.ActivityLifecycleCallbacks() { // from class: com.byazt.v.vf.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                C10300vf.this.f46831i = new WeakReference(activity);
                int i = C10300vf.this.f46830dt;
                C10300vf.this.f46830dt = activity != null ? activity.hashCode() : i;
                C10300vf.this.f46832mj = false;
                if (i == 0) {
                    C10300vf.this.m50365i();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                int i = C10300vf.this.f46830dt;
                C10300vf.this.f46832mj = false;
                C10300vf.this.f46830dt = activity != null ? activity.hashCode() : i;
                if (i == 0) {
                    C10300vf.this.m50365i();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                C10300vf.this.f46832mj = true;
                if (C10300vf.this.f46830dt != 0 || activity == null) {
                    return;
                }
                C10300vf.this.f46830dt = activity.hashCode();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                if (activity != null && activity.hashCode() == C10300vf.this.f46830dt) {
                    C10300vf.this.f46830dt = 0;
                    C10300vf.this.m50373w();
                }
                C10300vf.this.f46832mj = false;
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public void m50377vf(Context context) {
        if (this.f46834vf == null && (context instanceof Application)) {
            synchronized (this) {
                try {
                    if (this.f46834vf == null) {
                        Application application = (Application) context;
                        this.f46834vf = application;
                        application.registerActivityLifecycleCallbacks(this.f46836y);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50378vf(t tVar) {
        this.f46829a = tVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX INFO: renamed from: a */
    public boolean m50375a() {
        int i = this.f46835w;
        ?? r0 = i;
        if (i == -1) {
            ?? M50366mj = m50366mj();
            this.f46835w = M50366mj;
            r0 = M50366mj;
        }
        return r0 == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m50376t() {
        return m50375a() && !this.f46832mj;
    }

    /* JADX INFO: renamed from: vf */
    public void m50379vf(vf vfVar) {
        if (vfVar == null) {
            return;
        }
        synchronized (this.f46833t) {
            try {
                if (!this.f46833t.contains(vfVar)) {
                    this.f46833t.add(vfVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m50374a(vf vfVar) {
        synchronized (this.f46833t) {
            this.f46833t.remove(vfVar);
        }
    }

    /* JADX INFO: renamed from: dt */
    private Object[] m50364dt() {
        Object[] array;
        synchronized (this.f46833t) {
            try {
                array = this.f46833t.size() > 0 ? this.f46833t.toArray() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return array;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m50365i() {
        this.f46835w = 1;
        Object[] objArrM50364dt = m50364dt();
        if (objArrM50364dt != null) {
            for (Object obj : objArrM50364dt) {
                ((vf) obj).mo32766a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m50373w() {
        this.f46835w = 0;
        Object[] objArrM50364dt = m50364dt();
        if (objArrM50364dt != null) {
            for (Object obj : objArrM50364dt) {
                ((vf) obj).mo32769t();
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    private boolean m50366mj() {
        try {
            Application application = this.f46834vf;
            if (application == null) {
                return false;
            }
            application.getSystemService("activity");
            return TextUtils.equals(application.getPackageName(), C7703w.m33482dt(application));
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return false;
        }
    }
}
