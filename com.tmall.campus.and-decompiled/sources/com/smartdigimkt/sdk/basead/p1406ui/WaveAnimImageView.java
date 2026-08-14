package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1396r1.C18691o6;

/* JADX INFO: loaded from: classes6.dex */
public class WaveAnimImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    public final Paint f69492a;

    /* JADX INFO: renamed from: b */
    public C18691o6 f69493b;

    /* JADX INFO: renamed from: c */
    public int f69494c;

    /* JADX INFO: renamed from: d */
    public int f69495d;

    public WaveAnimImageView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f69492a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Color.parseColor("#FFFFFF"));
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C18691o6 c18691o6 = this.f69493b;
        if (c18691o6 != null) {
            this.f69492a.setAlpha((int) (c18691o6.f68671c * 255.0f));
            this.f69492a.setStrokeWidth(this.f69493b.f68670b);
            canvas.drawCircle(this.f69494c, this.f69495d, this.f69493b.f68669a, this.f69492a);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f69494c = getWidth() / 2;
        this.f69495d = getHeight() / 2;
    }

    public void setWaveAnimParams(C18691o6 c18691o6) {
        this.f69493b = c18691o6;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    public WaveAnimImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f69492a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Color.parseColor("#FFFFFF"));
    }

    public WaveAnimImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.f69492a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Color.parseColor("#FFFFFF"));
    }
}
