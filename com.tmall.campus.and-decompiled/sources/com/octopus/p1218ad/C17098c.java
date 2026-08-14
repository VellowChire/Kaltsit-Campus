package com.octopus.p1218ad;

import android.graphics.Matrix;

/* JADX INFO: renamed from: com.octopus.ad.c */
/* JADX INFO: compiled from: AdVideoManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17098c {

    /* JADX INFO: renamed from: a */
    private c f62797a;

    /* JADX INFO: renamed from: b */
    private c f62798b;

    /* JADX INFO: renamed from: com.octopus.ad.c$a */
    /* JADX INFO: compiled from: AdVideoManager.java */
    public enum a {
        LEFT_TOP,
        LEFT_CENTER,
        LEFT_BOTTOM,
        CENTER_TOP,
        CENTER,
        CENTER_BOTTOM,
        RIGHT_TOP,
        RIGHT_CENTER,
        RIGHT_BOTTOM
    }

    /* JADX INFO: renamed from: com.octopus.ad.c$b */
    /* JADX INFO: compiled from: AdVideoManager.java */
    public enum b {
        NONE,
        FIT_XY,
        FIT_START,
        FIT_CENTER,
        FIT_END,
        LEFT_TOP,
        LEFT_CENTER,
        LEFT_BOTTOM,
        CENTER_TOP,
        CENTER,
        CENTER_BOTTOM,
        RIGHT_TOP,
        RIGHT_CENTER,
        RIGHT_BOTTOM,
        LEFT_TOP_CROP,
        LEFT_CENTER_CROP,
        LEFT_BOTTOM_CROP,
        CENTER_TOP_CROP,
        CENTER_CROP,
        CENTER_BOTTOM_CROP,
        RIGHT_TOP_CROP,
        RIGHT_CENTER_CROP,
        RIGHT_BOTTOM_CROP,
        START_INSIDE,
        CENTER_INSIDE,
        END_INSIDE
    }

    /* JADX INFO: renamed from: com.octopus.ad.c$c */
    /* JADX INFO: compiled from: AdVideoManager.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        private int f62838a;

        /* JADX INFO: renamed from: b */
        private int f62839b;

        public c(int i, int i2) {
            this.f62838a = i;
            this.f62839b = i2;
        }

        /* JADX INFO: renamed from: a */
        public int m74118a() {
            return this.f62838a;
        }

        /* JADX INFO: renamed from: b */
        public int m74119b() {
            return this.f62839b;
        }
    }

    public C17098c(c cVar, c cVar2) {
        this.f62797a = cVar;
        this.f62798b = cVar2;
    }

    /* JADX INFO: renamed from: a */
    public Matrix m74117a(b bVar) {
        switch (AnonymousClass1.f62799a[bVar.ordinal()]) {
            case 1:
                return m74104a();
            case 2:
                return m74108b();
            case 3:
                return m74112d();
            case 4:
                return m74110c();
            case 5:
                return m74113e();
            case 6:
                return m74109b(a.LEFT_TOP);
            case 7:
                return m74109b(a.LEFT_CENTER);
            case 8:
                return m74109b(a.LEFT_BOTTOM);
            case 9:
                return m74109b(a.CENTER_TOP);
            case 10:
                return m74109b(a.CENTER);
            case 11:
                return m74109b(a.CENTER_BOTTOM);
            case 12:
                return m74109b(a.RIGHT_TOP);
            case 13:
                return m74109b(a.RIGHT_CENTER);
            case 14:
                return m74109b(a.RIGHT_BOTTOM);
            case 15:
                return m74111c(a.LEFT_TOP);
            case 16:
                return m74111c(a.LEFT_CENTER);
            case 17:
                return m74111c(a.LEFT_BOTTOM);
            case 18:
                return m74111c(a.CENTER_TOP);
            case 19:
                return m74111c(a.CENTER);
            case 20:
                return m74111c(a.CENTER_BOTTOM);
            case 21:
                return m74111c(a.RIGHT_TOP);
            case 22:
                return m74111c(a.RIGHT_CENTER);
            case 23:
                return m74111c(a.RIGHT_BOTTOM);
            case 24:
                return m74114f();
            case 25:
                return m74115g();
            case 26:
                return m74116h();
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private Matrix m74105a(float f, float f2, float f3, float f4) {
        Matrix matrix = new Matrix();
        matrix.setScale(f, f2, f3, f4);
        return matrix;
    }

    /* JADX INFO: renamed from: com.octopus.ad.c$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdVideoManager.java */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f62799a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f62800b;

        static {
            int[] iArr = new int[a.values().length];
            f62800b = iArr;
            try {
                iArr[a.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62800b[a.LEFT_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62800b[a.LEFT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62800b[a.CENTER_TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62800b[a.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62800b[a.CENTER_BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f62800b[a.RIGHT_TOP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f62800b[a.RIGHT_CENTER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f62800b[a.RIGHT_BOTTOM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr2 = new int[b.values().length];
            f62799a = iArr2;
            try {
                iArr2[b.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f62799a[b.FIT_XY.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f62799a[b.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f62799a[b.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f62799a[b.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f62799a[b.LEFT_TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f62799a[b.LEFT_CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f62799a[b.LEFT_BOTTOM.ordinal()] = 8;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f62799a[b.CENTER_TOP.ordinal()] = 9;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f62799a[b.CENTER.ordinal()] = 10;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f62799a[b.CENTER_BOTTOM.ordinal()] = 11;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f62799a[b.RIGHT_TOP.ordinal()] = 12;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f62799a[b.RIGHT_CENTER.ordinal()] = 13;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f62799a[b.RIGHT_BOTTOM.ordinal()] = 14;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f62799a[b.LEFT_TOP_CROP.ordinal()] = 15;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f62799a[b.LEFT_CENTER_CROP.ordinal()] = 16;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f62799a[b.LEFT_BOTTOM_CROP.ordinal()] = 17;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f62799a[b.CENTER_TOP_CROP.ordinal()] = 18;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f62799a[b.CENTER_CROP.ordinal()] = 19;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f62799a[b.CENTER_BOTTOM_CROP.ordinal()] = 20;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f62799a[b.RIGHT_TOP_CROP.ordinal()] = 21;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f62799a[b.RIGHT_CENTER_CROP.ordinal()] = 22;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f62799a[b.RIGHT_BOTTOM_CROP.ordinal()] = 23;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f62799a[b.START_INSIDE.ordinal()] = 24;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f62799a[b.CENTER_INSIDE.ordinal()] = 25;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f62799a[b.END_INSIDE.ordinal()] = 26;
            } catch (NoSuchFieldError unused35) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private Matrix m74106a(float f, float f2, a aVar) {
        switch (AnonymousClass1.f62800b[aVar.ordinal()]) {
            case 1:
                return m74105a(f, f2, 0.0f, 0.0f);
            case 2:
                return m74105a(f, f2, 0.0f, this.f62797a.m74119b() / 2.0f);
            case 3:
                return m74105a(f, f2, 0.0f, this.f62797a.m74119b());
            case 4:
                return m74105a(f, f2, this.f62797a.m74118a() / 2.0f, 0.0f);
            case 5:
                return m74105a(f, f2, this.f62797a.m74118a() / 2.0f, this.f62797a.m74119b() / 2.0f);
            case 6:
                return m74105a(f, f2, this.f62797a.m74118a() / 2.0f, this.f62797a.m74119b());
            case 7:
                return m74105a(f, f2, this.f62797a.m74118a(), 0.0f);
            case 8:
                return m74105a(f, f2, this.f62797a.m74118a(), this.f62797a.m74119b() / 2.0f);
            case 9:
                return m74105a(f, f2, this.f62797a.m74118a(), this.f62797a.m74119b());
            default:
                throw new IllegalArgumentException("Illegal PivotPoint");
        }
    }

    /* JADX INFO: renamed from: a */
    private Matrix m74104a() {
        return m74106a(this.f62798b.m74118a() / this.f62797a.m74118a(), this.f62798b.m74119b() / this.f62797a.m74119b(), a.LEFT_TOP);
    }

    /* JADX INFO: renamed from: a */
    private Matrix m74107a(a aVar) {
        float fM74118a = this.f62797a.m74118a() / this.f62798b.m74118a();
        float fM74119b = this.f62797a.m74119b() / this.f62798b.m74119b();
        float fMin = Math.min(fM74118a, fM74119b);
        return m74106a(fMin / fM74118a, fMin / fM74119b, aVar);
    }

    /* JADX INFO: renamed from: b */
    private Matrix m74108b() {
        return m74106a(1.0f, 1.0f, a.LEFT_TOP);
    }

    /* JADX INFO: renamed from: c */
    private Matrix m74110c() {
        return m74107a(a.LEFT_TOP);
    }

    /* JADX INFO: renamed from: d */
    private Matrix m74112d() {
        return m74107a(a.CENTER);
    }

    /* JADX INFO: renamed from: e */
    private Matrix m74113e() {
        return m74107a(a.RIGHT_BOTTOM);
    }

    /* JADX INFO: renamed from: b */
    private Matrix m74109b(a aVar) {
        return m74106a(this.f62798b.m74118a() / this.f62797a.m74118a(), this.f62798b.m74119b() / this.f62797a.m74119b(), aVar);
    }

    /* JADX INFO: renamed from: c */
    private Matrix m74111c(a aVar) {
        float fM74118a = this.f62797a.m74118a() / this.f62798b.m74118a();
        float fM74119b = this.f62797a.m74119b() / this.f62798b.m74119b();
        float fMax = Math.max(fM74118a, fM74119b);
        return m74106a(fMax / fM74118a, fMax / fM74119b, aVar);
    }

    /* JADX INFO: renamed from: f */
    private Matrix m74114f() {
        if (this.f62798b.m74119b() <= this.f62797a.m74118a() && this.f62798b.m74119b() <= this.f62797a.m74119b()) {
            return m74109b(a.LEFT_TOP);
        }
        return m74110c();
    }

    /* JADX INFO: renamed from: g */
    private Matrix m74115g() {
        if (this.f62798b.m74119b() <= this.f62797a.m74118a() && this.f62798b.m74119b() <= this.f62797a.m74119b()) {
            return m74109b(a.CENTER);
        }
        return m74112d();
    }

    /* JADX INFO: renamed from: h */
    private Matrix m74116h() {
        if (this.f62798b.m74119b() <= this.f62797a.m74118a() && this.f62798b.m74119b() <= this.f62797a.m74119b()) {
            return m74109b(a.RIGHT_BOTTOM);
        }
        return m74113e();
    }
}
