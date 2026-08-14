package com.byazt.ckr;

import android.text.TextUtils;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ckr.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG, 15})
public class C7387t {
    /* JADX INFO: renamed from: vf */
    public static String m31143vf(String str) {
        String strM52435yz = C9390c.m44357a().m52435yz();
        if (TextUtils.isEmpty(strM52435yz)) {
            return "https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/".concat(String.valueOf(str));
        }
        return strM52435yz + str;
    }
}
