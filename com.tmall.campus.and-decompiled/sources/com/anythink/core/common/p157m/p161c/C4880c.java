package com.anythink.core.common.p157m.p161c;

import android.content.Context;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4874f;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p157m.p161c.C4885h;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: renamed from: com.anythink.core.common.m.c.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4880c extends AbstractC4881d {

    /* JADX INFO: renamed from: e */
    private static final int f15008e = 5;

    /* JADX INFO: renamed from: f */
    private static final long f15009f = 3600000;

    /* JADX INFO: renamed from: g */
    private volatile C4885h f15010g;

    public C4880c(Context context) {
        super(context);
    }

    @Override // com.anythink.core.common.p157m.p161c.AbstractC4881d, com.anythink.core.common.p157m.p161c.InterfaceC4886i
    /* JADX INFO: renamed from: a */
    public final C4874f mo11705a(C4872d c4872d) {
        if (!mo11707b(c4872d)) {
            return null;
        }
        if (this.f15010g == null) {
            synchronized (this.f15014d) {
                try {
                    if (this.f15010g == null) {
                        this.f15010g = new C4885h(this.f15012b, this.f15013c, new C4885h.a(3600000L));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f15010g.m11728a(c4872d, super.mo11705a(c4872d));
    }

    @Override // com.anythink.core.common.p157m.p161c.InterfaceC4886i
    /* JADX INFO: renamed from: a */
    public final void mo11706a(C4874f c4874f, C4872d c4872d) {
        if (mo11707b(c4872d) && this.f15010g != null) {
            this.f15010g.m11729a(c4874f, c4872d);
        }
    }

    @Override // com.anythink.core.common.p157m.p161c.AbstractC4881d
    /* JADX INFO: renamed from: b */
    public final boolean mo11707b(C4872d c4872d) {
        Context context = this.f15012b;
        return context != null && c4872d != null && C5202p.m14652a(context) && C4875g.f14989d.equals(c4872d.m11687b());
    }

    @Override // com.anythink.core.common.p157m.p161c.AbstractC4881d
    /* JADX INFO: renamed from: c */
    public final String mo11715c(C4872d c4872d) {
        return this.f15010g != null ? C4885h.m11720a(c4872d) : c4872d.m11687b();
    }
}
