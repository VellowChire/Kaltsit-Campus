package com.byazt.p477kd;

import com.byazt.p459jg.C8520vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.kd.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 322, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C8593l extends C8591i {

    /* JADX INFO: renamed from: vf */
    public static final int f38112vf = C8591i.m39789vf("IHDR");

    /* JADX INFO: renamed from: a */
    public int f38113a;

    /* JADX INFO: renamed from: t */
    public int f38114t;

    /* JADX INFO: renamed from: y */
    public byte[] f38115y = new byte[5];

    @Override // com.byazt.p477kd.C8591i
    /* JADX INFO: renamed from: vf */
    public void mo39791vf(C8520vf c8520vf) throws IOException {
        this.f38113a = c8520vf.m39035a();
        this.f38114t = c8520vf.m39035a();
        byte[] bArr = this.f38115y;
        c8520vf.mo39032vf(bArr, 0, bArr.length);
    }
}
