package com.smartdigimkt.p1443z;

import com.anythink.core.common.res.image.C5098c;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1398r3.AbstractC18803d;
import com.smartdigimkt.p1398r3.C18802c;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import java.io.InputStream;

/* JADX INFO: renamed from: com.smartdigimkt.z.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C19285u extends AbstractC18803d {

    /* JADX INFO: renamed from: d */
    public final boolean f71094d;

    public C19285u(boolean z, AbstractC18074c abstractC18074c, String str) {
        super(str);
        this.f71094d = z;
        abstractC18074c.getClass();
        abstractC18074c.mo76847e();
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final boolean mo76546a(InputStream inputStream) {
        C19050b0 c19050b0M77962a = C19050b0.m77962a();
        String str = this.f68812b;
        c19050b0M77962a.getClass();
        if (str == null || inputStream == null) {
            return false;
        }
        return C18479n.m77464a().m77469a(1, AbstractC19245i.m78314b(str), inputStream);
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76544a(C18802c c18802c) {
        if (this.f71094d) {
            C19202e.m78157a().m78161a(c18802c, 5);
        } else {
            C19202e.m78157a().m78161a(c18802c, 4);
        }
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76543a() {
        C19284t.m78391a().m78392a(100, this.f68812b);
    }

    @Override // com.smartdigimkt.p1398r3.AbstractC18803d
    /* JADX INFO: renamed from: a */
    public final void mo76545a(String str) {
        C19284t.m78391a().m78394a(this.f68812b, new C17633f(C5098c.f16999a, str));
    }
}
