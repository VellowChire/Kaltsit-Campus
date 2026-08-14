package p007cj.mobile;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class _dn implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _do f734_a;

    public _dn(_do _doVar) {
        this.f734_a = _doVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.f734_a.getParent() != null) {
            if (this.f734_a.getViewTreeObserver().isAlive()) {
                this.f734_a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            _do _doVar = this.f734_a;
            _aq _aqVar = _doVar.f735_J;
            if (_aqVar != null) {
                int width = _doVar.getWidth();
                this.f734_a.getHeight();
                _aqVar.mo399_a(width);
            }
        }
    }
}
