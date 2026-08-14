package com.anythink.core.common.inner.p136ui.p137a.p138a;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.a.a.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4779d extends AbstractC4776a {

    /* JADX INFO: renamed from: e */
    private int f14349e;

    /* JADX INFO: renamed from: f */
    private Paint f14350f;

    /* JADX INFO: renamed from: g */
    private Paint f14351g;

    /* JADX INFO: renamed from: h */
    private Paint f14352h;

    /* JADX INFO: renamed from: i */
    private Canvas f14353i;

    /* JADX INFO: renamed from: j */
    private RectF f14354j;

    /* JADX INFO: renamed from: k */
    private Bitmap f14355k;

    /* JADX INFO: renamed from: l */
    private int f14356l;

    /* JADX INFO: renamed from: m */
    private int f14357m;

    /* JADX INFO: renamed from: n */
    private int f14358n;

    /* JADX INFO: renamed from: o */
    private int f14359o;

    /* JADX INFO: renamed from: p */
    private int f14360p;

    /* JADX INFO: renamed from: q */
    private int f14361q;

    public C4779d(View view) {
        super(view);
        if (view == null) {
            return;
        }
        this.f14361q = C5202p.m14640a(view.getContext(), 5.0f);
        this.f14356l = C5202p.m14640a(view.getContext(), 24.0f);
        this.f14359o = C5202p.m14640a(view.getContext(), 30.0f);
        this.f14349e = 20;
        Paint paint = new Paint(1);
        this.f14350f = paint;
        paint.setColor(Color.parseColor("#cfffffff"));
        Paint paint2 = new Paint(1);
        this.f14351g = paint2;
        paint2.setColor(-16777216);
        this.f14351g.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Paint paint3 = new Paint(1);
        this.f14352h = paint3;
        paint3.setColor(-16777216);
        this.f14350f.setStrokeWidth(this.f14361q);
        this.f14350f.setMaskFilter(new BlurMaskFilter(this.f14349e, BlurMaskFilter.Blur.NORMAL));
        int i = -this.f14361q;
        this.f14357m = i;
        this.f14358n = i - this.f14359o;
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.p138a.AbstractC4776a, com.anythink.core.common.inner.p136ui.p137a.InterfaceC4782b
    /* JADX INFO: renamed from: a */
    public void mo11185a(int i, int i2) {
        if (this.f14344c != i || this.f14345d != i2) {
            mo11191f();
        }
        super.mo11185a(i, i2);
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.p138a.AbstractC4776a
    /* JADX INFO: renamed from: f */
    public final void mo11191f() {
        int i;
        super.mo11191f();
        if (this.f14342a == null || (i = this.f14344c) == 0 || this.f14345d == 0) {
            return;
        }
        int i2 = (int) (((double) i) * 0.1d);
        try {
            this.f14359o = i2;
            this.f14358n = this.f14357m - i2;
            RectF rectF = new RectF();
            this.f14354j = rectF;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            int i3 = this.f14344c;
            rectF.right = i3;
            int i4 = this.f14345d;
            rectF.bottom = i4;
            this.f14355k = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            this.f14353i = new Canvas(this.f14355k);
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.p138a.AbstractC4776a
    /* JADX INFO: renamed from: e */
    public final ValueAnimator mo11190e() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1200L);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.anythink.core.common.inner.ui.a.a.d.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                View view = C4779d.this.f14342a;
                if (view == null || view.getVisibility() != 0) {
                    return;
                }
                if (C4779d.this.f14355k == null && C4779d.this.f14353i == null) {
                    return;
                }
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C4779d c4779d = C4779d.this;
                C4779d.this.f14360p = (int) ((c4779d.f14344c + c4779d.f14359o + (C4779d.this.f14361q * 2)) * fFloatValue);
                C4779d.this.f14342a.postInvalidate();
            }
        });
        return valueAnimatorOfFloat;
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.p138a.AbstractC4776a, com.anythink.core.common.inner.p136ui.p137a.InterfaceC4782b
    /* JADX INFO: renamed from: a */
    public void mo11186a(Canvas canvas) {
        ValueAnimator valueAnimator;
        super.mo11186a(canvas);
        View view = this.f14342a;
        if (view == null || view.getVisibility() != 0 || (valueAnimator = this.f14343b) == null || !valueAnimator.isStarted() || this.f14355k == null || this.f14353i == null) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.f14344c, this.f14345d, null, 31);
        this.f14355k.eraseColor(0);
        int i = this.f14357m;
        int i2 = this.f14360p;
        canvas.drawLine(i + i2, 0.0f, this.f14358n + i2, this.f14345d, this.f14350f);
        Canvas canvas2 = this.f14353i;
        RectF rectF = this.f14354j;
        int i3 = this.f14356l;
        canvas2.drawRoundRect(rectF, i3, i3, this.f14352h);
        canvas.drawBitmap(this.f14355k, 0.0f, 0.0f, this.f14351g);
        canvas.restoreToCount(iSaveLayer);
    }
}
