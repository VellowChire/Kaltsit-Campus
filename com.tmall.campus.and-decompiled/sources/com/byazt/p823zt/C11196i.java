package com.byazt.p823zt;

import com.byazt.p650sf.C9914vf;
import com.byazt.p650sf.InterfaceC9913t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.zt.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, 73})
public class C11196i {
    /* JADX INFO: renamed from: vf */
    public static void m54935vf(AbstractRunnableC10183mj abstractRunnableC10183mj, int i) {
        if (abstractRunnableC10183mj == null) {
            return;
        }
        InterfaceC9913t interfaceC9913tM47896t = C9914vf.m47892vf().m47896t();
        ExecutorService executorServiceMo44663h = interfaceC9913tM47896t != null ? interfaceC9913tM47896t.mo44663h() : null;
        if (executorServiceMo44663h != null) {
            abstractRunnableC10183mj.m49731vf(i);
            executorServiceMo44663h.execute(abstractRunnableC10183mj);
        } else {
            C10182i.m49728vf(abstractRunnableC10183mj, i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m54933a(AbstractRunnableC10183mj abstractRunnableC10183mj, int i) {
        if (abstractRunnableC10183mj == null) {
            return;
        }
        InterfaceC9913t interfaceC9913tM47896t = C9914vf.m47892vf().m47896t();
        ExecutorService executorServiceMo44665ju = interfaceC9913tM47896t != null ? interfaceC9913tM47896t.mo44665ju() : null;
        if (executorServiceMo44665ju != null) {
            abstractRunnableC10183mj.m49731vf(i);
            executorServiceMo44665ju.execute(abstractRunnableC10183mj);
        } else {
            C10182i.m49727vf(abstractRunnableC10183mj);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static ScheduledFuture m54934vf(Runnable runnable, long j, TimeUnit timeUnit) {
        return C10182i.m49721dt().schedule(runnable, j, timeUnit);
    }
}
