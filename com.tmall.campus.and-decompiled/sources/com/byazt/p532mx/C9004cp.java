package com.byazt.p532mx;

import com.byazt.p340e.C7604lg;
import com.byazt.p340e.ServiceConnectionC7599h;
import com.byazt.p532mx.C9018t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p692u.ServiceConnectionC10195w;

/* JADX INFO: renamed from: com.byazt.mx.cp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 193})
public class C9004cp implements C9018t.vf {
    @Override // com.byazt.p532mx.C9018t.vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC9014lg mo42123vf() {
        return new ServiceConnectionC7599h();
    }

    @Override // com.byazt.p532mx.C9018t.vf
    /* JADX INFO: renamed from: a */
    public InterfaceC9012ju mo42121a() {
        return new C7604lg();
    }

    @Override // com.byazt.p532mx.C9018t.vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC9003c mo42122vf(C9018t.vf.InterfaceC26017vf interfaceC26017vf) {
        ServiceConnectionC10195w serviceConnectionC10195w = new ServiceConnectionC10195w();
        serviceConnectionC10195w.m49810vf(interfaceC26017vf);
        return serviceConnectionC10195w;
    }
}
