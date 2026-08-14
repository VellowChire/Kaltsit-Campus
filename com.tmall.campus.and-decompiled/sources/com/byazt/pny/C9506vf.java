package com.byazt.pny;

import com.byazt.cxp.C7462i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.pny.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME, 16})
public class C9506vf extends AbstractC9502a {

    /* JADX INFO: renamed from: vf */
    public static volatile C9506vf f42508vf;

    private C9506vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC9502a m45463vf() {
        if (f42508vf == null) {
            synchronized (AbstractC9502a.class) {
                try {
                    if (f42508vf == null) {
                        f42508vf = new C9506vf();
                    }
                } finally {
                }
            }
        }
        return f42508vf;
    }

    @Override // com.byazt.pny.AbstractC9502a
    /* JADX INFO: renamed from: a */
    public synchronized int mo45445a() {
        int iM31771t = C7462i.m31753vf().m31771t();
        if (C7462i.m31753vf().m31761dt() <= 0.0f) {
            return iM31771t;
        }
        return (int) Math.ceil(r1 * iM31771t);
    }

    @Override // com.byazt.pny.AbstractC9502a
    /* JADX INFO: renamed from: t */
    public synchronized long mo45448t() {
        return C7462i.m31753vf().m31760a();
    }
}
