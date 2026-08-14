package com.smartdigimkt.p1425w;

import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1419v.AbstractC19070p;

/* JADX INFO: renamed from: com.smartdigimkt.w.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C19144r {

    /* JADX INFO: renamed from: a */
    public final AbstractC18074c f70494a;

    /* JADX INFO: renamed from: b */
    public C17639l f70495b;

    /* JADX INFO: renamed from: c */
    public final boolean f70496c;

    /* JADX INFO: renamed from: d */
    public boolean f70497d = false;

    /* JADX INFO: renamed from: e */
    public boolean f70498e = false;

    public C19144r(AbstractC18074c abstractC18074c, C18016a c18016a) {
        AbstractC18075d abstractC18075d;
        this.f70494a = abstractC18074c;
        this.f70496c = false;
        if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null) {
            return;
        }
        this.f70496c = abstractC18075d.f66840P != 2;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m78084a() {
        AbstractC18075d abstractC18075d;
        if (this.f70495b == null) {
            return;
        }
        if (this.f70496c || !this.f70497d) {
            this.f70497d = true;
            AbstractC18074c abstractC18074c = this.f70494a;
            if (abstractC18074c == null || !(abstractC18074c instanceof AbstractC18079h) || !((AbstractC18079h) abstractC18074c).m77164k() || (abstractC18075d = this.f70494a.f66791w) == null || abstractC18075d.f66815G1 == 2) {
                AbstractC19070p.m77974a(9, this.f70494a, this.f70495b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m78085b() {
        AbstractC18075d abstractC18075d;
        if (this.f70496c || !this.f70498e) {
            this.f70498e = true;
            AbstractC18074c abstractC18074c = this.f70494a;
            if (abstractC18074c == null || !(abstractC18074c instanceof AbstractC18079h) || !((AbstractC18079h) abstractC18074c).m77164k() || (abstractC18075d = this.f70494a.f66791w) == null || abstractC18075d.f66815G1 == 2) {
                AbstractC19070p.m77974a(24, this.f70494a, this.f70495b);
            }
        }
    }
}
