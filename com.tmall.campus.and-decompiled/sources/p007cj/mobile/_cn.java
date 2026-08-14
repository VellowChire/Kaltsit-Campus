package p007cj.mobile;

import android.view.View;
import p007cj.mobile._cp;

/* JADX INFO: loaded from: classes.dex */
public final class _cn implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _cp f628_a;

    public _cn(_cp _cpVar) {
        this.f628_a = _cpVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f628_a.dismiss();
        _cp.InterfaceC1483_a interfaceC1483_a = this.f628_a.f634_g;
    }
}
