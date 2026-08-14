package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.g */
/* JADX INFO: loaded from: classes.dex */
public final class C2589g extends Drawable implements Animatable {

    /* JADX INFO: renamed from: a */
    public final Paint f4047a;

    /* JADX INFO: renamed from: b */
    public final Paint f4048b;

    /* JADX INFO: renamed from: c */
    public ValueAnimator f4049c;

    /* JADX INFO: renamed from: d */
    public final int f4050d;

    /* JADX INFO: renamed from: e */
    public final RectF f4051e = new RectF();

    /* JADX INFO: renamed from: f */
    public final int f4052f;

    /* JADX INFO: renamed from: g */
    public float f4053g;

    public C2589g(Context context) {
        Paint paint = new Paint(1);
        this.f4047a = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor("#80000000"));
        Paint paint2 = new Paint(1);
        this.f4048b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.f4050d = iApplyDimension;
        this.f4052f = (int) TypedValue.applyDimension(1, 100.0f, context.getResources().getDisplayMetrics());
        paint2.setStrokeWidth(iApplyDimension);
        m1781a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1781a() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4049c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1050L);
        this.f4049c.setRepeatCount(-1);
        this.f4049c.setInterpolator(new LinearInterpolator());
        this.f4049c.addUpdateListener(new C2586f(this));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RectF rectF = this.f4051e;
        float f = this.f4052f;
        canvas.drawRoundRect(rectF, f, f, this.f4047a);
        RectF rectF2 = new RectF(this.f4051e);
        float f2 = (-this.f4050d) * this.f4053g;
        rectF2.inset(f2, f2);
        float f3 = this.f4052f * this.f4053g;
        canvas.drawRoundRect(rectF2, f3, f3, this.f4048b);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Log.e("fzc", "onBoundsChange l: " + rect.left + "; t: " + rect.top + "; r: " + rect.right + "; b: " + rect.bottom);
        RectF rectF = this.f4051e;
        int i = rect.left;
        int i2 = this.f4050d;
        rectF.set((float) (i + i2), (float) (rect.top + i2), (float) (rect.right - i2), (float) (rect.bottom - i2));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.f4049c.isRunning()) {
            return;
        }
        this.f4049c.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.f4049c.isRunning()) {
            this.f4049c.cancel();
            this.f4049c.removeAllListeners();
        }
    }
}
