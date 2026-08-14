package com.byazt.p571or;

import com.byazt.p403ha.C8099t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.or.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_PROBESIZE, 16})
public class ThreadFactoryC9358vf implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f41508a = new AtomicInteger(1);

    /* JADX INFO: renamed from: vf */
    public final ThreadGroup f41509vf;

    public ThreadFactoryC9358vf(String str) {
        this.f41509vf = new ThreadGroup("tt_img_".concat(String.valueOf(str)));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        C8099t c8099t = new C8099t(this.f41509vf, runnable, "tt_img_" + this.f41508a.getAndIncrement());
        if (c8099t.isDaemon()) {
            c8099t.setDaemon(false);
        }
        return c8099t;
    }
}
