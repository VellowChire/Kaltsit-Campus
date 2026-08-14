package com.smartdigimkt.p1320e5;

import com.anythink.core.api.ErrorCode;
import com.smartdigimkt.p1306c5.AbstractC17622c;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1311d3.C17722m;
import com.smartdigimkt.p1311d3.RunnableC17721l;
import com.smartdigimkt.p1313d5.C17724a;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.e5.q */
/* JADX INFO: loaded from: classes6.dex */
public final class C17815q extends AbstractC17622c {
    @Override // com.smartdigimkt.p1306c5.AbstractC17622c
    /* JADX INFO: renamed from: b */
    public final boolean mo76590b(C17620a c17620a) {
        if (c17620a.f65327h) {
            c17620a.m76588a(AbstractC17996b.m77003a(ErrorCode.placementIdError, ""));
            return false;
        }
        c17620a.f65327h = true;
        C17722m c17722mM76626b = C17722m.m76626b();
        c17722mM76626b.getClass();
        C19202e.m78157a().m78163a(new RunnableC17721l(c17722mM76626b), 0L, 17);
        c17620a.f65328i = new C17724a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C17724a c17724a = c17620a.f65328i;
        if (c17724a != null) {
            c17724a.f65610a = jCurrentTimeMillis;
        }
        C19229g c19229gM78213f = C19229g.m78213f();
        boolean z = c19229gM78213f.f70870e;
        boolean z2 = c19229gM78213f.f70871f;
        if (z && z2) {
            return true;
        }
        C19202e.m78157a().m78165c(new RunnableC17814p(this, c19229gM78213f, c17620a));
        return false;
    }
}
