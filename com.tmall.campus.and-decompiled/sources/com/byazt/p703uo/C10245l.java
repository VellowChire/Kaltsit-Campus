package com.byazt.p703uo;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.uo.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C10245l extends Drawable {

    /* JADX INFO: renamed from: a */
    public int f46351a;

    /* JADX INFO: renamed from: dt */
    public float[] f46352dt;

    /* JADX INFO: renamed from: fo */
    public RectF f46353fo;

    /* JADX INFO: renamed from: g */
    public int f46354g;

    /* JADX INFO: renamed from: i */
    public LinearGradient f46355i;

    /* JADX INFO: renamed from: mj */
    public int f46356mj;

    /* JADX INFO: renamed from: t */
    public int[] f46357t;

    /* JADX INFO: renamed from: vf */
    public int f46358vf;

    /* JADX INFO: renamed from: w */
    public int f46359w;

    /* JADX INFO: renamed from: y */
    public int f46360y;

    /* JADX INFO: renamed from: z */
    public Paint f46361z;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C10245l(int i, int[] iArr, float[] fArr, int i2, LinearGradient linearGradient, int i3, int i4, int i5, int i6) {
        this.f46358vf = i;
        this.f46357t = iArr;
        this.f46352dt = fArr;
        this.f46351a = i2;
        this.f46355i = linearGradient;
        this.f46359w = i3;
        this.f46356mj = i4;
        this.f46360y = i5;
        this.f46354g = i6;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f46353fo == null) {
            Rect bounds = getBounds();
            int i = bounds.left;
            int i2 = this.f46356mj;
            int i3 = this.f46360y;
            int i4 = bounds.top + i2;
            int i5 = this.f46354g;
            this.f46353fo = new RectF((i + i2) - i3, i4 - i5, (bounds.right - i2) - i3, (bounds.bottom - i2) - i5);
        }
        if (this.f46361z == null) {
            m50033vf();
        }
        RectF rectF = this.f46353fo;
        int i6 = this.f46359w;
        canvas.drawRoundRect(rectF, i6, i6, this.f46361z);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Paint paint = this.f46361z;
        if (paint != null) {
            paint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.f46361z;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50033vf() {
        int[] iArr;
        Paint paint = new Paint();
        this.f46361z = paint;
        paint.setAntiAlias(true);
        this.f46361z.setShadowLayer(this.f46356mj, this.f46360y, this.f46354g, this.f46351a);
        if (this.f46353fo != null && (iArr = this.f46357t) != null && iArr.length > 1) {
            float[] fArr = this.f46352dt;
            boolean z = fArr != null && fArr.length > 0 && fArr.length == iArr.length;
            Paint paint2 = this.f46361z;
            LinearGradient linearGradient = this.f46355i;
            if (linearGradient == null) {
                RectF rectF = this.f46353fo;
                linearGradient = new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, this.f46357t, z ? this.f46352dt : null, Shader.TileMode.CLAMP);
            }
            paint2.setShader(linearGradient);
            return;
        }
        this.f46361z.setColor(this.f46358vf);
    }

    /* JADX INFO: renamed from: vf */
    public static void m50034vf(View view, vf vfVar) {
        if (view == null || vfVar == null) {
            return;
        }
        view.setLayerType(1, null);
        view.setBackground(vfVar.m50041vf());
    }

    /* JADX INFO: renamed from: com.byazt.uo.l$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 106, 846})
    public static class vf {

        /* JADX INFO: renamed from: dt */
        public float[] f46363dt;

        /* JADX INFO: renamed from: i */
        public LinearGradient f46365i;

        /* JADX INFO: renamed from: t */
        public int[] f46367t;

        /* JADX INFO: renamed from: vf */
        public int f46368vf = 2789591;

        /* JADX INFO: renamed from: a */
        public int f46362a = 2789591;

        /* JADX INFO: renamed from: w */
        public int f46369w = 10;

        /* JADX INFO: renamed from: mj */
        public int f46366mj = 16;

        /* JADX INFO: renamed from: y */
        public int f46370y = 0;

        /* JADX INFO: renamed from: g */
        public int f46364g = 0;

        /* JADX INFO: renamed from: vf */
        public vf m50039vf(int i) {
            this.f46368vf = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m50035a(int i) {
            this.f46362a = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m50040vf(int[] iArr) {
            this.f46367t = iArr;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m50038t(int i) {
            this.f46369w = i;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m50036dt(int i) {
            this.f46370y = i;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m50037i(int i) {
            this.f46364g = i;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C10245l m50041vf() {
            return new C10245l(this.f46368vf, this.f46367t, this.f46363dt, this.f46362a, this.f46365i, this.f46369w, this.f46366mj, this.f46370y, this.f46364g);
        }
    }
}
