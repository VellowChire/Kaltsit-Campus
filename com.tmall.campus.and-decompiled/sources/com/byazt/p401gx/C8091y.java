package com.byazt.p401gx;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.gx.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1318, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8091y {

    /* JADX INFO: renamed from: a */
    public int f34959a;

    /* JADX INFO: renamed from: vf */
    public float f34960vf;

    /* JADX INFO: renamed from: vf */
    public void m36334vf(float f) {
        float f2 = this.f34960vf + f;
        this.f34960vf = f2;
        int i = this.f34959a + 1;
        this.f34959a = i;
        if (i == Integer.MAX_VALUE) {
            this.f34960vf = f2 / 2.0f;
            this.f34959a = i / 2;
        }
    }
}
