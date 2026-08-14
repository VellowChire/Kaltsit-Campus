package com.byazt.p445ir;

import com.byazt.gpz.C8037a;
import com.byazt.p399gv.C8075y;
import com.byazt.p544nj.InterfaceC9143a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.rfk.C9747y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ir.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, 15})
public class C8398t implements InterfaceC9143a {
    @Override // com.byazt.p544nj.InterfaceC9143a
    /* JADX INFO: renamed from: a */
    public void mo33622a(C8037a c8037a, C9747y c9747y) {
    }

    @Override // com.byazt.p544nj.InterfaceC9143a
    /* JADX INFO: renamed from: t */
    public void mo33624t(C8037a c8037a, C9747y c9747y) {
    }

    @Override // com.byazt.p544nj.InterfaceC9143a
    /* JADX INFO: renamed from: vf */
    public void mo33625vf(C8037a c8037a, C9747y c9747y) {
        if (c8037a == null) {
            return;
        }
        final long jM46980vf = c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis();
        final String strM46979vf = c8037a.m46979vf();
        final int i = c8037a.f43823mj;
        final String str = c8037a.f43825y;
        C8075y.m36204vf(new AbstractRunnableC10183mj("tmax_record_on_ad_started") { // from class: com.byazt.ir.t.1
            @Override // java.lang.Runnable
            public void run() {
                C8400w.m38465vf().m38471vf(strM46979vf, i, str, jM46980vf);
            }
        });
    }

    @Override // com.byazt.p544nj.InterfaceC9143a
    /* JADX INFO: renamed from: dt */
    public void mo33623dt(C8037a c8037a, C9747y c9747y) {
        if (c8037a == null) {
            return;
        }
        final String strM46979vf = c8037a.m46979vf();
        if (c8037a.f34743t) {
            final long jM46980vf = c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis();
            C8075y.m36204vf(new AbstractRunnableC10183mj("tmax_record_on_ad_loaded") { // from class: com.byazt.ir.t.2
                @Override // java.lang.Runnable
                public void run() {
                    C8400w.m38465vf().m38472vf(strM46979vf, jM46980vf);
                }
            });
        }
    }
}
