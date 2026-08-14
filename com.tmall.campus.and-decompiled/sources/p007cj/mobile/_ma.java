package p007cj.mobile;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final class _ma implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _m7 f1943_a;

    public _ma(_m7 _m7Var) {
        this.f1943_a = _m7Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f1943_a._ad = null;
    }
}
