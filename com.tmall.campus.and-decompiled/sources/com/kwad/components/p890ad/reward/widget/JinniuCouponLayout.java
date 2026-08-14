package com.kwad.components.p890ad.reward.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.C14385R;

/* JADX INFO: loaded from: classes5.dex */
public class JinniuCouponLayout extends LinearLayout {

    /* JADX INFO: renamed from: EW */
    private float f57694EW;

    /* JADX INFO: renamed from: EX */
    private Rect f57695EX;

    /* JADX INFO: renamed from: EY */
    private RectF f57696EY;

    /* JADX INFO: renamed from: EZ */
    private RectF f57697EZ;

    /* JADX INFO: renamed from: Fa */
    private RectF f57698Fa;

    /* JADX INFO: renamed from: Fb */
    private RectF f57699Fb;

    /* JADX INFO: renamed from: Fc */
    private Path f57700Fc;

    @ColorInt
    private int endColor;
    private Paint mPaint;
    private float mRadius;

    @ColorInt
    private int startColor;

    public JinniuCouponLayout(Context context) {
        super(context);
        this.mPaint = new Paint();
        this.f57694EW = 4.0f;
        this.mRadius = 10.0f;
        this.f57695EX = new Rect();
        this.f57696EY = new RectF();
        this.f57697EZ = new RectF();
        this.f57698Fa = new RectF();
        this.f57699Fb = new RectF();
        this.f57700Fc = new Path();
        this.startColor = Color.parseColor("#FFFE3666");
        this.endColor = Color.parseColor("#FFFD7200");
        m62163a(context, null, 0);
    }

    public JinniuCouponLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPaint = new Paint();
        this.f57694EW = 4.0f;
        this.mRadius = 10.0f;
        this.f57695EX = new Rect();
        this.f57696EY = new RectF();
        this.f57697EZ = new RectF();
        this.f57698Fa = new RectF();
        this.f57699Fb = new RectF();
        this.f57700Fc = new Path();
        this.startColor = Color.parseColor("#FFFE3666");
        this.endColor = Color.parseColor("#FFFD7200");
        m62163a(context, attributeSet, 0);
    }

    public JinniuCouponLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint = new Paint();
        this.f57694EW = 4.0f;
        this.mRadius = 10.0f;
        this.f57695EX = new Rect();
        this.f57696EY = new RectF();
        this.f57697EZ = new RectF();
        this.f57698Fa = new RectF();
        this.f57699Fb = new RectF();
        this.f57700Fc = new Path();
        this.startColor = Color.parseColor("#FFFE3666");
        this.endColor = Color.parseColor("#FFFD7200");
        m62163a(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public JinniuCouponLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mPaint = new Paint();
        this.f57694EW = 4.0f;
        this.mRadius = 10.0f;
        this.f57695EX = new Rect();
        this.f57696EY = new RectF();
        this.f57697EZ = new RectF();
        this.f57698Fa = new RectF();
        this.f57699Fb = new RectF();
        this.f57700Fc = new Path();
        this.startColor = Color.parseColor("#FFFE3666");
        this.endColor = Color.parseColor("#FFFD7200");
        m62163a(context, attributeSet, i);
    }

    /* JADX INFO: renamed from: a */
    private void m62163a(Context context, @Nullable AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_JinniuCouponLayout, i, 0);
        this.mRadius = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_JinniuCouponLayout_ksad_outerRadius, 4.0f);
        this.f57694EW = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_JinniuCouponLayout_ksad_verticalRadius, 10.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.mPaint.setAntiAlias(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.f57695EX.setEmpty();
        getDrawingRect(this.f57695EX);
        this.f57696EY.set(this.f57695EX);
        if (getChildCount() > 1) {
            View childAt = getChildAt(0);
            RectF rectF = this.f57697EZ;
            if (rectF == null) {
                this.f57697EZ = new RectF();
            } else {
                rectF.setEmpty();
            }
            RectF rectF2 = this.f57698Fa;
            if (rectF2 == null) {
                this.f57698Fa = new RectF();
            } else {
                rectF2.setEmpty();
            }
            float measuredWidth = childAt.getMeasuredWidth();
            Rect rect = this.f57695EX;
            float f = rect.left + measuredWidth;
            RectF rectF3 = this.f57697EZ;
            int i = rect.top;
            float f2 = this.f57694EW;
            rectF3.set(f, i - f2, (2.0f * f2) + f, i + f2);
            RectF rectF4 = this.f57698Fa;
            RectF rectF5 = this.f57697EZ;
            float f3 = rectF5.left;
            int i2 = this.f57695EX.bottom;
            float f4 = this.f57694EW;
            rectF4.set(f3, i2 - f4, rectF5.right, i2 + f4);
            m62164a(this.f57700Fc, this.f57696EY, this.f57697EZ, this.f57698Fa);
            setGradientPaint(this.f57696EY);
            canvas.drawPath(this.f57700Fc, this.mPaint);
        }
        super.dispatchDraw(canvas);
    }

    private void setGradientPaint(RectF rectF) {
        this.mPaint.setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, this.startColor, this.endColor, Shader.TileMode.CLAMP));
    }

    /* JADX INFO: renamed from: a */
    private void m62164a(Path path, RectF rectF, RectF rectF2, RectF rectF3) {
        path.reset();
        RectF rectF4 = this.f57696EY;
        path.moveTo(rectF4.left, rectF4.top + this.mRadius);
        this.f57699Fb.set(rectF);
        RectF rectF5 = this.f57699Fb;
        float f = rectF5.top;
        float f2 = this.mRadius;
        rectF5.bottom = f + (f2 * 2.0f);
        rectF5.right = rectF5.left + (f2 * 2.0f);
        path.arcTo(rectF5, 180.0f, 90.0f);
        path.lineTo(rectF2.left, rectF2.top);
        path.arcTo(rectF2, -180.0f, -180.0f);
        path.lineTo(rectF.width() - this.mRadius, rectF.top);
        this.f57699Fb.set(rectF);
        RectF rectF6 = this.f57699Fb;
        float f3 = rectF6.right;
        float f4 = this.mRadius;
        rectF6.left = f3 - (f4 * 2.0f);
        rectF6.bottom = rectF6.top + (f4 * 2.0f);
        path.arcTo(rectF6, 270.0f, 90.0f);
        this.f57699Fb.set(rectF);
        RectF rectF7 = this.f57699Fb;
        float f5 = rectF7.right;
        float f6 = this.mRadius;
        rectF7.left = f5 - (f6 * 2.0f);
        rectF7.top = rectF7.bottom - (f6 * 2.0f);
        path.arcTo(rectF7, 0.0f, 90.0f);
        path.lineTo(rectF3.right, rectF3.bottom);
        path.arcTo(rectF3, 0.0f, -180.0f);
        path.lineTo(rectF.left + this.mRadius, rectF.bottom);
        this.f57699Fb.set(rectF);
        RectF rectF8 = this.f57699Fb;
        float f7 = rectF8.left;
        float f8 = this.mRadius;
        rectF8.right = f7 + (f8 * 2.0f);
        rectF8.top = rectF8.bottom - (f8 * 2.0f);
        path.arcTo(rectF8, 90.0f, 90.0f);
    }
}
