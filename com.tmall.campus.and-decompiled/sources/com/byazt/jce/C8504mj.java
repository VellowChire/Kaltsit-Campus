package com.byazt.jce;

import com.byazt.p372fo.RunnableC7862t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.jce.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, 120})
public final class C8504mj extends Thread {

    /* JADX INFO: renamed from: a */
    public volatile boolean f37458a;

    /* JADX INFO: renamed from: t */
    public final Thread f37459t;

    /* JADX INFO: renamed from: vf */
    public volatile Thread f37460vf;

    public C8504mj(Thread thread) {
        this.f37459t = thread;
    }

    @Override // java.lang.Thread
    public void interrupt() {
        if (this.f37460vf != null) {
            this.f37460vf.interrupt();
        }
    }

    @Override // java.lang.Thread
    public boolean isInterrupted() {
        if (this.f37460vf != null) {
            return this.f37460vf.isInterrupted();
        }
        return true;
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        if (this.f37458a) {
            return;
        }
        this.f37458a = true;
        C10181g.f45999a.m49689fo().execute(new RunnableC7862t(new Runnable() { // from class: com.byazt.jce.mj.1
            @Override // java.lang.Runnable
            public void run() {
                if (C10181g.f45999a.m49698lg()) {
                    C8504mj.this.m38941vf();
                } else {
                    C8504mj.this.m38939a();
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38941vf() {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        try {
            InterfaceC8501a interfaceC8501aM49702t = C10181g.f45999a.m49702t();
            String name2 = this.f37459t.getName();
            if (interfaceC8501aM49702t != null) {
                name2 = interfaceC8501aM49702t.mo38936vf(name2);
            }
            threadCurrentThread.setName(name2);
            this.f37460vf = threadCurrentThread;
            threadCurrentThread.setPriority(this.f37459t.getPriority());
            this.f37459t.run();
            threadCurrentThread.setName(name);
        } catch (Throwable th) {
            threadCurrentThread.setName(name);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38939a() {
        Thread threadCurrentThread = Thread.currentThread();
        this.f37460vf = threadCurrentThread;
        threadCurrentThread.setPriority(this.f37459t.getPriority());
        this.f37459t.run();
    }
}
