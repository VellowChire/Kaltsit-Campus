package com.anythink.core.common.p164n.p166b.p167a.p170c;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.anythink.core.common.p164n.p166b.AbstractC5003ae;
import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.C5021m;
import com.anythink.core.common.p164n.p166b.C5032x;
import com.anythink.core.common.p164n.p166b.InterfaceC5022n;
import com.anythink.core.common.p164n.p166b.InterfaceC5031w;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p179c.C5046l;
import com.anythink.core.common.p164n.p179c.C5048n;
import java.util.List;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.c.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4956a implements InterfaceC5031w {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5022n f15679a;

    public C4956a(InterfaceC5022n interfaceC5022n) {
        this.f15679a = interfaceC5022n;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w
    /* JADX INFO: renamed from: a */
    public final C5004af mo11901a(InterfaceC5031w.a aVar) {
        C5002ad c5002adMo12145a = aVar.mo12145a();
        C5002ad.a aVarM12524e = c5002adMo12145a.m12524e();
        AbstractC5003ae abstractC5003aeM12523d = c5002adMo12145a.m12523d();
        if (abstractC5003aeM12523d != null) {
            C5032x c5032xMo12553a = abstractC5003aeM12523d.mo12553a();
            if (c5032xMo12553a != null) {
                aVarM12524e.m12543a("Content-Type", c5032xMo12553a.toString());
            }
            long jMo12555b = abstractC5003aeM12523d.mo12555b();
            if (jMo12555b == -1) {
                aVarM12524e.m12543a("Transfer-Encoding", "chunked");
                aVarM12524e.m12544b(Constants.Protocol.CONTENT_LENGTH);
            } else {
                aVarM12524e.m12543a(Constants.Protocol.CONTENT_LENGTH, Long.toString(jMo12555b));
                aVarM12524e.m12544b("Transfer-Encoding");
            }
        }
        if (c5002adMo12145a.m12519a("Host") == null) {
            aVarM12524e.m12543a("Host", C4955c.m12071a(c5002adMo12145a.m12518a(), false));
        }
        if (c5002adMo12145a.m12519a("Connection") == null) {
            aVarM12524e.m12543a("Connection", "Keep-Alive");
        }
        InterfaceC5022n interfaceC5022n = this.f15679a;
        c5002adMo12145a.m12518a();
        List<C5021m> listMo12745b = interfaceC5022n.mo12745b();
        if (!listMo12745b.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            int size = listMo12745b.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append("; ");
                }
                C5021m c5021m = listMo12745b.get(i);
                sb.append(c5021m.m12732a());
                sb.append(C3734a.f5362h);
                sb.append(c5021m.m12733b());
            }
            aVarM12524e.m12543a("Cookie", sb.toString());
        }
        C5004af c5004afMo12146a = aVar.mo12146a(aVarM12524e.m12545b());
        C4960e.m12126a(this.f15679a, c5002adMo12145a.m12518a(), c5004afMo12146a.m12570f());
        C5004af.a aVarM12585a = c5004afMo12146a.m12572h().m12585a(c5002adMo12145a);
        if ("gzip".equalsIgnoreCase(c5004afMo12146a.m12565a(Constants.Protocol.CONTENT_ENCODING)) && C4960e.m12138d(c5004afMo12146a)) {
            C5046l c5046l = new C5046l(c5004afMo12146a.m12571g().mo12160c());
            aVarM12585a.m12589a(c5004afMo12146a.m12570f().m12821b().m12833b(Constants.Protocol.CONTENT_ENCODING).m12833b(Constants.Protocol.CONTENT_LENGTH).m12832a());
            aVarM12585a.m12587a(new C4963h(c5004afMo12146a.m12565a("Content-Type"), -1L, C5048n.m13228a(c5046l)));
        }
        return aVarM12585a.m12592a();
    }

    /* JADX INFO: renamed from: a */
    private static String m12104a(List<C5021m> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            C5021m c5021m = list.get(i);
            sb.append(c5021m.m12732a());
            sb.append(C3734a.f5362h);
            sb.append(c5021m.m12733b());
        }
        return sb.toString();
    }
}
