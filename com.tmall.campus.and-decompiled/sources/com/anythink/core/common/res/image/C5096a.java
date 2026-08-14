package com.anythink.core.common.res.image;

import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.C5094d;
import com.anythink.core.common.res.C5095e;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.res.image.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5096a extends AbstractC5097b {

    /* JADX INFO: renamed from: a */
    C5095e f16988a;

    /* JADX INFO: renamed from: b */
    a f16989b;

    /* JADX INFO: renamed from: com.anythink.core.common.res.image.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo13518a(C5095e c5095e);

        /* JADX INFO: renamed from: a */
        void mo13519a(C5095e c5095e, String str);
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final Map<String, String> mo7220a() {
        return null;
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: b */
    public final void mo7225b() {
    }

    public C5096a(C5095e c5095e) {
        super(c5095e.f16987h);
        this.f16988a = c5095e;
    }

    /* JADX INFO: renamed from: a */
    public final void m13584a(a aVar) {
        this.f16989b = aVar;
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final boolean mo7224a(InputStream inputStream) {
        C5094d c5094dM13569a = C5094d.m13569a(C4569s.m8182b().m8317g());
        C5095e c5095e = this.f16988a;
        return c5094dM13569a.m13582a(c5095e.f16986g, C5200n.m14597a(c5095e.f16987h), inputStream);
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final void mo7222a(AbstractRunnableC5187f abstractRunnableC5187f) {
        C5185d.m14395a().m14403a(abstractRunnableC5187f, 4);
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: c */
    public final void mo7226c() {
        a aVar = this.f16989b;
        if (aVar != null) {
            aVar.mo13518a(this.f16988a);
        }
    }

    @Override // com.anythink.core.common.res.image.AbstractC5097b
    /* JADX INFO: renamed from: a */
    public final void mo7223a(String str) {
        a aVar = this.f16989b;
        if (aVar != null) {
            aVar.mo13519a(this.f16988a, str);
        }
    }
}
