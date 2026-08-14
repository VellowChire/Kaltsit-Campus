package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1315e0.C17767m;
import com.smartdigimkt.p1315e0.C17772p;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1420v0.AbstractC19088h;
import com.smartdigimkt.p1420v0.C19084d;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.r0.d */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18540d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18550i f68407a;

    public RunnableC18540d(C18550i c18550i) {
        this.f68407a = c18550i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18550i c18550i = this.f68407a;
        if (c18550i.f68451L || c18550i.f68471t || c18550i.f68467p == null || !c18550i.f68470s) {
            return;
        }
        for (C18543e0 c18543e0 : c18550i.f68468q) {
            if (c18543e0.m77531c() == null) {
                return;
            }
        }
        C19084d c19084d = c18550i.f68462k;
        synchronized (c19084d) {
            c19084d.f70330a = false;
        }
        int length = c18550i.f68468q.length;
        C18551i0[] c18551i0Arr = new C18551i0[length];
        c18550i.f68442C = new boolean[length];
        c18550i.f68441B = new boolean[length];
        c18550i.f68443D = new boolean[length];
        c18550i.f68440A = c18550i.f68467p.mo77182b();
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                break;
            }
            C17775s c17775sM77531c = c18550i.f68468q[i].m77531c();
            c18551i0Arr[i] = new C18551i0(c17775sM77531c);
            String str = c17775sM77531c.f65788f;
            if (!"video".equals(AbstractC19088h.m78004b(str)) && !"audio".equals(AbstractC19088h.m78004b(str))) {
                z = false;
            }
            c18550i.f68442C[i] = z;
            c18550i.f68444E = z | c18550i.f68444E;
            i++;
        }
        c18550i.f68477z = new C18555k0(c18551i0Arr);
        if (c18550i.f68454c == -1 && c18550i.f68445F == -1 && c18550i.f68467p.mo77182b() == -9223372036854775807L) {
            c18550i.f68472u = 6;
        }
        c18550i.f68471t = true;
        C18552j c18552j = c18550i.f68456e;
        long j = c18550i.f68440A;
        boolean zMo77181a = c18550i.f68467p.mo77181a();
        if (j == -9223372036854775807L) {
            j = c18552j.f68493m;
        }
        if (c18552j.f68493m != j || c18552j.f68494n != zMo77181a) {
            c18552j.f68493m = j;
            c18552j.f68494n = zMo77181a;
            C18547g0 c18547g0 = new C18547g0(j, zMo77181a, c18552j.f68492l);
            c18552j.f68484d = c18547g0;
            c18552j.f68485e = null;
            Iterator it = c18552j.f68481a.iterator();
            while (it.hasNext()) {
                ((C17772p) ((InterfaceC18559n) it.next())).f65760f.f70360a.obtainMessage(8, new C17767m(c18552j, c18547g0, null)).sendToTarget();
            }
        }
        c18550i.f68466o.mo76734b(c18550i);
    }
}
