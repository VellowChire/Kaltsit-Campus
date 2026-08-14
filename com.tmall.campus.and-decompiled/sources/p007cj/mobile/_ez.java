package p007cj.mobile;

import p007cj.mobile._ie;

/* JADX INFO: loaded from: classes.dex */
public final class _ez implements _nc {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _bb f868_a;

    public _ez(_id _idVar) {
        this.f868_a = _idVar;
    }

    @Override // p007cj.mobile._nc
    /* JADX INFO: renamed from: _a */
    public final void mo632_a(Object obj) {
        _bb _bbVar = this.f868_a;
        if (_bbVar != null) {
            _id _idVar = (_id) _bbVar;
            if (obj != null) {
                _ie.InterfaceC1590_a interfaceC1590_a = _idVar.f1390_a;
                if (interfaceC1590_a != null) {
                    interfaceC1590_a.mo782_b();
                    return;
                }
                return;
            }
            _ie.InterfaceC1590_a interfaceC1590_a2 = _idVar.f1390_a;
            if (interfaceC1590_a2 != null) {
                interfaceC1590_a2.mo781_a();
            }
        }
    }
}
