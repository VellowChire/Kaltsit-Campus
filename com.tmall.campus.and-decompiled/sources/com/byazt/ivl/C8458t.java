package com.byazt.ivl;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ivl.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR, 15})
public class C8458t extends Drawable {

    /* JADX INFO: renamed from: a */
    public int f37266a;

    /* JADX INFO: renamed from: vf */
    public Paint f37267vf;

    public C8458t(int i) {
        this.f37266a = i;
        Paint paint = new Paint();
        this.f37267vf = paint;
        paint.setAntiAlias(true);
        this.f37267vf.setFilterBitmap(true);
    }

    /* JADX INFO: renamed from: vf */
    public void m38681vf(int i) {
        this.f37267vf.setColor(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m38680vf(float f) {
        this.f37267vf.setStrokeWidth(f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) (((double) this.f37266a) * 1.3d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) (((double) this.f37266a) * 1.3d);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fCenterX = getBounds().centerX();
        float fCenterY = getBounds().centerY();
        float f = ((this.f37266a / 2.0f) * 3.0f) / 4.0f;
        float f2 = fCenterX - f;
        float f3 = fCenterY - f;
        float f4 = fCenterX + f;
        float f5 = fCenterY + f;
        canvas.drawLine(f2, f3, f4, f5, this.f37267vf);
        canvas.drawLine(f4, f3, f2, f5, this.f37267vf);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f37267vf.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f37267vf.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f37267vf.getAlpha();
    }
}
