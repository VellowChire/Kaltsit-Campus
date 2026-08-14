package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScrollArcView extends View {

    /* JADX INFO: renamed from: a */
    private Path f27263a;

    /* JADX INFO: renamed from: b */
    private Path f27264b;

    /* JADX INFO: renamed from: c */
    private Paint f27265c;

    /* JADX INFO: renamed from: d */
    private Paint f27266d;

    /* JADX INFO: renamed from: e */
    private float f27267e;

    /* JADX INFO: renamed from: f */
    private float f27268f;

    /* JADX INFO: renamed from: g */
    private float f27269g;

    /* JADX INFO: renamed from: h */
    private int f27270h;

    /* JADX INFO: renamed from: i */
    private int f27271i;

    /* JADX INFO: renamed from: j */
    private int f27272j;

    public ScrollArcView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27267e = 100.0f;
        this.f27268f = 0.0f;
        this.f27269g = 0.0f;
        m25435f();
    }

    /* JADX INFO: renamed from: a */
    private void m25430a() {
        float f = this.f27270h / 2.0f;
        float f2 = this.f27271i / 2.0f;
        float fMin = Math.min(r0, r3) / 2.0f;
        this.f27263a.reset();
        this.f27264b.reset();
        Path path = this.f27264b;
        Path.Direction direction = Path.Direction.CW;
        path.addCircle(f, f2, fMin, direction);
        this.f27263a.addCircle(f, f2, fMin, direction);
    }

    /* JADX INFO: renamed from: b */
    private void m25431b() {
        float f = (this.f27271i - ((this.f27267e + 10.0f) / 2.0f)) - this.f27269g;
        this.f27263a.moveTo(0.0f, f);
        Path path = this.f27263a;
        float f2 = this.f27270h;
        path.quadTo(f2 / 2.0f, this.f27267e + f, f2, f);
        this.f27264b.moveTo(0.0f, f);
        Path path2 = this.f27264b;
        float f3 = this.f27270h;
        path2.quadTo(f3 / 2.0f, this.f27267e + f, f3, f);
        this.f27264b.lineTo(this.f27270h, 0.0f);
        this.f27264b.lineTo(0.0f, 0.0f);
        this.f27264b.close();
    }

    /* JADX INFO: renamed from: c */
    private void m25432c() {
        float f = (this.f27270h - ((this.f27267e + 10.0f) / 2.0f)) - this.f27268f;
        this.f27263a.moveTo(f, 0.0f);
        Path path = this.f27263a;
        float f2 = f - this.f27267e;
        float f3 = this.f27271i;
        path.quadTo(f2, f3 / 2.0f, f, f3);
        this.f27264b.moveTo(f, 0.0f);
        Path path2 = this.f27264b;
        float f4 = f - this.f27267e;
        float f5 = this.f27271i;
        path2.quadTo(f4, f5 / 2.0f, f, f5);
        this.f27264b.lineTo(this.f27270h, this.f27271i);
        this.f27264b.lineTo(this.f27270h, 0.0f);
        this.f27264b.close();
    }

    /* JADX INFO: renamed from: d */
    private void m25433d() {
        float f = ((this.f27267e + 10.0f) / 2.0f) + this.f27268f;
        this.f27263a.moveTo(f, 0.0f);
        Path path = this.f27263a;
        float f2 = this.f27267e + f;
        float f3 = this.f27271i;
        path.quadTo(f2, f3 / 2.0f, f, f3);
        this.f27264b.moveTo(f, 0.0f);
        Path path2 = this.f27264b;
        float f4 = this.f27267e + f;
        float f5 = this.f27271i;
        path2.quadTo(f4, f5 / 2.0f, f, f5);
        this.f27264b.lineTo(0.0f, this.f27271i);
        this.f27264b.lineTo(0.0f, 0.0f);
        this.f27264b.close();
    }

    /* JADX INFO: renamed from: e */
    private void m25434e() {
        float f = ((this.f27267e + 10.0f) / 2.0f) + this.f27269g;
        this.f27263a.moveTo(0.0f, f);
        Path path = this.f27263a;
        float f2 = this.f27270h;
        path.quadTo(f2 / 2.0f, f - this.f27267e, f2, f);
        this.f27264b.moveTo(0.0f, f);
        Path path2 = this.f27264b;
        float f3 = this.f27270h;
        path2.quadTo(f3 / 2.0f, f - this.f27267e, f3, f);
        this.f27264b.lineTo(this.f27270h, this.f27271i);
        this.f27264b.lineTo(0.0f, this.f27271i);
        this.f27264b.close();
    }

    /* JADX INFO: renamed from: f */
    private void m25435f() {
        float fApplyDimension = TypedValue.applyDimension(1, this.f27267e, getResources().getDisplayMetrics());
        this.f27267e = fApplyDimension;
        this.f27271i = ((int) fApplyDimension) + 10;
        Paint paint = new Paint();
        this.f27265c = paint;
        paint.setColor(Color.parseColor("#E5E5E5"));
        this.f27265c.setStyle(Paint.Style.STROKE);
        this.f27265c.setStrokeWidth(8.0f);
        this.f27265c.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f27266d = paint2;
        paint2.setColor(Color.parseColor("#000000"));
        this.f27266d.setStyle(Paint.Style.FILL);
        this.f27266d.setAntiAlias(true);
        this.f27263a = new Path();
        this.f27264b = new Path();
    }

    /* JADX INFO: renamed from: g */
    private void m25436g() {
        this.f27263a.reset();
        this.f27264b.reset();
        int i = this.f27272j;
        if (i == 0) {
            m25434e();
            return;
        }
        if (i == 1) {
            m25433d();
            return;
        }
        if (i == 2) {
            m25432c();
        } else if (i == 3) {
            m25431b();
        } else {
            if (i != 4) {
                return;
            }
            m25430a();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f27264b, this.f27266d);
        canvas.drawPath(this.f27263a, this.f27265c);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f27270h = i;
        this.f27271i = i2;
        m25436g();
    }

    public void setArcColor(int i) {
        this.f27265c.setColor(i);
        invalidate();
    }

    public void setArcDirection(int i) {
        this.f27272j = i;
        m25436g();
        invalidate();
    }

    public void setArcHeight(int i) {
        this.f27267e = i;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f27266d.setColor(i);
        invalidate();
    }

    public void setOffset(float f) {
        this.f27269g = TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
        m25436g();
        invalidate();
    }

    public void setOffsetX(float f) {
        this.f27268f = f;
        m25436g();
        invalidate();
    }

    public void setOffsetY(float f) {
        this.f27269g = f;
        m25436g();
        invalidate();
    }

    public void setArcHeight(float f) {
        this.f27267e = TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
        m25436g();
        invalidate();
    }
}
