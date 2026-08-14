package com.byazt.p379fx;

import com.byazt.p262an.C7023i;
import com.byazt.p262an.C7028w;
import com.byazt.p262an.C7029y;
import com.byazt.p379fx.C7913t;
import com.byazt.p430ib.AbstractC8243gn;
import com.byazt.p430ib.C8246jq;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8263ww;
import com.byazt.p430ib.EnumC8240e;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p492kw.C8732c;
import com.byazt.p492kw.C8741l;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.InterfaceC8734dt;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p492kw.InterfaceC8739jq;
import com.byazt.p492kw.InterfaceC8747tn;
import com.byazt.p612qq.AbstractC9650vf;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.byazt.fx.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 525, 16})
public final class C7914vf implements InterfaceC8236c {

    /* JADX INFO: renamed from: vf */
    public final InterfaceC7915w f33935vf;

    public C7914vf(InterfaceC7915w interfaceC7915w) {
        this.f33935vf = interfaceC7915w;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c
    /* JADX INFO: renamed from: vf */
    public C8250mg mo26978vf(InterfaceC8236c.vf vfVar) throws IOException {
        InterfaceC7915w interfaceC7915w = this.f33935vf;
        C8250mg c8250mgM35053vf = interfaceC7915w != null ? interfaceC7915w.m35053vf(vfVar.mo27012vf()) : null;
        C7913t c7913tM35045vf = new C7913t.vf(System.currentTimeMillis(), vfVar.mo27012vf(), c8250mgM35053vf).m35045vf();
        C8263ww c8263ww = c7913tM35045vf.f33922vf;
        C8250mg c8250mg = c7913tM35045vf.f33921a;
        if (c8250mgM35053vf != null && c8250mg == null) {
            C9649t.m46157vf(c8250mgM35053vf.m37493y());
        }
        if (c8263ww == null && c8250mg == null) {
            return new C8250mg.vf().m37507vf(vfVar.mo27012vf()).m37503vf(EnumC8240e.HTTP_1_1).m37500vf(504).m37508vf("Unsatisfiable Request (only-if-cached)").m37504vf(C9649t.f43301t).m37501vf(-1L).m37497a(System.currentTimeMillis()).m37510vf();
        }
        if (c8263ww == null) {
            return c8250mg.m37481g().m37498a(m35048vf(c8250mg)).m37510vf();
        }
        try {
            C8250mg c8250mgMo27010vf = vfVar.mo27010vf(c8263ww);
            if (c8250mgMo27010vf == null && c8250mgM35053vf != null) {
            }
            if (c8250mg != null) {
                if (c8250mgMo27010vf.m37488t() == 304) {
                    C8250mg c8250mgM37510vf = c8250mg.m37481g().m37505vf(m35046vf(c8250mg.m37487mj(), c8250mgMo27010vf.m37487mj())).m37501vf(c8250mgMo27010vf.m37484ju()).m37497a(c8250mgMo27010vf.m37482h()).m37498a(m35048vf(c8250mg)).m37506vf(m35048vf(c8250mgMo27010vf)).m37510vf();
                    c8250mgMo27010vf.m37493y().close();
                    this.f33935vf.update(c8250mg, c8250mgM37510vf);
                    return c8250mgM37510vf;
                }
                C9649t.m46157vf(c8250mg.m37493y());
            }
            C8250mg c8250mgM37510vf2 = c8250mgMo27010vf.m37481g().m37498a(m35048vf(c8250mg)).m37506vf(m35048vf(c8250mgMo27010vf)).m37510vf();
            if (this.f33935vf != null) {
                if (C7023i.m26997t(c8250mgM37510vf2) && C7913t.m35039vf(c8250mgM37510vf2, c8263ww)) {
                    return m35047vf(this.f33935vf.m35052vf(c8250mgM37510vf2), c8250mgM37510vf2);
                }
                C7028w.m27027vf(c8263ww.m37656a());
            }
            return c8250mgM37510vf2;
        } finally {
            if (c8250mgM35053vf != null) {
                C9649t.m46157vf(c8250mgM35053vf.m37493y());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static C8250mg m35048vf(C8250mg c8250mg) {
        return (c8250mg == null || c8250mg.m37493y() == null) ? c8250mg : c8250mg.m37481g().m37504vf((AbstractC8243gn) null).m37510vf();
    }

    /* JADX INFO: renamed from: vf */
    private C8250mg m35047vf(final InterfaceC7910a interfaceC7910a, C8250mg c8250mg) throws IOException {
        InterfaceC8739jq interfaceC8739jqM35015vf;
        if (interfaceC7910a == null || (interfaceC8739jqM35015vf = interfaceC7910a.m35015vf()) == null) {
            return c8250mg;
        }
        final InterfaceC8738i interfaceC8738iMo27029t = c8250mg.m37493y().mo27029t();
        final InterfaceC8734dt interfaceC8734dtM40577vf = C8741l.m40577vf(interfaceC8739jqM35015vf);
        return c8250mg.m37481g().m37504vf(new C7029y(c8250mg.m37490vf("Content-Type"), c8250mg.m37493y().mo27028a(), C8741l.m40578vf(new InterfaceC8747tn() { // from class: com.byazt.fx.vf.1

            /* JADX INFO: renamed from: vf */
            public boolean f33940vf;

            @Override // com.byazt.p492kw.InterfaceC8747tn
            /* JADX INFO: renamed from: vf */
            public long mo35050vf(C8746t c8746t, long j) throws IOException {
                try {
                    long jMo35050vf = interfaceC8738iMo27029t.mo35050vf(c8746t, j);
                    if (jMo35050vf == -1) {
                        if (!this.f33940vf) {
                            this.f33940vf = true;
                            interfaceC8734dtM40577vf.close();
                        }
                        return -1L;
                    }
                    c8746t.m40625vf(interfaceC8734dtM40577vf.mo40540t(), c8746t.m40604a() - jMo35050vf, jMo35050vf);
                    interfaceC8734dtM40577vf.mo40537ot();
                    return jMo35050vf;
                } catch (IOException e) {
                    if (!this.f33940vf) {
                        this.f33940vf = true;
                    }
                    throw e;
                }
            }

            @Override // com.byazt.p492kw.InterfaceC8747tn
            /* JADX INFO: renamed from: vf */
            public C8732c mo35051vf() {
                return interfaceC8738iMo27029t.mo35051vf();
            }

            @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (!this.f33940vf && !C9649t.m46159vf(this, 100, TimeUnit.MILLISECONDS)) {
                    this.f33940vf = true;
                }
                interfaceC8738iMo27029t.close();
            }
        }))).m37510vf();
    }

    /* JADX INFO: renamed from: vf */
    private static C8246jq m35046vf(C8246jq c8246jq, C8246jq c8246jq2) {
        C8246jq.vf vfVar = new C8246jq.vf();
        int iM37455vf = c8246jq.m37455vf();
        for (int i = 0; i < iM37455vf; i++) {
            String strM37456vf = c8246jq.m37456vf(i);
            String strM37452a = c8246jq.m37452a(i);
            if ((!"Warning".equalsIgnoreCase(strM37456vf) || !strM37452a.startsWith("1")) && (!m35049vf(strM37456vf) || c8246jq2.m37457vf(strM37456vf) == null)) {
                AbstractC9650vf.f43308vf.mo37561vf(vfVar, strM37456vf, strM37452a);
            }
        }
        int iM37455vf2 = c8246jq2.m37455vf();
        for (int i2 = 0; i2 < iM37455vf2; i2++) {
            String strM37456vf2 = c8246jq2.m37456vf(i2);
            if (!Constants.Protocol.CONTENT_LENGTH.equalsIgnoreCase(strM37456vf2) && m35049vf(strM37456vf2)) {
                AbstractC9650vf.f43308vf.mo37561vf(vfVar, strM37456vf2, c8246jq2.m37452a(i2));
            }
        }
        return vfVar.m37464vf();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m35049vf(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
