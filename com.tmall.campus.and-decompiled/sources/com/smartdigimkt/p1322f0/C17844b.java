package com.smartdigimkt.p1322f0;

import com.smartdigimkt.p1395r0.C18558m;

/* JADX INFO: renamed from: com.smartdigimkt.f0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17844b {

    /* JADX INFO: renamed from: a */
    public final int f66012a;

    /* JADX INFO: renamed from: b */
    public final C18558m f66013b;

    public C17844b(int i, C18558m c18558m) {
        this.f66012a = i;
        this.f66013b = c18558m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C17844b.class != obj.getClass()) {
            return false;
        }
        C17844b c17844b = (C17844b) obj;
        return this.f66012a == c17844b.f66012a && this.f66013b.equals(c17844b.f66013b);
    }

    public final int hashCode() {
        return this.f66013b.hashCode() + (this.f66012a * 31);
    }
}
