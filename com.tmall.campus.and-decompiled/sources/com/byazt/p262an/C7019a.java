package com.byazt.p262an;

import com.byazt.bdp.C7165mj;
import com.byazt.bdp.C7166t;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8263ww;
import com.byazt.p430ib.C8265yz;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p492kw.AbstractC8743mj;
import com.byazt.p492kw.C8741l;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.InterfaceC8734dt;
import com.byazt.p492kw.InterfaceC8739jq;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: renamed from: com.byazt.an.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1710, 63})
public final class C7019a implements InterfaceC8236c {

    /* JADX INFO: renamed from: vf */
    public final boolean f28503vf;

    public C7019a(boolean z) {
        this.f28503vf = z;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c
    /* JADX INFO: renamed from: vf */
    public C8250mg mo26978vf(InterfaceC8236c.vf vfVar) throws IOException {
        C8250mg c8250mgM37510vf;
        C8265yz c8265yz;
        C7025mj c7025mj = (C7025mj) vfVar;
        InterfaceC7026t interfaceC7026tM27008mj = c7025mj.m27008mj();
        C7165mj c7165mjM27013w = c7025mj.m27013w();
        C7166t c7166t = (C7166t) c7025mj.m27007i();
        C8263ww c8263wwMo27012vf = c7025mj.mo27012vf();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c8263wwMo27012vf != null && (c8265yz = c8263wwMo27012vf.f36251w) != null) {
            c8265yz.m37690vf(jCurrentTimeMillis);
        }
        c7025mj.call();
        interfaceC7026tM27008mj.mo27021vf(c8263wwMo27012vf);
        c7025mj.call();
        C8250mg.vf vfVarMo27018vf = null;
        if (C7028w.m27026t(c8263wwMo27012vf.m37656a()) && c8263wwMo27012vf.m37657dt() != null) {
            if ("100-continue".equalsIgnoreCase(c8263wwMo27012vf.m37662vf("Expect"))) {
                interfaceC7026tM27008mj.mo27020vf();
                c7025mj.call();
                vfVarMo27018vf = interfaceC7026tM27008mj.mo27018vf(true);
            }
            if (vfVarMo27018vf == null) {
                c7025mj.call();
                InterfaceC8734dt interfaceC8734dtM40577vf = C8741l.m40577vf(new vf(interfaceC7026tM27008mj.mo27019vf(c8263wwMo27012vf, c8263wwMo27012vf.m37657dt().mo37387a())));
                c8263wwMo27012vf.m37657dt().mo37389vf(interfaceC8734dtM40577vf);
                interfaceC8734dtM40577vf.close();
                c7025mj.call();
            } else if (!c7166t.m29333i()) {
                c7165mjM27013w.m29315dt();
            }
        }
        interfaceC7026tM27008mj.mo27015a();
        if (vfVarMo27018vf == null) {
            c7025mj.call();
            vfVarMo27018vf = interfaceC7026tM27008mj.mo27018vf(false);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C8265yz c8265yz2 = c8263wwMo27012vf.f36251w;
        if (c8265yz2 != null) {
            c8265yz2.m37682a(jCurrentTimeMillis2);
        }
        C8250mg c8250mgM37510vf2 = vfVarMo27018vf.m37507vf(c8263wwMo27012vf).m37502vf(c7165mjM27013w.m29314a().m29332dt()).m37501vf(jCurrentTimeMillis).m37497a(jCurrentTimeMillis2).m37510vf();
        c7025mj.call();
        int iM37488t = c8250mgM37510vf2.m37488t();
        if (this.f28503vf && iM37488t == 101) {
            c8250mgM37510vf = c8250mgM37510vf2.m37481g().m37504vf(C9649t.f43301t).m37510vf();
        } else {
            c8250mgM37510vf = c8250mgM37510vf2.m37481g().m37504vf(interfaceC7026tM27008mj.mo27017vf(c8250mgM37510vf2)).m37510vf();
        }
        if ("close".equalsIgnoreCase(c8250mgM37510vf.m37489vf().m37662vf("Connection")) || "close".equalsIgnoreCase(c8250mgM37510vf.m37490vf("Connection"))) {
            c7165mjM27013w.m29315dt();
        }
        if ((iM37488t != 204 && iM37488t != 205) || c8250mgM37510vf.m37493y().mo27028a() <= 0) {
            return c8250mgM37510vf;
        }
        throw new ProtocolException("HTTP " + iM37488t + " had non-zero Content-Length: " + c8250mgM37510vf.m37493y().mo27028a());
    }

    /* JADX INFO: renamed from: com.byazt.an.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1710, 108})
    public static final class vf extends AbstractC8743mj {

        /* JADX INFO: renamed from: vf */
        public long f28504vf;

        public vf(InterfaceC8739jq interfaceC8739jq) {
            super(interfaceC8739jq);
        }

        @Override // com.byazt.p492kw.AbstractC8743mj, com.byazt.p492kw.InterfaceC8739jq
        /* JADX INFO: renamed from: a_ */
        public void mo26979a_(C8746t c8746t, long j) throws IOException {
            super.mo26979a_(c8746t, j);
            this.f28504vf += j;
        }
    }
}
