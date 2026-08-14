package p007cj.mobile;

import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._cu;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _cs implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ AtomicBoolean f639_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _cu.InterfaceC1484_a f640_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _cu f641_c;

    public _cs(_cu _cuVar, AtomicBoolean atomicBoolean, _d2 _d2Var) {
        this.f641_c = _cuVar;
        this.f639_a = atomicBoolean;
        this.f640_b = _d2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f639_a.getAndSet(true)) {
            return;
        }
        Logger.m1202d("PTG_QM_TAG timeout");
        _cu.m537_a(this.f641_c, this.f640_b, 0, PtgErrorCode.SDK_REQUEST_OVER_TIME, "Operation timeout");
    }
}
