package p007cj.mobile;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* JADX INFO: renamed from: cj.mobile._8 */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnKeyListenerC1447_8 implements DialogInterface.OnKeyListener {
    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4 && keyEvent.getRepeatCount() == 0;
    }
}
