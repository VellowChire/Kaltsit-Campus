package com.byazt.p259aj;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.aj.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME, 71})
public class C6984dt {

    /* JADX INFO: renamed from: a */
    public String f28264a;

    /* JADX INFO: renamed from: vf */
    public String f28265vf;

    public C6984dt(vf vfVar) {
        this.f28265vf = vfVar.f28267vf;
        this.f28264a = vfVar.f28266a;
    }

    /* JADX INFO: renamed from: vf */
    public String m26762vf() {
        return this.f28265vf;
    }

    /* JADX INFO: renamed from: com.byazt.aj.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME, 111})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f28266a;

        /* JADX INFO: renamed from: vf */
        public String f28267vf;

        /* JADX INFO: renamed from: vf */
        public vf m26766vf(String str) {
            this.f28267vf = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m26765a(String str) {
            this.f28266a = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C6984dt m26767vf() {
            return new C6984dt(this);
        }
    }
}
