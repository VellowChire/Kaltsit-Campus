package com.smartdigimkt.p1322f0;

import android.os.SystemClock;
import android.view.Surface;
import com.smartdigimkt.p1286a.AbstractC17458a;
import com.smartdigimkt.p1315e0.AbstractC17745b;
import com.smartdigimkt.p1315e0.AbstractC17758h0;
import com.smartdigimkt.p1315e0.AbstractC17770n0;
import com.smartdigimkt.p1315e0.C17755g;
import com.smartdigimkt.p1315e0.C17763k;
import com.smartdigimkt.p1315e0.C17768m0;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1315e0.InterfaceC17748c0;
import com.smartdigimkt.p1315e0.InterfaceC17757h;
import com.smartdigimkt.p1328g0.InterfaceC17922m;
import com.smartdigimkt.p1334h0.C18002c;
import com.smartdigimkt.p1364m0.C18201c;
import com.smartdigimkt.p1364m0.InterfaceC18205g;
import com.smartdigimkt.p1395r0.C18558m;
import com.smartdigimkt.p1420v0.C19095o;
import com.smartdigimkt.p1420v0.InterfaceC19082b;
import com.smartdigimkt.p1426w0.InterfaceC19166t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.smartdigimkt.f0.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17845c implements InterfaceC17748c0, InterfaceC18205g, InterfaceC17922m, InterfaceC19166t {

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArraySet f66014a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19082b f66015b;

    /* JADX INFO: renamed from: c */
    public final C17768m0 f66016c;

    /* JADX INFO: renamed from: d */
    public final C17843a f66017d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17757h f66018e;

    public C17845c(C17763k c17763k) {
        C19095o c19095o = InterfaceC19082b.f70326a;
        this.f66018e = c17763k;
        this.f66015b = c19095o;
        this.f66014a = new CopyOnWriteArraySet();
        this.f66017d = new C17843a();
        this.f66016c = new C17768m0();
    }

    @Override // com.smartdigimkt.p1364m0.InterfaceC18205g
    /* JADX INFO: renamed from: a */
    public final void mo76678a(C18201c c18201c) {
        m76823f();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: b */
    public final void mo76680b(int i) {
        m76824g();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: c */
    public final void mo76651c() {
        m76823f();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: d */
    public final void mo76685d(C18002c c18002c) {
        m76823f();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: e */
    public final void mo76653e() {
        C17843a c17843a = this.f66017d;
        if (!c17843a.f66006a.isEmpty()) {
            c17843a.f66008c = (C17844b) c17843a.f66006a.get(0);
        }
        m76823f();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m76823f() {
        C17843a c17843a = this.f66017d;
        m76821a((c17843a.f66006a.isEmpty() || c17843a.f66010e.m76713c() || c17843a.f66011f) ? null : (C17844b) c17843a.f66006a.get(0));
    }

    /* JADX INFO: renamed from: g */
    public final void m76824g() {
        m76821a(this.f66017d.f66009d);
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: c */
    public final void mo76684c(C18002c c18002c) {
        m76821a(this.f66017d.f66008c);
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: a */
    public final void mo76679a(String str, long j, long j2) {
        m76824g();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: d */
    public final void mo76652d() {
        m76823f();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: b */
    public final void mo76681b(C17775s c17775s) {
        m76824g();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1328g0.InterfaceC17922m
    /* JADX INFO: renamed from: a */
    public final void mo76674a(int i, long j, long j2) {
        m76824g();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: b */
    public final void mo76683b(String str, long j, long j2) {
        m76824g();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: a */
    public final void mo76677a(C18002c c18002c) {
        m76823f();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m76822b(int i, C18558m c18558m) {
        C17843a c17843a = this.f66017d;
        c17843a.getClass();
        C17844b c17844b = new C17844b(i, c18558m);
        c17843a.f66006a.remove(c17844b);
        if (c17844b.equals(c17843a.f66009d)) {
            c17843a.f66009d = c17843a.f66006a.isEmpty() ? null : (C17844b) c17843a.f66006a.get(0);
        }
        m76820a(i, c18558m);
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            AbstractC17458a.m76463a(it.next());
            throw null;
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: b */
    public final void mo76650b() {
        m76823f();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: b */
    public final void mo76682b(C18002c c18002c) {
        m76821a(this.f66017d.f66008c);
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: a */
    public final void mo76676a(C17775s c17775s) {
        m76824g();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: a */
    public final void mo76672a(int i, int i2, int i3, float f) {
        m76824g();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: a */
    public final void mo76675a(Surface surface) {
        m76824g();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: a */
    public final void mo76649a(AbstractC17770n0 abstractC17770n0) {
        C17843a c17843a = this.f66017d;
        for (int i = 0; i < c17843a.f66006a.size(); i++) {
            ArrayList arrayList = c17843a.f66006a;
            arrayList.set(i, c17843a.m76819a((C17844b) arrayList.get(i), abstractC17770n0));
        }
        C17844b c17844b = c17843a.f66009d;
        if (c17844b != null) {
            c17843a.f66009d = c17843a.m76819a(c17844b, abstractC17770n0);
        }
        c17843a.f66010e = abstractC17770n0;
        if (!c17843a.f66006a.isEmpty()) {
            c17843a.f66008c = (C17844b) c17843a.f66006a.get(0);
        }
        m76823f();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: a */
    public final void mo76656a(int i) {
        m76823f();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: a */
    public final void mo76657a(C17755g c17755g) {
        m76823f();
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17748c0
    /* JADX INFO: renamed from: a */
    public final void mo76648a() {
        C17843a c17843a = this.f66017d;
        if (c17843a.f66011f) {
            c17843a.f66011f = false;
            if (!c17843a.f66006a.isEmpty()) {
                c17843a.f66008c = (C17844b) c17843a.f66006a.get(0);
            }
            m76823f();
            Iterator it = this.f66014a.iterator();
            if (it.hasNext()) {
                throw AbstractC17758h0.m76671a(it);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C17846d m76820a(int i, C18558m c18558m) {
        this.f66018e.getClass();
        ((C19095o) this.f66015b).getClass();
        SystemClock.elapsedRealtime();
        AbstractC17770n0 abstractC17770n0Mo76668e = this.f66018e.mo76668e();
        if (i == this.f66018e.mo76666c()) {
            if (c18558m != null && c18558m.m77545a()) {
                if (this.f66018e.mo76670g() == c18558m.f68500b && this.f66018e.mo76664a() == c18558m.f68501c) {
                    this.f66018e.mo76669f();
                }
            } else {
                this.f66018e.mo76665b();
            }
        } else if (i < abstractC17770n0Mo76668e.mo76706b() && (c18558m == null || !c18558m.m77545a())) {
            long j = abstractC17770n0Mo76668e.mo76705a(i, this.f66016c, 0L).f65741e;
            int i2 = AbstractC17745b.f65652a;
        }
        this.f66018e.mo76667d();
        this.f66018e.mo76665b();
        this.f66018e.mo76669f();
        return new C17846d();
    }

    /* JADX INFO: renamed from: a */
    public final C17846d m76821a(C17844b c17844b) {
        if (c17844b == null) {
            InterfaceC17757h interfaceC17757h = this.f66018e;
            interfaceC17757h.getClass();
            int iMo76666c = interfaceC17757h.mo76666c();
            C17843a c17843a = this.f66017d;
            AbstractC17770n0 abstractC17770n0 = c17843a.f66010e;
            C18558m c18558m = null;
            if (abstractC17770n0 != null) {
                int iMo76702a = abstractC17770n0.mo76702a();
                C18558m c18558m2 = null;
                int i = 0;
                while (true) {
                    if (i >= c17843a.f66006a.size()) {
                        c18558m = c18558m2;
                        break;
                    }
                    C17844b c17844b2 = (C17844b) c17843a.f66006a.get(i);
                    int i2 = c17844b2.f66013b.f68499a;
                    if (i2 < iMo76702a && c17843a.f66010e.mo76704a(i2, c17843a.f66007b, false).f65730b == iMo76666c) {
                        if (c18558m2 != null) {
                            break;
                        }
                        c18558m2 = c17844b2.f66013b;
                    }
                    i++;
                }
            }
            return m76820a(iMo76666c, c18558m);
        }
        return m76820a(c17844b.f66012a, c17844b.f66013b);
    }

    @Override // com.smartdigimkt.p1426w0.InterfaceC19166t
    /* JADX INFO: renamed from: a */
    public final void mo76673a(int i, long j) {
        m76821a(this.f66017d.f66008c);
        Iterator it = this.f66014a.iterator();
        if (it.hasNext()) {
            throw AbstractC17758h0.m76671a(it);
        }
    }
}
