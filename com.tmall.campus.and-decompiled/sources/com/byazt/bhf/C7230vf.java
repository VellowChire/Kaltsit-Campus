package com.byazt.bhf;

import com.byazt.p649se.AbstractC9895a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.szf.C10078a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.bhf.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 16})
public class C7230vf {

    /* JADX INFO: renamed from: vf */
    public C10078a f30204vf;

    /* JADX INFO: renamed from: vf */
    public void m29676vf(C10078a c10078a) {
        this.f30204vf = c10078a;
    }

    /* JADX INFO: renamed from: vf */
    public void m29674vf() {
        C10078a c10078a = this.f30204vf;
        if (c10078a != null) {
            c10078a.mo39220a();
            this.f30204vf = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29675vf(AbstractC9895a abstractC9895a) {
        C10078a c10078a = this.f30204vf;
        if (c10078a != null) {
            c10078a.mo39222vf(abstractC9895a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m29672a() {
        C10078a c10078a = this.f30204vf;
        if (c10078a != null) {
            c10078a.mo39221vf();
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m29673t() {
        return this.f30204vf == null;
    }
}
