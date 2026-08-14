package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import p007cj.mobile.p013jt.core.JuTuiAssets;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2610o0 extends View {

    /* JADX INFO: renamed from: a */
    public Bitmap f4108a;

    /* JADX INFO: renamed from: b */
    public Paint f4109b;

    /* JADX INFO: renamed from: c */
    public final Paint f4110c;

    /* JADX INFO: renamed from: d */
    public PointF f4111d;

    /* JADX INFO: renamed from: e */
    public final PointF f4112e;

    /* JADX INFO: renamed from: f */
    public final PointF f4113f;

    /* JADX INFO: renamed from: g */
    public ValueAnimator f4114g;

    /* JADX INFO: renamed from: h */
    public ValueAnimator f4115h;

    /* JADX INFO: renamed from: i */
    public ValueAnimator f4116i;

    /* JADX INFO: renamed from: j */
    public float f4117j;

    /* JADX INFO: renamed from: k */
    public float f4118k;

    /* JADX INFO: renamed from: l */
    public int f4119l;

    public C2610o0(Context context) {
        super(context);
        this.f4110c = new Paint(1);
        this.f4111d = new PointF();
        this.f4112e = new PointF();
        this.f4113f = new PointF();
        this.f4119l = 0;
        m1791a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m1791a(Context context) {
        this.f4108a = JuTuiAssets.getAsset2Bitmap(context, JuTuiAssets.IC_HAND);
        Paint paint = new Paint(1);
        this.f4109b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f4109b.setColor(Color.parseColor("#c0c0c0"));
        this.f4110c.setStrokeWidth(3.0f);
        this.f4110c.setStyle(Paint.Style.STROKE);
        this.f4110c.setColor(Color.parseColor("#c0c0c0"));
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C2608n0(), this.f4112e, this.f4113f);
        this.f4114g = valueAnimatorOfObject;
        valueAnimatorOfObject.setDuration(600L);
        this.f4114g.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f4114g.addUpdateListener(new C2593h0(this));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4115h = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        this.f4115h.addUpdateListener(new C2596i0(this));
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new C2608n0(), this.f4113f, this.f4112e);
        this.f4116i = valueAnimatorOfObject2;
        valueAnimatorOfObject2.setDuration(600L);
        this.f4116i.setInterpolator(new DecelerateInterpolator());
        this.f4116i.addUpdateListener(new C2599j0(this));
        this.f4114g.addListener(new C2602k0(this));
        this.f4115h.addListener(new C2604l0(this));
        this.f4116i.addListener(new C2606m0(this));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f4108a;
        if (bitmap != null) {
            bitmap.recycle();
            this.f4108a = null;
        }
        this.f4114g.cancel();
        this.f4115h.cancel();
        this.f4116i.cancel();
        this.f4114g.removeAllListeners();
        this.f4115h.removeAllListeners();
        this.f4116i.removeAllListeners();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f4119l;
        if (i > 0) {
            this.f4109b.setAlpha(i);
            PointF pointF = this.f4113f;
            canvas.drawCircle(pointF.x - 10.0f, pointF.y - 10.0f, this.f4117j, this.f4109b);
            this.f4110c.setAlpha(this.f4119l);
            PointF pointF2 = this.f4113f;
            canvas.drawCircle(pointF2.x - 10.0f, pointF2.y - 10.0f, this.f4118k, this.f4110c);
        }
        Bitmap bitmap = this.f4108a;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.drawBitmap(this.f4108a, this.f4111d.x - (r0.getWidth() / 2.0f), this.f4111d.y - (this.f4108a.getHeight() / 2.0f), (Paint) null);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f4112e.set(i - (this.f4108a.getWidth() / 2), i2 - (this.f4108a.getHeight() / 2));
        this.f4113f.set((i - (this.f4108a.getWidth() / 2)) - 20, i2 / 2.0f);
        this.f4111d.set(this.f4112e);
    }

    /* JADX INFO: renamed from: a */
    public final void m1790a() {
        if (this.f4114g.isRunning()) {
            return;
        }
        this.f4111d.set(this.f4112e);
        this.f4117j = 0.0f;
        this.f4119l = 255;
        this.f4118k = 0.0f;
        this.f4114g.start();
    }
}
