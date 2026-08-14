package com.byazt.p399gv;

import android.os.Looper;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: com.byazt.gv.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C8075y {
    /* JADX INFO: renamed from: vf */
    public static boolean m36208vf() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* JADX INFO: renamed from: vf */
    public static void m36205vf(Runnable runnable) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            C9400jq.m44657w().post(runnable);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m36206vf(Runnable runnable, long j) {
        C9400jq.m44657w().postDelayed(runnable, j);
    }

    /* JADX INFO: renamed from: vf */
    public static void m36204vf(AbstractRunnableC10183mj abstractRunnableC10183mj) {
        ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeFastTask(abstractRunnableC10183mj);
    }

    /* JADX INFO: renamed from: a */
    public static void m36200a(Runnable runnable) {
        ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeNormalTask(runnable);
    }

    /* JADX INFO: renamed from: t */
    public static void m36203t(Runnable runnable) {
        if (C9390c.m44357a().m52240de() || Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            C9400jq.m44657w().post(runnable);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m36201dt(Runnable runnable) {
        if (C9390c.m44357a().m52442zv()) {
            ((InterfaceC9804fj) C9619dt.getService("thread_service")).getCsjMainHandler().post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m36207vf(final Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        if (!m36208vf()) {
            if (runnable != null) {
                runnable.run();
            }
        } else if (scheduledExecutorService != null) {
            scheduledExecutorService.execute(runnable);
        } else {
            ((InterfaceC9804fj) C9619dt.getService("thread_service")).executeFastTask(new Runnable() { // from class: com.byazt.gv.y.1
                @Override // java.lang.Runnable
                public void run() {
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m36202i(Runnable runnable) {
        m36207vf(runnable, (ScheduledExecutorService) null);
    }

    /* JADX INFO: renamed from: a */
    public static Looper m36199a() {
        if (C9390c.m44357a().m52442zv()) {
            return ((InterfaceC9804fj) C9619dt.getService("thread_service")).getCsjMainHandler().getLooper();
        }
        return Looper.getMainLooper();
    }
}
