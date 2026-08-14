package com.byazt.p348ek;

import android.os.Handler;
import android.os.HandlerThread;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ek.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, 120})
public class C7640mj {

    /* JADX INFO: renamed from: a */
    public static volatile Handler f32564a;

    /* JADX INFO: renamed from: t */
    public static volatile Handler f32565t;

    /* JADX INFO: renamed from: vf */
    public static volatile HandlerThread f32566vf;

    /* JADX INFO: renamed from: vf */
    public static HandlerThread m33108vf() {
        if (f32566vf == null) {
            synchronized (C7640mj.class) {
                try {
                    if (f32566vf == null) {
                        HandlerThread handlerThread = new HandlerThread("default_npth_thread");
                        f32566vf = handlerThread;
                        handlerThread.start();
                        f32564a = new Handler(f32566vf.getLooper());
                    }
                } finally {
                }
            }
        }
        return f32566vf;
    }

    /* JADX INFO: renamed from: a */
    public static Handler m33107a() {
        if (f32564a == null) {
            m33108vf();
        }
        return f32564a;
    }
}
