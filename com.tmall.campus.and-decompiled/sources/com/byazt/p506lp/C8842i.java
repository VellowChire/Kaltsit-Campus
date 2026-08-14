package com.byazt.p506lp;

import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.InterfaceC7893g;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.lp.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1475, 73})
public class C8842i implements InterfaceC7893g.vf {

    /* JADX INFO: renamed from: vf */
    public InterfaceC8236c.vf f39209vf;

    public C8842i(InterfaceC8236c.vf vfVar) {
        this.f39209vf = vfVar;
    }

    @Override // com.byazt.p378fv.InterfaceC7893g.vf
    /* JADX INFO: renamed from: vf */
    public AbstractC7894h mo34909vf() {
        return new C8847y(this.f39209vf.mo27012vf());
    }

    @Override // com.byazt.p378fv.InterfaceC7893g.vf
    /* JADX INFO: renamed from: vf */
    public AbstractC7901qa mo34910vf(AbstractC7894h abstractC7894h) throws IOException {
        return new C8841g(this.f39209vf.mo27010vf(this.f39209vf.mo27012vf().m37663w().m37674vf(abstractC7894h.mo34911a().m34968vf()).m37675vf()));
    }
}
