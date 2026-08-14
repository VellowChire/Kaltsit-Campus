package com.smartdigimkt.p1330g2;

import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1342i2.InterfaceC18059c;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1396r1.C18702q2;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView;
import com.smartdigimkt.sdk.basead.p1406ui.improveclick.incentivetask.BaseIncentiveTaskView;

/* JADX INFO: renamed from: com.smartdigimkt.g2.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C17963m implements InterfaceC18059c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17964n f66483a;

    public C17963m(C17964n c17964n) {
        this.f66483a = c17964n;
    }

    /* JADX INFO: renamed from: a */
    public final void m76941a() {
        C19221d c19221d;
        C17964n c17964n = this.f66483a;
        C18016a c18016a = c17964n.f66465c;
        AbstractC18074c abstractC18074c = c17964n.f66464b;
        long j = c17964n.f66487l;
        boolean z = c17964n.f66488m;
        long j2 = c17964n.f66486k;
        int i = c17964n.f66490o;
        C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), "66");
        c18240c.f67763a = "1004733";
        c18240c.m77297a(c18016a);
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        if (abstractC18075d != null) {
            c18240c.f67774l = abstractC18075d.f66897i1 == 2 ? "1" : "2";
            c18240c.f67779q = String.valueOf(abstractC18075d.f66900j1);
            c18240c.f67780r = String.valueOf(c18016a.f66605r.f66903k1);
            c18240c.f67782t = String.valueOf(c18016a.f66605r.f66906l1);
            long j3 = c18016a.f66605r.f66940x;
            if (j3 <= 0) {
                j3 = 30000;
            }
            c18240c.f67783u = String.valueOf(j3);
        }
        c18240c.f67775m = String.valueOf(j);
        c18240c.f67776n = String.valueOf(System.currentTimeMillis() - j);
        if (abstractC18074c instanceof C18073b) {
            c18240c.f67777o = ((C18073b) abstractC18074c).f67010o0;
            c18240c.f67778p = abstractC18074c.f66765a;
        }
        c18240c.f67781s = z ? "1" : "2";
        c18240c.f67784v = String.valueOf(j2);
        c18240c.f67785w = String.valueOf(i);
        AbstractC19029h.m77931a(c18240c);
        C17964n c17964n2 = this.f66483a;
        BaseIncentiveTaskView baseIncentiveTaskView = c17964n2.f66485j;
        if (baseIncentiveTaskView != null) {
            AbstractC19107d.m78052a(baseIncentiveTaskView);
            InterfaceC17953e interfaceC17953e = c17964n2.f66470h;
            if ((interfaceC17953e instanceof C18702q2) && (c19221d = ((C18702q2) interfaceC17953e).f68684a.f69050n) != null) {
                c19221d.f70829r = true;
                c19221d.m78205c();
            }
            c17964n2.f66485j.release();
            c17964n2.f66485j = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76942a(long j) {
        InterfaceC17953e interfaceC17953e = this.f66483a.f66470h;
        if (interfaceC17953e instanceof C18702q2) {
            C18702q2 c18702q2 = (C18702q2) interfaceC17953e;
            if (j > 0) {
                FullScreenATView fullScreenATView = c18702q2.f68684a;
                fullScreenATView.f69100S = Math.max(0L, fullScreenATView.f69100S - j);
                FullScreenATView fullScreenATView2 = c18702q2.f68684a;
                if (fullScreenATView2.f69103V) {
                    return;
                }
                String str = FullScreenATView.TAG;
                fullScreenATView2.m77784J();
                FullScreenATView fullScreenATView3 = c18702q2.f68684a;
                if (fullScreenATView3.f69100S <= 0) {
                    fullScreenATView3.mo77767t();
                    return;
                }
                C19221d c19221d = fullScreenATView3.f69050n;
                if (c19221d != null) {
                    long jM78198a = c19221d.m78198a();
                    if (jM78198a > 0) {
                        FullScreenATView fullScreenATView4 = c18702q2.f68684a;
                        if (jM78198a >= fullScreenATView4.f69100S) {
                            fullScreenATView4.mo77767t();
                            return;
                        } else {
                            fullScreenATView4.mo77755b(fullScreenATView4.f69050n.m78198a());
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            c18702q2.f68684a.mo77767t();
            c18702q2.f68684a.mo77757c(1);
        }
    }
}
