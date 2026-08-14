package com.kwad.sdk.core.view;

import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.sdk.core.view.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15217d {
    private List<InterfaceC15216c> bbT = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j */
    public final void m69459j(View view, boolean z) {
        Iterator<InterfaceC15216c> it = this.bbT.iterator();
        while (it.hasNext()) {
            it.next().mo65373i(view, z);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m69457a(InterfaceC15216c interfaceC15216c) {
        if (m69456c(interfaceC15216c)) {
            return;
        }
        this.bbT.add(interfaceC15216c);
    }

    /* JADX INFO: renamed from: b */
    public final void m69458b(InterfaceC15216c interfaceC15216c) {
        this.bbT.remove(interfaceC15216c);
    }

    /* JADX INFO: renamed from: c */
    private boolean m69456c(InterfaceC15216c interfaceC15216c) {
        if (interfaceC15216c != null) {
            return this.bbT.contains(interfaceC15216c);
        }
        return false;
    }
}
