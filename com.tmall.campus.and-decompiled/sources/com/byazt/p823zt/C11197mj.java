package com.byazt.p823zt;

import android.text.TextUtils;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.zt.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, 120})
public class C11197mj {
    /* JADX INFO: renamed from: vf */
    public static boolean m54937vf(String str) {
        return TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54936a(String str) {
        return C8046dt.m36050vf() && m54937vf(str);
    }
}
