package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _iv implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _j2 f1430_a;

    /* JADX INFO: renamed from: cj.mobile._iv$_a */
    public class RunnableC1594_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f1431_a;

        public RunnableC1594_a(MediaPlayer mediaPlayer) {
            this.f1431_a = mediaPlayer;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _iv.this.f1430_a.f1447_a.onPrepared(this.f1431_a);
        }
    }

    public _iv(_j2 _j2Var) {
        this.f1430_a = _j2Var;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        this.f1430_a.f1447_a.f2846_i.post(new RunnableC1594_a(mediaPlayer));
    }
}
