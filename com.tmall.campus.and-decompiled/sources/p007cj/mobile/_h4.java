package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _h4 implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ha f1298_a;

    /* JADX INFO: renamed from: cj.mobile._h4$_a */
    public class RunnableC1579_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f1299_a;

        public RunnableC1579_a(MediaPlayer mediaPlayer) {
            this.f1299_a = mediaPlayer;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _h4.this.f1298_a.f1312_a.onPrepared(this.f1299_a);
        }
    }

    public _h4(_ha _haVar) {
        this.f1298_a = _haVar;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        this.f1298_a.f1312_a.f2805_h.post(new RunnableC1579_a(mediaPlayer));
    }
}
