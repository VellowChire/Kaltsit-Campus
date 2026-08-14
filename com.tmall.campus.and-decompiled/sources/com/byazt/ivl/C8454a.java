package com.byazt.ivl;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ivl.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR, 63})
public class C8454a extends Drawable {

    /* JADX INFO: renamed from: a */
    public int f37262a;

    /* JADX INFO: renamed from: vf */
    public Paint f37263vf;

    public C8454a(int i) {
        this.f37262a = i;
        Paint paint = new Paint();
        this.f37263vf = paint;
        paint.setAntiAlias(true);
        this.f37263vf.setFilterBitmap(true);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) (((double) this.f37262a) * 1.3d);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) (((double) this.f37262a) * 1.3d);
    }

    /* JADX INFO: renamed from: vf */
    public void m38661vf(int i) {
        this.f37263vf.setColor(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m38660vf(float f) {
        this.f37263vf.setStrokeWidth(f);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), this.f37262a / 2.0f, this.f37263vf);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f37263vf.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f37263vf.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f37263vf.getAlpha();
    }
}
