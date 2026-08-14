package com.smartdigimkt.p1315e0;

/* JADX INFO: renamed from: com.smartdigimkt.e0.a0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17744a0 {

    /* JADX INFO: renamed from: e */
    public static final C17744a0 f65647e = new C17744a0(1.0f, 1.0f, false);

    /* JADX INFO: renamed from: a */
    public final float f65648a;

    /* JADX INFO: renamed from: b */
    public final float f65649b;

    /* JADX INFO: renamed from: c */
    public final boolean f65650c;

    /* JADX INFO: renamed from: d */
    public final int f65651d;

    public C17744a0(float f, float f2, boolean z) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException();
        }
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException();
        }
        this.f65648a = f;
        this.f65649b = f2;
        this.f65650c = z;
        this.f65651d = Math.round(f * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C17744a0.class != obj.getClass()) {
            return false;
        }
        C17744a0 c17744a0 = (C17744a0) obj;
        return this.f65648a == c17744a0.f65648a && this.f65649b == c17744a0.f65649b && this.f65650c == c17744a0.f65650c;
    }

    public final int hashCode() {
        return ((Float.floatToRawIntBits(this.f65649b) + ((Float.floatToRawIntBits(this.f65648a) + 527) * 31)) * 31) + (this.f65650c ? 1 : 0);
    }
}
