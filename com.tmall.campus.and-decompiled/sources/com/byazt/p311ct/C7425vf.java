package com.byazt.p311ct;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import com.byazt.p311ct.C7421a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ct.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 447, 16})
public final class C7425vf extends Drawable {

    /* JADX INFO: renamed from: a */
    public final C7421a.dt[] f31286a;

    /* JADX INFO: renamed from: i */
    public Choreographer f31288i;

    /* JADX INFO: renamed from: t */
    public final Paint f31290t;

    /* JADX INFO: renamed from: vf */
    public final C7423i f31291vf;

    /* JADX INFO: renamed from: w */
    public boolean f31292w;

    /* JADX INFO: renamed from: dt */
    public final Path f31287dt = new Path();

    /* JADX INFO: renamed from: mj */
    public final Choreographer.FrameCallback f31289mj = new Choreographer.FrameCallback() { // from class: com.byazt.ct.vf.1
        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            if (C7425vf.this.f31292w) {
                C7425vf.this.invalidateSelf();
                if (!C7425vf.this.f31292w || C7425vf.this.f31288i == null) {
                    return;
                }
                C7425vf.this.f31288i.postFrameCallback(this);
            }
        }
    };

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public C7425vf(C7423i c7423i) {
        this.f31291vf = c7423i;
        this.f31286a = c7423i.m31283t();
        Paint paint = new Paint(1);
        this.f31290t = paint;
        paint.setStyle(Paint.Style.FILL);
        if (c7423i.m31280a().m31248vf().f31227w == 1) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31322vf() {
        if (this.f31292w) {
            return;
        }
        this.f31292w = true;
        try {
            Choreographer choreographer = Choreographer.getInstance();
            this.f31288i = choreographer;
            choreographer.postFrameCallback(this.f31289mj);
        } catch (Throwable unused) {
            this.f31292w = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31321a() {
        this.f31292w = false;
        Choreographer choreographer = this.f31288i;
        if (choreographer != null) {
            choreographer.removeFrameCallback(this.f31289mj);
            this.f31288i = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f31291vf.m31285vf(rect.width(), rect.height());
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C7426w c7426wM31284vf;
        int i;
        Rect bounds = getBounds();
        if (bounds.width() <= 0 || bounds.height() <= 0 || (i = (c7426wM31284vf = this.f31291vf.m31284vf()).f31300vf) <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        try {
            m31317vf(canvas, c7426wM31284vf, i);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m31317vf(Canvas canvas, C7426w c7426w, int i) {
        int i2;
        C7421a.vf vfVar;
        int i3;
        int i4 = i;
        int[] iArrM31320vf = m31320vf(c7426w, i4);
        float[] fArr = c7426w.f31299t;
        float[] fArr2 = c7426w.f31295dt;
        float[] fArr3 = c7426w.f31297i;
        float[] fArr4 = c7426w.f31301w;
        int[] iArr = c7426w.f31302y;
        C7421a.dt[] dtVarArr = this.f31286a;
        int i5 = 0;
        while (i5 < i4) {
            int i6 = iArrM31320vf[i5];
            int i7 = iArr[i6];
            if (i7 < 0 || i7 >= dtVarArr.length || (vfVar = dtVarArr[i7].f31212l) == null) {
                i2 = i5;
            } else {
                float f = fArr3[i6];
                float f2 = vfVar.f31232t * f;
                float f3 = vfVar.f31230dt * f;
                if (f2 > 0.0f && f3 > 0.0f && (i3 = (int) ((fArr4[i6] * 255.0f) + 0.5f)) > 0) {
                    i2 = i5;
                    if (i3 > 255) {
                        i3 = 255;
                    }
                    this.f31290t.setColor(vfVar.f31231i);
                    this.f31290t.setAlpha(i3);
                    float f4 = fArr[i6];
                    float f5 = fArr2[i6];
                    int i8 = vfVar.f31229a;
                    if (i8 == 1) {
                        float f6 = f2 / 2.0f;
                        float f7 = f3 / 2.0f;
                        canvas.drawRect(f4 - f6, f5 - f7, f6 + f4, f7 + f5, this.f31290t);
                    } else if (i8 == 2) {
                        m31316vf(canvas, f4, f5, Math.min(f2, f3) / 2.0f);
                    } else {
                        canvas.drawCircle(f4, f5, Math.min(f2, f3) / 2.0f, this.f31290t);
                    }
                }
            }
            i5 = i2 + 1;
            i4 = i;
        }
    }

    /* JADX INFO: renamed from: vf */
    private int[] m31320vf(C7426w c7426w, int i) {
        int[] iArr = c7426w.f31296g;
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = i2;
        }
        int i3 = c7426w.f31294a;
        if (i3 != 0 && i3 != 1 && i > 1) {
            m31318vf(iArr, c7426w.f31298mj, i, i3 == 4);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: vf */
    private static void m31318vf(int[] iArr, float[] fArr, int i, boolean z) {
        for (int i2 = 1; i2 < i; i2++) {
            int i3 = iArr[i2];
            float f = fArr[i3];
            int i4 = i2 - 1;
            if (z) {
                while (i4 >= 0) {
                    int i5 = iArr[i4];
                    if (fArr[i5] > f) {
                        iArr[i4 + 1] = i5;
                        i4--;
                    }
                }
            } else {
                while (i4 >= 0) {
                    int i6 = iArr[i4];
                    if (fArr[i6] < f) {
                        iArr[i4 + 1] = i6;
                        i4--;
                    }
                }
            }
            iArr[i4 + 1] = i3;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31316vf(Canvas canvas, float f, float f2, float f3) {
        float f4 = 0.5f * f3;
        Path path = this.f31287dt;
        path.rewind();
        float f5 = -1.5707964f;
        for (int i = 0; i < 10; i++) {
            float f6 = i % 2 == 0 ? f3 : f4;
            double d = f5;
            float fCos = (((float) Math.cos(d)) * f6) + f;
            float fSin = (((float) Math.sin(d)) * f6) + f2;
            if (i == 0) {
                path.moveTo(fCos, fSin);
            } else {
                path.lineTo(fCos, fSin);
            }
            f5 += 0.62831855f;
        }
        path.close();
        canvas.drawPath(path, this.f31290t);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f31290t.setColorFilter(colorFilter);
    }
}
