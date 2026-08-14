package com.byazt.p762xc;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.InterfaceC10649fo;

/* JADX INFO: renamed from: com.byazt.xc.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TypedValues.CycleType.TYPE_WAVE_PHASE, 80})
public class C10660w implements InterfaceC10649fo {

    /* JADX INFO: renamed from: a */
    public AbstractC10659vf f48606a;

    /* JADX INFO: renamed from: t */
    public C10653ju f48607t;

    /* JADX INFO: renamed from: vf */
    public Context f48608vf;

    @Override // com.byazt.p762xc.InterfaceC10649fo
    /* JADX INFO: renamed from: vf */
    public void mo45323vf() {
    }

    public C10660w(Context context, C10653ju c10653ju, AbstractC10659vf abstractC10659vf) {
        this.f48608vf = context;
        this.f48606a = abstractC10659vf;
        this.f48607t = c10653ju;
    }

    @Override // com.byazt.p762xc.InterfaceC10649fo
    /* JADX INFO: renamed from: vf */
    public boolean mo45324vf(final InterfaceC10649fo.vf vfVar) {
        this.f48607t.m52006mj().mo34481g();
        this.f48606a.mo34607vf(new InterfaceC10656mj() { // from class: com.byazt.xc.w.1
            @Override // com.byazt.p762xc.InterfaceC10656mj
            /* JADX INFO: renamed from: vf */
            public void mo30414vf(View view, C10651h c10651h) {
                if (vfVar.mo51954t()) {
                    return;
                }
                InterfaceC10655lg interfaceC10655lgMo51952a = vfVar.mo51952a();
                if (interfaceC10655lgMo51952a != null) {
                    interfaceC10655lgMo51952a.mo34447vf(C10660w.this.f48606a, c10651h);
                }
                vfVar.mo51958vf(true);
            }

            @Override // com.byazt.p762xc.InterfaceC10656mj
            /* JADX INFO: renamed from: vf */
            public void mo30413vf(int i, String str) {
                InterfaceC10655lg interfaceC10655lgMo51952a = vfVar.mo51952a();
                if (interfaceC10655lgMo51952a != null) {
                    interfaceC10655lgMo51952a.mo34431a_(i);
                }
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m52095vf(InterfaceC10658t interfaceC10658t) {
        this.f48606a.mo34608vf(interfaceC10658t);
    }
}
