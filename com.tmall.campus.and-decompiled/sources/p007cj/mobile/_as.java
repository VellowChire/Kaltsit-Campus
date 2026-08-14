package p007cj.mobile;

import android.graphics.Bitmap;
import android.widget.ImageView;
import p007cj.mobile.p012fw.component.base.AdvertRatioLayout;

/* JADX INFO: loaded from: classes.dex */
public final class _as implements _fo {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ AdvertRatioLayout f314_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ ImageView f315_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _d0 f316_c;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _aq f317_d;

    public _as(_aq _aqVar, AdvertRatioLayout advertRatioLayout, ImageView imageView, _d0 _d0Var) {
        this.f317_d = _aqVar;
        this.f314_a = advertRatioLayout;
        this.f315_b = imageView;
        this.f316_c = _d0Var;
    }

    @Override // p007cj.mobile._fo
    /* JADX INFO: renamed from: _a */
    public final void mo418_a() {
        _d0 _d0Var = this.f316_c;
        if (_d0Var != null) {
            _d0Var.mo398_a(new Exception("图片加载失败"));
        }
    }

    @Override // p007cj.mobile._fo
    /* JADX INFO: renamed from: _a */
    public final void mo419_a(Bitmap bitmap) {
        if (bitmap != null) {
            _aq _aqVar = this.f317_d;
            _i6 _i6Var = _aqVar.f297_n;
            if (_i6Var != null && _i6Var.f1378_b) {
                _ax.m426_a(_aqVar.getContext(), bitmap, this.f314_a);
            }
            ImageView imageView = this.f315_b;
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            _d0 _d0Var = this.f316_c;
            if (_d0Var != null) {
                _d0Var.mo397_a();
            }
        }
    }
}
