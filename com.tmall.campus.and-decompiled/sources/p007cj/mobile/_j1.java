package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _j1 implements MediaPlayer.OnSeekCompleteListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _j2 f1444_a;

    /* JADX INFO: renamed from: cj.mobile._j1$_a */
    public class RunnableC1598_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ MediaPlayer f1445_a;

        public RunnableC1598_a(MediaPlayer mediaPlayer) {
            this.f1445_a = mediaPlayer;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _j1.this.f1444_a.f1447_a.f2852_o.onSeekComplete(this.f1445_a);
        }
    }

    public _j1(_j2 _j2Var) {
        this.f1444_a = _j2Var;
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        this.f1444_a.f1447_a.f2846_i.post(new RunnableC1598_a(mediaPlayer));
    }
}
