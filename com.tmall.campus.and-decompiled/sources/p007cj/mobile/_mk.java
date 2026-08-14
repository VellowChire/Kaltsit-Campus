package p007cj.mobile;

import android.app.Activity;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._m7;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class _mk implements _lj {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Activity f1959_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _m7 f1960_b;

    /* JADX INFO: renamed from: cj.mobile._mk$_a */
    public class RunnableC1660_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ FrameLayout f1961_a;

        public RunnableC1660_a(FrameLayout frameLayout) {
            this.f1961_a = frameLayout;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C1522_f c1522_f = _mk.this.f1960_b.f1905_b;
            if (c1522_f != null) {
                c1522_f.f879_K = System.currentTimeMillis();
            }
            _mt.m976_a(this.f1961_a, _mk.this.f1960_b.f1905_b);
            AtomicBoolean atomicBoolean = _mk.this.f1960_b._a7;
            if (atomicBoolean != null && atomicBoolean.compareAndSet(false, true)) {
                _m1.m922_a().m924_a(_mk.this.f1960_b._a4);
            }
            _m7 _m7Var = _mk.this.f1960_b;
            if (_m7Var._a9 == null) {
                _m7Var._a9 = new _m7.HandlerC1658_i(_mk.this.f1960_b, 10000);
                _mk.this.f1960_b.m951_a(true);
            }
            _m1.m922_a().m937_g(_mk.this.f1960_b._a4);
            _mk _mkVar = _mk.this;
            _ja _jaVar = _mkVar.f1960_b.f1883_F;
            if (_jaVar != null) {
                _jaVar.m808_a(_mkVar.f1959_a);
            }
        }
    }

    public _mk(_m7 _m7Var, Activity activity) {
        this.f1960_b = _m7Var;
        this.f1959_a = activity;
    }

    @Override // p007cj.mobile._lj
    /* JADX INFO: renamed from: _a */
    public final void mo870_a(Bitmap bitmap) {
        ImageView imageView;
        if (bitmap == null) {
            ProgressBar progressBar = this.f1960_b.f1884_G;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            this.f1960_b.m956_e();
            _m1.m922_a().m925_a(this.f1960_b._a4, PtgErrorCode.SDK_RESOURCE_ERROR, "load image error!");
            _m7 _m7Var = this.f1960_b;
            _m7Var.f1929_z = true;
            _m7Var.m953_b(0);
            return;
        }
        _m7 _m7Var2 = this.f1960_b;
        FrameLayout frameLayout = _m7Var2.f1885_H;
        if (frameLayout == null || (imageView = _m7Var2.f1886_I) == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
        ProgressBar progressBar2 = this.f1960_b.f1884_G;
        if (progressBar2 != null) {
            progressBar2.setVisibility(8);
        }
        frameLayout.post(new RunnableC1660_a(frameLayout));
    }
}
