package com.byazt.kur;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.kur.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_EXPECT_BITRATE, 16})
public class C8707vf {

    /* JADX INFO: renamed from: a */
    public static InterfaceC8706t f38592a = null;

    /* JADX INFO: renamed from: t */
    public static InterfaceC8705dt f38593t = null;

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f38594vf = false;

    /* JADX INFO: renamed from: vf */
    public static void m40354vf(InterfaceC8706t interfaceC8706t, InterfaceC8705dt interfaceC8705dt) {
        if (f38594vf) {
            return;
        }
        f38594vf = true;
        f38592a = interfaceC8706t;
        f38593t = interfaceC8705dt;
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8706t m40353vf() {
        return f38592a;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC8705dt m40352a() {
        return f38593t;
    }
}
