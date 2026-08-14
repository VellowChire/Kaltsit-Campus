package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _h5 implements MediaPlayer.OnVideoSizeChangedListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ha f1301_a;

    /* JADX INFO: renamed from: cj.mobile._h5$_a */
    public class RunnableC1580_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f1302_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ int f1303_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ int f1304_c;

        public RunnableC1580_a(MediaPlayer mediaPlayer, int i, int i2) {
            this.f1302_a = mediaPlayer;
            this.f1303_b = i;
            this.f1304_c = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _h5.this.f1301_a.f1312_a.onVideoSizeChanged(this.f1302_a, this.f1303_b, this.f1304_c);
        }
    }

    public _h5(_ha _haVar) {
        this.f1301_a = _haVar;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        this.f1301_a.f1312_a.f2805_h.post(new RunnableC1580_a(mediaPlayer, i, i2));
    }
}
