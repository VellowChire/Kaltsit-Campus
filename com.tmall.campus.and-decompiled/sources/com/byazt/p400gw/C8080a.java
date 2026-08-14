package com.byazt.p400gw;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.gw.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1344, 63})
public class C8080a extends Drawable {

    /* JADX INFO: renamed from: a */
    public final float f34885a;

    /* JADX INFO: renamed from: c */
    public final Matrix f34886c;

    /* JADX INFO: renamed from: cp */
    public LinearGradient f34887cp;

    /* JADX INFO: renamed from: cz */
    public final Path f34888cz;

    /* JADX INFO: renamed from: dt */
    public final boolean f34889dt;

    /* JADX INFO: renamed from: e */
    public float f34890e;

    /* JADX INFO: renamed from: fj */
    public Bitmap f34891fj;

    /* JADX INFO: renamed from: fo */
    public final boolean f34892fo;

    /* JADX INFO: renamed from: g */
    public final int f34893g;

    /* JADX INFO: renamed from: gn */
    public LinearGradient f34894gn;

    /* JADX INFO: renamed from: h */
    public final int[] f34895h;

    /* JADX INFO: renamed from: i */
    public final int[] f34896i;

    /* JADX INFO: renamed from: jq */
    public final RectF f34897jq;

    /* JADX INFO: renamed from: ju */
    public final int f34898ju;

    /* JADX INFO: renamed from: l */
    public final float f34899l;

    /* JADX INFO: renamed from: lg */
    public final float[] f34900lg;

    /* JADX INFO: renamed from: mg */
    public PorterDuffXfermode f34901mg;

    /* JADX INFO: renamed from: mj */
    public final boolean f34902mj;

    /* JADX INFO: renamed from: n */
    public LinearGradient f34903n;

    /* JADX INFO: renamed from: ot */
    public final Paint f34904ot;

    /* JADX INFO: renamed from: p */
    public LinearGradient f34905p;

    /* JADX INFO: renamed from: po */
    public boolean f34906po = true;

    /* JADX INFO: renamed from: pw */
    public ValueAnimator f34907pw;

    /* JADX INFO: renamed from: qa */
    public final RectF f34908qa;

    /* JADX INFO: renamed from: r */
    public LinearGradient f34909r;

    /* JADX INFO: renamed from: s */
    public LinearGradient f34910s;

    /* JADX INFO: renamed from: t */
    public final float[] f34911t;

    /* JADX INFO: renamed from: td */
    public Paint f34912td;

    /* JADX INFO: renamed from: tn */
    public final Path f34913tn;

    /* JADX INFO: renamed from: vf */
    public final Drawable f34914vf;

    /* JADX INFO: renamed from: w */
    public final float[] f34915w;

    /* JADX INFO: renamed from: ww */
    public boolean f34916ww;

    /* JADX INFO: renamed from: xj */
    public float f34917xj;

    /* JADX INFO: renamed from: y */
    public final int f34918y;

    /* JADX INFO: renamed from: yz */
    public Paint f34919yz;

    /* JADX INFO: renamed from: z */
    public final float f34920z;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C8080a(Drawable drawable, int[] iArr, float[] fArr, float f, float[] fArr2, boolean z, int i, int i2, boolean z2, float f2, float f3, int i3, int[] iArr2, float[] fArr3) {
        this.f34914vf = drawable;
        this.f34885a = f;
        this.f34911t = fArr2;
        this.f34889dt = (iArr == null || fArr == null) ? false : true;
        this.f34896i = iArr;
        this.f34915w = fArr;
        this.f34902mj = z;
        this.f34918y = i <= 0 ? 2200 : i;
        this.f34893g = i2;
        this.f34892fo = z2;
        this.f34920z = f2;
        this.f34899l = Math.max(0.0f, Math.min(1.0f, f3));
        this.f34898ju = Math.max(2, Math.min(i3, 50));
        this.f34895h = iArr2;
        this.f34900lg = fArr3;
        this.f34908qa = new RectF();
        this.f34888cz = new Path();
        this.f34897jq = new RectF();
        this.f34913tn = new Path();
        this.f34886c = new Matrix();
        Paint paint = new Paint(1);
        this.f34904ot = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
        if (z2) {
            Paint paint2 = new Paint(1);
            this.f34912td = paint2;
            Paint.Style style = Paint.Style.FILL;
            paint2.setStyle(style);
            Paint paint3 = new Paint(1);
            this.f34919yz = paint3;
            paint3.setStyle(style);
            this.f34901mg = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f34914vf.setBounds(rect);
        float f = this.f34885a / 2.0f;
        this.f34908qa.set(rect.left + f, rect.top + f, rect.right - f, rect.bottom - f);
        this.f34888cz.reset();
        float[] fArr = this.f34911t;
        if (fArr != null) {
            this.f34888cz.addRoundRect(this.f34908qa, fArr, Path.Direction.CW);
        } else {
            this.f34888cz.addRect(this.f34908qa, Path.Direction.CW);
        }
        this.f34897jq.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f34913tn.reset();
        float[] fArr2 = this.f34911t;
        if (fArr2 != null) {
            this.f34913tn.addRoundRect(this.f34897jq, fArr2, Path.Direction.CW);
        } else {
            this.f34913tn.addRect(this.f34897jq, Path.Direction.CW);
        }
        this.f34890e = this.f34908qa.width();
        if (this.f34889dt) {
            this.f34887cp = new LinearGradient(0.0f, 0.0f, this.f34890e, 0.0f, this.f34896i, this.f34915w, Shader.TileMode.REPEAT);
            this.f34886c.reset();
            this.f34904ot.setShader(this.f34887cp);
        }
        if (this.f34892fo) {
            this.f34905p = new LinearGradient(0.0f, 0.0f, this.f34890e, 0.0f, this.f34895h, this.f34900lg, Shader.TileMode.REPEAT);
            m36243dt();
            this.f34906po = true;
        }
        if (this.f34916ww) {
            m36244i();
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m36243dt() {
        RectF rectF = this.f34897jq;
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        this.f34917xj = Math.min(this.f34920z, Math.min(rectF.width(), this.f34897jq.height()) / 2.0f);
        int i = this.f34898ju;
        int[] iArr = new int[i];
        float[] fArr = new float[i];
        int i2 = 0;
        while (true) {
            int i3 = this.f34898ju;
            if (i2 < i3) {
                float f5 = i2 / (i3 - 1);
                fArr[i2] = f5;
                if (i2 == i3 - 1) {
                    iArr[i2] = 16777215;
                } else {
                    double d = f5;
                    iArr[i2] = (((int) (Math.exp(((-4.0d) * d) * d) * 255.0d)) << 24) | 16777215;
                }
                i2++;
            } else {
                float f6 = f2 + this.f34917xj;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.f34894gn = new LinearGradient(0.0f, f2, 0.0f, f6, iArr, fArr, tileMode);
                this.f34903n = new LinearGradient(0.0f, f4, 0.0f, f4 - this.f34917xj, iArr, fArr, tileMode);
                this.f34909r = new LinearGradient(f, 0.0f, f + this.f34917xj, 0.0f, iArr, fArr, tileMode);
                this.f34910s = new LinearGradient(f3, 0.0f, f3 - this.f34917xj, 0.0f, iArr, fArr, tileMode);
                this.f34912td.setShader(this.f34905p);
                return;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f34914vf.draw(canvas);
        if (this.f34892fo && this.f34905p != null) {
            m36247vf(canvas);
        }
        if (!this.f34889dt || this.f34887cp == null) {
            return;
        }
        canvas.drawPath(this.f34888cz, this.f34904ot);
    }

    /* JADX INFO: renamed from: vf */
    private void m36247vf(Canvas canvas) {
        Bitmap bitmap;
        RectF rectF = this.f34897jq;
        float f = rectF.left;
        float f2 = rectF.top;
        float f3 = rectF.right;
        float f4 = rectF.bottom;
        float f5 = this.f34917xj;
        int i = (int) (f3 - f);
        int i2 = (int) (f4 - f2);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (!this.f34902mj) {
            if (this.f34906po || (bitmap = this.f34891fj) == null || bitmap.getWidth() < i || this.f34891fj.getHeight() < i2) {
                Bitmap bitmap2 = this.f34891fj;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                this.f34891fj = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(this.f34891fj);
                canvas2.translate(-f, -f2);
                canvas2.save();
                canvas2.clipPath(this.f34913tn);
                canvas2.saveLayer(f, f2, f3, f4, null);
                m36248vf(canvas2, f, f2, f3, f4, f5);
                this.f34912td.setAlpha((int) (this.f34899l * 255.0f));
                this.f34912td.setXfermode(this.f34901mg);
                canvas2.drawRect(f, f2, f3, f4, this.f34912td);
                this.f34912td.setXfermode(null);
                canvas2.restore();
                canvas2.restore();
                this.f34906po = false;
            }
            canvas.drawBitmap(this.f34891fj, f, f2, (Paint) null);
            return;
        }
        canvas.save();
        canvas.clipPath(this.f34913tn);
        canvas.saveLayer(f, f2, f3, f4, null);
        m36248vf(canvas, f, f2, f3, f4, f5);
        this.f34912td.setAlpha((int) (this.f34899l * 255.0f));
        this.f34912td.setXfermode(this.f34901mg);
        canvas.drawRect(f, f2, f3, f4, this.f34912td);
        this.f34912td.setXfermode(null);
        canvas.restore();
        canvas.restore();
    }

    /* JADX INFO: renamed from: vf */
    private void m36248vf(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        this.f34919yz.setShader(this.f34894gn);
        canvas.drawRect(f, f2, f3, f2 + f5, this.f34919yz);
        this.f34919yz.setShader(this.f34903n);
        canvas.drawRect(f, f4 - f5, f3, f4, this.f34919yz);
        this.f34919yz.setShader(this.f34909r);
        canvas.drawRect(f, f2, f + f5, f4, this.f34919yz);
        this.f34919yz.setShader(this.f34910s);
        canvas.drawRect(f3 - f5, f2, f3, f4, this.f34919yz);
    }

    /* JADX INFO: renamed from: vf */
    public void m36251vf() {
        if (this.f34902mj) {
            this.f34916ww = true;
            if (this.f34890e > 0.0f) {
                if (this.f34887cp == null && this.f34905p == null) {
                    return;
                }
                m36244i();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m36244i() {
        m36249a();
        this.f34916ww = false;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.f34890e);
        this.f34907pw = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f34918y);
        this.f34907pw.setInterpolator(new LinearInterpolator());
        int i = this.f34893g;
        if (i == -1) {
            this.f34907pw.setRepeatCount(-1);
        } else {
            this.f34907pw.setRepeatCount(Math.max(0, i - 1));
        }
        this.f34907pw.setRepeatMode(1);
        this.f34907pw.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.gw.a.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C8080a.this.f34886c.setTranslate(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                if (C8080a.this.f34887cp != null) {
                    C8080a.this.f34887cp.setLocalMatrix(C8080a.this.f34886c);
                }
                if (C8080a.this.f34905p != null) {
                    C8080a.this.f34905p.setLocalMatrix(C8080a.this.f34886c);
                }
                C8080a.this.invalidateSelf();
            }
        });
        this.f34907pw.start();
    }

    /* JADX INFO: renamed from: a */
    public void m36249a() {
        this.f34916ww = false;
        ValueAnimator valueAnimator = this.f34907pw;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f34907pw = null;
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m36250t() {
        return this.f34902mj;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f34914vf.setAlpha(i);
        this.f34904ot.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f34914vf.setColorFilter(colorFilter);
    }
}
