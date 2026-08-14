package com.smartdigimkt.p1409t1;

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
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.t1.f */
/* JADX INFO: loaded from: classes6.dex */
public class C18953f extends AbstractC18949b {

    /* JADX INFO: renamed from: e */
    public final Paint f70008e;

    /* JADX INFO: renamed from: f */
    public final Paint f70009f;

    /* JADX INFO: renamed from: g */
    public final Paint f70010g;

    /* JADX INFO: renamed from: h */
    public Canvas f70011h;

    /* JADX INFO: renamed from: i */
    public RectF f70012i;

    /* JADX INFO: renamed from: j */
    public Bitmap f70013j;

    /* JADX INFO: renamed from: k */
    public final int f70014k;

    /* JADX INFO: renamed from: l */
    public final int f70015l;

    /* JADX INFO: renamed from: m */
    public int f70016m;

    /* JADX INFO: renamed from: n */
    public int f70017n;

    /* JADX INFO: renamed from: o */
    public int f70018o;

    /* JADX INFO: renamed from: p */
    public final int f70019p;

    public C18953f(View view) {
        super(view);
        if (view == null) {
            return;
        }
        int iM78321a = AbstractC19247k.m78321a(view.getContext(), 5.0f);
        this.f70019p = iM78321a;
        this.f70014k = AbstractC19247k.m78321a(view.getContext(), 24.0f);
        this.f70017n = AbstractC19247k.m78321a(view.getContext(), 30.0f);
        Paint paint = new Paint(1);
        this.f70008e = paint;
        paint.setColor(Color.parseColor("#cfffffff"));
        Paint paint2 = new Paint(1);
        this.f70009f = paint2;
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Paint paint3 = new Paint(1);
        this.f70010g = paint3;
        paint3.setColor(-16777216);
        paint.setStrokeWidth(iM78321a);
        paint.setMaskFilter(new BlurMaskFilter(20, BlurMaskFilter.Blur.NORMAL));
        int i = -iM78321a;
        this.f70015l = i;
        this.f70016m = i - this.f70017n;
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b, com.smartdigimkt.p1402s1.InterfaceC18838a
    /* JADX INFO: renamed from: a */
    public void mo77584a(int i, int i2) {
        if (this.f70003c != i || this.f70004d != i2) {
            mo77879c();
        }
        this.f70003c = i;
        this.f70004d = i2;
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b
    /* JADX INFO: renamed from: b */
    public final ValueAnimator mo77878b() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(1200L);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C18952e(this));
        return valueAnimatorOfFloat;
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b
    /* JADX INFO: renamed from: c */
    public final void mo77879c() {
        int i;
        super.mo77879c();
        if (this.f70001a == null || (i = this.f70003c) == 0 || this.f70004d == 0) {
            return;
        }
        int i2 = (int) (((double) i) * 0.1d);
        try {
            this.f70017n = i2;
            this.f70016m = this.f70015l - i2;
            RectF rectF = new RectF();
            this.f70012i = rectF;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            int i3 = this.f70003c;
            rectF.right = i3;
            int i4 = this.f70004d;
            rectF.bottom = i4;
            this.f70013j = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            this.f70011h = new Canvas(this.f70013j);
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.p1409t1.AbstractC18949b, com.smartdigimkt.p1402s1.InterfaceC18838a
    /* JADX INFO: renamed from: a */
    public void mo77585a(Canvas canvas) {
        ValueAnimator valueAnimator;
        View view = this.f70001a;
        if (view == null || view.getVisibility() != 0 || (valueAnimator = this.f70002b) == null || !valueAnimator.isStarted() || this.f70013j == null || this.f70011h == null) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.f70003c, this.f70004d, null, 31);
        this.f70013j.eraseColor(0);
        int i = this.f70015l;
        int i2 = this.f70018o;
        canvas.drawLine(i + i2, 0.0f, this.f70016m + i2, this.f70004d, this.f70008e);
        Canvas canvas2 = this.f70011h;
        RectF rectF = this.f70012i;
        float f = this.f70014k;
        canvas2.drawRoundRect(rectF, f, f, this.f70010g);
        canvas.drawBitmap(this.f70013j, 0.0f, 0.0f, this.f70009f);
        canvas.restoreToCount(iSaveLayer);
    }
}
