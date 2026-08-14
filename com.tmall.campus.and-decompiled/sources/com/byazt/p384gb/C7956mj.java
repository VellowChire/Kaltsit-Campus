package com.byazt.p384gb;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.byazt.gb.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 988, 120})
public class C7956mj {

    /* JADX INFO: renamed from: dt */
    public Handler f34268dt;

    /* JADX INFO: renamed from: t */
    public vf f34269t;

    /* JADX INFO: renamed from: vf */
    public Object f34270vf = new Object();

    /* JADX INFO: renamed from: a */
    public Queue<a> f34267a = new ConcurrentLinkedQueue();

    public C7956mj(String str) {
        this.f34269t = new vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m35429vf() {
        this.f34269t.start();
    }

    /* JADX INFO: renamed from: vf */
    public void m35430vf(Runnable runnable) {
        m35431vf(runnable, 0L);
    }

    /* JADX INFO: renamed from: vf */
    public void m35431vf(Runnable runnable, long j) {
        if (this.f34268dt == null) {
            synchronized (this.f34270vf) {
                try {
                    if (this.f34268dt == null) {
                        this.f34267a.add(new a(runnable, j));
                        return;
                    }
                } finally {
                }
            }
        }
        this.f34268dt.postDelayed(runnable, j);
    }

    /* JADX INFO: renamed from: a */
    public void m35428a() {
        this.f34269t.quit();
    }

    /* JADX INFO: renamed from: com.byazt.gb.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 988, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public class vf extends HandlerThread {
        public vf(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            Looper looper = getLooper();
            synchronized (C7956mj.this.f34270vf) {
                C7956mj.this.f34268dt = new Handler(looper);
            }
            while (!C7956mj.this.f34267a.isEmpty()) {
                a aVar = (a) C7956mj.this.f34267a.poll();
                if (aVar != null) {
                    C7956mj.this.f34268dt.postDelayed(aVar.f34273vf, aVar.f34271a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.gb.mj$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 988, 1158})
    public class a {

        /* JADX INFO: renamed from: a */
        public long f34271a;

        /* JADX INFO: renamed from: vf */
        public Runnable f34273vf;

        public a(Runnable runnable, long j) {
            this.f34273vf = runnable;
            this.f34271a = j;
        }
    }
}
