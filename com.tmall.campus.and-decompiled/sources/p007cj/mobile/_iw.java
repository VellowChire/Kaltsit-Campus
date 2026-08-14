package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _iw implements MediaPlayer.OnVideoSizeChangedListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _j2 f1433_a;

    /* JADX INFO: renamed from: cj.mobile._iw$_a */
    public class RunnableC1595_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f1434_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ int f1435_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ int f1436_c;

        public RunnableC1595_a(MediaPlayer mediaPlayer, int i, int i2) {
            this.f1434_a = mediaPlayer;
            this.f1435_b = i;
            this.f1436_c = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _iw.this.f1433_a.f1447_a.onVideoSizeChanged(this.f1434_a, this.f1435_b, this.f1436_c);
        }
    }

    public _iw(_j2 _j2Var) {
        this.f1433_a = _j2Var;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
        this.f1433_a.f1447_a.f2846_i.post(new RunnableC1595_a(mediaPlayer, i, i2));
    }
}
