package com.byazt.p262an;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.byazt.p430ib.AbstractC8259td;
import com.byazt.p430ib.C8248l;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8253ot;
import com.byazt.p430ib.C8263ww;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p430ib.InterfaceC8247ju;
import com.byazt.p492kw.C8735fo;
import com.byazt.p492kw.C8741l;
import com.byazt.p612qq.C9648dt;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.IOException;
import java.util.List;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.byazt.an.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1710, 16})
public final class C7027vf implements InterfaceC8236c {

    /* JADX INFO: renamed from: vf */
    public final InterfaceC8247ju f28526vf;

    public C7027vf(InterfaceC8247ju interfaceC8247ju) {
        this.f28526vf = interfaceC8247ju;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c
    /* JADX INFO: renamed from: vf */
    public C8250mg mo26978vf(InterfaceC8236c.vf vfVar) throws IOException {
        C8263ww c8263wwMo27012vf = vfVar.mo27012vf();
        C8263ww.vf vfVarM37663w = c8263wwMo27012vf.m37663w();
        AbstractC8259td abstractC8259tdM37657dt = c8263wwMo27012vf.m37657dt();
        if (abstractC8259tdM37657dt != null) {
            C8253ot c8253otMo37388vf = abstractC8259tdM37657dt.mo37388vf();
            if (c8253otMo37388vf != null) {
                vfVarM37663w.m37673vf("Content-Type", c8253otMo37388vf.toString());
            }
            long jMo37387a = abstractC8259tdM37657dt.mo37387a();
            if (jMo37387a == -1) {
                vfVarM37663w.m37673vf("Transfer-Encoding", "chunked");
                vfVarM37663w.m37665a(Constants.Protocol.CONTENT_LENGTH);
            } else {
                vfVarM37663w.m37673vf(Constants.Protocol.CONTENT_LENGTH, Long.toString(jMo37387a));
                vfVarM37663w.m37665a("Transfer-Encoding");
            }
        }
        boolean z = false;
        if (c8263wwMo27012vf.m37662vf("Host") == null) {
            vfVarM37663w.m37673vf("Host", C9649t.m46148vf(c8263wwMo27012vf.m37661vf(), false));
        }
        if (c8263wwMo27012vf.m37662vf("Connection") == null) {
            vfVarM37663w.m37673vf("Connection", "Keep-Alive");
        }
        if (c8263wwMo27012vf.m37662vf("Accept-Encoding") == null && c8263wwMo27012vf.m37662vf("Range") == null) {
            vfVarM37663w.m37673vf("Accept-Encoding", "gzip");
            z = true;
        }
        List<C8248l> listMo37465vf = this.f28526vf.mo37465vf(c8263wwMo27012vf.m37661vf());
        if (!listMo37465vf.isEmpty()) {
            vfVarM37663w.m37673vf("Cookie", m27022vf(listMo37465vf));
        }
        if (c8263wwMo27012vf.m37662vf(RequestParamsUtils.USER_AGENT_KEY) == null) {
            vfVarM37663w.m37673vf(RequestParamsUtils.USER_AGENT_KEY, C9648dt.m46133vf());
        }
        C8250mg c8250mgMo27010vf = vfVar.mo27010vf(vfVarM37663w.m37675vf());
        C7023i.m27004vf(this.f28526vf, c8263wwMo27012vf.m37661vf(), c8250mgMo27010vf.m37487mj());
        C8250mg.vf vfVarM37507vf = c8250mgMo27010vf.m37481g().m37507vf(c8263wwMo27012vf);
        if (z && "gzip".equalsIgnoreCase(c8250mgMo27010vf.m37490vf(Constants.Protocol.CONTENT_ENCODING)) && C7023i.m26997t(c8250mgMo27010vf)) {
            C8735fo c8735fo = new C8735fo(c8250mgMo27010vf.m37493y().mo27029t());
            vfVarM37507vf.m37505vf(c8250mgMo27010vf.m37487mj().m37451a().m37459a(Constants.Protocol.CONTENT_ENCODING).m37459a(Constants.Protocol.CONTENT_LENGTH).m37464vf());
            vfVarM37507vf.m37504vf(new C7029y(c8250mgMo27010vf.m37490vf("Content-Type"), -1L, C8741l.m40578vf(c8735fo)));
        }
        return vfVarM37507vf.m37510vf();
    }

    /* JADX INFO: renamed from: vf */
    private String m27022vf(List<C8248l> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            C8248l c8248l = list.get(i);
            sb.append(c8248l.m37475vf());
            sb.append(C3734a.f5362h);
            sb.append(c8248l.m37474a());
        }
        return sb.toString();
    }
}
