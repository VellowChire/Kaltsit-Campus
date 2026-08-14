package p007cj.mobile;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class _od implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _oe f2247_a;

    public _od(_oe _oeVar) {
        this.f2247_a = _oeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        _oe _oeVar = this.f2247_a;
        Handler handler = _oeVar.f2248_a;
        if (handler != null) {
            handler.removeCallbacks(_oeVar);
        }
        _oe _oeVar2 = this.f2247_a;
        _cf _cfVar = _oeVar2.f2250_c;
        if (_cfVar != null) {
            _cfVar.f489_a.mo599_a(new _ce(_cfVar, _cfVar, _oeVar2));
        }
    }
}
