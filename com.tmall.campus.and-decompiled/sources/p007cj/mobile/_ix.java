package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _ix implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _j2 f1438_a;

    /* JADX INFO: renamed from: cj.mobile._ix$_a */
    public class RunnableC1596_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f1439_a;

        public RunnableC1596_a(MediaPlayer mediaPlayer) {
            this.f1439_a = mediaPlayer;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _ix.this.f1438_a.f1447_a.onCompletion(this.f1439_a);
        }
    }

    public _ix(_j2 _j2Var) {
        this.f1438_a = _j2Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        this.f1438_a.f1447_a.f2846_i.post(new RunnableC1596_a(mediaPlayer));
    }
}
