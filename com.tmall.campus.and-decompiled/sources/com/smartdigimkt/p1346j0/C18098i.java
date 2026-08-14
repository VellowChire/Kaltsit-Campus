package com.smartdigimkt.p1346j0;

import com.smartdigimkt.p1300c.AbstractC17571i;

/* JADX INFO: renamed from: com.smartdigimkt.j0.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18098i {

    /* JADX INFO: renamed from: a */
    public final C18101l f67124a;

    /* JADX INFO: renamed from: b */
    public final C18101l f67125b;

    public C18098i(C18101l c18101l, C18101l c18101l2) {
        this.f67124a = c18101l;
        this.f67125b = c18101l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18098i.class != obj.getClass()) {
            return false;
        }
        C18098i c18098i = (C18098i) obj;
        return this.f67124a.equals(c18098i.f67124a) && this.f67125b.equals(c18098i.f67125b);
    }

    public final int hashCode() {
        return this.f67125b.hashCode() + (this.f67124a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.f67124a);
        if (this.f67124a.equals(this.f67125b)) {
            str = "";
        } else {
            str = ", " + this.f67125b;
        }
        return AbstractC17571i.m76523a(sb, str, "]");
    }
}
