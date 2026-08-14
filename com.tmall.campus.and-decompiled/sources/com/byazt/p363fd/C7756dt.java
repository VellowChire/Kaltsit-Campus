package com.byazt.p363fd;

import android.app.Activity;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7117vc;
import com.byazt.p271az.C7127yq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.tpb.AbstractC10133a;
import com.byazt.tpb.AbstractC10135fo;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.byazt.fd.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1723, 71})
public class C7756dt extends AbstractC7758vf {

    /* JADX INFO: renamed from: a */
    public AbstractC7758vf f33144a;

    public C7756dt(Activity activity, C7088k c7088k) {
        super(activity, c7088k);
    }

    @Override // com.byazt.p363fd.AbstractC7758vf, com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public AbstractC10133a.vf mo34072vf(AbstractC10135fo abstractC10135fo) {
        ArrayList<C7117vc> arrayListM29110i = C7127yq.m29110i(this.f45822mj);
        if (arrayListM29110i == null) {
            return new AbstractC10133a.vf(false, 0, "");
        }
        for (C7117vc c7117vc : arrayListM29110i) {
            if (c7117vc.m28910t() == 1) {
                this.f33144a = new C7757t(this.f45824y, this.f45822mj, c7117vc);
            }
            AbstractC7758vf abstractC7758vf = this.f33144a;
            if (abstractC7758vf != null) {
                abstractC7758vf.m49470t(this.f45820l);
                this.f33144a.m49468dt(this.f45825z);
                this.f33144a.m34079vf(this.f33145vf);
                this.f33144a.mo34076a(m49476y());
                this.f33144a.m49475vf(this.f45823qa);
                AbstractC10133a.vf vfVarMo34072vf = this.f33144a.mo34072vf(abstractC10135fo);
                if (vfVarMo34072vf.m49480t()) {
                    return vfVarMo34072vf;
                }
            }
        }
        return new AbstractC10133a.vf(false, 0, "");
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: vf */
    public String mo34073vf() {
        AbstractC7758vf abstractC7758vf = this.f33144a;
        if (abstractC7758vf == null) {
            return null;
        }
        return abstractC7758vf.mo34073vf();
    }

    @Override // com.byazt.tpb.AbstractC10133a
    /* JADX INFO: renamed from: a */
    public void mo34076a(String str) {
        super.mo34076a(str);
        AbstractC7758vf abstractC7758vf = this.f33144a;
        if (abstractC7758vf == null) {
            return;
        }
        abstractC7758vf.mo34076a(str);
    }
}
