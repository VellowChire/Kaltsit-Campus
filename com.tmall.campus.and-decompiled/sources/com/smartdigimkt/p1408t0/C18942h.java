package com.smartdigimkt.p1408t0;

import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1395r0.C18551i0;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.t0.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18942h {

    /* JADX INFO: renamed from: a */
    public final C18551i0 f69986a;

    /* JADX INFO: renamed from: b */
    public final int[] f69987b;

    /* JADX INFO: renamed from: c */
    public final C17775s[] f69988c;

    /* JADX INFO: renamed from: d */
    public int f69989d;

    public C18942h(C18551i0 c18551i0, int i) {
        c18551i0.getClass();
        this.f69986a = c18551i0;
        C17775s[] c17775sArr = {c18551i0.f68479b[i]};
        this.f69988c = c17775sArr;
        int i2 = new int[]{i}[0];
        Arrays.sort(c17775sArr, new C18935a());
        int[] iArr = new int[1];
        this.f69987b = iArr;
        C17775s c17775s = c17775sArr[0];
        int i3 = 0;
        while (true) {
            C17775s[] c17775sArr2 = c18551i0.f68479b;
            if (i3 >= c17775sArr2.length) {
                i3 = -1;
                break;
            } else if (c17775s == c17775sArr2[i3]) {
                break;
            } else {
                i3++;
            }
        }
        iArr[0] = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18942h.class != obj.getClass()) {
            return false;
        }
        C18942h c18942h = (C18942h) obj;
        return this.f69986a == c18942h.f69986a && Arrays.equals(this.f69987b, c18942h.f69987b);
    }

    public final int hashCode() {
        if (this.f69989d == 0) {
            this.f69989d = Arrays.hashCode(this.f69987b) + (System.identityHashCode(this.f69986a) * 31);
        }
        return this.f69989d;
    }
}
