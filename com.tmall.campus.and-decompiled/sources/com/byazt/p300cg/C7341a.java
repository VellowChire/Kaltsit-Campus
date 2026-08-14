package com.byazt.p300cg;

import androidx.annotation.Nullable;
import com.byazt.p291bw.C7303vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.cg.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, 63})
public class C7341a extends C7303vf {

    /* JADX INFO: renamed from: mj */
    public String f31028mj;

    /* JADX INFO: renamed from: w */
    public String f31029w;

    public C7341a(int i, String str, String str2, String str3) {
        super(i, str);
        this.f31029w = str2;
        this.f31028mj = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public String m31005vf() {
        return this.f31029w;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m31004a() {
        return this.f31028mj;
    }
}
