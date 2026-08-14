package com.byazt.p353ep;

import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ep.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TTMP_DNS_PARSE_TIMEOUT, 73})
public class C7671i {

    /* JADX INFO: renamed from: vf */
    public static String f32714vf = "com.bytedance.openadsdk";

    /* JADX INFO: renamed from: a */
    public static String f32713a = "content://" + f32714vf + ".TTMultiProvider";

    static {
        m33301vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m33301vf() {
        if (C9390c.getContext() != null) {
            f32714vf = C9390c.getContext().getPackageName();
            f32713a = "content://" + f32714vf + ".TTMultiProvider";
        }
    }
}
