package com.anythink.core.p215e;

import com.anythink.core.common.p121h.C4621at;
import com.anythink.core.common.p157m.C4910n;
import com.anythink.core.common.p157m.C4912p;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p157m.p162d.C4896d;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.e.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5269h {

    /* JADX INFO: renamed from: a */
    private final int f18449a;

    /* JADX INFO: renamed from: b */
    private final List<C4621at> f18450b;

    public C5269h(C5263b c5263b, List<C4621at> list) {
        this.f18449a = c5263b != null ? c5263b.m15208aB() : 2;
        this.f18450b = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m15408a(InterfaceC4915s interfaceC4915s) {
        int i = this.f18449a;
        if (i == 1) {
            new C4910n(this.f18450b).mo7194a(0, interfaceC4915s);
        } else {
            if (i == 2) {
                new C4896d(this.f18450b).m11758a(interfaceC4915s);
                return;
            }
            C4912p c4912p = new C4912p(interfaceC4915s);
            new C4910n(this.f18450b).mo7194a(0, (InterfaceC4915s) c4912p);
            new C4896d(this.f18450b).m11758a(c4912p);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m15407a() {
        return this.f18449a;
    }
}
