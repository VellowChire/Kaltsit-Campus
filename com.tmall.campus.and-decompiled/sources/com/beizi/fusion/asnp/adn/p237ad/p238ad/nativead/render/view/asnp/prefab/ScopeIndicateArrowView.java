package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeIndicateArrowView extends View {

    /* JADX INFO: renamed from: a */
    private final int f22968a;

    /* JADX INFO: renamed from: b */
    private final int f22969b;

    /* JADX INFO: renamed from: c */
    private int f22970c;

    /* JADX INFO: renamed from: d */
    private Paint f22971d;

    /* JADX INFO: renamed from: e */
    private Paint f22972e;

    /* JADX INFO: renamed from: f */
    private double f22973f;

    /* JADX INFO: renamed from: g */
    private double f22974g;

    /* JADX INFO: renamed from: h */
    private int f22975h;

    /* JADX INFO: renamed from: i */
    private int f22976i;

    public ScopeIndicateArrowView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m19781a() {
        Paint paint = new Paint();
        this.f22971d = paint;
        paint.setAntiAlias(true);
        this.f22971d.setDither(true);
        this.f22971d.setStrokeWidth(this.f22970c);
        this.f22971d.setColor(this.f22968a);
        this.f22971d.setStyle(Paint.Style.STROKE);
        this.f22971d.setStrokeCap(Paint.Cap.ROUND);
    }

    /* JADX INFO: renamed from: b */
    private void m19784b() {
        Paint paint = new Paint();
        this.f22972e = paint;
        paint.setAntiAlias(true);
        this.f22972e.setDither(true);
        this.f22972e.setStrokeWidth(this.f22970c);
        this.f22972e.setColor(this.f22969b);
        this.f22972e.setStyle(Paint.Style.STROKE);
        this.f22972e.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        try {
            float f = this.f22970c / 2.0f;
            RectF rectF = new RectF(f, f, getWidth() - (this.f22970c / 2.0f), getHeight() - (this.f22970c / 2.0f));
            canvas.drawArc(rectF, 215.0f, 110.0f, false, this.f22971d);
            double d = this.f22974g;
            if (d >= 0.0d) {
                double d2 = this.f22973f;
                if (d2 > 0.0d) {
                    if (d >= d2) {
                        this.f22974g = d2;
                    }
                    float f2 = (float) (((double) ((float) this.f22974g)) / d2);
                    int i = this.f22975h;
                    if (i == 1) {
                        canvas.drawArc(rectF, 215.0f, f2 * 110.0f, false, this.f22972e);
                    } else if (i == 2) {
                        canvas.drawArc(rectF, 325.0f, (-f2) * 110.0f, false, this.f22972e);
                    } else {
                        canvas.drawArc(rectF, 270.0f, (-f2) * 55.0f, false, this.f22972e);
                        canvas.drawArc(rectF, 270.0f, f2 * 55.0f, false, this.f22972e);
                    }
                }
            }
            int color = Color.parseColor("#CACCCA");
            if (this.f22974g == this.f22973f) {
                color = Color.parseColor("#FFFFFF");
            }
            int i2 = color;
            int width = getWidth();
            int height = getHeight();
            int iMin = (Math.min(width, height) / 2) + (this.f22970c * this.f22976i);
            int i3 = width / 2;
            int i4 = height / 2;
            float fCos = (float) Math.cos(Math.toRadians(45.0d));
            int i5 = this.f22975h;
            if (i5 == 1) {
                m19785b(canvas, i3, i4, fCos, iMin, i2);
            } else {
                if (i5 == 2) {
                    m19782a(canvas, i3, i4, fCos, iMin, i2);
                    return;
                }
                float f3 = iMin;
                m19782a(canvas, i3, i4, fCos, f3, i2);
                m19785b(canvas, i3, i4, fCos, f3, i2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i) + (this.f22970c * 2);
        int size2 = View.MeasureSpec.getSize(i2) + (this.f22970c * 2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    public void setArrowDirection(int i) {
        this.f22975h = i;
    }

    public void setCurrentProgress(double d) {
        this.f22974g = d * 100.0d;
        invalidate();
    }

    public void setLineRadius(int i) {
        this.f22976i = i;
    }

    public void setLineWidth(int i) {
        try {
            this.f22970c = i;
            Paint paint = this.f22971d;
            if (paint != null) {
                paint.setStrokeWidth(i);
            }
            Paint paint2 = this.f22972e;
            if (paint2 != null) {
                paint2.setStrokeWidth(this.f22970c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setMaxProgress(double d) {
        this.f22973f = d * 100.0d;
    }

    public ScopeIndicateArrowView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScopeIndicateArrowView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22968a = Color.parseColor("#CACCCA");
        this.f22969b = Color.parseColor("#FFFFFF");
        this.f22970c = 8;
        this.f22973f = -1.0d;
        this.f22974g = -1.0d;
        this.f22975h = 0;
        this.f22976i = 2;
        m19781a();
        m19784b();
    }

    /* JADX INFO: renamed from: a */
    private void m19782a(Canvas canvas, int i, int i2, float f, float f2, int i3) {
        double d = i / 2;
        double d2 = f * f2;
        float f3 = (float) (d - (0.4d * d2));
        int i4 = i2 / 2;
        double d3 = d2 * 0.2d;
        float f4 = i4;
        m19783a(canvas, true, f3, (float) (((double) i4) - d3), (float) (d - d3), f4, f3, f4, i3);
    }

    /* JADX INFO: renamed from: b */
    private void m19785b(Canvas canvas, int i, int i2, float f, float f2, int i3) {
        double d = ((double) i) * 1.5d;
        double d2 = f * f2;
        float f3 = (float) ((0.4d * d2) + d);
        int i4 = i2 / 2;
        double d3 = d2 * 0.2d;
        float f4 = i4;
        m19783a(canvas, true, f3, (float) (((double) i4) - d3), (float) (d + d3), f4, f3, f4, i3);
    }

    /* JADX INFO: renamed from: a */
    private void m19783a(Canvas canvas, boolean z, float f, float f2, float f3, float f4, float f5, float f6, int i) {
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
