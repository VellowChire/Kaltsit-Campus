package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _hf implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ MediaPlayer f1318_a;

    public _hf(MediaPlayer mediaPlayer) {
        this.f1318_a = mediaPlayer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f1318_a.release();
        } catch (Throwable unused) {
        }
    }
}
