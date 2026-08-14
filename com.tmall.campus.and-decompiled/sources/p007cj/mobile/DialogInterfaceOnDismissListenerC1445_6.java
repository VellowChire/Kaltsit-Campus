package p007cj.mobile;

import android.content.DialogInterface;

/* JADX INFO: renamed from: cj.mobile._6 */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnDismissListenerC1445_6 implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ DialogInterface.OnClickListener f210_a;

    public DialogInterfaceOnDismissListenerC1445_6(_cw _cwVar) {
        this.f210_a = _cwVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        C1448_9.f212_a = null;
        DialogInterface.OnClickListener onClickListener = this.f210_a;
        if (onClickListener != null) {
            onClickListener.onClick(null, -2);
        }
    }
}
