package p007cj.mobile;

import android.net.Uri;
import android.view.Surface;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _hc implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ NiceVideoPlayer f1314_a;

    /* JADX INFO: renamed from: cj.mobile._hc$_a */
    public class RunnableC1582_a implements Runnable {
        public RunnableC1582_a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            _hc.this.f1314_a.f2799_b.setKeepScreenOn(true);
        }
    }

    public _hc(NiceVideoPlayer niceVideoPlayer) {
        this.f1314_a = niceVideoPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NiceVideoPlayer niceVideoPlayer = this.f1314_a;
        if (niceVideoPlayer.f2801_d == null || niceVideoPlayer.f2800_c == null) {
            return;
        }
        try {
            niceVideoPlayer.f2805_h.post(new RunnableC1582_a());
            NiceVideoPlayer niceVideoPlayer2 = this.f1314_a;
            niceVideoPlayer2.f2801_d.setDataSource(niceVideoPlayer2.getContext().getApplicationContext(), Uri.parse(this.f1314_a.f2808_k), this.f1314_a.f2809_l);
            Surface surface = this.f1314_a.f2802_e;
            if (surface != null) {
                surface.release();
            }
            this.f1314_a.f2802_e = new Surface(this.f1314_a.f2800_c);
            NiceVideoPlayer niceVideoPlayer3 = this.f1314_a;
            niceVideoPlayer3.f2801_d.setSurface(niceVideoPlayer3.f2802_e);
            this.f1314_a.f2801_d.prepareAsync();
            NiceVideoPlayer niceVideoPlayer4 = this.f1314_a;
            niceVideoPlayer4.f2806_i = 1;
            niceVideoPlayer4.m1257_a(1);
            NiceVideoPlayer niceVideoPlayer5 = this.f1314_a;
            niceVideoPlayer5.f2814_q.postDelayed(niceVideoPlayer5.f2815_r, 5000L);
            this.f1314_a.hasWindowFocus();
        } catch (Exception unused) {
            this.f1314_a.getClass();
        }
    }
}
