package com.byazt.p758wy;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wy.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 16})
public class C10627vf extends C10623a {

    /* JADX INFO: renamed from: a */
    public final Rect f48338a = new Rect();

    /* JADX INFO: renamed from: dt */
    public final Paint f48339dt = new Paint(1);

    /* JADX INFO: renamed from: t */
    public final Bitmap f48340t;

    public C10627vf(Bitmap bitmap, C10623a c10623a) {
        this.f48340t = bitmap;
        if (c10623a != null) {
            this.f48333vf = c10623a.f48333vf;
        }
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iHeight = rect.height();
        int iWidth = rect.width();
        int width = this.f48340t.getWidth();
        int height = this.f48340t.getHeight();
        this.f48338a.set(0, 0, width, height);
        if (height >= iHeight && width >= iWidth) {
            if (width > iWidth) {
                Rect rect2 = this.f48338a;
                int i = (width - iWidth) / 2;
                rect2.left = i;
                rect2.right = i + iWidth;
            }
            if (height > iHeight) {
                Rect rect3 = this.f48338a;
                int i2 = (height - iHeight) / 2;
                rect3.top = i2;
                rect3.bottom = i2 + iHeight;
                return;
            }
            return;
        }
        float f = iHeight;
        float f2 = f * 1.0f;
        float f3 = height;
        float f4 = f2 / f3;
        float f5 = iWidth;
        float f6 = 1.0f * f5;
        float f7 = width;
        if (Math.max(f4, f6 / f7) > f4) {
            int i3 = (int) ((f2 / f5) * f7);
            Rect rect4 = this.f48338a;
            int i4 = (height - i3) / 2;
            rect4.top = i4;
            rect4.bottom = i4 + i3;
            return;
        }
        int i5 = (int) ((f6 / f) * f3);
        Rect rect5 = this.f48338a;
        int i6 = (width - i5) / 2;
        rect5.left = i6;
        rect5.right = i6 + i5;
    }

    @Override // com.byazt.p758wy.C10623a
    /* JADX INFO: renamed from: vf */
    public void mo51736vf(Canvas canvas) {
        canvas.drawBitmap(this.f48340t, this.f48338a, getBounds(), this.f48339dt);
    }
}
