package p007cj.mobile;

import java.lang.ref.WeakReference;
import p007cj.mobile.adsdk.lib.constants.PtgRewardConstant;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;

/* JADX INFO: loaded from: classes.dex */
public final class _lz implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ WeakReference f1844_a;

    public _lz(WeakReference weakReference) {
        this.f1844_a = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        _m0.f1846_b.set(true);
        _b4 _b4Var = (_b4) this.f1844_a.get();
        if (_b4Var != null) {
            AdErrorImpl adErrorImpl = new AdErrorImpl();
            PtgRewardConstant.ServerErr serverErr = PtgRewardConstant.ServerErr.ERR_TIMEOUT;
            adErrorImpl.f2470_a = serverErr.getCode();
            adErrorImpl.f2471_b = serverErr.getMsg();
            _b4Var.onError(adErrorImpl);
        }
    }
}
