package p007cj.mobile;

import android.app.KeyguardManager;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class _br implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f408_a;

    /* JADX INFO: renamed from: _b */
    public final KeyguardManager f409_b;

    public _br(Context context) {
        this.f408_a = context;
        this.f409_b = (KeyguardManager) context.getSystemService("keyguard");
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        if (this.f408_a == null) {
            if (_a4Var != null) {
                _a4Var.mo379_a("");
                return;
            }
            return;
        }
        KeyguardManager keyguardManager = this.f409_b;
        if (keyguardManager == null) {
            _a4Var.mo379_a("");
            return;
        }
        try {
            Object objInvoke = keyguardManager.getClass().getDeclaredMethod("obtainOaid", new Class[0]).invoke(this.f409_b, new Object[0]);
            if (objInvoke == null) {
                _a4Var.mo379_a("");
            } else {
                _a4Var.mo379_a(objInvoke.toString());
            }
        } catch (Exception unused) {
        }
    }
}
