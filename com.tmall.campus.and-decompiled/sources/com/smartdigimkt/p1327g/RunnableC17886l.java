package com.smartdigimkt.p1327g;

import com.smartdigimkt.p1331g3.C17983g;
import com.smartdigimkt.p1343i3.C18076e;

/* JADX INFO: renamed from: com.smartdigimkt.g.l */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17886l implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f66116a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC17888n f66117b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17889o f66118c;

    public RunnableC17886l(C17889o c17889o, String str, InterfaceC17888n interfaceC17888n) {
        this.f66118c = c17889o;
        this.f66116a = str;
        this.f66117b = interfaceC17888n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17983g c17983g = this.f66118c.f66122b;
        if (c17983g == null) {
            InterfaceC17888n interfaceC17888n = this.f66117b;
            if (interfaceC17888n != null) {
                interfaceC17888n.onCallback(null);
                return;
            }
            return;
        }
        C18076e c18076eM76965a = c17983g.m76965a(this.f66116a);
        InterfaceC17888n interfaceC17888n2 = this.f66117b;
        if (interfaceC17888n2 != null) {
            if (c18076eM76965a != null) {
                interfaceC17888n2.onCallback(C17889o.m76848a(this.f66118c, c18076eM76965a));
            } else {
                interfaceC17888n2.onCallback(null);
            }
        }
    }
}
