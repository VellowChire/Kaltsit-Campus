package com.byazt.p395gq;

import android.content.Context;
import com.byazt.p650sf.C9914vf;
import com.byazt.p650sf.InterfaceC9913t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.gq.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_FIX_STREAM_FIN_AND_RST, 71})
public class C8046dt {
    public static Context getContext() {
        if (C9914vf.m47892vf().m47896t() == null) {
            return null;
        }
        return C9914vf.m47892vf().m47896t().getContext();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m36050vf() {
        InterfaceC9913t interfaceC9913tM47896t = C9914vf.m47892vf().m47896t();
        return interfaceC9913tM47896t != null && interfaceC9913tM47896t.mo44668mj() == 1;
    }

    /* JADX INFO: renamed from: a */
    public static int m36049a() {
        return C9914vf.m47892vf().m47896t().mo44661fo();
    }
}
