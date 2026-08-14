package com.byazt.kuh;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1006, 1007})
public class CycleSkipView extends View {

    /* JADX INFO: renamed from: a */
    public int f38560a;

    /* JADX INFO: renamed from: c */
    public boolean f38561c;

    /* JADX INFO: renamed from: cp */
    public float f38562cp;

    /* JADX INFO: renamed from: cz */
    public ValueAnimator f38563cz;

    /* JADX INFO: renamed from: dt */
    public float f38564dt;

    /* JADX INFO: renamed from: fo */
    public int f38565fo;

    /* JADX INFO: renamed from: g */
    public float f38566g;

    /* JADX INFO: renamed from: h */
    public Paint f38567h;

    /* JADX INFO: renamed from: i */
    public float f38568i;

    /* JADX INFO: renamed from: jq */
    public ValueAnimator f38569jq;

    /* JADX INFO: renamed from: ju */
    public Paint f38570ju;

    /* JADX INFO: renamed from: l */
    public Paint f38571l;

    /* JADX INFO: renamed from: lg */
    public float f38572lg;

    /* JADX INFO: renamed from: mj */
    public boolean f38573mj;

    /* JADX INFO: renamed from: ot */
    public final RectF f38574ot;

    /* JADX INFO: renamed from: qa */
    public AnimatorSet f38575qa;

    /* JADX INFO: renamed from: t */
    public int f38576t;

    /* JADX INFO: renamed from: tn */
    public ValueAnimator f38577tn;

    /* JADX INFO: renamed from: vf */
    public int f38578vf;

    /* JADX INFO: renamed from: w */
    public int f38579w;

    /* JADX INFO: renamed from: y */
    public float f38580y;

    /* JADX INFO: renamed from: z */
    public boolean f38581z;

    public CycleSkipView(Context context) {
        super(context);
        this.f38578vf = Color.parseColor("#f9e8b9");
        this.f38560a = Color.parseColor("#ffffff");
        this.f38576t = Color.parseColor("#7b7b7b");
        this.f38579w = 270;
        this.f38573mj = false;
        this.f38580y = 5.0f;
        this.f38566g = 0.0f;
        this.f38565fo = 0;
        this.f38581z = true;
        this.f38572lg = 0.0f;
        this.f38561c = false;
        this.f38574ot = new RectF();
        this.f38562cp = 1.0f;
        this.f38564dt = m40329vf(2.0f);
        this.f38568i = m40329vf(10.0f);
        this.f38579w %= 360;
        m40325a();
        setBackgroundColor(-16711681);
    }

    /* JADX INFO: renamed from: a */
    private void m40325a() {
        Paint paint = new Paint(1);
        this.f38571l = paint;
        paint.setColor(this.f38578vf);
        this.f38571l.setStrokeWidth(this.f38564dt);
        this.f38571l.setAntiAlias(true);
        this.f38571l.setStrokeCap(Paint.Cap.ROUND);
        this.f38571l.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint(1);
        this.f38570ju = paint2;
        paint2.setColor(this.f38560a);
        this.f38570ju.setAntiAlias(true);
        this.f38570ju.setStrokeWidth(this.f38564dt);
        this.f38570ju.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.f38567h = paint3;
        paint3.setColor(this.f38576t);
        this.f38567h.setTextAlign(Paint.Align.CENTER);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            size = m40328t();
        }
        if (mode2 != 1073741824) {
            size2 = m40328t();
        }
        m40326a(size, size2);
        setMeasuredDimension(size, size2);
        RectF rectF = this.f38574ot;
        float f = this.f38568i;
        rectF.left = -f;
        rectF.right = f;
        rectF.top = -f;
        rectF.bottom = f;
        this.f38567h.setTextSize(getMinLine() / 3.0f);
    }

    /* JADX INFO: renamed from: t */
    private int m40328t() {
        return (int) ((((this.f38564dt / 2.0f) + this.f38568i) * 2.0f) + m40329vf(4.0f));
    }

    /* JADX INFO: renamed from: a */
    private void m40326a(int i, int i2) {
        this.f38568i = (Math.min(i, i2) / 2.0f) - this.f38564dt;
    }

    private int getMinLine() {
        return Math.min(getMeasuredHeight(), getMeasuredWidth());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        m40327a(canvas);
        m40331vf(canvas);
    }

    /* JADX INFO: renamed from: vf */
    private void m40331vf(Canvas canvas) {
        canvas.save();
        Paint.FontMetrics fontMetrics = this.f38567h.getFontMetrics();
        canvas.drawText("跳过", 0.0f, (getMinLine() / 3.0f) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f), this.f38567h);
        canvas.restore();
    }

    /* JADX INFO: renamed from: a */
    private void m40327a(Canvas canvas) {
        float f;
        float fMax;
        float f2;
        canvas.save();
        float f3 = this.f38572lg * 360.0f;
        if (this.f38573mj) {
            if (this.f38581z) {
                f = this.f38579w;
                f3 = -f3;
            } else {
                f = this.f38579w - f3;
            }
        } else {
            if (this.f38581z) {
                float f4 = this.f38579w + 360;
                fMax = Math.max(0.0f, 360.0f - f3);
                f2 = f4;
                canvas.drawCircle(0.0f, 0.0f, this.f38568i, this.f38570ju);
                canvas.drawArc(this.f38574ot, f2, fMax, false, this.f38571l);
                canvas.restore();
            }
            f = this.f38579w;
        }
        fMax = f3;
        f2 = f;
        canvas.drawCircle(0.0f, 0.0f, this.f38568i, this.f38570ju);
        canvas.drawArc(this.f38574ot, f2, fMax, false, this.f38571l);
        canvas.restore();
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator = this.f38569jq;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f38569jq = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f38572lg, this.f38562cp);
        this.f38569jq = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f38569jq.setDuration(1000L);
        this.f38569jq.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.kuh.CycleSkipView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                CycleSkipView.this.f38572lg = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                CycleSkipView.this.postInvalidate();
            }
        });
        return this.f38569jq;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        try {
            AnimatorSet animatorSet = this.f38575qa;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f38575qa = null;
            }
            ValueAnimator valueAnimator = this.f38577tn;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f38577tn = null;
            }
            ValueAnimator valueAnimator2 = this.f38563cz;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.f38563cz = null;
            }
            ValueAnimator valueAnimator3 = this.f38569jq;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.f38569jq = null;
            }
            this.f38572lg = 1.0f;
            invalidate();
        } catch (Exception unused) {
        }
        super.onDetachedFromWindow();
    }

    /* JADX INFO: renamed from: vf */
    private float m40329vf(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: vf */
    public void m40334vf() {
        AnimatorSet animatorSet = this.f38575qa;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f38575qa.cancel();
            this.f38575qa = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f38575qa = animatorSet2;
        animatorSet2.playTogether(getArcAnim());
        this.f38575qa.setInterpolator(new LinearInterpolator());
        this.f38575qa.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.kuh.CycleSkipView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                CycleSkipView.this.f38561c = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (CycleSkipView.this.f38561c) {
                    CycleSkipView.this.f38561c = false;
                }
            }
        });
        this.f38575qa.start();
    }

    /* JADX INFO: renamed from: vf */
    public void m40335vf(int i, int i2) {
        if (i == 0) {
            return;
        }
        float f = i;
        this.f38580y = f;
        float f2 = i2;
        this.f38566g = f2;
        this.f38565fo = i - i2;
        this.f38562cp = f2 / f;
        m40334vf();
    }
}
