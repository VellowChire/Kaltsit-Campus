package com.smartdigimkt.p1328g0;

import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.g0.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17905c {

    /* JADX INFO: renamed from: c */
    public static final C17905c f66262c = new C17905c(new int[]{2}, 2);

    /* JADX INFO: renamed from: a */
    public final int[] f66263a;

    /* JADX INFO: renamed from: b */
    public final int f66264b;

    public C17905c(int[] iArr, int i) {
        if (iArr != null) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f66263a = iArrCopyOf;
            Arrays.sort(iArrCopyOf);
        } else {
            this.f66263a = new int[0];
        }
        this.f66264b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17905c)) {
            return false;
        }
        C17905c c17905c = (C17905c) obj;
        return Arrays.equals(this.f66263a, c17905c.f66263a) && this.f66264b == c17905c.f66264b;
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f66263a) * 31) + this.f66264b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f66264b + ", supportedEncodings=" + Arrays.toString(this.f66263a) + "]";
    }
}
