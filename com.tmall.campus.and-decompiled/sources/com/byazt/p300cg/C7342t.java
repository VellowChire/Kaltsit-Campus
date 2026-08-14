package com.byazt.p300cg;

import androidx.annotation.Nullable;
import com.byazt.p291bw.C7303vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.cg.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, 15})
public class C7342t extends C7303vf {

    /* JADX INFO: renamed from: mj */
    public String f31030mj;

    /* JADX INFO: renamed from: w */
    public String f31031w;

    public C7342t(int i, String str, String str2, String str3) {
        super(i, str);
        this.f31031w = str2;
        this.f31030mj = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public String m31007vf() {
        return this.f31031w;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public String m31006a() {
        return this.f31030mj;
    }
}
