package p007cj.mobile;

import android.media.MediaPlayer;
import android.widget.ProgressBar;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class _mj implements NiceVideoPlayer.InterfaceC2080_h {

    /* JADX INFO: renamed from: _a */
    public boolean f1957_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _m7 f1958_b;

    public _mj(_m7 _m7Var) {
        this.f1958_b = _m7Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        if (!this.f1957_a) {
            this.f1957_a = true;
            _m1.m922_a().m925_a(this.f1958_b._a4, 10018, "Video play error! what: " + i);
        }
        ProgressBar progressBar = this.f1958_b.f1884_G;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        this.f1958_b.m956_e();
        _m7 _m7Var = this.f1958_b;
        _m7Var.f1927_x = true;
        _m7Var.f1929_z = true;
        _m7Var.m953_b(0);
        return false;
    }

    @Override // p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer.InterfaceC2080_h
    public final void onTimeout() {
        if (!this.f1957_a) {
            this.f1957_a = true;
            _m1.m922_a().m925_a(this.f1958_b._a4, 10016, "Video timeout");
        }
        ProgressBar progressBar = this.f1958_b.f1884_G;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        this.f1958_b.m956_e();
        _m7 _m7Var = this.f1958_b;
        _m7Var.f1927_x = true;
        _m7Var.f1929_z = true;
        _m7Var.m953_b(0);
    }
}
