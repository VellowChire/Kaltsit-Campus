package com.byazt.p382g;

import com.byazt.p356et.C7704y;
import com.byazt.p493kx.C8752a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.g.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, 15})
public class C7945t extends C7704y<Long, C8752a> {

    /* JADX INFO: renamed from: com.byazt.g.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS, 77})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C7945t f34075vf = new C7945t();
    }

    /* JADX INFO: renamed from: vf */
    public static C7945t m35284vf() {
        return vf.f34075vf;
    }

    private C7945t() {
        super(16, 16);
    }

    /* JADX INFO: renamed from: vf */
    public void m35286vf(C8752a c8752a) {
        if (c8752a == null) {
            return;
        }
        put(Long.valueOf(c8752a.m40656vf()), c8752a);
    }

    /* JADX INFO: renamed from: vf */
    public C8752a m35285vf(long j, long j2) {
        return get(get(Long.valueOf(j)) != null ? Long.valueOf(j) : Long.valueOf(j2));
    }
}
