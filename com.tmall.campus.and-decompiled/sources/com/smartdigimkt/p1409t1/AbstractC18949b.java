package com.smartdigimkt.p1409t1;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.view.View;
import com.smartdigimkt.p1402s1.InterfaceC18838a;

/* JADX INFO: renamed from: com.smartdigimkt.t1.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18949b implements InterfaceC18838a {

    /* JADX INFO: renamed from: a */
    public final View f70001a;

    /* JADX INFO: renamed from: b */
    public ValueAnimator f70002b;

    /* JADX INFO: renamed from: c */
    public int f70003c;

    /* JADX INFO: renamed from: d */
    public int f70004d;

    public AbstractC18949b(View view) {
        this.f70001a = view;
    }

    @Override // com.smartdigimkt.p1402s1.InterfaceC18838a
    /* JADX INFO: renamed from: a */
    public void mo77584a(int i, int i2) {
        this.f70003c = i;
        this.f70004d = i2;
    }

    @Override // com.smartdigimkt.p1402s1.InterfaceC18838a
    /* JADX INFO: renamed from: a */
    public void mo77585a(Canvas canvas) {
    }

    /* JADX INFO: renamed from: b */
    public abstract ValueAnimator mo77878b();

    /* JADX INFO: renamed from: c */
    public void mo77879c() {
        View view = this.f70001a;
        if (view == null) {
            return;
        }
        if (this.f70003c == 0 || this.f70004d == 0) {
            this.f70003c = view.getWidth();
            this.f70004d = this.f70001a.getHeight();
        }
    }

    @Override // com.smartdigimkt.p1402s1.InterfaceC18838a
    public void pause() {
        ValueAnimator valueAnimator = this.f70002b;
        if (valueAnimator != null) {
            try {
                valueAnimator.pause();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.smartdigimkt.p1402s1.InterfaceC18838a
    public synchronized void start() {
        if (this.f70001a == null) {
            return;
        }
        stop();
        ValueAnimator valueAnimatorMo77878b = mo77878b();
        this.f70002b = valueAnimatorMo77878b;
        if (valueAnimatorMo77878b != null) {
            this.f70001a.post(new RunnableC18948a(this));
        }
    }

    @Override // com.smartdigimkt.p1402s1.InterfaceC18838a
    public void stop() {
        ValueAnimator valueAnimator = this.f70002b;
        if (valueAnimator != null) {
            try {
                valueAnimator.cancel();
                this.f70002b = null;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    @Override // com.smartdigimkt.p1402s1.InterfaceC18838a
    /* JADX INFO: renamed from: a */
    public void mo77583a() {
        ValueAnimator valueAnimator = this.f70002b;
        if (valueAnimator != null) {
            try {
                valueAnimator.resume();
            } catch (Throwable unused) {
            }
        }
    }
}
