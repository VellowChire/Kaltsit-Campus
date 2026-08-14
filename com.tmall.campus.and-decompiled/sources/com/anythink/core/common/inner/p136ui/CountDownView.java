package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes2.dex */
public class CountDownView extends CloseImageView {

    /* JADX INFO: renamed from: a */
    private Paint f14230a;

    /* JADX INFO: renamed from: b */
    private Paint f14231b;

    /* JADX INFO: renamed from: c */
    private Paint f14232c;

    /* JADX INFO: renamed from: d */
    private float f14233d;

    /* JADX INFO: renamed from: e */
    private float f14234e;

    /* JADX INFO: renamed from: f */
    private int f14235f;

    /* JADX INFO: renamed from: g */
    private int f14236g;

    /* JADX INFO: renamed from: h */
    private int f14237h;

    /* JADX INFO: renamed from: i */
    private int f14238i;

    /* JADX INFO: renamed from: j */
    private int f14239j;

    /* JADX INFO: renamed from: k */
    private int f14240k;

    /* JADX INFO: renamed from: l */
    private RectF f14241l;

    /* JADX INFO: renamed from: m */
    private float f14242m;

    /* JADX INFO: renamed from: n */
    private String f14243n;

    /* JADX INFO: renamed from: o */
    private Rect f14244o;

    /* JADX INFO: renamed from: p */
    private long f14245p;

    /* JADX INFO: renamed from: q */
    private float f14246q;

    /* JADX INFO: renamed from: r */
    private Paint.FontMetrics f14247r;

    /* JADX INFO: renamed from: s */
    private Drawable f14248s;

    public CountDownView(Context context) {
        this(context, null);
    }

    public CountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14233d = TypedValue.applyDimension(1, 2.5f, context.getResources().getDisplayMetrics());
        this.f14234e = TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics());
        this.f14235f = Color.parseColor("#66000000");
        this.f14236g = Color.parseColor("#CC000000");
        this.f14237h = -1;
        Paint paint = new Paint();
        this.f14230a = paint;
        paint.setAntiAlias(true);
        this.f14230a.setStrokeCap(Paint.Cap.ROUND);
        this.f14230a.setStyle(Paint.Style.STROKE);
        this.f14230a.setStrokeWidth(this.f14233d);
        Paint paint2 = new Paint(this.f14230a);
        this.f14231b = paint2;
        paint2.setColor(this.f14235f);
        this.f14231b.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.f14232c = paint3;
        paint3.setAntiAlias(true);
        this.f14232c.setTextSize(this.f14234e);
        this.f14232c.setColor(this.f14237h);
        this.f14241l = new RectF();
        this.f14244o = new Rect();
        this.f14245p = -1L;
    }

    /* JADX INFO: renamed from: a */
    private void m11137a(Context context) {
        this.f14233d = TypedValue.applyDimension(1, 2.5f, context.getResources().getDisplayMetrics());
        this.f14234e = TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics());
        this.f14235f = Color.parseColor("#66000000");
        this.f14236g = Color.parseColor("#CC000000");
        this.f14237h = -1;
        Paint paint = new Paint();
        this.f14230a = paint;
        paint.setAntiAlias(true);
        this.f14230a.setStrokeCap(Paint.Cap.ROUND);
        this.f14230a.setStyle(Paint.Style.STROKE);
        this.f14230a.setStrokeWidth(this.f14233d);
        Paint paint2 = new Paint(this.f14230a);
        this.f14231b = paint2;
        paint2.setColor(this.f14235f);
        this.f14231b.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint();
        this.f14232c = paint3;
        paint3.setAntiAlias(true);
        this.f14232c.setTextSize(this.f14234e);
        this.f14232c.setColor(this.f14237h);
        this.f14241l = new RectF();
        this.f14244o = new Rect();
        this.f14245p = -1L;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f14238i = i;
        this.f14239j = i2;
        m11136a();
    }

    /* JADX INFO: renamed from: a */
    private void m11136a() {
        float f = this.f14233d * 0.5f;
        float f2 = 0.0f + f;
        this.f14241l.set(f2, f2, this.f14238i - f, this.f14239j - f);
        this.f14240k = ((int) this.f14241l.width()) >> 1;
    }

    public void setDuration(long j) {
        this.f14245p = j;
        StringBuilder sb = new StringBuilder();
        sb.append(j / 1000);
        this.f14243n = sb.toString();
    }

    public void refresh(long j) {
        long j2 = this.f14245p;
        if (j2 >= 0) {
            this.f14242m = ((j * 1.0f) / j2) * 360.0f;
            StringBuilder sb = new StringBuilder();
            sb.append((int) Math.ceil(j / 1000.0d));
            this.f14243n = sb.toString();
            postInvalidate();
        }
    }

    public void setBgColor(int i) {
        this.f14235f = i;
        this.f14231b.setColor(i);
    }

    public void setUnderRingColor(int i) {
        this.f14236g = i;
    }

    public void setThickInPx(int i) {
        float f = i;
        this.f14233d = f;
        this.f14230a.setStrokeWidth(f);
        m11136a();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f14248s != null && TextUtils.equals("0", this.f14243n)) {
            this.f14248s.setBounds(0, 0, getWidth(), getHeight());
            this.f14248s.draw(canvas);
            return;
        }
        canvas.drawCircle(this.f14241l.centerX(), this.f14241l.centerY(), this.f14240k, this.f14231b);
        this.f14230a.setColor(this.f14236g);
        canvas.drawArc(this.f14241l, 0.0f, 360.0f, false, this.f14230a);
        this.f14230a.setColor(this.f14237h);
        canvas.drawArc(this.f14241l, -90.0f, this.f14242m, false, this.f14230a);
        if (TextUtils.isEmpty(this.f14243n)) {
            return;
        }
        Paint paint = this.f14232c;
        String str = this.f14243n;
        paint.getTextBounds(str, 0, str.length(), this.f14244o);
        this.f14246q = this.f14232c.measureText(this.f14243n);
        this.f14247r = this.f14232c.getFontMetrics();
        String str2 = this.f14243n;
        float fCenterX = this.f14241l.centerX() - (this.f14246q / 2.0f);
        float fCenterY = this.f14241l.centerY();
        Paint.FontMetrics fontMetrics = this.f14247r;
        float f = fontMetrics.bottom;
        canvas.drawText(str2, fCenterX, fCenterY + (((f - fontMetrics.top) / 2.0f) - f), this.f14232c);
    }

    public void refreshToEnd() {
        if (this.f14245p > 0) {
            this.f14242m = 360.0f;
            this.f14243n = "0";
            postInvalidate();
        }
    }

    public void setCountDownEndDrawable(Drawable drawable) {
        this.f14248s = drawable;
        postInvalidate();
    }
}
