package com.ubix.ssp.p1504ad.p1509e;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23174f extends View {

    /* JADX INFO: renamed from: a */
    private Paint f72082a;

    /* JADX INFO: renamed from: b */
    private int f72083b;

    /* JADX INFO: renamed from: c */
    private Paint f72084c;

    /* JADX INFO: renamed from: d */
    private int f72085d;

    /* JADX INFO: renamed from: e */
    private Paint f72086e;

    /* JADX INFO: renamed from: f */
    private int f72087f;

    /* JADX INFO: renamed from: g */
    private Paint f72088g;

    /* JADX INFO: renamed from: h */
    private int f72089h;

    /* JADX INFO: renamed from: i */
    private float f72090i;

    /* JADX INFO: renamed from: j */
    private String f72091j;

    /* JADX INFO: renamed from: k */
    private int f72092k;

    /* JADX INFO: renamed from: l */
    private int f72093l;

    /* JADX INFO: renamed from: m */
    private long f72094m;

    /* JADX INFO: renamed from: n */
    private long f72095n;

    /* JADX INFO: renamed from: o */
    private boolean f72096o;

    /* JADX INFO: renamed from: p */
    private b f72097p;

    /* JADX INFO: renamed from: q */
    private ValueAnimator f72098q;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.f$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C23174f.this.f72093l = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            C23174f c23174f = C23174f.this;
            c23174f.f72095n = c23174f.f72094m - valueAnimator.getCurrentPlayTime();
            if (C23174f.this.f72097p != null) {
                C23174f.this.f72097p.m79187a(C23174f.this.f72093l, C23174f.this.f72093l == 0);
            }
            C23174f.this.invalidate();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.f$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void m79187a(int i, boolean z);
    }

    public C23174f(Context context) {
        super(context);
        this.f72083b = 1073741823;
        this.f72085d = -1493172225;
        this.f72087f = -1;
        this.f72089h = -14606047;
        this.f72090i = 12.0f;
        this.f72091j = "";
        this.f72093l = 100;
        this.f72094m = 5000L;
        this.f72095n = 5000L;
        this.f72096o = true;
        m79176a();
    }

    public C23174f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f72083b = 1073741823;
        this.f72085d = -1493172225;
        this.f72087f = -1;
        this.f72089h = -14606047;
        this.f72090i = 12.0f;
        this.f72091j = "";
        this.f72093l = 100;
        this.f72094m = 5000L;
        this.f72095n = 5000L;
        this.f72096o = true;
        m79176a();
    }

    public C23174f(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f72083b = 1073741823;
        this.f72085d = -1493172225;
        this.f72087f = -1;
        this.f72089h = -14606047;
        this.f72090i = 12.0f;
        this.f72091j = "";
        this.f72093l = 100;
        this.f72094m = 5000L;
        this.f72095n = 5000L;
        this.f72096o = true;
        m79176a();
    }

    /* JADX INFO: renamed from: a */
    public static int m79172a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    private void m79176a() {
        Paint paint = new Paint();
        this.f72084c = paint;
        int iM79172a = m79172a(getContext(), 2.0f);
        this.f72092k = iM79172a;
        paint.setStrokeWidth(iM79172a);
        Paint paint2 = this.f72084c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.f72084c.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f72086e = paint3;
        int iM79172a2 = m79172a(getContext(), 2.0f);
        this.f72092k = iM79172a2;
        paint3.setStrokeWidth(iM79172a2);
        this.f72086e.setStyle(style);
        this.f72086e.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.f72088g = paint4;
        Paint.Style style2 = Paint.Style.FILL;
        paint4.setStyle(style2);
        this.f72088g.setAntiAlias(true);
        Paint paint5 = new Paint();
        this.f72082a = paint5;
        paint5.setStyle(style2);
        this.f72082a.setAntiAlias(true);
    }

    /* JADX INFO: renamed from: a */
    private void m79177a(Canvas canvas) {
        canvas.save();
        canvas.rotate(-90.0f, getMeasuredWidth() / 2, getMeasuredHeight() / 2);
        float f = this.f72092k;
        RectF rectF = new RectF(f, f, getMeasuredWidth() - this.f72092k, getMeasuredHeight() - this.f72092k);
        float fM79178b = m79178b() * 360.0f;
        canvas.drawArc(rectF, 0.0f, 360.0f, false, this.f72084c);
        canvas.drawArc(rectF, 0.0f, fM79178b, false, this.f72086e);
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    private float m79178b() {
        return this.f72093l / 100.0f;
    }

    /* JADX INFO: renamed from: b */
    public static int m79179b(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* JADX INFO: renamed from: b */
    private void m79181b(Canvas canvas) {
        Rect rect = new Rect();
        Paint paint = this.f72088g;
        String str = this.f72091j;
        paint.getTextBounds(str, 0, str.length(), rect);
        Paint.FontMetrics fontMetrics = this.f72088g.getFontMetrics();
        String str2 = this.f72091j;
        float measuredWidth = (getMeasuredWidth() / 2) - (rect.width() / 2);
        float measuredHeight = getMeasuredHeight() / 2;
        float f = fontMetrics.descent;
        canvas.drawText(str2, measuredWidth, (measuredHeight - f) + ((f - fontMetrics.ascent) / 2.0f), this.f72088g);
    }

    /* JADX INFO: renamed from: f */
    private void m79183f() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(100, 0);
        this.f72098q = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(this.f72094m);
        this.f72098q.setInterpolator(new LinearInterpolator());
        this.f72098q.addUpdateListener(new a());
        this.f72098q.start();
    }

    /* JADX INFO: renamed from: c */
    public void m79184c() {
        ValueAnimator valueAnimator = this.f72098q;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m79185d() {
        ValueAnimator valueAnimator = this.f72098q;
        if (valueAnimator != null) {
            valueAnimator.resume();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m79186e() {
        m79183f();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f72084c.setColor(this.f72085d);
        this.f72086e.setColor(this.f72087f);
        this.f72088g.setColor(this.f72089h);
        this.f72088g.setTextSize(this.f72090i);
        this.f72082a.setColor(this.f72083b);
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, (getMeasuredWidth() / 2) - this.f72092k, this.f72082a);
        if (this.f72091j == null) {
            this.f72096o = true;
        }
        if (this.f72096o) {
            long j = this.f72095n;
            String strValueOf = String.valueOf((j / 1000) + ((long) (j == this.f72094m ? 0 : 1)));
            if (this.f72095n <= 0) {
                strValueOf = "0";
            }
            this.f72091j = strValueOf + "s";
        }
        m79181b(canvas);
        m79177a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            size = m79172a(getContext(), 50.0f);
        }
        if (mode2 != 1073741824) {
            size2 = m79172a(getContext(), 50.0f);
        }
        if (size != size2) {
            size = Math.max(size, size2);
            size2 = size;
        }
        setMeasuredDimension(size, size2);
    }

    public void setBgColor(int i) {
        this.f72083b = i;
    }

    public void setCountdownListener(b bVar) {
        this.f72097p = bVar;
    }

    public void setDuration(long j) {
        this.f72094m = j;
    }

    public void setProgressColor(int i) {
        this.f72085d = i;
    }

    public void setProgressLightColor(int i) {
        this.f72087f = i;
    }

    public void setText(String str) {
        this.f72091j = str;
        this.f72096o = false;
    }

    public void setTextColor(int i) {
        this.f72089h = i;
    }

    public void setTextSize(float f) {
        this.f72090i = m79179b(getContext(), f);
    }
}
