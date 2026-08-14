package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.view.InputDeviceCompat;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.s */
/* JADX INFO: loaded from: classes.dex */
public final class C2617s extends View {

    /* JADX INFO: renamed from: a */
    public Paint f4136a;

    /* JADX INFO: renamed from: b */
    public int f4137b;

    /* JADX INFO: renamed from: c */
    public Paint f4138c;

    /* JADX INFO: renamed from: d */
    public int f4139d;

    /* JADX INFO: renamed from: e */
    public Paint f4140e;

    /* JADX INFO: renamed from: f */
    public int f4141f;

    /* JADX INFO: renamed from: g */
    public Paint f4142g;

    /* JADX INFO: renamed from: h */
    public int f4143h;

    /* JADX INFO: renamed from: i */
    public float f4144i;

    /* JADX INFO: renamed from: j */
    public String f4145j;

    /* JADX INFO: renamed from: k */
    public int f4146k;

    /* JADX INFO: renamed from: l */
    public int f4147l;

    /* JADX INFO: renamed from: m */
    public long f4148m;

    /* JADX INFO: renamed from: n */
    public long f4149n;

    /* JADX INFO: renamed from: o */
    public InterfaceC2609o f4150o;

    /* JADX INFO: renamed from: p */
    public boolean f4151p;

    /* JADX INFO: renamed from: q */
    public final int f4152q;

    /* JADX INFO: renamed from: r */
    public final int f4153r;

    /* JADX INFO: renamed from: s */
    public int f4154s;

    /* JADX INFO: renamed from: t */
    public int f4155t;

    /* JADX INFO: renamed from: u */
    public InterfaceC2615r f4156u;

    /* JADX INFO: renamed from: v */
    public ValueAnimator f4157v;

    public C2617s(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4137b = -3355444;
        this.f4139d = -16776961;
        this.f4141f = InputDeviceCompat.SOURCE_ANY;
        this.f4143h = -1;
        this.f4144i = 12.0f;
        this.f4147l = 100;
        this.f4148m = 5000L;
        this.f4149n = 5000L;
        this.f4151p = true;
        this.f4152q = 75;
        this.f4153r = 31;
        this.f4154s = 1;
        this.f4155t = 0;
        this.f4156u = new C2611p(0);
        m1794a(attributeSet);
        m1793a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1794a(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C1244R.styleable.JuTuiCountdownView);
        long j = (long) (typedArrayObtainStyledAttributes.getFloat(C1244R.styleable.JuTuiCountdownView_cd_duration, 5.0f) * 1000.0f);
        this.f4148m = j;
        this.f4149n = j;
        this.f4139d = typedArrayObtainStyledAttributes.getColor(C1244R.styleable.JuTuiCountdownView_cd_progress_color, -16776961);
        this.f4141f = typedArrayObtainStyledAttributes.getColor(C1244R.styleable.JuTuiCountdownView_cd_progress_light_color, InputDeviceCompat.SOURCE_ANY);
        if (typedArrayObtainStyledAttributes.hasValue(C1244R.styleable.JuTuiCountdownView_cd_text)) {
            this.f4145j = typedArrayObtainStyledAttributes.getString(C1244R.styleable.JuTuiCountdownView_cd_text);
        }
        this.f4143h = typedArrayObtainStyledAttributes.getColor(C1244R.styleable.JuTuiCountdownView_cd_text_color, -1);
        this.f4144i = typedArrayObtainStyledAttributes.getDimension(C1244R.styleable.JuTuiCountdownView_cd_text_size, 12.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: b */
    public final int m1795b() {
        long j = this.f4149n;
        int i = (int) (j / 1000);
        if (j % 1000 > 0 && j != this.f4148m) {
            i++;
        }
        this.f4145j = this.f4156u.mo1777a(i);
        Rect rect = new Rect();
        this.f4142g.setTextSize(this.f4144i);
        Paint paint = this.f4142g;
        String str = this.f4145j;
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.width();
    }

    /* JADX INFO: renamed from: c */
    public final void m1796c() {
        ValueAnimator valueAnimator = this.f4157v;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1797d() {
        ValueAnimator valueAnimator = this.f4157v;
        if (valueAnimator != null) {
            valueAnimator.resume();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1798e() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 100);
        this.f4157v = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(this.f4148m);
        this.f4157v.setInterpolator(new LinearInterpolator());
        this.f4157v.addUpdateListener(new C2613q(this));
        this.f4157v.start();
    }

    /* JADX INFO: renamed from: f */
    public final void m1799f() {
        ValueAnimator valueAnimator = this.f4157v;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f4157v.cancel();
        }
        this.f4150o = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f4138c.setColor(this.f4139d);
        this.f4140e.setColor(this.f4141f);
        this.f4142g.setColor(this.f4143h);
        this.f4142g.setTextSize(this.f4144i);
        this.f4136a.setColor(this.f4137b);
        int iM1795b = m1795b();
        float height = getHeight() / 2.0f;
        int iM1792a = this.f4155t;
        if (iM1792a <= 0) {
            iM1792a = m1792a(getContext(), 10.0f);
        }
        float f = (iM1792a * 2) + iM1795b;
        int i = this.f4154s;
        float width = i != 0 ? i != 2 ? (getWidth() - f) / 2.0f : getWidth() - f : 0.0f;
        canvas.drawRoundRect(width, 0.0f, width + f, getHeight(), height, height, this.f4136a);
        Paint.FontMetrics fontMetrics = this.f4142g.getFontMetrics();
        String str = this.f4145j;
        float f2 = fontMetrics.descent;
        canvas.drawText(str, width + iM1792a, ((f2 - fontMetrics.ascent) / 2.0f) + ((getHeight() / 2.0f) - f2), this.f4142g);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.f4151p) {
            if (View.MeasureSpec.getMode(i) != 1073741824) {
                size = m1792a(getContext(), this.f4152q);
            }
        } else if (View.MeasureSpec.getMode(i) != 1073741824) {
            int iM1795b = m1795b();
            int iM1792a = this.f4155t * 2;
            if (iM1792a == 0) {
                iM1792a = m1792a(getContext(), 20.0f);
            }
            int i3 = iM1795b + iM1792a;
            size = View.MeasureSpec.getMode(i) == Integer.MIN_VALUE ? Math.min(i3, size) : i3;
        }
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            size2 = m1792a(getContext(), this.f4153r);
        }
        setMeasuredDimension(size, size2);
        new RectF(0.0f, 0.0f, size, size2);
    }

    public void setBgColor(int i) {
        this.f4137b = i;
    }

    public void setCountdownListener(InterfaceC2609o interfaceC2609o) {
        this.f4150o = interfaceC2609o;
    }

    public void setDuration(long j) {
        this.f4148m = j;
        this.f4149n = j;
    }

    public void setProgressColor(int i) {
        this.f4139d = i;
    }

    public void setProgressLightColor(int i) {
        this.f4141f = i;
    }

    public void setText(String str) {
        this.f4145j = str;
    }

    public void setTextAlign(int i) {
        this.f4154s = i;
        invalidate();
    }

    public void setTextColor(int i) {
        this.f4143h = i;
    }

    public void setTextFormatter(InterfaceC2615r interfaceC2615r) {
        if (interfaceC2615r == null) {
            interfaceC2615r = new C2611p();
        }
        this.f4156u = interfaceC2615r;
        invalidate();
    }

    public void setTextPaddingHorizontal(int i) {
        this.f4155t = m1792a(getContext(), i);
        invalidate();
    }

    public void setTextSize(float f) {
        this.f4144i = C2325j1.m1518a(getContext(), f);
    }

    public void setUseDefaultSize(boolean z) {
        this.f4151p = z;
        requestLayout();
    }

    /* JADX INFO: renamed from: a */
    public final void m1793a() {
        this.f4146k = m1792a(getContext(), 2.0f);
        Paint paint = new Paint();
        this.f4138c = paint;
        paint.setAntiAlias(true);
        this.f4138c.setStrokeWidth(this.f4146k);
        Paint paint2 = this.f4138c;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f4140e = paint3;
        paint3.setAntiAlias(true);
        this.f4140e.setStrokeWidth(this.f4146k);
        this.f4140e.setStyle(style);
        Paint paint4 = new Paint();
        this.f4142g = paint4;
        paint4.setAntiAlias(true);
        Paint paint5 = this.f4142g;
        Paint.Style style2 = Paint.Style.FILL;
        paint5.setStyle(style2);
        Paint paint6 = new Paint();
        this.f4136a = paint6;
        paint6.setAntiAlias(true);
        this.f4136a.setStyle(style2);
    }

    /* JADX INFO: renamed from: a */
    public static int m1792a(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public C2617s(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4137b = -3355444;
        this.f4139d = -16776961;
        this.f4141f = InputDeviceCompat.SOURCE_ANY;
        this.f4143h = -1;
        this.f4144i = 12.0f;
        this.f4147l = 100;
        this.f4148m = 5000L;
        this.f4149n = 5000L;
        this.f4151p = true;
        this.f4152q = 75;
        this.f4153r = 31;
        this.f4154s = 1;
        this.f4155t = 0;
        this.f4156u = new C2611p(0);
        m1794a(attributeSet);
        m1793a();
    }

    public C2617s(Context context) {
        super(context);
        this.f4137b = -3355444;
        this.f4139d = -16776961;
        this.f4141f = InputDeviceCompat.SOURCE_ANY;
        this.f4143h = -1;
        this.f4144i = 12.0f;
        this.f4147l = 100;
        this.f4148m = 5000L;
        this.f4149n = 5000L;
        this.f4151p = true;
        this.f4152q = 75;
        this.f4153r = 31;
        this.f4154s = 1;
        this.f4155t = 0;
        this.f4156u = new C2611p(0);
        m1793a();
    }
}
