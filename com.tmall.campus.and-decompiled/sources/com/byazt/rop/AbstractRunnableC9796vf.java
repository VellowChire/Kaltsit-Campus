package com.byazt.rop;

import android.os.Handler;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.rop.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FIND_STREAM_INFO_PROBE_SIZE, 16})
public abstract class AbstractRunnableC9796vf implements Runnable {

    /* JADX INFO: renamed from: a */
    public final long f44065a;

    /* JADX INFO: renamed from: t */
    public final long f44066t;

    /* JADX INFO: renamed from: vf */
    public Handler f44067vf;

    public AbstractRunnableC9796vf(Handler handler, long j, long j2) {
        this.f44067vf = handler;
        this.f44065a = j;
        this.f44066t = j2;
    }

    /* JADX INFO: renamed from: vf */
    public void m47234vf() {
        if (m47232a() > 0) {
            this.f44067vf.postDelayed(this, m47232a());
        } else {
            this.f44067vf.post(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m47235vf(long j) {
        if (j > 0) {
            this.f44067vf.postDelayed(this, j);
        } else {
            this.f44067vf.post(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m47232a() {
        return this.f44065a;
    }

    /* JADX INFO: renamed from: t */
    public long m47233t() {
        return this.f44066t;
    }
}
