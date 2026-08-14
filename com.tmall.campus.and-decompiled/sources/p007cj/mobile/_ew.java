package p007cj.mobile;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class _ew implements _nc {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ ImageView f856_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ int f857_b;

    public _ew(ImageView imageView, int i) {
        this.f856_a = imageView;
        this.f857_b = i;
    }

    @Override // p007cj.mobile._nc
    /* JADX INFO: renamed from: _a */
    public final void mo632_a(Object obj) {
        if (obj instanceof Bitmap) {
            this.f856_a.setImageBitmap((Bitmap) obj);
        } else {
            this.f856_a.setImageResource(this.f857_b);
        }
    }
}
