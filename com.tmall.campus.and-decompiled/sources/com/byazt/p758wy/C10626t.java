package com.byazt.p758wy;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wy.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 15})
public class C10626t extends Drawable {

    /* JADX INFO: renamed from: a */
    public int f48334a;

    /* JADX INFO: renamed from: dt */
    public RectF f48335dt;

    /* JADX INFO: renamed from: t */
    public int f48336t;

    /* JADX INFO: renamed from: vf */
    public Paint f48337vf;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C10626t(int i, int i2) {
        this.f48336t = i;
        this.f48334a = i2;
        Paint paint = new Paint();
        this.f48337vf = paint;
        paint.setColor(0);
        this.f48337vf.setAntiAlias(true);
        this.f48337vf.setShadowLayer(i2, 0.0f, 0.0f, -16777216);
        this.f48337vf.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        int i5 = this.f48334a;
        this.f48335dt = new RectF(i + i5, i2 + i5, i3 - i5, i4 - i5);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.f48335dt;
        int i = this.f48336t;
        canvas.drawRoundRect(rectF, i, i, this.f48337vf);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f48337vf.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f48337vf.setColorFilter(colorFilter);
    }
}
