package com.byazt.p468js;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11144vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.js.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 700, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8569g {

    /* JADX INFO: renamed from: com.byazt.js.g$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo35768vf(long j);

        /* JADX INFO: renamed from: vf */
        void mo35769vf(String str);

        /* JADX INFO: renamed from: vf */
        void mo35770vf(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m39569vf() {
        C11144vf c11144vfM44932t = C9420y.m44864qa().m44932t();
        if (c11144vfM44932t == null) {
            return;
        }
        c11144vfM44932t.m54666vf((Application.ActivityLifecycleCallbacks) null);
    }

    /* JADX INFO: renamed from: vf */
    public void m39571vf(final vf vfVar) {
        C11144vf c11144vfM44932t;
        if (vfVar == null || (c11144vfM44932t = C9420y.m44864qa().m44932t()) == null) {
            return;
        }
        c11144vfM44932t.m54666vf(new Application.ActivityLifecycleCallbacks() { // from class: com.byazt.js.g.1

            /* JADX INFO: renamed from: dt */
            public long f37898dt;

            /* JADX INFO: renamed from: t */
            public WeakReference<Object> f37899t;

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(@ForbidWrapParam Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(@ForbidWrapParam Activity activity, Bundle bundle) {
                C8569g.this.m39569vf();
                vfVar.mo35769vf(AtomString.ATOM_EXT_create);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(@ForbidWrapParam Activity activity) {
                C8569g.this.m39569vf();
                vfVar.mo35769vf("start");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(@ForbidWrapParam Activity activity) {
                C8569g.this.m39569vf();
                vfVar.mo35768vf(System.currentTimeMillis() - this.f37898dt);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(@ForbidWrapParam Activity activity) {
                this.f37899t = new WeakReference<>(activity);
                this.f37898dt = System.currentTimeMillis();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(@ForbidWrapParam Activity activity) {
                C8569g.this.m39569vf();
                vfVar.mo35770vf(m39572vf(activity));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@ForbidWrapParam Activity activity) {
                C8569g.this.m39569vf();
                vfVar.mo35769vf("destroy");
            }

            /* JADX INFO: renamed from: vf */
            private boolean m39572vf(@ForbidWrapParam Activity activity) {
                WeakReference<Object> weakReference;
                return (activity == null || (weakReference = this.f37899t) == null || activity != weakReference.get()) ? false : true;
            }
        });
    }
}
