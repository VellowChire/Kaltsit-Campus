package com.byazt.ivl;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ivl.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR, 16})
public class C8459vf extends Drawable {

    /* JADX INFO: renamed from: a */
    public int f37268a;

    /* JADX INFO: renamed from: t */
    public float f37269t;

    /* JADX INFO: renamed from: vf */
    public Paint f37270vf;

    public C8459vf(int i) {
        this.f37268a = i;
        Paint paint = new Paint();
        this.f37270vf = paint;
        paint.setAntiAlias(true);
        this.f37270vf.setFilterBitmap(true);
    }

    /* JADX INFO: renamed from: vf */
    public void m38683vf(int i) {
        this.f37270vf.setColor(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m38682vf(float f) {
        this.f37270vf.setStrokeWidth(f);
        this.f37269t = f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) (((double) this.f37268a) * 1.3d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) (((double) this.f37268a) * 1.3d);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fCenterX = getBounds().centerX();
        float fCenterY = getBounds().centerY();
        float f = this.f37268a / 2.0f;
        float f2 = fCenterX - ((3.0f * f) / 4.0f);
        float f3 = fCenterX + (f / 4.0f);
        float f4 = f3 - f2;
        canvas.drawLine(f2, fCenterY + (this.f37269t / 4.0f), f3, fCenterY - f4, this.f37270vf);
        canvas.drawLine(f2, fCenterY - (this.f37269t / 4.0f), f3, f4 + fCenterY, this.f37270vf);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f37270vf.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f37270vf.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f37270vf.getAlpha();
    }
}
