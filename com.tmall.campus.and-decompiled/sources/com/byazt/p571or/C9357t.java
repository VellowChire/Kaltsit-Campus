package com.byazt.p571or;

import com.byazt.p403ha.C8097dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.or.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_PROBESIZE, 15})
public class C9357t {

    /* JADX INFO: renamed from: vf */
    public static final TimeUnit f41507vf = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: vf */
    public static ExecutorService m44235vf() {
        C8097dt c8097dt = new C8097dt(1, 2, 30L, f41507vf, new LinkedBlockingQueue(), new ThreadFactoryC9358vf("default"));
        c8097dt.allowCoreThreadTimeOut(true);
        return c8097dt;
    }
}
