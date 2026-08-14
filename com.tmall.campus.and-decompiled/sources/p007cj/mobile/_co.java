package p007cj.mobile;

import android.content.DialogInterface;
import android.view.View;
import p007cj.mobile._cp;

/* JADX INFO: loaded from: classes.dex */
public final class _co implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _cp f629_a;

    public _co(_cp _cpVar) {
        this.f629_a = _cpVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DialogInterface.OnClickListener onClickListener;
        this.f629_a.dismiss();
        _cp.InterfaceC1483_a interfaceC1483_a = this.f629_a.f634_g;
        if (interfaceC1483_a == null || (onClickListener = ((C1446_7) interfaceC1483_a).f211_a) == null) {
            return;
        }
        onClickListener.onClick(null, -1);
    }
}
