package com.beizi.fusion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import com.beizi.fusion.C5985R;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class CircleProgressView extends View {

    /* JADX INFO: renamed from: a */
    private Paint f27192a;

    /* JADX INFO: renamed from: b */
    private Paint f27193b;

    /* JADX INFO: renamed from: c */
    private Paint f27194c;

    /* JADX INFO: renamed from: d */
    private Paint f27195d;

    /* JADX INFO: renamed from: e */
    private int f27196e;

    /* JADX INFO: renamed from: f */
    private int f27197f;

    /* JADX INFO: renamed from: g */
    private int f27198g;

    /* JADX INFO: renamed from: h */
    private int f27199h;

    /* JADX INFO: renamed from: i */
    private float f27200i;

    /* JADX INFO: renamed from: j */
    private float f27201j;

    /* JADX INFO: renamed from: k */
    private float f27202k;

    /* JADX INFO: renamed from: l */
    private int f27203l;

    /* JADX INFO: renamed from: m */
    private int f27204m;

    /* JADX INFO: renamed from: n */
    private float f27205n;

    /* JADX INFO: renamed from: o */
    private float f27206o;

    /* JADX INFO: renamed from: p */
    private int f27207p;

    /* JADX INFO: renamed from: q */
    private int f27208q;

    /* JADX INFO: renamed from: r */
    private float f27209r;

    public CircleProgressView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m25407a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C5985R.styleable.BeiZiCircleProgressViewStyle, 0, 0);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float fApplyDimension = TypedValue.applyDimension(1, 18.0f, displayMetrics);
        float fApplyDimension2 = TypedValue.applyDimension(1, 4.0f, displayMetrics);
        this.f27209r = TypedValue.applyDimension(1, 50.0f, displayMetrics);
        this.f27200i = typedArrayObtainStyledAttributes.getDimension(C5985R.styleable.BeiZiCircleProgressViewStyle_adScopeRadius, fApplyDimension);
        this.f27202k = typedArrayObtainStyledAttributes.getDimension(C5985R.styleable.BeiZiCircleProgressViewStyle_adScopeStrokeWidth, fApplyDimension2);
        this.f27196e = typedArrayObtainStyledAttributes.getColor(C5985R.styleable.BeiZiCircleProgressViewStyle_adScopeCircleColor, 0);
        this.f27197f = typedArrayObtainStyledAttributes.getColor(C5985R.styleable.BeiZiCircleProgressViewStyle_adScopeRingColor, -41216);
        this.f27198g = typedArrayObtainStyledAttributes.getColor(C5985R.styleable.BeiZiCircleProgressViewStyle_adScopeTextColor, -1);
        this.f27199h = typedArrayObtainStyledAttributes.getColor(C5985R.styleable.BeiZiCircleProgressViewStyle_adScopeRingBgColor, 1589427388);
        this.f27201j = this.f27200i + (this.f27202k / 2.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f27203l = getWidth() / 2;
        int height = getHeight() / 2;
        this.f27204m = height;
        canvas.drawCircle(this.f27203l, height, this.f27200i, this.f27192a);
        RectF rectF = new RectF();
        float f = this.f27203l;
        float f2 = this.f27201j;
        float f3 = f - f2;
        rectF.left = f3;
        float f4 = this.f27204m - f2;
        rectF.top = f4;
        float f5 = f2 * 2.0f;
        rectF.right = f3 + f5;
        rectF.bottom = f5 + f4;
        canvas.drawArc(rectF, 0.0f, 360.0f, false, this.f27194c);
        if (this.f27208q > 0) {
            RectF rectF2 = new RectF();
            float f6 = this.f27203l;
            float f7 = this.f27201j;
            float f8 = f6 - f7;
            rectF2.left = f8;
            float f9 = this.f27204m - f7;
            rectF2.top = f9;
            float f10 = f7 * 2.0f;
            rectF2.right = f8 + f10;
            rectF2.bottom = f10 + f9;
            canvas.drawArc(rectF2, -90.0f, (this.f27208q / this.f27207p) * 360.0f, false, this.f27193b);
            float fMeasureText = this.f27195d.measureText("跳过", 0, 2);
            this.f27205n = fMeasureText;
            canvas.drawText("跳过", this.f27203l - (fMeasureText / 2.0f), this.f27204m + (this.f27206o / 4.0f), this.f27195d);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            size = (int) (getPaddingLeft() + this.f27209r + getPaddingRight());
        }
        if (mode2 != 1073741824) {
            size2 = (int) (getPaddingTop() + this.f27209r + getPaddingBottom());
        }
        setMeasuredDimension(size, size2);
    }

    public void setProgress(int i) {
        this.f27208q = i;
        postInvalidate();
    }

    public CircleProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27207p = 100;
        m25407a(context, attributeSet);
        m25406a();
    }

    /* JADX INFO: renamed from: a */
    private void m25406a() {
        Paint paint = new Paint();
        this.f27192a = paint;
        paint.setAntiAlias(true);
        this.f27192a.setColor(this.f27196e);
        Paint paint2 = this.f27192a;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f27194c = paint3;
        paint3.setAntiAlias(true);
        this.f27194c.setColor(this.f27199h);
        Paint paint4 = this.f27194c;
        Paint.Style style2 = Paint.Style.STROKE;
        paint4.setStyle(style2);
        this.f27194c.setStrokeWidth(this.f27202k);
        Paint paint5 = new Paint();
        this.f27193b = paint5;
        paint5.setAntiAlias(true);
        this.f27193b.setColor(this.f27197f);
        this.f27193b.setStyle(style2);
        this.f27193b.setStrokeWidth(this.f27202k);
        this.f27193b.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.f27195d = paint6;
        paint6.setAntiAlias(true);
        this.f27195d.setStyle(style);
        this.f27195d.setColor(this.f27198g);
        this.f27195d.setTextSize((this.f27200i * 3.0f) / 5.0f);
        this.f27195d.setShadowLayer(2.0f, 1.0f, 1.0f, Color.parseColor("#000000"));
        Paint.FontMetrics fontMetrics = this.f27195d.getFontMetrics();
        this.f27206o = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
    }
}
