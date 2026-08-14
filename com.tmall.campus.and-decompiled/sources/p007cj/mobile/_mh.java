package p007cj.mobile;

import android.app.Activity;
import android.media.MediaPlayer;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import p007cj.mobile._m7;

/* JADX INFO: loaded from: classes.dex */
public final class _mh implements MediaPlayer.OnPreparedListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Activity f1953_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _m7 f1954_b;

    /* JADX INFO: renamed from: cj.mobile._mh$_a */
    public class RunnableC1659_a implements Runnable {
        public RunnableC1659_a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            _m1.m922_a().m937_g(_mh.this.f1954_b._a4);
        }
    }

    public _mh(_m7 _m7Var, Activity activity) {
        this.f1954_b = _m7Var;
        this.f1953_a = activity;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        C1522_f c1522_f;
        _m7 _m7Var = this.f1954_b;
        _m7Var.m955_b(_m7Var.f1923_t == 0);
        ProgressBar progressBar = this.f1954_b.f1884_G;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        this.f1954_b._a5 = mediaPlayer.getDuration();
        _m7 _m7Var2 = this.f1954_b;
        ImageView imageView = _m7Var2.f1886_I;
        if (imageView != null) {
            imageView.postDelayed(new _m8(_m7Var2), 500L);
        }
        _m7 _m7Var3 = this.f1954_b;
        Activity activity = this.f1953_a;
        if (!_m7Var3._aa.get()) {
            _m7Var3._aa.set(true);
            FrameLayout frameLayout = _m7Var3.f1885_H;
            if (frameLayout != null) {
                frameLayout.post(new _ml(_m7Var3, frameLayout, activity));
            }
        }
        _m7 _m7Var4 = this.f1954_b;
        if (_m7Var4._a9 == null && (c1522_f = _m7Var4.f1905_b) != null && c1522_f.f869_A) {
            _m7 _m7Var5 = this.f1954_b;
            _m7Var4._a9 = new _m7.HandlerC1658_i(_m7Var5, _m7Var5._a5);
            this.f1954_b.m951_a(true);
        }
        _fu.f1042_a.post(new RunnableC1659_a());
    }
}
