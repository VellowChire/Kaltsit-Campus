package com.kwad.sdk.core.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.ColorInt;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class ScaleAnimSeekBar extends View {
    private Drawable bbA;
    private boolean bbB;
    private boolean bbC;
    private boolean bbD;
    private boolean bbE;
    private boolean bbF;
    private WeakReference<InterfaceC15213a> bbG;
    private boolean bbH;
    private boolean bbI;
    private ValueAnimator bbJ;
    private ValueAnimator bbK;
    private ValueAnimator bbL;
    private float bbM;
    private float bbN;
    private float bbO;
    private float bbP;
    private int bbQ;
    private boolean bbR;
    private Paint bbc;
    private int bbd;
    private int bbe;
    private int bbf;
    private int bbg;
    private int bbh;
    private int bbi;
    private int bbj;
    private int bbk;
    private boolean bbl;
    private int bbm;
    private int bbn;
    private int bbo;
    private int bbp;
    private int bbq;
    private int bbr;
    private int bbs;
    private GradientDrawable bbt;
    private GradientDrawable bbu;
    private GradientDrawable bbv;
    private Rect bbw;
    private Rect bbx;
    private Rect bby;
    private Rect bbz;

    /* JADX INFO: renamed from: com.kwad.sdk.core.view.ScaleAnimSeekBar$a */
    public interface InterfaceC15213a {
        /* JADX INFO: renamed from: a */
        void mo65431a(ScaleAnimSeekBar scaleAnimSeekBar);

        /* JADX INFO: renamed from: a */
        void mo65432a(ScaleAnimSeekBar scaleAnimSeekBar, boolean z);

        /* JADX INFO: renamed from: zV */
        void mo65433zV();
    }

    public ScaleAnimSeekBar(Context context) {
        this(context, null);
    }

    public ScaleAnimSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScaleAnimSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bbi = 100;
        this.bbl = false;
        this.bbA = null;
        this.bbB = false;
        this.bbC = false;
        this.bbD = false;
        this.bbE = true;
        this.bbH = true;
        this.bbI = false;
        this.bbM = 1.0f;
        this.bbN = 1.34f;
        this.bbO = 1.0f;
        this.bbP = 2.0f;
        init(context, attributeSet);
    }

    /* JADX INFO: renamed from: cn */
    private void m69446cn(Context context) {
        this.bbH = true;
        this.bbQ = C14445a.m66635a(context, 10.0f);
        this.bbg = C14445a.m66635a(context, 3.0f);
        this.bbn = C14445a.m66635a(context, 20.0f);
        this.bbA = null;
        this.bbI = false;
        this.bbk = C14445a.m66635a(context, 0.5f);
        this.bbj = C14445a.m66635a(context, 1.0f);
        this.bbd = 654311423;
        this.bbe = -1;
        this.bbf = 1090519039;
        this.bbh = 0;
        this.bbi = 100;
        this.bbl = false;
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            m69446cn(context);
        }
        Paint paint = new Paint();
        this.bbc = paint;
        paint.setStyle(Paint.Style.FILL);
        this.bbc.setAntiAlias(true);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.bbt = gradientDrawable;
        gradientDrawable.setShape(0);
        this.bbt.setColor(this.bbd);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.bbu = gradientDrawable2;
        gradientDrawable2.setShape(0);
        this.bbu.setColor(this.bbe);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        this.bbv = gradientDrawable3;
        gradientDrawable3.setShape(0);
        this.bbv.setColor(this.bbf);
        this.bbw = new Rect();
        this.bbx = new Rect();
        this.bbz = new Rect();
        this.bby = new Rect();
        this.bbo = this.bbh;
    }

    /* JADX INFO: renamed from: E */
    private void m69435E(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        if (this.bbH) {
            this.bbm = (int) (i - ((this.bbQ * 2) * (this.bbN - this.bbM)));
        } else {
            this.bbm = i - (this.bbQ * 2);
        }
        Rect rect = this.bbw;
        int i3 = this.bbk;
        int i4 = -i3;
        rect.top = i4;
        rect.bottom = -i4;
        boolean z = this.bbl;
        rect.left = (z ? -i : -this.bbm) / 2;
        rect.right = z ? i / 2 : this.bbm / 2;
        Rect rect2 = this.bbx;
        int i5 = -i3;
        rect2.top = i5;
        rect2.bottom = -i5;
        rect2.left = (z ? -i : -this.bbm) / 2;
        int i6 = this.bbm;
        rect2.right = (-i6) / 2;
        Rect rect3 = this.bby;
        rect3.top = -i3;
        rect3.bottom = -rect2.top;
        rect3.left = (z ? -i : -i6) / 2;
        rect3.right = (-i6) / 2;
        Rect rect4 = this.bbz;
        int i7 = this.bbg;
        rect4.top = -i7;
        rect4.bottom = i7;
        rect4.left = ((-i6) / 2) - i7;
        rect4.right = ((-i6) / 2) + i7;
        setThumbDrawable(this.bbA);
        setProgress(this.bbo);
        setSecondaryProgress(this.bbq);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            this.bbs = size;
        } else {
            this.bbs = getWidth();
        }
        if (mode2 == 1073741824) {
            this.bbr = size2;
        } else {
            this.bbr = getHeight();
        }
        m69435E(this.bbs, this.bbr);
        setMeasuredDimension(this.bbs, this.bbr);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(this.bbs / 2, this.bbr / 2);
        m69438a(canvas, this.bbw, this.bbt);
        m69438a(canvas, this.bby, this.bbv);
        m69438a(canvas, this.bbx, this.bbu);
        if (this.bbR) {
            m69447d(canvas);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: bL */
    public final void m69455bL(boolean z) {
        this.bbR = z;
        m69442bM(z);
    }

    /* JADX INFO: renamed from: a */
    private void m69438a(Canvas canvas, Rect rect, GradientDrawable gradientDrawable) {
        canvas.save();
        Rect rect2 = new Rect();
        float f = rect.top;
        float f2 = this.bbO;
        rect2.top = (int) (f * f2);
        rect2.bottom = (int) (rect.bottom * f2);
        rect2.left = rect.left;
        rect2.right = rect.right;
        gradientDrawable.setBounds(rect2);
        gradientDrawable.setCornerRadius(this.bbj * this.bbO);
        gradientDrawable.draw(canvas);
        canvas.restore();
    }

    /* JADX INFO: renamed from: d */
    private void m69447d(Canvas canvas) {
        canvas.save();
        Drawable drawable = this.bbA;
        if (drawable != null) {
            drawable.setBounds(this.bbz);
            this.bbA.draw(canvas);
        } else {
            this.bbc.setColor(this.bbe);
            canvas.drawCircle(this.bbz.centerX(), this.bbz.centerY(), (this.bbz.width() * this.bbM) / 2.0f, this.bbc);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: h */
    private boolean m69450h(float f, float f2) {
        int i;
        int i2;
        Rect rect = this.bbz;
        int i3 = rect.left;
        int i4 = rect.right;
        if (i3 >= i4 || (i = rect.top) >= (i2 = rect.bottom)) {
            return false;
        }
        float f3 = this.bbM;
        int i5 = this.bbn;
        return f >= (((float) i3) * f3) - ((float) i5) && f <= (((float) i4) * f3) + ((float) i5) && f2 >= (((float) i) * f3) - ((float) i5) && f2 <= (((float) i2) * f3) + ((float) i5);
    }

    /* JADX INFO: renamed from: i */
    private boolean m69451i(float f, float f2) {
        int i;
        int i2;
        Rect rect = this.bbw;
        int i3 = rect.left;
        int i4 = rect.right;
        if (i3 >= i4 || (i = rect.top) >= (i2 = rect.bottom)) {
            return false;
        }
        float f3 = this.bbO;
        int i5 = this.bbn;
        return f >= (((float) i3) * f3) - ((float) i5) && f <= (((float) i4) * f3) + ((float) i5) && f2 >= (((float) i) * f3) - ((float) i5) && f2 <= (((float) i2) * f3) + ((float) i5);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX() - (this.bbs / 2);
        float y = motionEvent.getY() - (this.bbr / 2);
        ViewParent parent = getParent();
        InterfaceC15213a onSeekBarChangedListener = getOnSeekBarChangedListener();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && (this.bbB || this.bbC)) {
                    m69437a(m69449eR((int) x), false, true);
                }
            } else {
                this.bbF = false;
                if (this.bbC || this.bbB) {
                    this.bbC = false;
                    this.bbB = false;
                    m69437a(m69449eR((int) x), this.bbI, true);
                    if (onSeekBarChangedListener != null) {
                        onSeekBarChangedListener.mo65431a(this);
                    }
                }
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                }
            }
        } else {
            if (!this.bbE) {
                return super.onTouchEvent(motionEvent);
            }
            if (m69450h(x, y)) {
                m69442bM(true);
                this.bbB = true;
                this.bbF = true;
                if (onSeekBarChangedListener != null) {
                    onSeekBarChangedListener.mo65433zV();
                }
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            } else if (m69451i(x, y)) {
                m69442bM(true);
                this.bbC = true;
                if (onSeekBarChangedListener != null) {
                    onSeekBarChangedListener.mo65433zV();
                }
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        return true;
    }

    private InterfaceC15213a getOnSeekBarChangedListener() {
        WeakReference<InterfaceC15213a> weakReference = this.bbG;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m69437a(int i, boolean z, boolean z2) {
        int i2 = this.bbh;
        if (i <= i2 || i >= (i2 = this.bbi)) {
            i = i2;
        }
        m69452j(z, i);
        InterfaceC15213a onSeekBarChangedListener = getOnSeekBarChangedListener();
        if (onSeekBarChangedListener != null && this.bbp != this.bbo) {
            this.bbD = z2;
            onSeekBarChangedListener.mo65432a(this, z2);
            this.bbD = false;
        }
        this.bbp = this.bbo;
    }

    /* JADX INFO: renamed from: j */
    private void m69452j(boolean z, int i) {
        if (z) {
            float fM69454q = m69454q(m69448eQ(this.bbo));
            float fM69454q2 = m69454q(m69448eQ(i));
            ValueAnimator valueAnimator = this.bbL;
            if (valueAnimator == null) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.bbL = valueAnimator2;
                valueAnimator2.setDuration(300L);
                this.bbL.setInterpolator(new Interpolator() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.1
                    @Override // android.animation.TimeInterpolator
                    public final float getInterpolation(float f) {
                        float f2 = f - 1.0f;
                        return (f2 * f2 * f2) + 1.0f;
                    }
                });
                this.bbL.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        float fFloatValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                        ScaleAnimSeekBar scaleAnimSeekBar = ScaleAnimSeekBar.this;
                        scaleAnimSeekBar.bbo = scaleAnimSeekBar.m69449eR((int) fFloatValue);
                        ScaleAnimSeekBar.this.m69453p(fFloatValue);
                    }
                });
            } else {
                valueAnimator.cancel();
            }
            this.bbL.setFloatValues(fM69454q, fM69454q2);
            this.bbL.start();
            return;
        }
        this.bbo = i;
        m69453p(m69454q(m69448eQ(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m69453p(float f) {
        Rect rect = this.bbz;
        int i = this.bbg;
        rect.left = (int) (f - i);
        rect.right = (int) (i + f);
        this.bbx.right = (int) f;
        invalidate();
    }

    public void setSecondaryProgress(int i) {
        int i2 = this.bbh;
        if (i <= i2 || i >= (i2 = this.bbi)) {
            i = i2;
        }
        this.bbq = i;
        this.bby.right = (int) m69454q(m69448eQ(i));
        invalidate();
    }

    public int getSecondaryProgress() {
        return this.bbq;
    }

    /* JADX INFO: renamed from: bM */
    private void m69442bM(boolean z) {
        if (this.bbH) {
            if (z) {
                m69443bN(true);
                m69444bO(true);
            } else {
                m69443bN(false);
                m69444bO(false);
            }
        }
    }

    /* JADX INFO: renamed from: bN */
    private void m69443bN(boolean z) {
        float f = this.bbM;
        float f2 = z ? this.bbN : 1.0f;
        ValueAnimator valueAnimator = this.bbJ;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.bbJ = valueAnimator2;
            valueAnimator2.setDuration(250L);
            this.bbJ.setInterpolator(new LinearInterpolator());
            this.bbJ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    ScaleAnimSeekBar.this.bbM = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                    ScaleAnimSeekBar.this.requestLayout();
                }
            });
        } else {
            valueAnimator.cancel();
        }
        this.bbJ.setFloatValues(f, f2);
        this.bbJ.start();
    }

    /* JADX INFO: renamed from: bO */
    private void m69444bO(boolean z) {
        float f = this.bbO;
        float f2 = z ? this.bbP : 1.0f;
        ValueAnimator valueAnimator = this.bbK;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.bbK = valueAnimator2;
            valueAnimator2.setDuration(250L);
            this.bbK.setInterpolator(new LinearInterpolator());
            this.bbK.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.sdk.core.view.ScaleAnimSeekBar.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    ScaleAnimSeekBar.this.bbO = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                    ScaleAnimSeekBar.this.requestLayout();
                }
            });
        } else {
            valueAnimator.cancel();
        }
        this.bbK.setFloatValues(f, f2);
        this.bbK.start();
    }

    /* JADX INFO: renamed from: q */
    private float m69454q(float f) {
        float f2 = this.bbm / 2;
        if (f > f2) {
            return f2;
        }
        float f3 = -f2;
        return f < f3 ? f3 : f;
    }

    public int getProgress() {
        return this.bbo;
    }

    public void setProgress(int i) {
        m69437a(i, false, false);
    }

    public void setMinProgress(int i) {
        this.bbh = i;
        if (this.bbo < i) {
            this.bbo = i;
        }
    }

    public void setMaxProgress(int i) {
        this.bbi = i;
    }

    public int getMaxProgress() {
        return this.bbi;
    }

    public void setProgressBackgroundColor(@ColorInt int i) {
        this.bbd = i;
        this.bbt.setColor(i);
    }

    public void setProgressColor(@ColorInt int i) {
        this.bbe = i;
        this.bbu.setColor(i);
    }

    public void setSecondaryProgressColor(@ColorInt int i) {
        this.bbf = i;
        this.bbv.setColor(i);
    }

    public void setThumbDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        this.bbA = drawable;
    }

    public void setThumbEnable(boolean z) {
        this.bbE = z;
    }

    public void setThumbTouchOffset(int i) {
        this.bbn = i;
        invalidate();
    }

    /* JADX INFO: renamed from: eQ */
    private float m69448eQ(int i) {
        int i2 = this.bbm;
        int i3 = this.bbh;
        return ((i2 * (i - i3)) / (this.bbi - i3)) - (i2 / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eR */
    public int m69449eR(int i) {
        int i2 = this.bbm;
        if (i > i2 / 2) {
            return this.bbi;
        }
        if (i < (-i2) / 2) {
            return this.bbh;
        }
        return Math.round(((i + (i2 / 2.0f)) * (this.bbi - this.bbh)) / i2) + this.bbh;
    }

    public void setOnSeekBarChangeListener(InterfaceC15213a interfaceC15213a) {
        this.bbG = new WeakReference<>(interfaceC15213a);
    }

    public int getProgressX() {
        return (int) (getX() + (this.bbg * this.bbN));
    }

    public int getProgressLength() {
        return this.bbm;
    }

    public void setThumbScale(float f) {
        this.bbM = f;
    }
}
