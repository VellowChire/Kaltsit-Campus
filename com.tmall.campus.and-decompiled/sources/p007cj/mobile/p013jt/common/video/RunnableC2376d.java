package p007cj.mobile.p013jt.common.video;

import android.media.MediaPlayer;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.nativead.NativeVideoListener;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.d */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2376d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2390k f3387a;

    public RunnableC2376d(C2390k c2390k) {
        this.f3387a = c2390k;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long currentPosition;
        NativeVideoListener nativeVideoListener;
        C2390k c2390k = this.f3387a;
        C2385h0 c2385h0 = c2390k.f3407a;
        if (c2385h0 != null && c2390k.f3416j) {
            MediaPlayer mediaPlayer = c2385h0.f3398l;
            if (mediaPlayer != null) {
                try {
                    currentPosition = mediaPlayer.getCurrentPosition();
                } catch (Exception e) {
                    C2168a.m1337a("PlayerController", "getCurrentPosition error", e);
                    currentPosition = -1;
                }
                c2390k.f3419m = currentPosition;
                long jM1583c = c2390k.f3407a.m1583c();
                c2390k.f3420n = jM1583c;
                nativeVideoListener = c2390k.f3425s;
                if (nativeVideoListener != null) {
                    nativeVideoListener.onVideoProgressUpdate(c2390k.f3419m, jM1583c);
                }
            } else {
                currentPosition = -1;
                c2390k.f3419m = currentPosition;
                long jM1583c2 = c2390k.f3407a.m1583c();
                c2390k.f3420n = jM1583c2;
                nativeVideoListener = c2390k.f3425s;
                if (nativeVideoListener != null) {
                }
            }
        }
        C2385h0 c2385h02 = this.f3387a.f3407a;
        if (c2385h02 == null || !c2385h02.f3353h) {
            return;
        }
        C2390k c2390k2 = this.f3387a;
        if (c2390k2.f3417k) {
            return;
        }
        c2390k2.f3426t.postDelayed(this, 1000L);
    }
}
