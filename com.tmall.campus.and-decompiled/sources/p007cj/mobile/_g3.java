package p007cj.mobile;

import p007cj.mobile._g4;
import p007cj.mobile.adsdk.lib.PtgAdSdk;

/* JADX INFO: loaded from: classes.dex */
public final class _g3 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _g4 f1051_a;

    public _g3(_g4 _g4Var) {
        this.f1051_a = _g4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1051_a.f1058_f = true;
        C1538_g appLifecycleListener = PtgAdSdk.getAppLifecycleListener();
        _g4 _g4Var = _g4.C1540_b.f1060_a;
        if (_g4Var != null) {
            appLifecycleListener.f1044_a.add(_g4Var);
        } else {
            appLifecycleListener.getClass();
        }
        this.f1051_a.m702_c();
    }
}
