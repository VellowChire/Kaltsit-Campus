package com.byazt.p340e;

import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.InterfaceC9012ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.e.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7603l {

    /* JADX INFO: renamed from: a */
    public static volatile InterfaceC9012ju f32395a;

    /* JADX INFO: renamed from: vf */
    public static volatile InterfaceC9012ju f32396vf;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9012ju m32839vf(boolean z) {
        if (z && C9018t.m42225em()) {
            if (f32395a == null) {
                synchronized (C7603l.class) {
                    try {
                        if (f32395a == null) {
                            f32395a = C9018t.m42234if().mo42121a();
                        }
                    } finally {
                    }
                }
            }
            return f32395a;
        }
        if (f32396vf == null) {
            synchronized (C7603l.class) {
                try {
                    if (f32396vf == null) {
                        f32396vf = new C7606qa();
                    }
                } finally {
                }
            }
        }
        return f32396vf;
    }
}
