package p007cj.mobile;

import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class _m8 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _m7 f1940_a;

    public _m8(_m7 _m7Var) {
        this.f1940_a = _m7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f1940_a.f1886_I;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }
}
