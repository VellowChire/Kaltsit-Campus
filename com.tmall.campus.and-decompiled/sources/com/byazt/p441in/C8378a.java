package com.byazt.p441in;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.annotations.ForbidWrapParam;

/* JADX INFO: renamed from: com.byazt.in.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP, 63})
public class C8378a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: vf */
    public static volatile C8378a f36881vf;

    /* JADX INFO: renamed from: a */
    public final C8384t f36882a;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@ForbidWrapParam Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@ForbidWrapParam Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@ForbidWrapParam Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@ForbidWrapParam Activity activity, Bundle bundle) {
    }

    private C8378a(Application application) {
        this.f36882a = C8384t.m38380vf(application);
    }

    /* JADX INFO: renamed from: vf */
    public static C8378a m38347vf(Application application) {
        if (f36881vf == null) {
            synchronized (C8378a.class) {
                try {
                    if (f36881vf == null) {
                        f36881vf = new C8378a(application);
                        application.registerActivityLifecycleCallbacks(f36881vf);
                    }
                } finally {
                }
            }
        }
        return f36881vf;
    }

    /* JADX INFO: renamed from: a */
    public void m38348a(Application application) {
        application.unregisterActivityLifecycleCallbacks(this);
    }

    /* JADX INFO: renamed from: vf */
    public String m38349vf(String str, long j, int i, boolean z) {
        C8384t c8384t = this.f36882a;
        if (c8384t != null) {
            return c8384t.m38383vf(str, j, i, z);
        }
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@ForbidWrapParam Activity activity) {
        C8384t c8384t = this.f36882a;
        if (c8384t != null) {
            c8384t.m38384vf(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        View decorView;
        if (Build.VERSION.SDK_INT >= 29 || activity == null || activity.getWindow() == null || (decorView = activity.getWindow().getDecorView()) == null) {
            return;
        }
        C8385vf.m38385vf(decorView);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        View decorView;
        if (Build.VERSION.SDK_INT < 29 || activity == null || activity.getWindow() == null || (decorView = activity.getWindow().getDecorView()) == null) {
            return;
        }
        C8385vf.m38385vf(decorView);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@ForbidWrapParam Activity activity) {
        C8384t c8384t = this.f36882a;
        if (c8384t != null) {
            c8384t.m38382a(activity);
        }
    }
}
