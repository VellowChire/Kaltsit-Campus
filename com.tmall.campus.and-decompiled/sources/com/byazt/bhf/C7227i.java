package com.byazt.bhf;

import android.os.Looper;
import com.byazt.cxp.C7462i;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8811fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.bhf.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 73})
public class C7227i {
    /* JADX INFO: renamed from: vf */
    public static boolean m29645vf() {
        return (C7462i.m31753vf().m31767l() & 8) == 8;
    }

    /* JADX INFO: renamed from: vf */
    public static void m29644vf(Runnable runnable) {
        if (m29645vf()) {
            if (Looper.myLooper() == C8811fo.m40999t().getLooper()) {
                runnable.run();
                return;
            } else {
                C8811fo.m40999t().post(runnable);
                return;
            }
        }
        C8075y.m36205vf(runnable);
    }

    /* JADX INFO: renamed from: a */
    public static void m29643a(Runnable runnable) {
        if (m29645vf() && Looper.myLooper() != C8811fo.m40999t().getLooper()) {
            C8811fo.m40999t().post(runnable);
        } else {
            runnable.run();
        }
    }
}
