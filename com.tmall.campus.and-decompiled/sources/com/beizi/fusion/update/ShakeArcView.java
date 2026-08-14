package com.beizi.fusion.update;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.beizi.fusion.AbstractC6396mh;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ShakeArcView extends View {

    /* JADX INFO: renamed from: a */
    private int f26667a;

    /* JADX INFO: renamed from: b */
    private int f26668b;

    /* JADX INFO: renamed from: c */
    private int f26669c;

    /* JADX INFO: renamed from: d */
    private Paint f26670d;

    /* JADX INFO: renamed from: e */
    private Paint f26671e;

    /* JADX INFO: renamed from: f */
    private double f26672f;

    /* JADX INFO: renamed from: g */
    private double f26673g;

    /* JADX INFO: renamed from: h */
    private int f26674h;

    /* JADX INFO: renamed from: i */
    private int f26675i;

    public ShakeArcView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m24814a() {
        Paint paint = new Paint();
        this.f26670d = paint;
        paint.setAntiAlias(true);
        this.f26670d.setDither(true);
        this.f26670d.setStrokeWidth(this.f26669c);
        this.f26670d.setColor(this.f26667a);
        this.f26670d.setStyle(Paint.Style.STROKE);
        this.f26670d.setStrokeCap(Paint.Cap.ROUND);
    }

    /* JADX INFO: renamed from: b */
    private void m24816b() {
        Paint paint = new Paint();
        this.f26671e = paint;
        paint.setAntiAlias(true);
        this.f26671e.setDither(true);
        this.f26671e.setStrokeWidth(this.f26669c);
        this.f26671e.setColor(this.f26668b);
        this.f26671e.setStyle(Paint.Style.STROKE);
        this.f26671e.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        try {
            int i = this.f26669c;
            RectF rectF = new RectF(i / 2, i / 2, getWidth() - (this.f26669c / 2), getHeight() - (this.f26669c / 2));
            canvas.drawArc(rectF, 215.0f, 110.0f, false, this.f26670d);
            double d = this.f26673g;
            if (d >= 0.0d) {
                double d2 = this.f26672f;
                if (d2 > 0.0d) {
                    if (d >= d2) {
                        this.f26673g = d2;
                    }
                    float f = (float) (((double) ((float) this.f26673g)) / d2);
                    AbstractC6396mh.m23009b("sweepAngle", "sweepAngle:" + f + ",mMaxProgress:" + this.f26672f + ",mCurrentProgress:" + this.f26673g);
                    int i2 = this.f26674h;
                    if (i2 == 1) {
                        canvas.drawArc(rectF, 215.0f, f * 110.0f, false, this.f26671e);
                    } else if (i2 == 2) {
                        canvas.drawArc(rectF, 325.0f, (-f) * 110.0f, false, this.f26671e);
                    } else {
                        canvas.drawArc(rectF, 270.0f, (-f) * 55.0f, false, this.f26671e);
                        canvas.drawArc(rectF, 270.0f, f * 55.0f, false, this.f26671e);
                    }
                }
            }
            int color = Color.parseColor("#CACCCA");
            if (this.f26673g == this.f26672f) {
                color = Color.parseColor("#FFFFFF");
            }
            int i3 = color;
            int width = getWidth();
            int height = getHeight();
            int iMin = (Math.min(width, height) / 2) + (this.f26669c * this.f26675i);
            int i4 = width / 2;
            int i5 = height / 2;
            float fCos = (float) Math.cos(Math.toRadians(45.0d));
            int i6 = this.f26674h;
            if (i6 == 1) {
                double d3 = ((double) i4) * 1.5d;
                double d4 = fCos * iMin;
                float f2 = (float) ((0.4d * d4) + d3);
                double d5 = d4 * 0.2d;
                float f3 = i5 / 2;
                m24815a(canvas, true, f2, (float) (((double) (i5 / 2)) - d5), (float) (d3 + d5), f3, f2, f3, i3);
                return;
            }
            if (i6 == 2) {
                double d6 = fCos * iMin;
                float f4 = (float) (((double) (i4 / 2)) - (0.4d * d6));
                double d7 = d6 * 0.2d;
                float f5 = i5 / 2;
                m24815a(canvas, true, f4, (float) (((double) (i5 / 2)) - d7), (float) (((double) (i4 / 2)) - d7), f5, f4, f5, i3);
                return;
            }
            double d8 = fCos * iMin;
            double d9 = d8 * 0.4d;
            float f6 = (float) (((double) (i4 / 2)) - d9);
            double d10 = d8 * 0.2d;
            float f7 = i5 / 2;
            m24815a(canvas, true, f6, (float) (((double) (i5 / 2)) - d10), (float) (((double) (i4 / 2)) - d10), f7, f6, f7, i3);
            double d11 = ((double) i4) * 1.5d;
            float f8 = (float) (d11 + d9);
            float f9 = i5 / 2;
            m24815a(canvas, true, f8, (float) (((double) (i5 / 2)) - d10), (float) (d11 + d10), f9, f8, f9, i3);
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i) + (this.f26669c * 2);
        int size2 = View.MeasureSpec.getSize(i2) + (this.f26669c * 2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    public ShakeArcView setArrowDirection(int i) {
        this.f26674h = i;
        return this;
    }

    public ShakeArcView setCurrentProgress(double d) {
        this.f26673g = d * 100.0d;
        invalidate();
        return this;
    }

    public void setLineRadius(int i) {
        this.f26675i = i;
    }

    public void setLineWidth(int i) {
        try {
            this.f26669c = i;
            Paint paint = this.f26670d;
            if (paint != null) {
                paint.setStrokeWidth(i);
            }
            Paint paint2 = this.f26671e;
            if (paint2 != null) {
                paint2.setStrokeWidth(this.f26669c);
            }
        } catch (Exception unused) {
        }
    }

    public ShakeArcView setMaxProgress(double d) {
        this.f26672f = d * 100.0d;
        return this;
    }

    public ShakeArcView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShakeArcView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26667a = Color.parseColor("#CACCCA");
        this.f26668b = Color.parseColor("#FFFFFF");
        this.f26669c = 6;
        this.f26672f = -1.0d;
        this.f26673g = -1.0d;
        this.f26674h = 0;
        this.f26675i = 2;
        m24814a();
        m24816b();
    }

    /* JADX INFO: renamed from: a */
    private void m24815a(Canvas canvas, boolean z, float f, float f2, float f3, float f4, float f5, float f6, int i) {
        try {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(i);
            if (z) {
                paint.setStyle(Paint.Style.FILL);
            } else {
                paint.setStyle(Paint.Style.STROKE);
            }
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            path.lineTo(f5, f6);
            path.lineTo(f, f2);
            path.close();
            canvas.drawPath(path, paint);
        } catch (Exception unused) {
        }
    }
}
