package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _h6 implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ha f1306_a;

    /* JADX INFO: renamed from: cj.mobile._h6$_a */
    public class RunnableC1581_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f1307_a;

        public RunnableC1581_a(MediaPlayer mediaPlayer) {
            this.f1307_a = mediaPlayer;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _h6.this.f1306_a.f1312_a.onCompletion(this.f1307_a);
        }
    }

    public _h6(_ha _haVar) {
        this.f1306_a = _haVar;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f1306_a.f1312_a.f2805_h.post(new RunnableC1581_a(mediaPlayer));
    }
}
