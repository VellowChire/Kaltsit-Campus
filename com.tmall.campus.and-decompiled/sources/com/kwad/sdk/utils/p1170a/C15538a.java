package com.kwad.sdk.utils.p1170a;

/* JADX INFO: renamed from: com.kwad.sdk.utils.a.a */
/* JADX INFO: loaded from: classes5.dex */
final class C15538a {

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.a$b */
    public static abstract class b {
        int offset;

        /* JADX INFO: renamed from: Xi */
        public abstract byte mo70680Xi();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.a$c */
    public static class c extends b {
        boolean value;

        @Override // com.kwad.sdk.utils.p1170a.C15538a.b
        /* JADX INFO: renamed from: Xi */
        public final byte mo70680Xi() {
            return (byte) 1;
        }

        public c(int i, boolean z) {
            this.offset = i;
            this.value = z;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.a$f */
    public static class f extends b {
        int value;

        @Override // com.kwad.sdk.utils.p1170a.C15538a.b
        /* JADX INFO: renamed from: Xi */
        public final byte mo70680Xi() {
            return (byte) 2;
        }

        public f(int i, int i2) {
            this.offset = i;
            this.value = i2;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.a$e */
    public static class e extends b {
        float value;

        @Override // com.kwad.sdk.utils.p1170a.C15538a.b
        /* JADX INFO: renamed from: Xi */
        public final byte mo70680Xi() {
            return (byte) 3;
        }

        public e(int i, float f) {
            this.offset = i;
            this.value = f;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.a$g */
    public static class g extends b {
        long value;

        @Override // com.kwad.sdk.utils.p1170a.C15538a.b
        /* JADX INFO: renamed from: Xi */
        public final byte mo70680Xi() {
            return (byte) 4;
        }

        public g(int i, long j) {
            this.offset = i;
            this.value = j;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.a$d */
    public static class d extends b {
        double value;

        @Override // com.kwad.sdk.utils.p1170a.C15538a.b
        /* JADX INFO: renamed from: Xi */
        public final byte mo70680Xi() {
            return (byte) 5;
        }

        public d(int i, double d) {
            this.offset = i;
            this.value = d;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.a$j */
    public static abstract class j extends b {
        int brJ;
        boolean brK;
        int start;
        Object value;

        public j(int i, int i2, Object obj, int i3, boolean z) {
            this.start = i;
            this.offset = i2;
            this.value = obj;
            this.brJ = i3;
            this.brK = z;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.a$i */
    public static class i extends j {
        @Override // com.kwad.sdk.utils.p1170a.C15538a.b
        /* JADX INFO: renamed from: Xi */
        public final byte mo70680Xi() {
            return (byte) 6;
        }

        public i(int i, int i2, String str, int i3, boolean z) {
            super(i, i2, str, i3, z);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.a$a */
    public static class a extends j {
        @Override // com.kwad.sdk.utils.p1170a.C15538a.b
        /* JADX INFO: renamed from: Xi */
        public final byte mo70680Xi() {
            return (byte) 7;
        }

        public a(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.a$h */
    public static class h extends j {
        @Override // com.kwad.sdk.utils.p1170a.C15538a.b
        /* JADX INFO: renamed from: Xi */
        public final byte mo70680Xi() {
            return (byte) 8;
        }

        public h(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }
    }
}
