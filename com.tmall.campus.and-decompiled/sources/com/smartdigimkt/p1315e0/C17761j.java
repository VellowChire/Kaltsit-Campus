package com.smartdigimkt.p1315e0;

import com.smartdigimkt.p1395r0.C18555k0;
import com.smartdigimkt.p1408t0.AbstractC18944j;
import com.smartdigimkt.p1408t0.AbstractC18946l;
import com.smartdigimkt.p1408t0.C18945k;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.smartdigimkt.e0.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C17761j {

    /* JADX INFO: renamed from: a */
    public final C17782z f65685a;

    /* JADX INFO: renamed from: b */
    public final Set f65686b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18946l f65687c;

    /* JADX INFO: renamed from: d */
    public final boolean f65688d;

    /* JADX INFO: renamed from: e */
    public final int f65689e;

    /* JADX INFO: renamed from: f */
    public final boolean f65690f;

    /* JADX INFO: renamed from: g */
    public final boolean f65691g;

    /* JADX INFO: renamed from: h */
    public final boolean f65692h;

    /* JADX INFO: renamed from: i */
    public final boolean f65693i;

    /* JADX INFO: renamed from: j */
    public final boolean f65694j;

    public C17761j(C17782z c17782z, C17782z c17782z2, CopyOnWriteArraySet copyOnWriteArraySet, AbstractC18946l abstractC18946l, boolean z, int i, int i2, boolean z2, boolean z3, boolean z4) {
        this.f65685a = c17782z;
        this.f65686b = copyOnWriteArraySet;
        this.f65687c = abstractC18946l;
        this.f65688d = z;
        this.f65689e = i2;
        this.f65690f = z2;
        this.f65691g = z4 || c17782z2.f65849f != c17782z.f65849f;
        this.f65692h = (c17782z2.f65844a == c17782z.f65844a && c17782z2.f65845b == c17782z.f65845b) ? false : true;
        this.f65693i = c17782z2.f65850g != c17782z.f65850g;
        this.f65694j = c17782z2.f65852i != c17782z.f65852i;
    }

    /* JADX INFO: renamed from: a */
    public final void m76686a() {
        if (this.f65692h || this.f65689e == 0) {
            Iterator it = this.f65686b.iterator();
            while (it.hasNext()) {
                ((InterfaceC17748c0) it.next()).mo76649a(this.f65685a.f65844a);
            }
        }
        if (this.f65688d) {
            Iterator it2 = this.f65686b.iterator();
            while (it2.hasNext()) {
                ((InterfaceC17748c0) it2.next()).mo76653e();
            }
        }
        if (this.f65694j) {
            AbstractC18946l abstractC18946l = this.f65687c;
            Object obj = this.f65685a.f65852i.f69999d;
            ((AbstractC18944j) abstractC18946l).getClass();
            for (InterfaceC17748c0 interfaceC17748c0 : this.f65686b) {
                C17782z c17782z = this.f65685a;
                C18555k0 c18555k0 = c17782z.f65851h;
                C18945k c18945k = c17782z.f65852i.f69998c;
                interfaceC17748c0.mo76652d();
            }
        }
        if (this.f65693i) {
            for (InterfaceC17748c0 interfaceC17748c02 : this.f65686b) {
                boolean z = this.f65685a.f65850g;
                interfaceC17748c02.mo76651c();
            }
        }
        if (this.f65691g) {
            Iterator it3 = this.f65686b.iterator();
            while (it3.hasNext()) {
                ((InterfaceC17748c0) it3.next()).mo76656a(this.f65685a.f65849f);
            }
        }
        if (this.f65690f) {
            Iterator it4 = this.f65686b.iterator();
            while (it4.hasNext()) {
                ((InterfaceC17748c0) it4.next()).mo76648a();
            }
        }
    }
}
