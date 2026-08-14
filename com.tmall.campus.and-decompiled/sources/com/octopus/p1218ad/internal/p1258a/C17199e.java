package com.octopus.p1218ad.internal.p1258a;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;

/* JADX INFO: renamed from: com.octopus.ad.internal.a.e */
/* JADX INFO: compiled from: Push.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17199e implements InterfaceC17201g {

    /* JADX INFO: renamed from: c */
    private static final float[] f63196c = {0.0f, 0.0f, 1.0f, 0.0f};

    /* JADX INFO: renamed from: d */
    private static final float[] f63197d = {0.0f, 0.0f, -1.0f, 0.0f};

    /* JADX INFO: renamed from: e */
    private static final float[] f63198e = {-1.0f, 0.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: f */
    private static final float[] f63199f = {1.0f, 0.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: g */
    private static final float[] f63200g = {0.0f, 0.0f, 0.0f, -1.0f};

    /* JADX INFO: renamed from: h */
    private static final float[] f63201h = {0.0f, 0.0f, 0.0f, 1.0f};

    /* JADX INFO: renamed from: i */
    private static final float[] f63202i = {0.0f, 1.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: j */
    private static final float[] f63203j = {0.0f, -1.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: a */
    private Animation f63204a;

    /* JADX INFO: renamed from: b */
    private Animation f63205b;

    public C17199e(long j, EnumC17202h enumC17202h) {
        AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
        this.f63204a = m74637a(m74638a(enumC17202h), accelerateInterpolator, j);
        this.f63205b = m74637a(m74639b(enumC17202h), accelerateInterpolator, j);
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.a.e$1, reason: invalid class name */
    /* JADX INFO: compiled from: Push.java */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f63206a;

        static {
            int[] iArr = new int[EnumC17202h.values().length];
            f63206a = iArr;
            try {
                iArr[EnumC17202h.UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63206a[EnumC17202h.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63206a[EnumC17202h.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63206a[EnumC17202h.LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private float[] m74638a(EnumC17202h enumC17202h) {
        int i = AnonymousClass1.f63206a[enumC17202h.ordinal()];
        if (i == 1) {
            return f63196c;
        }
        if (i == 2) {
            return f63197d;
        }
        if (i == 3) {
            return f63198e;
        }
        if (i == 4) {
            return f63199f;
        }
        return f63196c;
    }

    /* JADX INFO: renamed from: b */
    private float[] m74639b(EnumC17202h enumC17202h) {
        int i = AnonymousClass1.f63206a[enumC17202h.ordinal()];
        if (i == 1) {
            return f63200g;
        }
        if (i == 2) {
            return f63201h;
        }
        if (i == 3) {
            return f63202i;
        }
        if (i == 4) {
            return f63203j;
        }
        return f63200g;
    }

    /* JADX INFO: renamed from: a */
    private Animation m74637a(float[] fArr, Interpolator interpolator, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, fArr[0], 2, fArr[1], 2, fArr[2], 2, fArr[3]);
        translateAnimation.setInterpolator(interpolator);
        translateAnimation.setDuration(j);
        return translateAnimation;
    }

    @Override // com.octopus.p1218ad.internal.p1258a.InterfaceC17201g
    /* JADX INFO: renamed from: a */
    public Animation mo74632a() {
        return this.f63204a;
    }

    @Override // com.octopus.p1218ad.internal.p1258a.InterfaceC17201g
    /* JADX INFO: renamed from: b */
    public Animation mo74633b() {
        return this.f63205b;
    }
}
