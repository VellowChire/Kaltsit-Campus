package com.kwad.sdk.p1159l.p1160a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.l.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15385a {
    private final List<InterfaceC15386b> bmG = new ArrayList();

    public final boolean onBackPressed() {
        Iterator<InterfaceC15386b> it = this.bmG.iterator();
        while (it.hasNext()) {
            if (it.next().onBackPressed()) {
                return true;
            }
        }
        return false;
    }

    public final void addBackPressable(InterfaceC15386b interfaceC15386b) {
        if (interfaceC15386b != null) {
            this.bmG.add(interfaceC15386b);
        }
    }

    public final void addBackPressable(InterfaceC15386b interfaceC15386b, int i) {
        if (interfaceC15386b != null) {
            this.bmG.add(i, interfaceC15386b);
        }
    }

    public final void removeBackPressable(InterfaceC15386b interfaceC15386b) {
        if (interfaceC15386b != null) {
            this.bmG.remove(interfaceC15386b);
        }
    }
}
