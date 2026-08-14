package p007cj.mobile;

import android.view.View;
import p007cj.mobile._ja;

/* JADX INFO: loaded from: classes.dex */
public final class _j9 implements View.OnClickListener {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _ja f1466_a;

    public _j9(_ja _jaVar) {
        this.f1466_a = _jaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        _ja.InterfaceC1602_b interfaceC1602_b;
        int iM1073_a = _ox.m1073_a(view);
        if (iM1073_a == 6 || iM1073_a == 4) {
            _ja.InterfaceC1602_b interfaceC1602_b2 = this.f1466_a.f1481_o;
            if (interfaceC1602_b2 != null) {
                interfaceC1602_b2.mo665_b(view, _ox.m1073_a(view), null);
                return;
            }
            return;
        }
        _ja _jaVar = this.f1466_a;
        if (!_jaVar.f1473_g || (interfaceC1602_b = _jaVar.f1481_o) == null) {
            return;
        }
        interfaceC1602_b.mo665_b(view, 4, null);
    }
}
