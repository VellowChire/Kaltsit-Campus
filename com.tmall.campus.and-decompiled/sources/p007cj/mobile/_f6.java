package p007cj.mobile;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class _f6 implements _d0 {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _f5 f959_a;

    public _f6(_f5 _f5Var) {
        this.f959_a = _f5Var;
    }

    @Override // p007cj.mobile._d0
    /* JADX INFO: renamed from: _a */
    public final void mo398_a(Exception exc) {
        _f5 _f5Var = this.f959_a;
        InterfaceC1443_4 interfaceC1443_4 = _f5Var.f937_a;
        if (interfaceC1443_4 != null) {
            View view = _f5Var.f942_f;
            _fe _feVar = (_fe) interfaceC1443_4;
            C1522_f c1522_f = _feVar.f984_c.f969_d;
            if (c1522_f != null) {
                c1522_f.f879_K = System.currentTimeMillis();
            }
            view.post(new _fd(_feVar, view));
        }
    }

    @Override // p007cj.mobile._d0
    /* JADX INFO: renamed from: _a */
    public final void mo397_a() {
        try {
            this.f959_a.setVisibility(0);
            _f5 _f5Var = this.f959_a;
            InterfaceC1443_4 interfaceC1443_4 = _f5Var.f937_a;
            if (interfaceC1443_4 != null) {
                View view = _f5Var.f942_f;
                _fe _feVar = (_fe) interfaceC1443_4;
                C1522_f c1522_f = _feVar.f984_c.f969_d;
                if (c1522_f != null) {
                    c1522_f.f879_K = System.currentTimeMillis();
                }
                view.post(new _fd(_feVar, view));
            }
        } catch (Exception e) {
            InterfaceC1443_4 interfaceC1443_42 = this.f959_a.f937_a;
            if (interfaceC1443_42 != null) {
                StringBuilder sbM779_a = _ib.m779_a("渲染失败：");
                sbM779_a.append(e.getMessage());
                ((_fe) interfaceC1443_42).m666_a(sbM779_a.toString());
            }
        }
    }
}
