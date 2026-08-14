package com.smartdigimkt.p1396r1;

import android.os.SystemClock;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.basead.p1406ui.PlayerView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.o4 */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18689o4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerView f68667a;

    public RunnableC18689o4(PlayerView playerView) {
        this.f68667a = playerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PlayerView playerView;
        HandlerC18665l4 handlerC18665l4;
        while (true) {
            PlayerView playerView2 = this.f68667a;
            if (!playerView2.f69351G) {
                return;
            }
            if (playerView2.f69519l || !playerView2.isPlaying() || (handlerC18665l4 = (playerView = this.f68667a).f69355K) == null) {
                PlayerView playerView3 = this.f68667a;
                if (playerView3.f69369b0 == 0) {
                    playerView3.f69369b0 = SystemClock.elapsedRealtime();
                }
                try {
                    Thread.sleep(10L);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                PlayerView playerView4 = this.f68667a;
                long j = playerView4.f69369b0;
                if (jElapsedRealtime - j > 5000 && j != 0) {
                    if (playerView4.f69522o != null) {
                        C19202e.m78157a().m78162a(new RunnableC18681n4(this));
                    }
                    this.f68667a.m77795a();
                }
            } else {
                playerView.f69369b0 = 0L;
                try {
                    handlerC18665l4.sendEmptyMessage((int) playerView.f69373t.f65696b.mo76669f());
                } catch (Throwable unused) {
                }
                try {
                    Thread.sleep(200L);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }
}
