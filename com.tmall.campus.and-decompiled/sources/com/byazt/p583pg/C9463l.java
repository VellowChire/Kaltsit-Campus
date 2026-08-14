package com.byazt.p583pg;

import com.byakv.p248s.YogaNative;
import com.byakv.p248s.YogaNodeJNIBase;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.pg.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C9463l extends YogaNodeJNIBase {
    public void finalize() throws Throwable {
        try {
            m45149ju();
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: renamed from: ju */
    public void m45149ju() {
        long j = this.f28104vf;
        if (j != 0) {
            this.f28104vf = 0L;
            YogaNative.jni_YGNodeFinalizeJNI(j);
        }
    }
}
