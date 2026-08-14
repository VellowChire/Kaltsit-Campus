package com.anythink.core.common.p205w.p211b;

import com.anythink.core.common.p205w.p206a.p207a.C5219d;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5221a;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5225e;

/* JADX INFO: renamed from: com.anythink.core.common.w.b.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5233e implements InterfaceC5231c {
    @Override // com.anythink.core.common.p205w.p211b.InterfaceC5231c
    /* JADX INFO: renamed from: a */
    public final void mo14813a(final InterfaceC5229a interfaceC5229a) {
        final C5236h c5236hMo14811a = interfaceC5229a.mo14811a();
        InterfaceC5225e interfaceC5225e = (InterfaceC5225e) C5219d.m14794a(c5236hMo14811a.f17945b, InterfaceC5225e.class);
        if (interfaceC5225e != null) {
            interfaceC5225e.mo14799a(c5236hMo14811a.f17944a, c5236hMo14811a.f17946c, new InterfaceC5221a() { // from class: com.anythink.core.common.w.b.e.1
                @Override // com.anythink.core.common.p205w.p206a.p208b.InterfaceC5221a
                /* JADX INFO: renamed from: a */
                public final void mo14802a() {
                    interfaceC5229a.mo14812a(c5236hMo14811a);
                }
            });
        } else {
            interfaceC5229a.mo14812a(c5236hMo14811a);
        }
    }
}
