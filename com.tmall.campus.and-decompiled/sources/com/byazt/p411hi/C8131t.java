package com.byazt.p411hi;

import android.content.Context;
import android.view.ViewGroup;
import com.byazt.fal.AbstractC7748vf;
import com.byazt.p271az.C7088k;
import com.byazt.p399gv.C8070l;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.sto.C10012vf;

/* JADX INFO: renamed from: com.byazt.hi.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 788, 15})
public class C8131t extends AbstractC7748vf {

    /* JADX INFO: renamed from: fj */
    public boolean f35152fj;

    @Override // com.byazt.fal.AbstractC7748vf
    /* JADX INFO: renamed from: p */
    public int mo34024p() {
        return 5;
    }

    @Override // com.byazt.fal.AbstractC7748vf
    /* JADX INFO: renamed from: p_ */
    public boolean mo34025p_() {
        return false;
    }

    public C8131t(Context context, ViewGroup viewGroup, C7088k c7088k, C10012vf c10012vf) {
        super(context, viewGroup, c7088k, c10012vf);
        this.f35152fj = true;
        mo33214vf(false);
    }

    @Override // com.byazt.fal.AbstractC7748vf
    /* JADX INFO: renamed from: w */
    public void mo34046w(boolean z) {
        super.mo34046w(z);
        if (this.f35152fj) {
            if (!C8070l.m36175vf(this.f32618w) || mo33191i()) {
                mo33998a();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m36564e() {
        m34019m();
    }

    /* JADX INFO: renamed from: mj */
    public void m36565mj(boolean z) {
        this.f35152fj = z;
    }
}
