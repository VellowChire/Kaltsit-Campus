package com.byazt.qhs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 677, 1530})
public class TTCountdownViewForCircle extends View implements InterfaceC9585dt {

    /* JADX INFO: renamed from: a */
    public int f42973a;

    /* JADX INFO: renamed from: c */
    public float f42974c;

    /* JADX INFO: renamed from: cp */
    public RectF f42975cp;

    /* JADX INFO: renamed from: cz */
    public Paint f42976cz;

    /* JADX INFO: renamed from: dt */
    public int f42977dt;

    /* JADX INFO: renamed from: e */
    public AnimatorSet f42978e;

    /* JADX INFO: renamed from: fo */
    public float f42979fo;

    /* JADX INFO: renamed from: g */
    public boolean f42980g;

    /* JADX INFO: renamed from: h */
    public boolean f42981h;

    /* JADX INFO: renamed from: i */
    public float f42982i;

    /* JADX INFO: renamed from: jq */
    public Paint f42983jq;

    /* JADX INFO: renamed from: ju */
    public String f42984ju;

    /* JADX INFO: renamed from: l */
    public float f42985l;

    /* JADX INFO: renamed from: lg */
    public boolean f42986lg;

    /* JADX INFO: renamed from: mg */
    public AtomicBoolean f42987mg;

    /* JADX INFO: renamed from: mj */
    public float f42988mj;

    /* JADX INFO: renamed from: ot */
    public float f42989ot;

    /* JADX INFO: renamed from: p */
    public InterfaceC9587vf f42990p;

    /* JADX INFO: renamed from: pw */
    public ValueAnimator f42991pw;

    /* JADX INFO: renamed from: qa */
    public Paint f42992qa;

    /* JADX INFO: renamed from: t */
    public int f42993t;

    /* JADX INFO: renamed from: td */
    public ValueAnimator f42994td;

    /* JADX INFO: renamed from: tn */
    public Paint f42995tn;

    /* JADX INFO: renamed from: vf */
    public int f42996vf;

    /* JADX INFO: renamed from: w */
    public float f42997w;

    /* JADX INFO: renamed from: ww */
    public ValueAnimator f42998ww;

    /* JADX INFO: renamed from: y */
    public int f42999y;

    /* JADX INFO: renamed from: yz */
    public boolean f43000yz;

    /* JADX INFO: renamed from: z */
    public float f43001z;

    @Override // com.byazt.qhs.InterfaceC9585dt
    public View getView() {
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public float m45951vf(float f, float f2) {
        return f * f2;
    }

    /* JADX INFO: renamed from: vf */
    public float m45952vf(float f, int i) {
        return i * f;
    }

    public TTCountdownViewForCircle(Context context) {
        this(context, null);
    }

    public TTCountdownViewForCircle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTCountdownViewForCircle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f42996vf = Color.parseColor("#fce8b6");
        this.f42973a = Color.parseColor("#f0f0f0");
        this.f42993t = Color.parseColor("#ffffff");
        this.f42977dt = Color.parseColor("#7c7c7c");
        this.f42982i = 2.0f;
        this.f42997w = 12.0f;
        this.f42988mj = 18.0f;
        this.f42999y = 270;
        this.f42980g = false;
        this.f42979fo = 5.0f;
        this.f43001z = 5.0f;
        this.f42985l = 0.8f;
        this.f42984ju = "跳过";
        this.f42981h = false;
        this.f42986lg = false;
        this.f42974c = 1.0f;
        this.f42989ot = 1.0f;
        this.f43000yz = false;
        this.f42987mg = new AtomicBoolean(true);
        this.f42982i = m45943vf(2.0f);
        this.f42988mj = m45943vf(18.0f);
        this.f42997w = m45936a(12.0f);
        this.f42999y %= 360;
        m45940dt();
        m45941i();
    }

    /* JADX INFO: renamed from: dt */
    private void m45940dt() {
        Paint paint = new Paint(1);
        this.f42992qa = paint;
        paint.setColor(this.f42996vf);
        this.f42992qa.setStrokeWidth(this.f42982i);
        this.f42992qa.setAntiAlias(true);
        Paint paint2 = this.f42992qa;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.f42976cz = paint3;
        paint3.setColor(this.f42993t);
        this.f42976cz.setAntiAlias(true);
        this.f42976cz.setStrokeWidth(this.f42982i);
        this.f42976cz.setStyle(Paint.Style.FILL);
        Paint paint4 = new Paint(1);
        this.f42983jq = paint4;
        paint4.setColor(this.f42973a);
        this.f42983jq.setAntiAlias(true);
        this.f42983jq.setStrokeWidth(this.f42982i / 2.0f);
        this.f42983jq.setStyle(style);
        Paint paint5 = new Paint(1);
        this.f42995tn = paint5;
        paint5.setColor(this.f42977dt);
        this.f42983jq.setAntiAlias(true);
        this.f42995tn.setTextSize(this.f42997w);
        this.f42995tn.setTextAlign(Paint.Align.CENTER);
    }

    /* JADX INFO: renamed from: i */
    private void m45941i() {
        float f = this.f42988mj;
        this.f42975cp = new RectF(-f, -f, f, f);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            size = m45948w();
        }
        if (mode2 != 1073741824) {
            size2 = m45948w();
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX INFO: renamed from: w */
    private int m45948w() {
        return (int) ((((this.f42982i / 2.0f) + this.f42988mj) * 2.0f) + m45943vf(4.0f));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        m45939a(canvas);
        m45945vf(canvas);
    }

    /* JADX INFO: renamed from: vf */
    private void m45945vf(Canvas canvas) {
        canvas.save();
        Paint.FontMetrics fontMetrics = this.f42995tn.getFontMetrics();
        String strM52310kd = C9390c.m44357a().m52310kd();
        this.f42984ju = strM52310kd;
        if (TextUtils.isEmpty(strM52310kd)) {
            this.f42984ju = "跳过";
        }
        canvas.drawText(this.f42984ju, 0.0f, 0.0f - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.f42995tn);
        canvas.restore();
    }

    /* JADX INFO: renamed from: a */
    private void m45939a(Canvas canvas) {
        float f;
        canvas.save();
        float fM45952vf = m45952vf(this.f42974c, 360);
        if (this.f42980g) {
            f = this.f42999y - fM45952vf;
        } else {
            f = this.f42999y;
        }
        float f2 = f;
        canvas.drawCircle(0.0f, 0.0f, this.f42988mj, this.f42976cz);
        canvas.drawCircle(0.0f, 0.0f, this.f42988mj, this.f42983jq);
        canvas.drawArc(this.f42975cp, f2, fM45952vf, false, this.f42992qa);
        canvas.restore();
    }

    @Override // com.byazt.qhs.InterfaceC9585dt
    /* JADX INFO: renamed from: vf */
    public void mo45934vf() {
        if (this.f42986lg) {
            return;
        }
        AnimatorSet animatorSet = this.f42978e;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f42978e.cancel();
            this.f42978e = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f42978e = animatorSet2;
        animatorSet2.playTogether(getNumAnim(), getArcAnim());
        this.f42978e.setInterpolator(new LinearInterpolator());
        this.f42978e.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.qhs.TTCountdownViewForCircle.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TTCountdownViewForCircle.this.f43000yz = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (TTCountdownViewForCircle.this.f43000yz) {
                    TTCountdownViewForCircle.this.f43000yz = false;
                } else if (TTCountdownViewForCircle.this.f42990p != null) {
                    TTCountdownViewForCircle.this.f42990p.mo35399vf();
                }
            }
        });
        try {
            Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
            declaredField.setAccessible(true);
            if (declaredField.getFloat(null) < 1.0f) {
                declaredField.setFloat(null, 1.0f);
            }
        } catch (Throwable unused) {
        }
        this.f42978e.start();
        if (this.f42987mg.get()) {
            return;
        }
        m45949a();
    }

    @Override // com.byazt.qhs.InterfaceC9585dt
    /* JADX INFO: renamed from: vf */
    public void mo45935vf(boolean z) {
        this.f42986lg = z;
        if (z) {
            m45942mj();
        }
    }

    private ValueAnimator getNumAnim() {
        ValueAnimator valueAnimator = this.f42991pw;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f42991pw = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f42989ot, 0.0f);
        this.f42991pw = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f42991pw.setDuration((long) (m45951vf(this.f42989ot, this.f43001z) * 1000.0f));
        this.f42991pw.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.qhs.TTCountdownViewForCircle.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TTCountdownViewForCircle.this.f42989ot = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                TTCountdownViewForCircle.this.invalidate();
            }
        });
        return this.f42991pw;
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator = this.f42998ww;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f42998ww = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f42974c, 0.0f);
        this.f42998ww = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f42998ww.setDuration((long) (m45951vf(this.f42974c, this.f42979fo) * 1000.0f));
        this.f42998ww.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.qhs.TTCountdownViewForCircle.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TTCountdownViewForCircle.this.f42974c = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                TTCountdownViewForCircle.this.invalidate();
            }
        });
        return this.f42998ww;
    }

    /* JADX INFO: renamed from: mj */
    private void m45942mj() {
        try {
            AnimatorSet animatorSet = this.f42978e;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.f42978e = null;
            }
            ValueAnimator valueAnimator = this.f42994td;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f42994td = null;
            }
            ValueAnimator valueAnimator2 = this.f42991pw;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.f42991pw = null;
            }
            ValueAnimator valueAnimator3 = this.f42998ww;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.f42998ww = null;
            }
            this.f42974c = 1.0f;
            this.f42989ot = 1.0f;
            invalidate();
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        m45942mj();
        super.onDetachedFromWindow();
    }

    @Override // com.byazt.qhs.InterfaceC9585dt
    public void setCountDownTime(int i) {
        float f = i;
        this.f43001z = f;
        this.f42979fo = f;
        m45942mj();
    }

    /* JADX INFO: renamed from: vf */
    private float m45943vf(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: a */
    private float m45936a(float f) {
        return TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    public InterfaceC9587vf getCountdownListener() {
        return this.f42990p;
    }

    @Override // com.byazt.qhs.InterfaceC9585dt
    public void setCountdownListener(InterfaceC9587vf interfaceC9587vf) {
        this.f42990p = interfaceC9587vf;
        this.f42987mg.get();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.f42987mg.set(z);
        if (this.f42986lg) {
            return;
        }
        if (!this.f42987mg.get()) {
            m45949a();
        } else {
            m45950t();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45949a() {
        try {
            AnimatorSet animatorSet = this.f42978e;
            if (animatorSet != null) {
                animatorSet.pause();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public void m45950t() {
        AnimatorSet animatorSet;
        try {
            if (this.f42986lg || (animatorSet = this.f42978e) == null) {
                return;
            }
            animatorSet.resume();
        } catch (Throwable unused) {
        }
    }
}
