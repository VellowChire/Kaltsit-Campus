package com.meishu.sdk.meishu_ad.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes5.dex */
public class RoundContainer extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public float f61008a;

    /* JADX INFO: renamed from: b */
    public int f61009b;

    /* JADX INFO: renamed from: c */
    public final Paint f61010c;

    /* JADX INFO: renamed from: d */
    public final Path f61011d;

    public RoundContainer(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m72187a(int i, int i2) {
        this.f61011d.reset();
        RectF rectF = new RectF(0.0f, 0.0f, i, i2);
        Path path = this.f61011d;
        float f = this.f61008a;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawPath(this.f61011d, this.f61010c);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m72187a(i, i2);
    }

    public void setContainerBackgroundColor(int i) {
        this.f61009b = i;
        this.f61010c.setColor(i);
        invalidate();
    }

    public void setCornerRadius(float f) {
        this.f61008a = f;
        m72187a(getWidth(), getHeight());
        invalidate();
    }

    public RoundContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f61008a = 16.0f;
        this.f61009b = -1;
        Paint paint = new Paint(1);
        this.f61010c = paint;
        paint.setColor(this.f61009b);
        paint.setStyle(Paint.Style.FILL);
        this.f61011d = new Path();
        setWillNotDraw(false);
    }
}
