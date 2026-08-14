package com.octopus.p1218ad.internal.p1258a;

import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;

/* JADX INFO: renamed from: com.octopus.ad.internal.a.d */
/* JADX INFO: compiled from: MoveIn.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17198d implements InterfaceC17201g {

    /* JADX INFO: renamed from: c */
    private static final float[] f63189c = {0.0f, 0.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: d */
    private static final float[] f63190d = {0.0f, 0.0f, -1.0f, 0.0f};

    /* JADX INFO: renamed from: e */
    private static final float[] f63191e = {-1.0f, 0.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: f */
    private static final float[] f63192f = {1.0f, 0.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: a */
    private Animation f63193a;

    /* JADX INFO: renamed from: b */
    private Animation f63194b;

    public C17198d(long j, EnumC17202h enumC17202h) {
        LinearInterpolator linearInterpolator = new LinearInterpolator();
        m74634a(m74635a(enumC17202h), linearInterpolator, j);
        m74636b(m74635a(enumC17202h), linearInterpolator, j);
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.a.d$1, reason: invalid class name */
    /* JADX INFO: compiled from: MoveIn.java */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f63195a;

        static {
            int[] iArr = new int[EnumC17202h.values().length];
            f63195a = iArr;
            try {
                iArr[EnumC17202h.UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63195a[EnumC17202h.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63195a[EnumC17202h.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63195a[EnumC17202h.LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private float[] m74635a(EnumC17202h enumC17202h) {
        int i = AnonymousClass1.f63195a[enumC17202h.ordinal()];
        if (i == 1) {
            return f63189c;
        }
        if (i == 2) {
            return f63190d;
        }
        if (i == 3) {
            return f63191e;
        }
        if (i == 4) {
            return f63192f;
        }
        return f63189c;
    }

    /* JADX INFO: renamed from: a */
    private void m74634a(float[] fArr, Interpolator interpolator, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, fArr[0], 2, fArr[1], 2, fArr[2], 2, fArr[3]);
        this.f63193a = translateAnimation;
        translateAnimation.setInterpolator(interpolator);
        this.f63193a.setFillAfter(true);
        this.f63193a.setDuration(j);
    }

    /* JADX INFO: renamed from: b */
    private void m74636b(float[] fArr, Interpolator interpolator, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, -1.0f, 2, 0.0f, 2, 0.0f);
        this.f63194b = translateAnimation;
        translateAnimation.setFillAfter(true);
        this.f63194b.setDuration(j);
        this.f63194b.setInterpolator(interpolator);
    }

    @Override // com.octopus.p1218ad.internal.p1258a.InterfaceC17201g
    /* JADX INFO: renamed from: a */
    public Animation mo74632a() {
        return this.f63193a;
    }

    @Override // com.octopus.p1218ad.internal.p1258a.InterfaceC17201g
    /* JADX INFO: renamed from: b */
    public Animation mo74633b() {
        return this.f63194b;
    }
}
