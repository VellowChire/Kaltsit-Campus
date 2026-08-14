package com.octopus.p1218ad.internal.p1258a;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.octopus.ad.internal.a.c */
/* JADX INFO: compiled from: Fade.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17197c implements InterfaceC17201g {

    /* JADX INFO: renamed from: a */
    private Animation f63187a;

    /* JADX INFO: renamed from: b */
    private Animation f63188b;

    public C17197c(long j) {
        AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
        m74630a(accelerateInterpolator, j);
        m74631b(accelerateInterpolator, j);
    }

    /* JADX INFO: renamed from: a */
    private void m74630a(Interpolator interpolator, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.f63187a = alphaAnimation;
        alphaAnimation.setDuration(j);
        this.f63187a.setInterpolator(interpolator);
    }

    /* JADX INFO: renamed from: b */
    private void m74631b(Interpolator interpolator, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        this.f63188b = alphaAnimation;
        alphaAnimation.setDuration(j);
        this.f63188b.setInterpolator(interpolator);
    }

    @Override // com.octopus.p1218ad.internal.p1258a.InterfaceC17201g
    /* JADX INFO: renamed from: a */
    public Animation mo74632a() {
        return this.f63187a;
    }

    @Override // com.octopus.p1218ad.internal.p1258a.InterfaceC17201g
    /* JADX INFO: renamed from: b */
    public Animation mo74633b() {
        return this.f63188b;
    }
}
