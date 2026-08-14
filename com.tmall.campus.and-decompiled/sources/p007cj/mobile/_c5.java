package p007cj.mobile;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class _c5 implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: _a */
    public DialogInterface.OnDismissListener f442_a;

    /* JADX INFO: renamed from: cj.mobile._c5$_a */
    public class ViewTreeObserverOnWindowAttachListenerC1478_a implements ViewTreeObserver.OnWindowAttachListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Dialog f443_a;

        public ViewTreeObserverOnWindowAttachListenerC1478_a(Dialog dialog) {
            this.f443_a = dialog;
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowAttached() {
        }

        @Override // android.view.ViewTreeObserver.OnWindowAttachListener
        public final void onWindowDetached() {
            DialogInterface.OnDismissListener onDismissListener = _c5.this.f442_a;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(this.f443_a);
            }
            _c5.this.f442_a = null;
        }
    }

    public _c5(DialogInterface.OnDismissListener onDismissListener) {
        this.f442_a = onDismissListener;
    }

    /* JADX INFO: renamed from: _a */
    public final void m489_a(Dialog dialog) {
        dialog.getWindow().getDecorView().getViewTreeObserver().addOnWindowAttachListener(new ViewTreeObserverOnWindowAttachListenerC1478_a(dialog));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = this.f442_a;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }
}
