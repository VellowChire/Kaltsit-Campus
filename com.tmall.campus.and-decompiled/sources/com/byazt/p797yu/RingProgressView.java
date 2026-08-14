package com.byazt.p797yu;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 2193})
public class RingProgressView extends View {

    /* JADX INFO: renamed from: a */
    public Paint f50285a;

    /* JADX INFO: renamed from: dt */
    public float f50286dt;

    /* JADX INFO: renamed from: i */
    public ValueAnimator f50287i;

    /* JADX INFO: renamed from: mj */
    public boolean f50288mj;

    /* JADX INFO: renamed from: t */
    public RectF f50289t;

    /* JADX INFO: renamed from: vf */
    public Context f50290vf;

    /* JADX INFO: renamed from: w */
    public int f50291w;

    public RingProgressView(Context context) {
        super(context);
        this.f50291w = 1500;
        this.f50290vf = context;
        Paint paint = new Paint();
        this.f50285a = paint;
        paint.setAntiAlias(true);
        this.f50285a.setStyle(Paint.Style.STROKE);
        this.f50285a.setStrokeWidth(10.0f);
        this.f50285a.setColor(Color.parseColor("#80FFFFFF"));
        this.f50289t = new RectF();
    }

    /* JADX INFO: renamed from: vf */
    public void m53679vf() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f50287i = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f50291w);
        this.f50287i.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.yu.RingProgressView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RingProgressView.this.f50286dt = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RingProgressView.this.requestLayout();
            }
        });
        this.f50287i.start();
    }

    /* JADX INFO: renamed from: a */
    public void m53677a() {
        ValueAnimator valueAnimator = this.f50287i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m53678t() {
        this.f50288mj = true;
        invalidate();
    }

    public void setDuration(int i) {
        this.f50291w = i;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f50288mj) {
            return;
        }
        canvas.drawArc(this.f50289t, 270.0f, this.f50286dt, false, this.f50285a);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f50289t.set(5.0f, 5.0f, i - 5, i2 - 5);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }
}
