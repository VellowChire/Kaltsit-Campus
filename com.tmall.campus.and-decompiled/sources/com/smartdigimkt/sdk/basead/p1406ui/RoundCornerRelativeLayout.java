package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.annotation.RequiresApi;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public class RoundCornerRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public Path f69384a;

    /* JADX INFO: renamed from: b */
    public Paint f69385b;

    /* JADX INFO: renamed from: c */
    public RectF f69386c;

    /* JADX INFO: renamed from: d */
    public final float[] f69387d;

    public RoundCornerRelativeLayout(Context context) {
        super(context);
        this.f69387d = new float[8];
        m77799a();
    }

    /* JADX INFO: renamed from: a */
    public final void m77799a() {
        float fM78321a = AbstractC19247k.m78321a(getContext(), 12.0f);
        setRadius(fM78321a, fM78321a, fM78321a, fM78321a);
        this.f69384a = new Path();
        this.f69385b = new Paint(1);
        this.f69386c = new RectF();
        this.f69385b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        this.f69384a.reset();
        this.f69384a.addRoundRect(this.f69386c, this.f69387d, Path.Direction.CW);
        canvas.clipPath(this.f69384a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f69386c.set(0.0f, 0.0f, i, i2);
    }

    public void setRadius(int i) {
        float fM78321a = AbstractC19247k.m78321a(getContext(), i);
        setRadius(fM78321a, fM78321a, fM78321a, fM78321a);
    }

    public void setRadius(float f, float f2, float f3, float f4) {
        float[] fArr = this.f69387d;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        invalidate();
    }

    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69387d = new float[8];
        m77799a();
    }

    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69387d = new float[8];
        m77799a();
    }

    @RequiresApi(api = 21)
    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f69387d = new float[8];
        m77799a();
    }
}
