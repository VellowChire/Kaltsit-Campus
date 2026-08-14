package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2583e extends Drawable implements Animatable {

    /* JADX INFO: renamed from: a */
    public final Paint f4036a;

    /* JADX INFO: renamed from: b */
    public final Paint f4037b;

    /* JADX INFO: renamed from: c */
    public ValueAnimator f4038c;

    /* JADX INFO: renamed from: d */
    public float f4039d;

    /* JADX INFO: renamed from: e */
    public final int f4040e;

    /* JADX INFO: renamed from: f */
    public int f4041f;

    public C2583e(Context context) {
        Paint paint = new Paint(1);
        this.f4036a = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(Color.parseColor("#80000000"));
        Paint paint2 = new Paint(1);
        this.f4037b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.f4040e = iApplyDimension;
        paint2.setStrokeWidth(iApplyDimension);
        m1780a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1780a() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4038c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1050L);
        this.f4038c.setRepeatCount(-1);
        this.f4038c.setInterpolator(new LinearInterpolator());
        this.f4038c.addUpdateListener(new C2580d(this));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float fExactCenterX = bounds.exactCenterX();
        float fExactCenterY = bounds.exactCenterY();
        canvas.drawCircle(fExactCenterX, fExactCenterY, this.f4041f, this.f4036a);
        canvas.drawCircle(fExactCenterX, fExactCenterY, this.f4039d, this.f4037b);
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
        this.f4041f = (Math.min(rect.width(), rect.height()) - (this.f4040e * 2)) / 2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.f4038c.isRunning()) {
            return;
        }
        this.f4038c.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.f4038c.isRunning()) {
            this.f4038c.cancel();
            this.f4038c.removeAllListeners();
        }
    }
}
