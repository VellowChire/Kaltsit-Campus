package com.byazt.p691tz;

import com.byazt.p403ha.C8099t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.tz.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 263, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class ThreadFactoryC10187y implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final ThreadGroup f46049a;

    /* JADX INFO: renamed from: dt */
    public final AtomicInteger f46050dt;

    /* JADX INFO: renamed from: t */
    public int f46051t;

    /* JADX INFO: renamed from: vf */
    public final String f46052vf;

    public ThreadFactoryC10187y(String str) {
        this(5, str);
    }

    public ThreadFactoryC10187y(int i, String str) {
        this.f46050dt = new AtomicInteger(1);
        this.f46051t = i;
        this.f46049a = new ThreadGroup("csj_g_" + str);
        StringBuilder sb = new StringBuilder("csj_");
        sb.append(C10181g.f45999a.m49713w() ? "p" : "");
        sb.append(str);
        this.f46052vf = sb.toString();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadMo49717vf = mo49717vf(this.f46049a, runnable, this.f46052vf + "_" + this.f46050dt.getAndIncrement());
        if (threadMo49717vf.isDaemon()) {
            threadMo49717vf.setDaemon(false);
        }
        int i = this.f46051t;
        if (i > 10) {
            this.f46051t = 10;
        } else if (i <= 0) {
            this.f46051t = 1;
        }
        threadMo49717vf.setPriority(this.f46051t);
        return threadMo49717vf;
    }

    /* JADX INFO: renamed from: vf */
    public Thread mo49717vf(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new C8099t(threadGroup, runnable, str);
    }
}
