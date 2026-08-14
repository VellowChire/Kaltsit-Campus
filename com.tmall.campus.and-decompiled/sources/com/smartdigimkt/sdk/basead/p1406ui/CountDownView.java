package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes6.dex */
public class CountDownView extends CloseImageView {

    /* JADX INFO: renamed from: d */
    public final Paint f69198d;

    /* JADX INFO: renamed from: e */
    public final Paint f69199e;

    /* JADX INFO: renamed from: f */
    public final Paint f69200f;

    /* JADX INFO: renamed from: g */
    public float f69201g;

    /* JADX INFO: renamed from: h */
    public final float f69202h;

    /* JADX INFO: renamed from: i */
    public int f69203i;

    /* JADX INFO: renamed from: j */
    public int f69204j;

    /* JADX INFO: renamed from: k */
    public final int f69205k;

    /* JADX INFO: renamed from: l */
    public int f69206l;

    /* JADX INFO: renamed from: m */
    public int f69207m;

    /* JADX INFO: renamed from: n */
    public int f69208n;

    /* JADX INFO: renamed from: o */
    public final RectF f69209o;

    /* JADX INFO: renamed from: p */
    public float f69210p;

    /* JADX INFO: renamed from: q */
    public String f69211q;

    /* JADX INFO: renamed from: r */
    public long f69212r;

    /* JADX INFO: renamed from: s */
    public float f69213s;

    /* JADX INFO: renamed from: t */
    public final Paint.FontMetrics f69214t;

    /* JADX INFO: renamed from: u */
    public Drawable f69215u;

    public CountDownView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        String str;
        super.onDraw(canvas);
        if (this.f69215u != null && (str = this.f69211q) != null && str.length() == 1 && this.f69211q.charAt(0) == '0') {
            this.f69215u.setBounds(0, 0, getWidth(), getHeight());
            this.f69215u.draw(canvas);
            return;
        }
        canvas.drawCircle(this.f69209o.centerX(), this.f69209o.centerY(), this.f69208n, this.f69199e);
        this.f69198d.setColor(this.f69204j);
        canvas.drawArc(this.f69209o, 0.0f, 360.0f, false, this.f69198d);
        this.f69198d.setColor(this.f69205k);
        canvas.drawArc(this.f69209o, -90.0f, this.f69210p, false, this.f69198d);
        if (TextUtils.isEmpty(this.f69211q)) {
            return;
        }
        float fCenterY = this.f69209o.centerY();
        Paint.FontMetrics fontMetrics = this.f69214t;
        float f = fontMetrics.bottom;
        canvas.drawText(this.f69211q, this.f69209o.centerX() - (this.f69213s / 2.0f), (((f - fontMetrics.top) / 2.0f) - f) + fCenterY, this.f69200f);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f69206l = i;
        this.f69207m = i2;
        float f = this.f69201g * 0.5f;
        float f2 = 0.0f + f;
        this.f69209o.set(f2, f2, i - f, i2 - f);
        this.f69208n = ((int) this.f69209o.width()) >> 1;
    }

    public void refresh(long j) {
        try {
            long j2 = this.f69212r;
            if (j2 <= 0) {
                if (j2 == 0) {
                    this.f69210p = 360.0f;
                    this.f69211q = "0";
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        invalidate();
                        return;
                    } else {
                        postInvalidate();
                        return;
                    }
                }
                return;
            }
            this.f69210p = (int) ((360 * j) / j2);
            int iCeil = (int) Math.ceil((j2 - j) / 1000.0d);
            String str = this.f69211q;
            if (str == null || !str.equals(String.valueOf(iCeil))) {
                String strValueOf = String.valueOf(iCeil);
                this.f69211q = strValueOf;
                this.f69213s = this.f69200f.measureText(strValueOf);
            }
            if (Looper.getMainLooper() == Looper.myLooper()) {
                invalidate();
            } else {
                postInvalidate();
            }
        } catch (Throwable unused) {
        }
    }

    public void refreshToEnd() {
        if (this.f69212r > 0) {
            this.f69210p = 360.0f;
            this.f69211q = "0";
            if (Looper.getMainLooper() == Looper.myLooper()) {
                invalidate();
            } else {
                postInvalidate();
            }
        }
    }

    public void setBgColor(int i) {
        this.f69203i = i;
        this.f69199e.setColor(i);
    }

    public void setCountDownEndDrawable(Drawable drawable) {
        this.f69215u = drawable;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    public void setDuration(long j) {
        this.f69212r = j;
        this.f69211q = (j / 1000) + "";
    }

    public void setThickInPx(int i) {
        float f = i;
        this.f69201g = f;
        this.f69198d.setStrokeWidth(f);
        float f2 = this.f69201g * 0.5f;
        float f3 = 0.0f + f2;
        this.f69209o.set(f3, f3, this.f69206l - f2, this.f69207m - f2);
        this.f69208n = ((int) this.f69209o.width()) >> 1;
    }

    public void setUnderRingColor(int i) {
        this.f69204j = i;
    }

    public CountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69201g = TypedValue.applyDimension(1, 2.5f, context.getResources().getDisplayMetrics());
        float fApplyDimension = TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics());
        this.f69202h = fApplyDimension;
        this.f69203i = Color.parseColor("#66000000");
        this.f69204j = Color.parseColor("#CC000000");
        this.f69205k = -1;
        Paint paint = new Paint();
        this.f69198d = paint;
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f69201g);
        Paint paint2 = new Paint(paint);
        this.f69199e = paint2;
        paint2.setColor(this.f69203i);
        paint2.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.f69200f = paint3;
        paint3.setAntiAlias(true);
        paint3.setTextSize(fApplyDimension);
        paint3.setColor(-1);
        this.f69214t = paint3.getFontMetrics();
        this.f69209o = new RectF();
        new Rect();
        this.f69212r = -1L;
    }
}
