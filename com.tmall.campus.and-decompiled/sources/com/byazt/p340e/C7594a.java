package com.byazt.p340e;

import com.byazt.p428i.EnumC8203l;
import com.byazt.p532mx.InterfaceC9015mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.e.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 63})
public class C7594a implements InterfaceC9015mj {
    @Override // com.byazt.p532mx.InterfaceC9015mj
    /* JADX INFO: renamed from: vf */
    public int mo32674vf(int i, EnumC8203l enumC8203l) {
        if (enumC8203l.ordinal() <= EnumC8203l.MODERATE.ordinal()) {
            return 1;
        }
        return enumC8203l == EnumC8203l.GOOD ? i - 1 : i;
    }
}
