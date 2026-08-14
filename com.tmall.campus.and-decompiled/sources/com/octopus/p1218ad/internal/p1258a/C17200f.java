package com.octopus.p1218ad.internal.p1258a;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.TranslateAnimation;

/* JADX INFO: renamed from: com.octopus.ad.internal.a.f */
/* JADX INFO: compiled from: Reveal.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17200f implements InterfaceC17201g {

    /* JADX INFO: renamed from: c */
    private static final float[] f63207c = {0.0f, 0.0f, 0.0f, -1.0f};

    /* JADX INFO: renamed from: d */
    private static final float[] f63208d = {0.0f, 0.0f, 0.0f, 1.0f};

    /* JADX INFO: renamed from: e */
    private static final float[] f63209e = {0.0f, 1.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: f */
    private static final float[] f63210f = {0.0f, -1.0f, 0.0f, 0.0f};

    /* JADX INFO: renamed from: a */
    private Animation f63211a;

    /* JADX INFO: renamed from: b */
    private Animation f63212b;

    public C17200f(long j, EnumC17202h enumC17202h) {
        AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
        m74640a(accelerateInterpolator, j);
        m74641a(m74642a(enumC17202h), accelerateInterpolator, j);
    }

    /* JADX INFO: renamed from: a */
    private void m74640a(Interpolator interpolator, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.f63211a = alphaAnimation;
        alphaAnimation.setDuration(j);
        this.f63211a.setInterpolator(interpolator);
    }

    /* JADX INFO: renamed from: a */
    private void m74641a(float[] fArr, Interpolator interpolator, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(2, fArr[0], 2, fArr[1], 2, fArr[2], 2, fArr[3]);
        translateAnimation.setInterpolator(interpolator);
        translateAnimation.setDuration(j);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(j);
        alphaAnimation.setInterpolator(interpolator);
        AnimationSet animationSet = new AnimationSet(false);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        this.f63212b = animationSet;
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.a.f$1, reason: invalid class name */
    /* JADX INFO: compiled from: Reveal.java */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f63213a;

        static {
            int[] iArr = new int[EnumC17202h.values().length];
            f63213a = iArr;
            try {
                iArr[EnumC17202h.UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63213a[EnumC17202h.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63213a[EnumC17202h.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63213a[EnumC17202h.LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private float[] m74642a(EnumC17202h enumC17202h) {
        int i = AnonymousClass1.f63213a[enumC17202h.ordinal()];
        if (i == 1) {
            return f63207c;
        }
        if (i == 2) {
            return f63208d;
        }
        if (i == 3) {
            return f63209e;
        }
        if (i == 4) {
            return f63210f;
        }
        return f63207c;
    }

    @Override // com.octopus.p1218ad.internal.p1258a.InterfaceC17201g
    /* JADX INFO: renamed from: a */
    public Animation mo74632a() {
        return this.f63211a;
    }

    @Override // com.octopus.p1218ad.internal.p1258a.InterfaceC17201g
    /* JADX INFO: renamed from: b */
    public Animation mo74633b() {
        return this.f63212b;
    }
}
