package com.beizi.p235ad.internal.view;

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
/* JADX INFO: loaded from: classes.dex */
public class CustomRoundImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a */
    private final RectF f22185a;

    /* JADX INFO: renamed from: b */
    private float f22186b;

    /* JADX INFO: renamed from: c */
    private String f22187c;

    /* JADX INFO: renamed from: d */
    private int f22188d;

    /* JADX INFO: renamed from: e */
    private final Paint f22189e;

    /* JADX INFO: renamed from: f */
    private final Paint f22190f;

    public CustomRoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22185a = new RectF();
        this.f22186b = 0.0f;
        this.f22187c = null;
        this.f22188d = 0;
        this.f22189e = new Paint();
        this.f22190f = new Paint();
        m18956a();
    }

    /* JADX INFO: renamed from: a */
    private void m18956a() {
        this.f22189e.setAntiAlias(true);
        this.f22189e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f22190f.setAntiAlias(true);
        this.f22190f.setColor(-1);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.f22185a, this.f22190f, 31);
        RectF rectF = this.f22185a;
        float f = this.f22186b;
        canvas.drawRoundRect(rectF, f, f, this.f22190f);
        canvas.saveLayer(this.f22185a, this.f22189e, 31);
        super.draw(canvas);
        if (this.f22188d > 0 && !TextUtils.isEmpty(this.f22187c) && this.f22187c.startsWith("#")) {
            Paint paint = new Paint();
            paint.setColor(Color.parseColor(this.f22187c));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.f22188d);
            paint.setAntiAlias(true);
            RectF rectF2 = this.f22185a;
            float f2 = this.f22186b;
            canvas.drawRoundRect(rectF2, f2, f2, paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f22185a.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    public void setBorderColor(String str) {
        this.f22187c = str;
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.f22188d = i;
        invalidate();
    }

    public void setRectRadius(float f) {
        this.f22186b = f;
        invalidate();
    }

    public CustomRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22185a = new RectF();
        this.f22186b = 0.0f;
        this.f22187c = null;
        this.f22188d = 0;
        this.f22189e = new Paint();
        this.f22190f = new Paint();
        m18956a();
    }

    public CustomRoundImageView(Context context) {
        super(context);
        this.f22185a = new RectF();
        this.f22186b = 0.0f;
        this.f22187c = null;
        this.f22188d = 0;
        this.f22189e = new Paint();
        this.f22190f = new Paint();
        m18956a();
    }
}
