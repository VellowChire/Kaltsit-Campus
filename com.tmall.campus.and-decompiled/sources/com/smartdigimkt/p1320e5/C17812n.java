package com.smartdigimkt.p1320e5;

import com.smartdigimkt.p1306c5.AbstractC17622c;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1313d5.C17724a;
import com.smartdigimkt.p1411t3.C18969g;
import com.smartdigimkt.p1430w4.C19185e;

/* JADX INFO: renamed from: com.smartdigimkt.e5.n */
/* JADX INFO: loaded from: classes6.dex */
public final class C17812n extends AbstractC17622c {
    @Override // com.smartdigimkt.p1306c5.AbstractC17622c
    /* JADX INFO: renamed from: b */
    public final boolean mo76590b(C17620a c17620a) {
        C17724a c17724a;
        if (!c17620a.f65330k && (c17724a = c17620a.f65328i) != null) {
            long j = c17724a.f65612c - c17724a.f65610a;
            if (j <= 0) {
                j = 0;
            }
            C19185e c19185e = c17620a.f65331l;
            long j2 = c19185e != null ? c19185e.f70712k : 60000L;
            C17811m c17811m = new C17811m(this, c17620a);
            C18969g.m77886a().f70062a.mo77882a(c17811m, j2 - j);
            c17620a.f65329j = c17811m;
        }
        return true;
    }
}
