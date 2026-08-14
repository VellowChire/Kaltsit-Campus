package com.byazt.bhf;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.bhf.C7226g;
import com.byazt.p271az.C7088k;
import com.byazt.p468js.C8567dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p749wp.C10493dt;
import com.byazt.sto.C10012vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.bhf.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 15})
public abstract class AbstractC7229t {

    /* JADX INFO: renamed from: a */
    public ViewGroup f30200a;

    /* JADX INFO: renamed from: dt */
    public C7226g.vf f30201dt;

    /* JADX INFO: renamed from: t */
    public C7088k f30202t;

    /* JADX INFO: renamed from: vf */
    public Context f30203vf;

    /* JADX INFO: renamed from: vf */
    public abstract String mo29607vf();

    /* JADX INFO: renamed from: vf */
    public abstract void mo29609vf(C10012vf c10012vf);

    /* JADX INFO: renamed from: vf */
    public void mo29611vf(boolean z) {
    }

    /* JADX INFO: renamed from: vf */
    public void mo29608vf(Context context, ViewGroup viewGroup, C7088k c7088k) {
        this.f30203vf = context;
        this.f30200a = viewGroup;
        this.f30202t = c7088k;
    }

    /* JADX INFO: renamed from: vf */
    public void mo29610vf(C10493dt c10493dt, C7226g.vf vfVar) {
        C8567dt.m39468t(this.f30202t, "splash_ad", mo29607vf());
        this.f30200a.setVisibility(0);
        this.f30201dt = vfVar;
    }

    /* JADX INFO: renamed from: a */
    public void mo29603a() {
        C7226g.vf vfVar = this.f30201dt;
        if (vfVar != null) {
            vfVar.mo29640a();
        }
    }
}
