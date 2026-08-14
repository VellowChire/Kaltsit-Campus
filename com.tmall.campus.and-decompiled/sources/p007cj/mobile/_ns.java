package p007cj.mobile;

import p007cj.mobile._ie;

/* JADX INFO: loaded from: classes.dex */
public final class _ns implements _ie.InterfaceC1590_a {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _np f2160_a;

    public _ns(_np _npVar) {
        this.f2160_a = _npVar;
    }

    @Override // p007cj.mobile._ie.InterfaceC1590_a
    /* JADX INFO: renamed from: _a */
    public final void mo781_a() {
    }

    @Override // p007cj.mobile._ie.InterfaceC1590_a
    /* JADX INFO: renamed from: _b */
    public final void mo782_b() {
        _np _npVar = this.f2160_a;
        C1522_f c1522_f = _npVar.f2140_m;
        if (c1522_f != null) {
            c1522_f.f878_J = true;
        }
        if (_npVar.f2136_i != null && !_npVar.f2146_s) {
            this.f2160_a.f2136_i.onRenderSuccess();
        }
        this.f2160_a.f2146_s = true;
    }
}
