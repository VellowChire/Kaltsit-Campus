package p007cj.mobile;

import android.app.Activity;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes.dex */
public final class _m9 implements _lj {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Activity f1941_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _m7 f1942_b;

    public _m9(_m7 _m7Var, Activity activity) {
        this.f1942_b = _m7Var;
        this.f1941_a = activity;
    }

    @Override // p007cj.mobile._lj
    /* JADX INFO: renamed from: _a */
    public final void mo870_a(Bitmap bitmap) {
        if (bitmap == null) {
            this.f1942_b._aa.set(false);
            return;
        }
        C1522_f c1522_f = this.f1942_b.f1905_b;
        if (c1522_f != null) {
            c1522_f.f879_K = System.currentTimeMillis();
        }
        ImageView imageView = this.f1942_b.f1886_I;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
        ProgressBar progressBar = this.f1942_b.f1884_G;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        _m7 _m7Var = this.f1942_b;
        Activity activity = this.f1941_a;
        if (_m7Var._aa.get()) {
            return;
        }
        _m7Var._aa.set(true);
        FrameLayout frameLayout = _m7Var.f1885_H;
        if (frameLayout != null) {
            frameLayout.post(new _ml(_m7Var, frameLayout, activity));
        }
    }
}
