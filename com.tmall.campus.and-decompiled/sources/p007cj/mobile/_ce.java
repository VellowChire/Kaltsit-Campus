package p007cj.mobile;

import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _ce implements _hw {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _cf f486_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _hw f487_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ _cf f488_c;

    public _ce(_cf _cfVar, _cf _cfVar2, _hw _hwVar) {
        this.f488_c = _cfVar;
        this.f486_a = _cfVar2;
        this.f487_b = _hwVar;
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _a */
    public final void mo503_a(_cg _cgVar, _ck _ckVar) {
        StringBuilder sbM779_a = _ib.m779_a("policy updated, version: ");
        sbM779_a.append(_ckVar.f603_g);
        Logger.m1202d(sbM779_a.toString());
        synchronized (this.f488_c.f493_e) {
            _cf _cfVar = this.f486_a;
            _cfVar.f491_c = _cgVar;
            _cfVar.f492_d = _ckVar;
        }
        _hw _hwVar = this.f487_b;
        if (_hwVar != null) {
            _hwVar.mo503_a(_cgVar, _ckVar);
        }
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _a */
    public final void mo504_a(String str) {
        Logger.m1202d("onSdkConfigRawData:");
        _hw _hwVar = this.f487_b;
        if (_hwVar != null) {
            _hwVar.mo504_a(str);
        }
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _b */
    public final void mo505_b(String str) {
        Logger.m1202d("OnPolicyRawData:");
        _hw _hwVar = this.f487_b;
        if (_hwVar != null) {
            _hwVar.mo505_b(str);
        }
    }

    @Override // p007cj.mobile._hw
    /* JADX INFO: renamed from: _c */
    public final void mo506_c(String str) {
        Logger.m1202d(String.format("Loader fail: %s", str));
        _hw _hwVar = this.f487_b;
        if (_hwVar != null) {
            _hwVar.mo506_c(str);
        }
    }
}
