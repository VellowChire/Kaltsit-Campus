package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes2.dex */
public class CountDownCloseView extends CloseImageView {

    /* JADX INFO: renamed from: a */
    private Paint f14219a;

    /* JADX INFO: renamed from: b */
    private Paint f14220b;

    /* JADX INFO: renamed from: c */
    private float f14221c;

    /* JADX INFO: renamed from: d */
    private int f14222d;

    /* JADX INFO: renamed from: e */
    private int f14223e;

    /* JADX INFO: renamed from: f */
    private int f14224f;

    /* JADX INFO: renamed from: g */
    private int f14225g;

    /* JADX INFO: renamed from: h */
    private int f14226h;

    /* JADX INFO: renamed from: i */
    private RectF f14227i;

    /* JADX INFO: renamed from: j */
    private float f14228j;

    /* JADX INFO: renamed from: k */
    private long f14229k;

    public CountDownCloseView(Context context) {
        this(context, null);
    }

    public CountDownCloseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14221c = TypedValue.applyDimension(1, 2.5f, context.getResources().getDisplayMetrics());
        this.f14222d = Color.parseColor("#FF57575A");
        this.f14223e = -1;
        Paint paint = new Paint();
        this.f14219a = paint;
        paint.setAntiAlias(true);
        this.f14219a.setStrokeCap(Paint.Cap.ROUND);
        this.f14219a.setStyle(Paint.Style.STROKE);
        this.f14219a.setStrokeWidth(this.f14221c);
        Paint paint2 = new Paint();
        this.f14220b = paint2;
        paint2.setAntiAlias(true);
        this.f14220b.setColor(this.f14223e);
        this.f14227i = new RectF();
    }

    /* JADX INFO: renamed from: a */
    private void m11135a(Context context) {
        this.f14221c = TypedValue.applyDimension(1, 2.5f, context.getResources().getDisplayMetrics());
        this.f14222d = Color.parseColor("#FF57575A");
        this.f14223e = -1;
        Paint paint = new Paint();
        this.f14219a = paint;
        paint.setAntiAlias(true);
        this.f14219a.setStrokeCap(Paint.Cap.ROUND);
        this.f14219a.setStyle(Paint.Style.STROKE);
        this.f14219a.setStrokeWidth(this.f14221c);
        Paint paint2 = new Paint();
        this.f14220b = paint2;
        paint2.setAntiAlias(true);
        this.f14220b.setColor(this.f14223e);
        this.f14227i = new RectF();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f14224f = i;
        this.f14225g = i2;
        m11134a();
    }

    /* JADX INFO: renamed from: a */
    private void m11134a() {
        float f = this.f14221c * 0.5f;
        float f2 = 0.0f + f;
        this.f14227i.set(f2, f2, this.f14224f - f, this.f14225g - f);
        this.f14226h = ((int) this.f14227i.width()) >> 1;
    }

    public void setDuration(long j) {
        this.f14229k = j;
    }

    public void refresh(long j) {
        long j2 = this.f14229k;
        if (j2 > 0) {
            this.f14228j = ((j * 1.0f) / j2) * 360.0f;
            postInvalidate();
        }
    }

    public void setUnderRingColor(int i) {
        this.f14222d = i;
    }

    public void setThickInPx(int i) {
        float f = i;
        this.f14221c = f;
        this.f14219a.setStrokeWidth(f);
        m11134a();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f14228j < 360.0f) {
            this.f14219a.setColor(this.f14222d);
            canvas.drawArc(this.f14227i, 0.0f, 360.0f, false, this.f14219a);
            this.f14219a.setColor(this.f14223e);
            canvas.drawArc(this.f14227i, -90.0f, this.f14228j, false, this.f14219a);
        }
    }
}
