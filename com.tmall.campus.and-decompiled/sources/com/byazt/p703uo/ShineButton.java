package com.byazt.p703uo;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 1346})
public class ShineButton extends Button {

    /* JADX INFO: renamed from: a */
    public LinearGradient f46243a;

    /* JADX INFO: renamed from: dt */
    public float f46244dt;

    /* JADX INFO: renamed from: i */
    public ValueAnimator f46245i;

    /* JADX INFO: renamed from: t */
    public Matrix f46246t;

    /* JADX INFO: renamed from: vf */
    public Paint f46247vf;

    /* JADX INFO: renamed from: w */
    public float f46248w;

    public ShineButton(Context context) {
        super(context);
        this.f46247vf = new Paint(1);
        this.f46246t = new Matrix();
        this.f46244dt = 0.0f;
        this.f46248w = 0.3f;
        m49938vf(context);
    }

    /* JADX INFO: renamed from: vf */
    private void m49938vf(Context context) {
        this.f46247vf.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        this.f46247vf.setColor(-1);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i2 * this.f46248w;
        float f2 = -f;
        LinearGradient linearGradient = new LinearGradient(f2, f2, f, f, new int[]{0, Color.parseColor("#88ffffff"), Color.parseColor("#88ffffff"), 0}, new float[]{0.0f, 0.2f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
        this.f46243a = linearGradient;
        this.f46247vf.setShader(linearGradient);
        m49937vf();
    }

    /* JADX INFO: renamed from: vf */
    private void m49937vf() {
        ValueAnimator valueAnimator = this.f46245i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f46245i.removeAllListeners();
            this.f46245i.removeAllUpdateListeners();
            this.f46245i = null;
        }
        float fSqrt = (float) Math.sqrt((getWidth() * getWidth()) + (getHeight() * getHeight()));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-fSqrt, fSqrt);
        this.f46245i = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(2000L);
        this.f46245i.setRepeatCount(-1);
        this.f46245i.setInterpolator(new LinearInterpolator());
        this.f46245i.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.uo.ShineButton.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ShineButton.this.f46244dt = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                ShineButton.this.invalidate();
            }
        });
        this.f46245i.start();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Matrix matrix = this.f46246t;
        float f = this.f46244dt;
        matrix.setTranslate(f, f);
        this.f46243a.setLocalMatrix(this.f46246t);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.f46247vf);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f46245i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f46245i.removeAllListeners();
            this.f46245i.removeAllUpdateListeners();
            this.f46245i = null;
        }
    }
}
