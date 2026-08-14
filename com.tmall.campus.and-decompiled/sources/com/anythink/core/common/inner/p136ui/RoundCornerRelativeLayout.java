package com.anythink.core.common.inner.p136ui;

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
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: loaded from: classes2.dex */
public class RoundCornerRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private Path f14305a;

    /* JADX INFO: renamed from: b */
    private Paint f14306b;

    /* JADX INFO: renamed from: c */
    private RectF f14307c;

    /* JADX INFO: renamed from: d */
    private float[] f14308d;

    public RoundCornerRelativeLayout(Context context) {
        super(context);
        this.f14308d = new float[8];
        m11174a();
    }

    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14308d = new float[8];
        m11174a();
    }

    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14308d = new float[8];
        m11174a();
    }

    @RequiresApi(api = 21)
    public RoundCornerRelativeLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f14308d = new float[8];
        m11174a();
    }

    /* JADX INFO: renamed from: a */
    private void m11174a() {
        float fM14640a = C5202p.m14640a(getContext(), 12.0f);
        setRadius(fM14640a, fM14640a, fM14640a, fM14640a);
        this.f14305a = new Path();
        this.f14306b = new Paint(1);
        this.f14307c = new RectF();
        this.f14306b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    public void setRadius(int i) {
        float fM14640a = C5202p.m14640a(getContext(), i);
        setRadius(fM14640a, fM14640a, fM14640a, fM14640a);
    }

    public void setRadius(float f, float f2, float f3, float f4) {
        float[] fArr = this.f14308d;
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

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f14307c.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        this.f14305a.reset();
        this.f14305a.addRoundRect(this.f14307c, this.f14308d, Path.Direction.CW);
        canvas.clipPath(this.f14305a);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    private Path m11175b() {
        this.f14305a.reset();
        this.f14305a.addRoundRect(this.f14307c, this.f14308d, Path.Direction.CW);
        return this.f14305a;
    }
}
