package com.byazt.p758wy;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.ColorInt;

/* JADX INFO: renamed from: com.byazt.wy.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 63})
public class C10623a extends GradientDrawable {

    /* JADX INFO: renamed from: a */
    public final Paint f48332a;

    /* JADX INFO: renamed from: vf */
    public Path f48333vf;

    public C10623a() {
        this.f48333vf = new Path();
        Paint paint = new Paint(1);
        this.f48332a = paint;
        paint.setColor(-1);
    }

    public C10623a(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        super(orientation, iArr);
        this.f48333vf = new Path();
        Paint paint = new Paint(1);
        this.f48332a = paint;
        paint.setColor(-1);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path = this.f48333vf;
        if (path == null || path.isEmpty()) {
            mo51736vf(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.f48332a, 31);
        mo51736vf(canvas);
        this.f48332a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.f48333vf, this.f48332a);
        this.f48332a.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    /* JADX INFO: renamed from: vf */
    public void mo51736vf(Canvas canvas) {
        super.draw(canvas);
    }

    public void update(int i, int i2, int i3, int i4) {
        this.f48333vf.addRect(i, i2, i3, i4, Path.Direction.CW);
        invalidateSelf();
    }
}
