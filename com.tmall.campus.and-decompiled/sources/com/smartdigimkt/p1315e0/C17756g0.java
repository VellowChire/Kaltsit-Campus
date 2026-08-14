package com.smartdigimkt.p1315e0;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.e0.g0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17756g0 {

    /* JADX INFO: renamed from: c */
    public static final C17756g0 f65679c;

    /* JADX INFO: renamed from: d */
    public static final C17756g0 f65680d;

    /* JADX INFO: renamed from: a */
    public final long f65681a;

    /* JADX INFO: renamed from: b */
    public final long f65682b;

    static {
        C17756g0 c17756g0 = new C17756g0(0L, 0L);
        f65679c = c17756g0;
        new C17756g0(LongCompanionObject.MAX_VALUE, LongCompanionObject.MAX_VALUE);
        new C17756g0(LongCompanionObject.MAX_VALUE, 0L);
        new C17756g0(0L, LongCompanionObject.MAX_VALUE);
        f65680d = c17756g0;
    }

    public C17756g0(long j, long j2) {
        if (j < 0) {
            throw new IllegalArgumentException();
        }
        if (j2 < 0) {
            throw new IllegalArgumentException();
        }
        this.f65681a = j;
        this.f65682b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C17756g0.class != obj.getClass()) {
            return false;
        }
        C17756g0 c17756g0 = (C17756g0) obj;
        return this.f65681a == c17756g0.f65681a && this.f65682b == c17756g0.f65682b;
    }

    public final int hashCode() {
        return (((int) this.f65681a) * 31) + ((int) this.f65682b);
    }
}
