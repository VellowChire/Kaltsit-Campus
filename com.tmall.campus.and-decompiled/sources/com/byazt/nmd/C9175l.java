package com.byazt.nmd;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.byazt.nmd.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public final class C9175l {

    /* JADX INFO: renamed from: vf */
    public final CountDownLatch f40736vf = new CountDownLatch(1);

    /* JADX INFO: renamed from: a */
    public long f40734a = -1;

    /* JADX INFO: renamed from: t */
    public long f40735t = -1;

    /* JADX INFO: renamed from: vf */
    public void m43182vf() {
        if (this.f40734a != -1) {
            throw new IllegalStateException();
        }
        this.f40734a = System.nanoTime();
    }

    /* JADX INFO: renamed from: a */
    public void m43180a() {
        if (this.f40735t != -1 || this.f40734a == -1) {
            throw new IllegalStateException();
        }
        this.f40735t = System.nanoTime();
        this.f40736vf.countDown();
    }

    /* JADX INFO: renamed from: t */
    public void m43181t() {
        if (this.f40735t == -1) {
            long j = this.f40734a;
            if (j != -1) {
                this.f40735t = j - 1;
                this.f40736vf.countDown();
                return;
            }
        }
        throw new IllegalStateException();
    }
}
