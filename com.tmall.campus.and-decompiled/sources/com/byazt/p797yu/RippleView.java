package com.byazt.p797yu;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1400})
public class RippleView extends View {

    /* JADX INFO: renamed from: a */
    public float f50293a;

    /* JADX INFO: renamed from: dt */
    public ValueAnimator f50294dt;

    /* JADX INFO: renamed from: fo */
    public int f50295fo;

    /* JADX INFO: renamed from: g */
    public Animator.AnimatorListener f50296g;

    /* JADX INFO: renamed from: i */
    public Paint f50297i;

    /* JADX INFO: renamed from: mj */
    public float f50298mj;

    /* JADX INFO: renamed from: t */
    public ValueAnimator f50299t;

    /* JADX INFO: renamed from: vf */
    public float f50300vf;

    /* JADX INFO: renamed from: w */
    public long f50301w;

    /* JADX INFO: renamed from: y */
    public float f50302y;

    public RippleView(Context context, int i) {
        super(context);
        this.f50301w = 300L;
        this.f50298mj = 0.0f;
        this.f50295fo = i;
        m53683vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m53683vf() {
        Paint paint = new Paint(1);
        this.f50297i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f50297i.setColor(this.f50295fo);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f50300vf = i / 2.0f;
        this.f50293a = i2 / 2.0f;
        this.f50302y = (float) (Math.hypot(i, i2) / 2.0d);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f50300vf, this.f50293a, this.f50298mj, this.f50297i);
    }

    /* JADX INFO: renamed from: a */
    public void m53681a() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.f50302y);
        this.f50299t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f50301w);
        this.f50299t.setInterpolator(new LinearInterpolator());
        this.f50299t.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.yu.RippleView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleView.this.f50298mj = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RippleView.this.invalidate();
            }
        });
        this.f50299t.start();
    }

    /* JADX INFO: renamed from: t */
    public void m53682t() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f50302y, 0.0f);
        this.f50294dt = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f50301w);
        this.f50294dt.setInterpolator(new LinearInterpolator());
        this.f50294dt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.yu.RippleView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleView.this.f50298mj = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RippleView.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.f50296g;
        if (animatorListener != null) {
            this.f50294dt.addListener(animatorListener);
        }
        this.f50294dt.start();
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.f50296g = animatorListener;
    }
}
