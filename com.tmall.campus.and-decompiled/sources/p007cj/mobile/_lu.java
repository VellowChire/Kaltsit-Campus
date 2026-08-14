package p007cj.mobile;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class _lu implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _lv f1816_a;

    public _lu(_lv _lvVar) {
        this.f1816_a = _lvVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.f1816_a.f1831_o.get();
        if (view == null) {
            return true;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.f1816_a.m913_a(view.getWidth(), view.getHeight());
        return true;
    }
}
