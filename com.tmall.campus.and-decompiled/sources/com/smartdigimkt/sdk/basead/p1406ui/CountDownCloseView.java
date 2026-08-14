package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes6.dex */
public class CountDownCloseView extends CloseImageView {

    /* JADX INFO: renamed from: d */
    public final Paint f69188d;

    /* JADX INFO: renamed from: e */
    public final Paint f69189e;

    /* JADX INFO: renamed from: f */
    public float f69190f;

    /* JADX INFO: renamed from: g */
    public int f69191g;

    /* JADX INFO: renamed from: h */
    public final int f69192h;

    /* JADX INFO: renamed from: i */
    public int f69193i;

    /* JADX INFO: renamed from: j */
    public int f69194j;

    /* JADX INFO: renamed from: k */
    public final RectF f69195k;

    /* JADX INFO: renamed from: l */
    public float f69196l;

    /* JADX INFO: renamed from: m */
    public long f69197m;

    public CountDownCloseView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f69196l < 360.0f) {
            this.f69188d.setColor(this.f69191g);
            canvas.drawArc(this.f69195k, 0.0f, 360.0f, false, this.f69188d);
            this.f69188d.setColor(this.f69192h);
            canvas.drawArc(this.f69195k, -90.0f, this.f69196l, false, this.f69188d);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f69193i = i;
        this.f69194j = i2;
        float f = this.f69190f * 0.5f;
        float f2 = 0.0f + f;
        this.f69195k.set(f2, f2, i - f, i2 - f);
        this.f69195k.width();
    }

    public void refresh(long j) {
        long j2 = this.f69197m;
        if (j2 > 0) {
            this.f69196l = ((j * 1.0f) / j2) * 360.0f;
            if (Looper.getMainLooper() == Looper.myLooper()) {
                invalidate();
            } else {
                postInvalidate();
            }
        }
    }

    public void setDuration(long j) {
        this.f69197m = j;
    }

    public void setThickInPx(int i) {
        float f = i;
        this.f69190f = f;
        this.f69188d.setStrokeWidth(f);
        float f2 = this.f69190f * 0.5f;
        float f3 = 0.0f + f2;
        this.f69195k.set(f3, f3, this.f69193i - f2, this.f69194j - f2);
        this.f69195k.width();
    }

    public void setUnderRingColor(int i) {
        this.f69191g = i;
    }

    public CountDownCloseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69190f = TypedValue.applyDimension(1, 2.5f, context.getResources().getDisplayMetrics());
        this.f69191g = Color.parseColor("#FF57575A");
        this.f69192h = -1;
        Paint paint = new Paint();
        this.f69188d = paint;
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f69190f);
        Paint paint2 = new Paint();
        this.f69189e = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-1);
        this.f69195k = new RectF();
    }
}
