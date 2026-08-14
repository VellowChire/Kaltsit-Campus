package com.byazt.p320dd;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.byazt.p266as.C7048vf;
import com.byazt.p401gx.C8084fo;
import com.byazt.p433if.C8304g;
import com.byazt.p433if.C8318y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;

/* JADX INFO: renamed from: com.byazt.dd.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 59, 120})
public class C7486mj extends AbstractC7487t {

    /* JADX INFO: renamed from: fo */
    public final Rect f31670fo;

    /* JADX INFO: renamed from: g */
    public final Rect f31671g;

    /* JADX INFO: renamed from: l */
    public AbstractC10688vf<Bitmap, Bitmap> f31672l;

    /* JADX INFO: renamed from: mj */
    public final C8304g f31673mj;

    /* JADX INFO: renamed from: y */
    public final Paint f31674y;

    /* JADX INFO: renamed from: z */
    public AbstractC10688vf<ColorFilter, ColorFilter> f31675z;

    public C7486mj(C8318y c8318y, C7490y c7490y) {
        super(c8318y, c7490y);
        this.f31674y = new C7048vf(3);
        this.f31671g = new Rect();
        this.f31670fo = new Rect();
        this.f31673mj = c8318y.m38156w(c7490y.m32027mj());
    }

    @Override // com.byazt.p320dd.AbstractC7487t
    /* JADX INFO: renamed from: a */
    public void mo31892a(Canvas canvas, Matrix matrix, int i) {
        super.mo31892a(canvas, matrix, i);
        Bitmap bitmapM31939h = m31939h();
        if (bitmapM31939h == null || bitmapM31939h.isRecycled() || this.f31673mj == null) {
            return;
        }
        float fM36265vf = C8084fo.m36265vf();
        this.f31674y.setAlpha(i);
        AbstractC10688vf<ColorFilter, ColorFilter> abstractC10688vf = this.f31675z;
        if (abstractC10688vf != null) {
            this.f31674y.setColorFilter(abstractC10688vf.mo52449mj());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f31671g.set(0, 0, bitmapM31939h.getWidth(), bitmapM31939h.getHeight());
        if (this.f31676a.m38158w()) {
            this.f31670fo.set(0, 0, (int) (this.f31673mj.m37962vf() * fM36265vf), (int) (this.f31673mj.m37950a() * fM36265vf));
        } else {
            this.f31670fo.set(0, 0, (int) (bitmapM31939h.getWidth() * fM36265vf), (int) (bitmapM31939h.getHeight() * fM36265vf));
        }
        canvas.drawBitmap(bitmapM31939h, this.f31671g, this.f31670fo, this.f31674y);
        canvas.restore();
    }

    @Override // com.byazt.p320dd.AbstractC7487t, com.byazt.p527mr.InterfaceC8970i
    /* JADX INFO: renamed from: vf */
    public void mo31896vf(RectF rectF, Matrix matrix, boolean z) {
        super.mo31896vf(rectF, matrix, z);
        if (this.f31673mj != null) {
            float fM36265vf = C8084fo.m36265vf();
            rectF.set(0.0f, 0.0f, this.f31673mj.m37962vf() * fM36265vf, this.f31673mj.m37950a() * fM36265vf);
            this.f31703vf.mapRect(rectF);
        }
    }

    /* JADX INFO: renamed from: h */
    public Bitmap m31939h() {
        Bitmap bitmapMo52449mj;
        AbstractC10688vf<Bitmap, Bitmap> abstractC10688vf = this.f31672l;
        if (abstractC10688vf != null && (bitmapMo52449mj = abstractC10688vf.mo52449mj()) != null) {
            return bitmapMo52449mj;
        }
        Bitmap bitmapM38113i = this.f31676a.m38113i(this.f31700t.m32027mj());
        if (bitmapM38113i != null) {
            return bitmapM38113i;
        }
        C8304g c8304g = this.f31673mj;
        if (c8304g != null) {
            return c8304g.m37958lg();
        }
        return null;
    }
}
