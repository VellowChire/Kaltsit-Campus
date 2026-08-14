package com.smartdigimkt.p1405s4;

import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.s4.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18872c extends AbstractC18884l {
    public C18872c(int i, int i2, Object obj, int i3, boolean z) {
        super(i, i2, obj, i3, z);
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final byte mo77659a() {
        return (byte) 7;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractC18874d
    /* JADX INFO: renamed from: a */
    public final boolean mo77660a(AbstractC18874d abstractC18874d) {
        if (abstractC18874d.mo77659a() != 7) {
            return false;
        }
        Object obj = ((C18872c) abstractC18874d).f68931b;
        Object obj2 = this.f68931b;
        if (obj2 == obj) {
            return true;
        }
        if (obj2 != null && obj != null) {
            if (obj2 instanceof String) {
                return obj2.equals(obj);
            }
            if ((obj2 instanceof byte[]) && (obj instanceof byte[])) {
                return Arrays.equals((byte[]) obj2, (byte[]) obj);
            }
        }
        return false;
    }
}
