package p007cj.mobile;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class _gb implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _gc f1093_a;

    public _gb(_do _doVar) {
        this.f1093_a = _doVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2;
        _gc _gcVar = this.f1093_a;
        if (!_gcVar.f1125_w.get() && _gcVar.f1116_n && _il.m795_a(_gcVar.f1107_e)) {
            this.f1093_a.f1125_w.set(true);
            List<View> advertViews = this.f1093_a.getAdvertViews();
            if (advertViews == null || advertViews.isEmpty() || (view2 = advertViews.get(0)) == null || !view2.hasWindowFocus()) {
                return;
            }
            _ox.m1074_a(view2, 4);
        }
    }
}
