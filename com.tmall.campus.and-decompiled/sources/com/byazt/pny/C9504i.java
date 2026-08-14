package com.byazt.pny;

import com.byazt.cxp.C7462i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.pny.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME, 73})
public class C9504i extends AbstractC9502a {

    /* JADX INFO: renamed from: vf */
    public static volatile C9504i f42507vf;

    private C9504i() {
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC9502a m45456vf() {
        if (f42507vf == null) {
            synchronized (AbstractC9502a.class) {
                try {
                    if (f42507vf == null) {
                        f42507vf = new C9504i();
                    }
                } finally {
                }
            }
        }
        return f42507vf;
    }

    @Override // com.byazt.pny.AbstractC9502a
    /* JADX INFO: renamed from: a */
    public int mo45445a() {
        return C7462i.m31753vf().m31771t();
    }

    @Override // com.byazt.pny.AbstractC9502a
    /* JADX INFO: renamed from: t */
    public long mo45448t() {
        return C7462i.m31753vf().m31760a();
    }
}
