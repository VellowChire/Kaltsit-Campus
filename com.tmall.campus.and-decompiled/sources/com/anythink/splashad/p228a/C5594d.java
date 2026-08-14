package com.anythink.splashad.p228a;

import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p181p.InterfaceC5069c;

/* JADX INFO: renamed from: com.anythink.splashad.a.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5594d implements InterfaceC5069c {
    @Override // com.anythink.core.common.p181p.InterfaceC5069c
    /* JADX INFO: renamed from: a */
    public final void mo13333a(String str, InterfaceC4551a interfaceC4551a) {
        if (interfaceC4551a == null || !(interfaceC4551a instanceof AbstractC5592b)) {
            return;
        }
        ((AbstractC5592b) interfaceC4551a).setRequestId(str);
    }
}
