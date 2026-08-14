package com.smartdigimkt.p1346j0;

import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.j0.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18102m {

    /* JADX INFO: renamed from: a */
    public final int f67131a;

    /* JADX INFO: renamed from: b */
    public final byte[] f67132b;

    /* JADX INFO: renamed from: c */
    public final int f67133c;

    /* JADX INFO: renamed from: d */
    public final int f67134d;

    public C18102m(int i, byte[] bArr, int i2, int i3) {
        this.f67131a = i;
        this.f67132b = bArr;
        this.f67133c = i2;
        this.f67134d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18102m.class != obj.getClass()) {
            return false;
        }
        C18102m c18102m = (C18102m) obj;
        return this.f67131a == c18102m.f67131a && this.f67133c == c18102m.f67133c && this.f67134d == c18102m.f67134d && Arrays.equals(this.f67132b, c18102m.f67132b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f67132b) + (this.f67131a * 31)) * 31) + this.f67133c) * 31) + this.f67134d;
    }
}
