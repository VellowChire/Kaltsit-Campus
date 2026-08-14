package com.byazt.thn;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.bykv.p828vk.component.ttvideo.player.C11367C;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2316, 2317})
public class DoubleColorBallAnimationView extends View {

    /* JADX INFO: renamed from: a */
    public final float f45585a;

    /* JADX INFO: renamed from: c */
    public float f45586c;

    /* JADX INFO: renamed from: cz */
    public int f45587cz;

    /* JADX INFO: renamed from: dt */
    public final float f45588dt;

    /* JADX INFO: renamed from: fo */
    public final PorterDuffXfermode f45589fo;

    /* JADX INFO: renamed from: g */
    public Paint f45590g;

    /* JADX INFO: renamed from: h */
    public int f45591h;

    /* JADX INFO: renamed from: i */
    public final float f45592i;

    /* JADX INFO: renamed from: jq */
    public float f45593jq;

    /* JADX INFO: renamed from: ju */
    public boolean f45594ju;

    /* JADX INFO: renamed from: l */
    public boolean f45595l;

    /* JADX INFO: renamed from: lg */
    public boolean f45596lg;

    /* JADX INFO: renamed from: mj */
    public int f45597mj;

    /* JADX INFO: renamed from: ot */
    public float f45598ot;

    /* JADX INFO: renamed from: qa */
    public long f45599qa;

    /* JADX INFO: renamed from: t */
    public final float f45600t;

    /* JADX INFO: renamed from: tn */
    public float f45601tn;

    /* JADX INFO: renamed from: vf */
    public final float f45602vf;

    /* JADX INFO: renamed from: w */
    public final long f45603w;

    /* JADX INFO: renamed from: y */
    public int f45604y;

    /* JADX INFO: renamed from: z */
    public float f45605z;

    /* JADX INFO: renamed from: vf */
    private float m49244vf(float f) {
        return ((double) f) < 0.5d ? 2.0f * f * f : ((f * 2.0f) * (2.0f - f)) - 1.0f;
    }

    public DoubleColorBallAnimationView(Context context) {
        this(context, null);
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f45602vf = 0.25f;
        this.f45585a = 0.375f;
        this.f45600t = 0.16f;
        this.f45588dt = 0.32f;
        this.f45592i = 400.0f;
        this.f45603w = 17L;
        this.f45597mj = -119723;
        this.f45604y = -14289682;
        this.f45589fo = new PorterDuffXfermode(PorterDuff.Mode.XOR);
        this.f45595l = false;
        this.f45594ju = false;
        this.f45591h = 0;
        this.f45596lg = false;
        this.f45599qa = -1L;
        this.f45587cz = -1;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            m49245a();
        } else {
            m49246t();
        }
    }

    public void setProgressBarInfo(int i) {
        if (i > 0) {
            this.f45587cz = i;
            this.f45593jq = i / 2.0f;
            float f = (i >> 1) * 0.32f;
            this.f45601tn = f;
            float f2 = (i * 0.16f) + f;
            this.f45586c = f2;
            this.f45598ot = i - (f2 * 2.0f);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m49246t();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m49247vf() {
        return this.f45596lg;
    }

    /* JADX INFO: renamed from: a */
    public void m49245a() {
        m49243i();
        this.f45596lg = true;
        this.f45595l = true;
        postInvalidate();
    }

    /* JADX INFO: renamed from: t */
    public void m49246t() {
        this.f45596lg = false;
        this.f45594ju = false;
        this.f45605z = 0.0f;
    }

    public void setProgress(float f) {
        if (!this.f45594ju) {
            m49243i();
        }
        this.f45605z = f;
        this.f45596lg = false;
        this.f45595l = false;
        postInvalidate();
    }

    /* JADX INFO: renamed from: dt */
    private Paint m49242dt() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMin = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.f45587cz <= iMin || iMin <= 0) {
            return;
        }
        setProgressBarInfo(iMin);
    }

    /* JADX INFO: renamed from: i */
    private void m49243i() {
        this.f45599qa = -1L;
        if (this.f45587cz <= 0) {
            setProgressBarInfo(C11112ab.m54256t(getContext(), 60.0f));
        }
        int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
        if (this.f45587cz > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
        if (this.f45590g == null) {
            this.f45590g = m49242dt();
        }
        this.f45594ju = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if ((m49247vf() || !this.f45595l) && this.f45594ju) {
            if (this.f45595l) {
                long jNanoTime = System.nanoTime() / C11367C.MICROS_PER_SECOND;
                if (this.f45599qa < 0) {
                    this.f45599qa = jNanoTime;
                }
                float f = (jNanoTime - this.f45599qa) / 400.0f;
                this.f45605z = f;
                int i = (int) f;
                z = ((this.f45591h + i) & 1) == 1;
                this.f45605z = f - i;
            }
            try {
                float fM49244vf = m49244vf(this.f45605z);
                int i2 = this.f45587cz;
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, i2, i2, this.f45590g, 31);
                float f2 = (this.f45598ot * fM49244vf) + this.f45586c;
                float f3 = ((double) fM49244vf) < 0.5d ? fM49244vf * 2.0f : 2.0f - (fM49244vf * 2.0f);
                float f4 = this.f45601tn;
                float f5 = (0.25f * f3 * f4) + f4;
                this.f45590g.setColor(z ? this.f45604y : this.f45597mj);
                canvas.drawCircle(f2, this.f45593jq, f5, this.f45590g);
                float f6 = this.f45587cz - f2;
                float f7 = this.f45601tn;
                float f8 = f7 - ((f3 * 0.375f) * f7);
                this.f45590g.setColor(z ? this.f45597mj : this.f45604y);
                this.f45590g.setXfermode(this.f45589fo);
                canvas.drawCircle(f6, this.f45593jq, f8, this.f45590g);
                this.f45590g.setXfermode(null);
                canvas.restoreToCount(iSaveLayer);
            } catch (Throwable unused) {
            }
            postInvalidateDelayed(17L);
        }
    }

    public void setCycleBias(int i) {
        this.f45591h = i;
    }
}
