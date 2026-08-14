package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1315e0.C17776t;
import com.smartdigimkt.p1334h0.C18003d;

/* JADX INFO: renamed from: com.smartdigimkt.r0.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18534a implements InterfaceC18545f0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18545f0 f68374a;

    /* JADX INFO: renamed from: b */
    public boolean f68375b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18536b f68376c;

    public C18534a(C18536b c18536b, InterfaceC18545f0 interfaceC18545f0) {
        this.f68376c = c18536b;
        this.f68374a = interfaceC18545f0;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18545f0
    /* JADX INFO: renamed from: a */
    public final boolean mo77500a() {
        return this.f68376c.f68383d == -9223372036854775807L && this.f68374a.mo77500a();
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18545f0
    /* JADX INFO: renamed from: b */
    public final void mo77501b() {
        this.f68374a.mo77501b();
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18545f0
    /* JADX INFO: renamed from: a */
    public final int mo77499a(C17776t c17776t, C18003d c18003d, boolean z) {
        if (this.f68376c.f68383d != -9223372036854775807L) {
            return -3;
        }
        if (this.f68375b) {
            c18003d.f66567a = 4;
            return -4;
        }
        int iMo77499a = this.f68374a.mo77499a(c17776t, c18003d, z);
        if (iMo77499a == -5) {
            C17775s c17775s = c17776t.f65809a;
            if (c17775s.f65804v != 0 || c17775s.f65805w != 0) {
                this.f68376c.getClass();
                c17776t.f65809a = new C17775s(c17775s.f65783a, c17775s.f65787e, c17775s.f65788f, c17775s.f65785c, c17775s.f65784b, c17775s.f65789g, c17775s.f65793k, c17775s.f65794l, c17775s.f65795m, c17775s.f65796n, c17775s.f65797o, c17775s.f65799q, c17775s.f65798p, c17775s.f65800r, c17775s.f65801s, c17775s.f65802t, c17775s.f65803u, c17775s.f65804v, this.f68376c.f68384e != Long.MIN_VALUE ? 0 : c17775s.f65805w, c17775s.f65806x, c17775s.f65807y, c17775s.f65808z, c17775s.f65792j, c17775s.f65790h, c17775s.f65791i, c17775s.f65786d);
            }
            return -5;
        }
        C18536b c18536b = this.f68376c;
        long j = c18536b.f68384e;
        if (j == Long.MIN_VALUE || ((iMo77499a != -4 || c18003d.f66570d < j) && !(iMo77499a == -3 && c18536b.mo77511d() == Long.MIN_VALUE))) {
            return iMo77499a;
        }
        c18003d.m77008a();
        c18003d.f66567a = 4;
        this.f68375b = true;
        return -4;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18545f0
    /* JADX INFO: renamed from: a */
    public final int mo77498a(long j) {
        if (this.f68376c.f68383d != -9223372036854775807L) {
            return -3;
        }
        return this.f68374a.mo77498a(j);
    }
}
