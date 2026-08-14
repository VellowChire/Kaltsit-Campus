package com.smartdigimkt.p1405s4;

import java.util.Objects;

/* JADX INFO: renamed from: com.smartdigimkt.s4.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C18883k extends AbstractC18884l {
    public C18883k(int i, int i2, String str, int i3, boolean z) {
        super(i, i2, str, i3, z);
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final byte mo77659a() {
        return (byte) 6;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final boolean mo77660a(AbstractC18874d abstractC18874d) {
        if (abstractC18874d.mo77659a() == 6) {
            C18883k c18883k = (C18883k) abstractC18874d;
            if (c18883k.f68934e == this.f68934e && Objects.equals(c18883k.f68931b, this.f68931b)) {
                return true;
            }
        }
        return false;
    }
}
