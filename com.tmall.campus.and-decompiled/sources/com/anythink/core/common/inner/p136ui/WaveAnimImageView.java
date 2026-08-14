package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class WaveAnimImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    int f14330a;

    /* JADX INFO: renamed from: b */
    int f14331b;

    /* JADX INFO: renamed from: c */
    private Paint f14332c;

    /* JADX INFO: renamed from: d */
    private C4773a f14333d;

    public WaveAnimImageView(Context context) {
        super(context);
        m11182a();
    }

    public WaveAnimImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m11182a();
    }

    public WaveAnimImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m11182a();
    }

    /* JADX INFO: renamed from: a */
    private void m11182a() {
        Paint paint = new Paint();
        this.f14332c = paint;
        paint.setAntiAlias(true);
        this.f14332c.setStyle(Paint.Style.STROKE);
        this.f14332c.setColor(Color.parseColor("#FFFFFF"));
    }

    public void setWaveAnimParams(C4773a c4773a) {
        this.f14333d = c4773a;
        postInvalidate();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f14330a = getWidth() / 2;
        this.f14331b = getHeight() / 2;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C4773a c4773a = this.f14333d;
        if (c4773a != null) {
            this.f14332c.setAlpha((int) (c4773a.f14336c * 255.0f));
            this.f14332c.setStrokeWidth(this.f14333d.f14335b);
            canvas.drawCircle(this.f14330a, this.f14331b, this.f14333d.f14334a, this.f14332c);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.WaveAnimImageView$a */
    public static class C4773a {

        /* JADX INFO: renamed from: a */
        float f14334a;

        /* JADX INFO: renamed from: b */
        float f14335b;

        /* JADX INFO: renamed from: c */
        float f14336c;

        public C4773a(float f, float f2, float f3) {
            this.f14334a = f;
            this.f14335b = f2;
            this.f14336c = f3;
        }
    }
}
