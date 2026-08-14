package com.beizi.fusion.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class CustomRoundImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a */
    private final RectF f27210a;

    /* JADX INFO: renamed from: b */
    private float f27211b;

    /* JADX INFO: renamed from: c */
    private String f27212c;

    /* JADX INFO: renamed from: d */
    private int f27213d;

    /* JADX INFO: renamed from: e */
    private final Paint f27214e;

    /* JADX INFO: renamed from: f */
    private final Paint f27215f;

    public CustomRoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27210a = new RectF();
        this.f27211b = 0.0f;
        this.f27212c = null;
        this.f27213d = 0;
        this.f27214e = new Paint();
        this.f27215f = new Paint();
        m25408a();
    }

    /* JADX INFO: renamed from: a */
    private void m25408a() {
        this.f27214e.setAntiAlias(true);
        this.f27214e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f27215f.setAntiAlias(true);
        this.f27215f.setColor(-1);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.f27210a, this.f27215f, 31);
        RectF rectF = this.f27210a;
        float f = this.f27211b;
        canvas.drawRoundRect(rectF, f, f, this.f27215f);
        canvas.saveLayer(this.f27210a, this.f27214e, 31);
        super.draw(canvas);
        if (this.f27213d > 0 && !TextUtils.isEmpty(this.f27212c) && this.f27212c.startsWith("#")) {
            Paint paint = new Paint();
            paint.setColor(Color.parseColor(this.f27212c));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.f27213d);
            paint.setAntiAlias(true);
            RectF rectF2 = this.f27210a;
            float f2 = this.f27211b;
            canvas.drawRoundRect(rectF2, f2, f2, paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f27210a.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    public void setBorderColor(String str) {
        this.f27212c = str;
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.f27213d = i;
        invalidate();
    }

    public void setRectRadius(float f) {
        this.f27211b = f;
        invalidate();
    }

    public CustomRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27210a = new RectF();
        this.f27211b = 0.0f;
        this.f27212c = null;
        this.f27213d = 0;
        this.f27214e = new Paint();
        this.f27215f = new Paint();
        m25408a();
    }

    public CustomRoundImageView(Context context) {
        super(context);
        this.f27210a = new RectF();
        this.f27211b = 0.0f;
        this.f27212c = null;
        this.f27213d = 0;
        this.f27214e = new Paint();
        this.f27215f = new Paint();
        m25408a();
    }
}
