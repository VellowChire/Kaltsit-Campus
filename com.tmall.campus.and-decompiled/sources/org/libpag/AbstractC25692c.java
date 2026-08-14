package org.libpag;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.hardware.HardwareBuffer;

/* JADX INFO: renamed from: org.libpag.c */
/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractC25692c {

    /* JADX INFO: renamed from: org.libpag.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        int f78615a;

        /* JADX INFO: renamed from: b */
        int f78616b;

        /* JADX INFO: renamed from: c */
        long f78617c;

        /* JADX INFO: renamed from: d */
        private PAGDecoder f78618d;

        /* JADX INFO: renamed from: a */
        public synchronized boolean m86752a() {
            return this.f78618d != null;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x000d  */
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean m86757b() {
            boolean z;
            if (this.f78615a > 0) {
                z = this.f78616b > 0;
            }
            return z;
        }

        /* JADX INFO: renamed from: c */
        public synchronized int m86758c() {
            PAGDecoder pAGDecoder;
            pAGDecoder = this.f78618d;
            return pAGDecoder == null ? 0 : pAGDecoder.numFrames();
        }

        /* JADX INFO: renamed from: d */
        public synchronized void m86759d() {
            PAGDecoder pAGDecoder = this.f78618d;
            if (pAGDecoder != null) {
                pAGDecoder.release();
                this.f78618d = null;
            }
        }

        /* JADX INFO: renamed from: e */
        public synchronized void m86760e() {
            m86759d();
            this.f78615a = 0;
            this.f78616b = 0;
            this.f78617c = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean m86753a(int i) {
            boolean z;
            PAGDecoder pAGDecoder = this.f78618d;
            if (pAGDecoder != null) {
                z = pAGDecoder.checkFrameChanged(i);
            }
            return z;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0011  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean m86754a(int i, HardwareBuffer hardwareBuffer) {
            boolean z;
            PAGDecoder pAGDecoder = this.f78618d;
            if (pAGDecoder == null || hardwareBuffer == null) {
                z = false;
            } else if (pAGDecoder.readFrame(i, hardwareBuffer)) {
                z = true;
            }
            return z;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0011  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized boolean m86755a(Bitmap bitmap, int i) {
            boolean z;
            PAGDecoder pAGDecoder = this.f78618d;
            if (pAGDecoder == null || bitmap == null) {
                z = false;
            } else if (pAGDecoder.copyFrameTo(bitmap, i)) {
                z = true;
            }
            return z;
        }

        /* JADX INFO: renamed from: a */
        public synchronized boolean m86756a(PAGComposition pAGComposition, int i, int i2, float f) {
            float f2;
            int iHeight;
            if (pAGComposition == null || i <= 0 || i2 <= 0 || f <= 0.0f) {
                return false;
            }
            try {
                if (pAGComposition.width() >= pAGComposition.height()) {
                    f2 = i * 1.0f;
                    iHeight = pAGComposition.width();
                } else {
                    f2 = i2 * 1.0f;
                    iHeight = pAGComposition.height();
                }
                PAGDecoder pAGDecoderMake = PAGDecoder.Make(pAGComposition, f, f2 / iHeight);
                this.f78618d = pAGDecoderMake;
                this.f78615a = pAGDecoderMake.width();
                this.f78616b = this.f78618d.height();
                this.f78617c = pAGComposition.duration();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static double m86749a(int i, int i2) {
        if (i2 <= 1 || i < 0) {
            return 0.0d;
        }
        if (i >= i2 - 1) {
            return 1.0d;
        }
        return ((((double) i) * 1.0d) + 0.1d) / ((double) i2);
    }

    /* JADX INFO: renamed from: a */
    public static Matrix m86751a(int i, int i2, int i3, int i4, int i5) {
        Matrix matrix = new Matrix();
        if (i != 0 && i2 > 0 && i3 > 0 && i4 > 0 && i5 > 0) {
            float f = i4;
            float f2 = i2;
            float f3 = (f * 1.0f) / f2;
            float f4 = i5;
            float f5 = i3;
            float f6 = (1.0f * f4) / f5;
            if (i == 1) {
                matrix.setScale(f3, f6);
            } else if (i != 3) {
                float fMin = Math.min(f3, f6);
                matrix.setScale(fMin, fMin);
                if (f3 < f6) {
                    matrix.postTranslate(0.0f, (f4 - (f5 * fMin)) * 0.5f);
                } else {
                    matrix.postTranslate((f - (f2 * fMin)) * 0.5f, 0.0f);
                }
            } else {
                float fMax = Math.max(f3, f6);
                matrix.setScale(fMax, fMax);
                if (f3 > f6) {
                    matrix.postTranslate(0.0f, (f4 - (f5 * fMax)) * 0.5f);
                } else {
                    matrix.postTranslate((f - (f2 * fMax)) * 0.5f, 0.0f);
                }
            }
        }
        return matrix;
    }

    /* JADX INFO: renamed from: a */
    private static double m86748a(double d, double d2) {
        return d - (((double) ((int) Math.floor(d / d2))) * d2);
    }

    /* JADX INFO: renamed from: a */
    public static int m86750a(double d, int i) {
        if (i <= 1) {
            return 0;
        }
        double dM86748a = m86748a(d, 1.0d);
        if (dM86748a <= 0.0d && d != 0.0d) {
            dM86748a += 1.0d;
        }
        int iFloor = (int) Math.floor(dM86748a * ((double) i));
        return iFloor == i ? i - 1 : iFloor;
    }
}
