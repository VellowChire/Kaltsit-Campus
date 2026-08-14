package com.byazt.p340e;

import android.text.TextUtils;
import com.byazt.p356et.C7703w;
import com.byazt.p532mx.InterfaceC9023z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.e.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C7598g implements InterfaceC9023z {
    @Override // com.byazt.p532mx.InterfaceC9023z
    /* JADX INFO: renamed from: vf */
    public int mo32727vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        String strM33498i = C7703w.m33498i(String.format("%s_%s", str, str2));
        if (TextUtils.isEmpty(strM33498i)) {
            return 0;
        }
        return strM33498i.hashCode();
    }
}
