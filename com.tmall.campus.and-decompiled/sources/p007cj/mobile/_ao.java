package p007cj.mobile;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
public class _ao extends Dialog {

    /* JADX INFO: renamed from: _a */
    public Context f282_a;

    /* JADX INFO: renamed from: _b */
    public View f283_b;

    public _ao(Activity activity, int i) {
        super(activity, i);
        m409_a(activity);
    }

    /* JADX INFO: renamed from: _a */
    public final void m409_a(Activity activity) {
        this.f282_a = activity;
        requestWindowFeature(1);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f282_a.getSystemService("input_method");
        if (inputMethodManager != null && getCurrentFocus() != null && getCurrentFocus().getWindowToken() != null) {
            inputMethodManager.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 2);
        }
        super.dismiss();
        View view = this.f283_b;
        if (view != null) {
            view.clearAnimation();
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        super.onBackPressed();
        dismiss();
    }

    @Override // android.app.Dialog
    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        _c5 _c5Var = new _c5(onDismissListener);
        super.setOnDismissListener(_c5Var);
        _c5Var.m489_a(this);
    }

    @Override // android.app.Dialog
    public final void show() {
        Context context = this.f282_a;
        if (context == null) {
            return;
        }
        Activity activity = (Activity) context;
        if (activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        super.show();
    }
}
