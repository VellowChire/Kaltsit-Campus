package com.byazt.p445ir;

import android.text.TextUtils;
import com.byazt.gpz.C8041t;
import com.byazt.p399gv.C8075y;
import com.byazt.p544nj.InterfaceC9147t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.rfk.C9747y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ir.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, 71})
public class C8396dt implements InterfaceC9147t {
    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: dt */
    public void mo33594dt(C8041t c8041t, C9747y c9747y) {
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: i */
    public void mo33595i(C8041t c8041t, C9747y c9747y) {
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: t */
    public void mo33597t(C8041t c8041t, C9747y c9747y) {
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: vf */
    public void mo33598vf(C8041t c8041t, C9747y c9747y) {
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: w */
    public void mo33599w(C8041t c8041t, C9747y c9747y) {
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: a */
    public void mo33593a(C8041t c8041t, C9747y c9747y) {
        if (c8041t == null || TextUtils.isEmpty(c8041t.f34763vf)) {
            return;
        }
        final String str = c8041t.f34763vf;
        final long jM46980vf = c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis();
        C8075y.m36204vf(new AbstractRunnableC10183mj("tmax_record_on_ad_start") { // from class: com.byazt.ir.dt.1
            @Override // java.lang.Runnable
            public void run() {
                C8400w.m38465vf().m38470t(str, jM46980vf);
            }
        });
    }

    @Override // com.byazt.p544nj.InterfaceC9147t
    /* JADX INFO: renamed from: mj */
    public void mo33596mj(C8041t c8041t, C9747y c9747y) {
        if (c8041t == null || TextUtils.isEmpty(c8041t.f34763vf)) {
            return;
        }
        final String str = c8041t.f34763vf;
        final long jM46980vf = c9747y != null ? c9747y.m46980vf() : System.currentTimeMillis();
        C8075y.m36204vf(new AbstractRunnableC10183mj("tmax_record_on_ad_end") { // from class: com.byazt.ir.dt.2
            @Override // java.lang.Runnable
            public void run() {
                C8400w.m38465vf().m38469dt(str, jM46980vf);
            }
        });
    }
}
