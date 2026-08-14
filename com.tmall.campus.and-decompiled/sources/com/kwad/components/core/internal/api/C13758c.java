package com.kwad.components.core.internal.api;

import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.internal.api.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13758c {

    @NonNull
    private List<InterfaceC13757b> aaZ = new CopyOnWriteArrayList();
    private boolean aba = false;
    private boolean abb = false;

    /* JADX INFO: renamed from: a */
    public final void m63936a(InterfaceC13757b interfaceC13757b) {
        if (interfaceC13757b == null) {
            return;
        }
        this.aaZ.add(interfaceC13757b);
    }

    /* JADX INFO: renamed from: b */
    public final void m63937b(InterfaceC13757b interfaceC13757b) {
        if (interfaceC13757b == null) {
            return;
        }
        this.aaZ.remove(interfaceC13757b);
    }

    /* JADX INFO: renamed from: h */
    public final void m63938h(InterfaceC13756a interfaceC13756a) {
        C14994c.m68247d("KsAdListenerHolder", "notifyAdEnter: " + interfaceC13756a + ", hadNotifiedEnter: " + this.abb);
        if (this.abb) {
            return;
        }
        Iterator<InterfaceC13757b> it = this.aaZ.iterator();
        while (it.hasNext()) {
            it.next().mo60117c(interfaceC13756a);
        }
        this.abb = true;
    }

    /* JADX INFO: renamed from: i */
    public final void m63939i(InterfaceC13756a interfaceC13756a) {
        C14994c.m68247d("KsAdListenerHolder", "notifyAdExit: " + interfaceC13756a + ", hadNotifiedExit: " + this.aba);
        if (this.aba) {
            return;
        }
        Iterator<InterfaceC13757b> it = this.aaZ.iterator();
        while (it.hasNext()) {
            it.next().mo60118d(interfaceC13756a);
        }
        this.aba = true;
    }
}
