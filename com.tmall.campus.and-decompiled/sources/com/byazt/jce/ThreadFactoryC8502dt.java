package com.byazt.jce;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import com.byazt.p691tz.ThreadFactoryC10187y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: com.byazt.jce.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, 71})
public class ThreadFactoryC8502dt implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final int f37456a;

    /* JADX INFO: renamed from: vf */
    public final ThreadFactory f37457vf;

    public ThreadFactoryC8502dt(ThreadFactory threadFactory, int i) {
        if (threadFactory == null) {
            this.f37457vf = new ThreadFactoryC10187y("default");
        } else {
            this.f37457vf = threadFactory;
        }
        this.f37456a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f37457vf.newThread(runnable);
        return m38937a() ? new C8504mj(threadNewThread) : threadNewThread;
    }

    /* JADX INFO: renamed from: vf */
    public final String m38938vf() {
        return this.f37457vf.getClass().getName();
    }

    /* JADX INFO: renamed from: a */
    public boolean m38937a() {
        return C10181g.f45999a.m49682a(this.f37456a);
    }
}
