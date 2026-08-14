package com.anythink.core.p215e;

import com.anythink.core.common.p157m.C4908l;
import com.anythink.core.common.p157m.C4912p;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p157m.p162d.C4895c;

/* JADX INFO: renamed from: com.anythink.core.e.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5261a {

    /* JADX INFO: renamed from: a */
    private final int f18140a;

    public C5261a(C5263b c5263b) {
        this.f18140a = c5263b != null ? c5263b.m15208aB() : 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m15055a(InterfaceC4915s interfaceC4915s) {
        int i = this.f18140a;
        if (i == 1) {
            new C4908l().mo7194a(0, interfaceC4915s);
        } else {
            if (i == 2) {
                new C4895c().m11753a(interfaceC4915s);
                return;
            }
            C4912p c4912p = new C4912p(interfaceC4915s);
            new C4908l().mo7194a(0, (InterfaceC4915s) c4912p);
            new C4895c().m11753a(c4912p);
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m15054a() {
        return this.f18140a;
    }
}
