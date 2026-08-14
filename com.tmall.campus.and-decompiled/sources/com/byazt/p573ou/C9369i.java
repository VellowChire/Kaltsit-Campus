package com.byazt.p573ou;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ou.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_STREAM_SESSION_ID, 73})
public class C9369i {

    /* JADX INFO: renamed from: a */
    public static int f41543a = 4;

    /* JADX INFO: renamed from: vf */
    public static boolean f41544vf = false;

    /* JADX INFO: renamed from: vf */
    public static boolean m44278vf() {
        return f41544vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m44277vf(String str, String str2) {
        if (f41544vf && str2 != null && f41543a <= 4) {
            C8826qa.m41136vf(C8826qa.m41124dt(str), str2);
        }
    }
}
