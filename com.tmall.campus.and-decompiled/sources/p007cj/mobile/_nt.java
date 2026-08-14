package p007cj.mobile;

import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class _nt implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _nu f2161_a;

    public _nt(_nu _nuVar) {
        this.f2161_a = _nuVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        _nu _nuVar;
        InterfaceC1695_v interfaceC1695_v;
        if (this.f2161_a.f2172_p || (interfaceC1695_v = (_nuVar = this.f2161_a).f279_c) == null) {
            return;
        }
        interfaceC1695_v.mo416_a(_nuVar, PtgErrorCode.SDK_RESOURCE_ERROR, new Exception("开屏模版素材加载失败"));
    }
}
