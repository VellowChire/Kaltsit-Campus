package com.byazt.bdp;

import com.byazt.p262an.C7025mj;
import com.byazt.p262an.InterfaceC7026t;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8254p;
import com.byazt.p430ib.C8263ww;
import com.byazt.p430ib.C8265yz;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.bdp.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1030, 16})
public final class C7167vf implements InterfaceC8236c {

    /* JADX INFO: renamed from: vf */
    public final C8254p f29900vf;

    public C7167vf(C8254p c8254p) {
        this.f29900vf = c8254p;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c
    /* JADX INFO: renamed from: vf */
    public C8250mg mo26978vf(InterfaceC8236c.vf vfVar) throws IOException {
        C8265yz c8265yz;
        C7025mj c7025mj = (C7025mj) vfVar;
        C8263ww c8263wwMo27012vf = c7025mj.mo27012vf();
        if (c8263wwMo27012vf != null && (c8265yz = c8263wwMo27012vf.f36251w) != null) {
            c8265yz.m37681a();
        }
        C7165mj c7165mjM27013w = c7025mj.m27013w();
        InterfaceC7026t interfaceC7026tM29319vf = c7165mjM27013w.m29319vf(this.f29900vf, vfVar, !c8263wwMo27012vf.m37656a().equals("GET"));
        C7166t c7166tM29314a = c7165mjM27013w.m29314a();
        C8265yz c8265yz2 = c8263wwMo27012vf.f36251w;
        if (c8265yz2 != null) {
            c8265yz2.m37688t();
        }
        return c7025mj.m27011vf(c8263wwMo27012vf, c7165mjM27013w, interfaceC7026tM29319vf, c7166tM29314a);
    }
}
