package com.byazt.tpb;

import android.app.Activity;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7117vc;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10133a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.tpb.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, 16})
public abstract class AbstractC10142vf extends AbstractC10133a {

    /* JADX INFO: renamed from: a */
    public int f45864a;

    /* JADX INFO: renamed from: dt */
    public boolean f45865dt;

    /* JADX INFO: renamed from: i */
    public boolean f45866i;

    /* JADX INFO: renamed from: t */
    public boolean f45867t;

    /* JADX INFO: renamed from: vf */
    public int f45868vf;

    /* JADX INFO: renamed from: w */
    public boolean f45869w;

    public AbstractC10142vf(Activity activity, C7088k c7088k) {
        super(activity, c7088k);
    }

    public AbstractC10142vf(Activity activity, C7088k c7088k, C7117vc c7117vc) {
        super(activity, c7088k, c7117vc);
    }

    /* JADX INFO: renamed from: vf */
    public void m49486vf(int i) {
        this.f45868vf = i;
    }

    /* JADX INFO: renamed from: a */
    public void m49482a(int i) {
        this.f45864a = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m49487vf(boolean z) {
        this.f45867t = z;
    }

    /* JADX INFO: renamed from: a */
    public void m49483a(boolean z) {
        this.f45865dt = z;
    }

    /* JADX INFO: renamed from: t */
    public void m49485t(boolean z) {
        this.f45869w = z;
    }

    /* JADX INFO: renamed from: dt */
    public void m49484dt(boolean z) {
        this.f45866i = z;
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public AbstractC10133a.vf mo49466a(AbstractC10135fo abstractC10135fo) {
        C10138ju c10138ju = new C10138ju(this.f45824y, this.f45822mj);
        c10138ju.m49483a(this.f45865dt);
        c10138ju.m49487vf(this.f45867t);
        c10138ju.m49486vf(this.f45868vf);
        c10138ju.m49482a(this.f45864a);
        c10138ju.m49468dt(this.f45825z);
        c10138ju.m49470t(this.f45820l);
        c10138ju.m49475vf(this.f45823qa);
        c10138ju.mo34076a(this.f45821lg);
        c10138ju.m49485t(this.f45869w);
        c10138ju.m49484dt(this.f45866i);
        return c10138ju.mo49466a(abstractC10135fo);
    }
}
