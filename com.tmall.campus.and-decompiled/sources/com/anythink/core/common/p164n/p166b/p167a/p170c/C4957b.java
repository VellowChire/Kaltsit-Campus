package com.anythink.core.common.p164n.p166b.p167a.p170c;

import com.anythink.core.common.p164n.p166b.C5002ad;
import com.anythink.core.common.p164n.p166b.C5004af;
import com.anythink.core.common.p164n.p166b.InterfaceC5031w;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p169b.C4947c;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.c.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4957b implements InterfaceC5031w {

    /* JADX INFO: renamed from: a */
    private final boolean f15680a;

    public C4957b(boolean z) {
        this.f15680a = z;
    }

    @Override // com.anythink.core.common.p164n.p166b.InterfaceC5031w
    /* JADX INFO: renamed from: a */
    public final C5004af mo11901a(InterfaceC5031w.a aVar) throws IOException {
        C5004af c5004afM12592a;
        C4962g c4962g = (C4962g) aVar;
        C4947c c4947cM12157h = c4962g.m12157h();
        C5002ad c5002adMo12145a = c4962g.mo12145a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c4947cM12157h.m11975a(c5002adMo12145a);
        C5004af.a aVarM11972a = null;
        if (C4961f.m12142c(c5002adMo12145a.m12520b()) && c5002adMo12145a.m12523d() != null) {
            if ("100-continue".equalsIgnoreCase(c5002adMo12145a.m12519a("Expect"))) {
                c4947cM12157h.m11978c();
                aVarM11972a = c4947cM12157h.m11972a(true);
            }
            if (aVarM11972a == null) {
                c5002adMo12145a.m12523d();
                InterfaceC5038d interfaceC5038dM13227a = C5048n.m13227a(c4947cM12157h.m11976b(c5002adMo12145a));
                c5002adMo12145a.m12523d().mo12554a(interfaceC5038dM13227a);
                interfaceC5038dM13227a.close();
            } else {
                c4947cM12157h.m11985j();
                if (!c4947cM12157h.m11971a().m12020g()) {
                    c4947cM12157h.m11983h();
                }
            }
        } else {
            c4947cM12157h.m11985j();
        }
        if (c5002adMo12145a.m12523d() != null) {
            c5002adMo12145a.m12523d();
        }
        c4947cM12157h.m11979d();
        if (aVarM11972a == null) {
            aVarM11972a = c4947cM12157h.m11972a(false);
        }
        C5004af c5004afM12592a2 = aVarM11972a.m12585a(c5002adMo12145a).m12588a(c4947cM12157h.m11971a().mo12016c()).m12583a(jCurrentTimeMillis).m12593b(System.currentTimeMillis()).m12592a();
        int iM12567c = c5004afM12592a2.m12567c();
        if (iM12567c == 100) {
            c5004afM12592a2 = c4947cM12157h.m11972a(false).m12585a(c5002adMo12145a).m12588a(c4947cM12157h.m11971a().mo12016c()).m12583a(jCurrentTimeMillis).m12593b(System.currentTimeMillis()).m12592a();
            iM12567c = c5004afM12592a2.m12567c();
        }
        if (this.f15680a && iM12567c == 101) {
            c5004afM12592a = c5004afM12592a2.m12572h().m12587a(C4955c.f15668d).m12592a();
        } else {
            c5004afM12592a = c5004afM12592a2.m12572h().m12587a(c4947cM12157h.m11973a(c5004afM12592a2)).m12592a();
        }
        if ("close".equalsIgnoreCase(c5004afM12592a.m12564a().m12519a("Connection")) || "close".equalsIgnoreCase(c5004afM12592a.m12565a("Connection"))) {
            c4947cM12157h.m11983h();
        }
        if ((iM12567c != 204 && iM12567c != 205) || c5004afM12592a.m12571g().mo12159b() <= 0) {
            return c5004afM12592a;
        }
        throw new ProtocolException("HTTP " + iM12567c + " had non-zero Content-Length: " + c5004afM12592a.m12571g().mo12159b());
    }
}
