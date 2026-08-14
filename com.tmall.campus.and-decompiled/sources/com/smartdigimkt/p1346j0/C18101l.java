package com.smartdigimkt.p1346j0;

/* JADX INFO: renamed from: com.smartdigimkt.j0.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18101l {

    /* JADX INFO: renamed from: c */
    public static final C18101l f67128c = new C18101l(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f67129a;

    /* JADX INFO: renamed from: b */
    public final long f67130b;

    public C18101l(long j, long j2) {
        this.f67129a = j;
        this.f67130b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C18101l.class != obj.getClass()) {
            return false;
        }
        C18101l c18101l = (C18101l) obj;
        return this.f67129a == c18101l.f67129a && this.f67130b == c18101l.f67130b;
    }

    public final int hashCode() {
        return (((int) this.f67129a) * 31) + ((int) this.f67130b);
    }

    public final String toString() {
        return "[timeUs=" + this.f67129a + ", position=" + this.f67130b + "]";
    }
}
