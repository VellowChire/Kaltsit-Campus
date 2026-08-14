package p007cj.mobile;

import android.graphics.Rect;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class _ga implements ViewTreeObserver.OnScrollChangedListener {

    /* JADX INFO: renamed from: _a */
    public long f1091_a = 0;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _gc f1092_b;

    public _ga(_gc _gcVar) {
        this.f1092_b = _gcVar;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        if (System.currentTimeMillis() - this.f1091_a < 200) {
            return;
        }
        this.f1091_a = System.currentTimeMillis();
        Rect rect = new Rect();
        boolean globalVisibleRect = this.f1092_b.getGlobalVisibleRect(rect);
        _gc _gcVar = this.f1092_b;
        if (_gcVar.f1123_u != globalVisibleRect) {
            _gcVar.f1123_u = _gcVar.getGlobalVisibleRect(rect);
            _gc _gcVar2 = this.f1092_b;
            this.f1092_b.m706_a(_gcVar2.f1123_u ? _gcVar2.getWindowVisibility() : 8);
        }
    }
}
