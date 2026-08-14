package p007cj.mobile;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _mi implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _m7 f1956_a;

    public _mi(_m7 _m7Var) {
        this.f1956_a = _m7Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        _m1.m922_a().m935_e(this.f1956_a._a4);
        _m7 _m7Var = this.f1956_a;
        _m7Var.f1927_x = true;
        _m7Var.m956_e();
    }
}
