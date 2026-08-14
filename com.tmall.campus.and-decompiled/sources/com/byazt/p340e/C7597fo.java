package com.byazt.p340e;

import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p532mx.InterfaceC9019tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.e.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 88})
public class C7597fo implements InterfaceC9019tn {
    @Override // com.byazt.p532mx.InterfaceC9019tn
    /* JADX INFO: renamed from: vf */
    public long mo32676vf(int i, int i2) {
        if (i == 1) {
            return C3774b.f5560a;
        }
        if (i == 2) {
            return 15000L;
        }
        if (i == 3) {
            return 30000L;
        }
        return i > 3 ? 300000L : 0L;
    }
}
