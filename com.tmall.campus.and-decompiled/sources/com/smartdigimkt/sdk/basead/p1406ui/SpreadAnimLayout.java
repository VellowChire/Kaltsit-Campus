package com.smartdigimkt.sdk.basead.p1406ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1396r1.C18659k6;
import com.smartdigimkt.p1396r1.C18667l6;
import com.smartdigimkt.p1396r1.RunnableC18651j6;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public class SpreadAnimLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final Paint f69471a;

    /* JADX INFO: renamed from: b */
    public ValueAnimator f69472b;

    /* JADX INFO: renamed from: c */
    public C18667l6 f69473c;

    /* JADX INFO: renamed from: d */
    public RectF f69474d;

    /* JADX INFO: renamed from: e */
    public int f69475e;

    /* JADX INFO: renamed from: f */
    public int f69476f;

    /* JADX INFO: renamed from: g */
    public final int f69477g;

    /* JADX INFO: renamed from: h */
    public final Paint f69478h;

    /* JADX INFO: renamed from: i */
    public boolean f69479i;

    /* JADX INFO: renamed from: j */
    public boolean f69480j;

    public SpreadAnimLayout(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (!this.f69479i || !this.f69480j) {
            super.draw(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        this.f69471a.setAlpha(this.f69473c.f68642b);
        RectF rectF = this.f69473c.f68641a;
        float f = this.f69475e;
        canvas.drawRoundRect(rectF, f, f, this.f69471a);
        RectF rectF2 = this.f69474d;
        float f2 = this.f69475e;
        canvas.drawRoundRect(rectF2, f2, f2, this.f69478h);
        canvas.restoreToCount(iSaveLayer);
        super.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f69476f;
        setPadding(i3, i3, i3, i3);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.f69479i) {
            if (i == 0) {
                post(new RunnableC18651j6(this));
                return;
            }
            ValueAnimator valueAnimator = this.f69472b;
            if (valueAnimator != null) {
                valueAnimator.end();
            }
        }
    }

    public void setMaxSpreadDistance(int i) {
        this.f69476f = i;
    }

    public void setRoundRadius(int i) {
        this.f69475e = i;
    }

    public void startSpreadAnimation() {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        this.f69479i = true;
        if (!this.f69480j) {
            this.f69474d = new RectF(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
            RectF rectF = new RectF(this.f69474d);
            C18667l6 c18667l6 = new C18667l6();
            this.f69473c = c18667l6;
            c18667l6.f68642b = 255;
            c18667l6.f68641a = rectF;
            this.f69476f = Math.min(this.f69476f, Math.min((getWidth() - childAt.getWidth()) / 2, (getHeight() - childAt.getHeight()) / 2));
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f69472b = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.f69477g);
            this.f69472b.setRepeatMode(1);
            this.f69472b.setRepeatCount(-1);
            this.f69472b.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f69472b.addUpdateListener(new C18659k6(this));
            this.f69480j = true;
        }
        this.f69472b.start();
    }

    public SpreadAnimLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SpreadAnimLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69479i = true;
        setWillNotDraw(false);
        int color = getResources().getColor(AbstractC19247k.m78322a(context, "color_spread", "color"));
        this.f69476f = getResources().getDimensionPixelSize(AbstractC19247k.m78322a(getContext(), "myoffer_spread_max_distance_normal", "dimen"));
        this.f69475e = AbstractC19247k.m78321a(context, 4.0f);
        this.f69477g = 1000;
        Paint paint = new Paint();
        this.f69471a = paint;
        paint.setAntiAlias(true);
        paint.setAlpha(255);
        paint.setColor(color);
        Paint paint2 = new Paint(1);
        this.f69478h = paint2;
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }
}
