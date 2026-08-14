package com.byazt.p518me;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 955, 1816})
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public static final int[] f39486a = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: i */
    public static final Comparator<C8913a> f39487i = new Comparator<C8913a>() { // from class: com.byazt.me.ViewPager.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(C8913a c8913a, C8913a c8913a2) {
            return c8913a.f39547a - c8913a2.f39547a;
        }
    };

    /* JADX INFO: renamed from: w */
    public static final Interpolator f39488w = new Interpolator() { // from class: com.byazt.me.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* JADX INFO: renamed from: x */
    public static final C8920y f39489x = new C8920y();

    /* JADX INFO: renamed from: ab */
    public int f39490ab;

    /* JADX INFO: renamed from: au */
    public InterfaceC8914dt f39491au;

    /* JADX INFO: renamed from: b */
    public int f39492b;

    /* JADX INFO: renamed from: bp */
    public int f39493bp;

    /* JADX INFO: renamed from: c */
    public float f39494c;

    /* JADX INFO: renamed from: cp */
    public int f39495cp;

    /* JADX INFO: renamed from: cz */
    public Drawable f39496cz;

    /* JADX INFO: renamed from: d */
    public int f39497d;

    /* JADX INFO: renamed from: dd */
    public List<Object> f39498dd;

    /* JADX INFO: renamed from: dg */
    public int f39499dg;

    /* JADX INFO: renamed from: dt */
    public int f39500dt;

    /* JADX INFO: renamed from: e */
    public boolean f39501e;

    /* JADX INFO: renamed from: em */
    public boolean f39502em;

    /* JADX INFO: renamed from: f */
    public int f39503f;

    /* JADX INFO: renamed from: fj */
    public float f39504fj;

    /* JADX INFO: renamed from: fo */
    public int f39505fo;

    /* JADX INFO: renamed from: g */
    public final Rect f39506g;

    /* JADX INFO: renamed from: gn */
    public int f39507gn;

    /* JADX INFO: renamed from: h */
    public boolean f39508h;

    /* JADX INFO: renamed from: if */
    public boolean f39509if;

    /* JADX INFO: renamed from: jq */
    public int f39510jq;

    /* JADX INFO: renamed from: jr */
    public boolean f39511jr;

    /* JADX INFO: renamed from: ju */
    public Scroller f39512ju;

    /* JADX INFO: renamed from: k */
    public int f39513k;

    /* JADX INFO: renamed from: l */
    public ClassLoader f39514l;

    /* JADX INFO: renamed from: lg */
    public C8919w f39515lg;

    /* JADX INFO: renamed from: ls */
    public ArrayList<View> f39516ls;

    /* JADX INFO: renamed from: m */
    public int f39517m;

    /* JADX INFO: renamed from: mg */
    public boolean f39518mg;

    /* JADX INFO: renamed from: mj */
    public final ArrayList<C8913a> f39519mj;

    /* JADX INFO: renamed from: mp */
    public VelocityTracker f39520mp;

    /* JADX INFO: renamed from: n */
    public int f39521n;

    /* JADX INFO: renamed from: o */
    public List<InterfaceC8914dt> f39522o;

    /* JADX INFO: renamed from: oi */
    public boolean f39523oi;

    /* JADX INFO: renamed from: ot */
    public float f39524ot;

    /* JADX INFO: renamed from: p */
    public int f39525p;

    /* JADX INFO: renamed from: po */
    public float f39526po;

    /* JADX INFO: renamed from: pw */
    public boolean f39527pw;

    /* JADX INFO: renamed from: qa */
    public int f39528qa;

    /* JADX INFO: renamed from: r */
    public int f39529r;

    /* JADX INFO: renamed from: s */
    public float f39530s;

    /* JADX INFO: renamed from: sh */
    public EdgeEffect f39531sh;

    /* JADX INFO: renamed from: t */
    public AbstractC8921a f39532t;

    /* JADX INFO: renamed from: tc */
    public int f39533tc;

    /* JADX INFO: renamed from: td */
    public int f39534td;

    /* JADX INFO: renamed from: tn */
    public int f39535tn;

    /* JADX INFO: renamed from: u */
    public InterfaceC8914dt f39536u;

    /* JADX INFO: renamed from: vf */
    public int f39537vf;

    /* JADX INFO: renamed from: ww */
    public boolean f39538ww;

    /* JADX INFO: renamed from: xj */
    public float f39539xj;

    /* JADX INFO: renamed from: xp */
    public InterfaceC8915i f39540xp;

    /* JADX INFO: renamed from: y */
    public final C8913a f39541y;

    /* JADX INFO: renamed from: yf */
    public final Runnable f39542yf;

    /* JADX INFO: renamed from: yq */
    public EdgeEffect f39543yq;

    /* JADX INFO: renamed from: yz */
    public boolean f39544yz;

    /* JADX INFO: renamed from: z */
    public Parcelable f39545z;

    /* JADX INFO: renamed from: com.byazt.me.ViewPager$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 955, 1258})
    public static class C8913a {

        /* JADX INFO: renamed from: a */
        public int f39547a;

        /* JADX INFO: renamed from: dt */
        public float f39548dt;

        /* JADX INFO: renamed from: i */
        public float f39549i;

        /* JADX INFO: renamed from: t */
        public boolean f39550t;

        /* JADX INFO: renamed from: vf */
        public Object f39551vf;
    }

    /* JADX INFO: renamed from: com.byazt.me.ViewPager$dt */
    public interface InterfaceC8914dt {
        /* JADX INFO: renamed from: ju */
        void mo41655ju(int i);

        /* JADX INFO: renamed from: l */
        void mo41656l(int i);

        /* JADX INFO: renamed from: vf */
        void mo41657vf(int i, float f, int i2);
    }

    /* JADX INFO: renamed from: com.byazt.me.ViewPager$i */
    public interface InterfaceC8915i {
        /* JADX INFO: renamed from: vf */
        void mo41658vf(View view, float f);
    }

    /* JADX INFO: renamed from: com.byazt.me.ViewPager$vf */
    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface InterfaceC8918vf {
    }

    public ViewPager(Context context) {
        super(context);
        this.f39519mj = new ArrayList<>();
        this.f39541y = new C8913a();
        this.f39506g = new Rect();
        this.f39505fo = -1;
        this.f39545z = null;
        this.f39514l = null;
        this.f39494c = -3.4028235E38f;
        this.f39524ot = Float.MAX_VALUE;
        this.f39534td = 1;
        this.f39490ab = -1;
        this.f39502em = true;
        this.f39509if = false;
        this.f39542yf = new Runnable() { // from class: com.byazt.me.ViewPager.3
            @Override // java.lang.Runnable
            public void run() {
                ViewPager.this.setScrollState(0);
                ViewPager.this.m41637t();
            }
        };
        this.f39497d = 0;
        m41642vf();
    }

    /* JADX INFO: renamed from: vf */
    public void m41642vf() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f39512ju = new Scroller(context, f39488w);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.f39529r = viewConfiguration.getScaledPagingTouchSlop();
        this.f39503f = (int) (400.0f * f);
        this.f39517m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f39531sh = new EdgeEffect(context);
        this.f39543yq = new EdgeEffect(context);
        this.f39513k = (int) (25.0f * f);
        this.f39493bp = (int) (2.0f * f);
        this.f39507gn = (int) (f * 16.0f);
    }

    public void setScroller(Scroller scroller) {
        this.f39512ju = scroller;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f39542yf);
        Scroller scroller = this.f39512ju;
        if (scroller != null && !scroller.isFinished()) {
            this.f39512ju.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    public void setScrollState(int i) {
        if (this.f39497d == i) {
            return;
        }
        this.f39497d = i;
        if (this.f39540xp != null) {
            m41612a(i != 0);
        }
        m41630w(i);
    }

    public void setAdapter(AbstractC8921a abstractC8921a) {
        AbstractC8921a abstractC8921a2 = this.f39532t;
        if (abstractC8921a2 != null) {
            abstractC8921a2.m41670vf((DataSetObserver) null);
            for (int i = 0; i < this.f39519mj.size(); i++) {
                C8913a c8913a = this.f39519mj.get(i);
                this.f39532t.mo41672vf((ViewGroup) this, c8913a.f39547a, c8913a.f39551vf);
            }
            this.f39519mj.clear();
            m41629w();
            this.f39500dt = 0;
            scrollTo(0, 0);
        }
        this.f39532t = abstractC8921a;
        this.f39537vf = 0;
        if (abstractC8921a != null) {
            if (this.f39515lg == null) {
                this.f39515lg = new C8919w();
            }
            this.f39532t.m41670vf((DataSetObserver) this.f39515lg);
            this.f39538ww = false;
            boolean z = this.f39502em;
            this.f39502em = true;
            this.f39537vf = this.f39532t.mo41666vf();
            int i2 = this.f39505fo;
            if (i2 >= 0) {
                m41647vf(i2, false, true);
                this.f39505fo = -1;
                this.f39545z = null;
                this.f39514l = null;
            } else if (!z) {
                m41637t();
            } else {
                requestLayout();
            }
        }
        List<Object> list = this.f39498dd;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f39498dd.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f39498dd.get(i3);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m41629w() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C8917t) getChildAt(i).getLayoutParams()).f39559vf) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    public AbstractC8921a getAdapter() {
        return this.f39532t;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    public void setCurrentItem(int i) {
        this.f39538ww = false;
        m41647vf(i, !this.f39502em, false);
    }

    /* JADX INFO: renamed from: vf */
    public void m41646vf(int i, boolean z) {
        this.f39538ww = false;
        m41647vf(i, z, false);
    }

    public int getCurrentItem() {
        return this.f39500dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m41647vf(int i, boolean z, boolean z2) {
        m41648vf(i, z, z2, 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m41648vf(int i, boolean z, boolean z2, int i2) {
        AbstractC8921a abstractC8921a = this.f39532t;
        if (abstractC8921a == null || abstractC8921a.mo41666vf() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.f39500dt == i && this.f39519mj.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.f39532t.mo41666vf()) {
            i = this.f39532t.mo41666vf() - 1;
        }
        int i3 = this.f39534td;
        int i4 = this.f39500dt;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < this.f39519mj.size(); i5++) {
                this.f39519mj.get(i5).f39550t = true;
            }
        }
        boolean z3 = this.f39500dt != i;
        if (this.f39502em) {
            this.f39500dt = i;
            if (z3) {
                m41617i(i);
            }
            requestLayout();
            return;
        }
        m41643vf(i);
        m41624vf(i, z, i2, z3);
    }

    /* JADX INFO: renamed from: vf */
    private void m41624vf(int i, boolean z, int i2, boolean z2) {
        C8913a c8913aM41632a = m41632a(i);
        int clientWidth = c8913aM41632a != null ? (int) (getClientWidth() * Math.max(this.f39494c, Math.min(c8913aM41632a.f39549i, this.f39524ot))) : 0;
        if (z) {
            m41645vf(clientWidth, 0, i2);
            if (z2) {
                m41617i(i);
                return;
            }
            return;
        }
        if (z2) {
            m41617i(i);
        }
        m41627vf(false);
        scrollTo(clientWidth, 0);
        m41614dt(clientWidth);
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC8914dt interfaceC8914dt) {
        this.f39536u = interfaceC8914dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m41649vf(InterfaceC8914dt interfaceC8914dt) {
        if (this.f39522o == null) {
            this.f39522o = new ArrayList();
        }
        this.f39522o.add(interfaceC8914dt);
    }

    /* JADX INFO: renamed from: vf */
    public void m41650vf(boolean z, InterfaceC8915i interfaceC8915i) {
        m41651vf(z, interfaceC8915i, 2);
    }

    /* JADX INFO: renamed from: vf */
    public void m41651vf(boolean z, InterfaceC8915i interfaceC8915i, int i) {
        boolean z2 = interfaceC8915i != null;
        boolean z3 = z2 != (this.f39540xp != null);
        this.f39540xp = interfaceC8915i;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            this.f39499dg = z ? 2 : 1;
            this.f39533tc = i;
        } else {
            this.f39499dg = 0;
        }
        if (z3) {
            m41637t();
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.f39499dg == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C8917t) this.f39516ls.get(i2).getLayoutParams()).f39560w;
    }

    public int getOffscreenPageLimit() {
        return this.f39534td;
    }

    public void setOffscreenPageLimit(int i) {
        if (i <= 0) {
            C8826qa.m41121a("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f39534td) {
            this.f39534td = i;
            m41637t();
        }
    }

    public void setPageMargin(int i) {
        int i2 = this.f39528qa;
        this.f39528qa = i;
        int width = getWidth();
        m41623vf(width, width, i, i2);
        requestLayout();
    }

    public int getPageMargin() {
        return this.f39528qa;
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f39496cz = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f39496cz;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f39496cz;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    /* JADX INFO: renamed from: vf */
    public float m41639vf(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* JADX INFO: renamed from: vf */
    public void m41645vf(int i, int i2, int i3) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f39512ju;
        if (scroller != null && !scroller.isFinished()) {
            scrollX = this.f39508h ? this.f39512ju.getCurrX() : this.f39512ju.getStartX();
            this.f39512ju.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            m41627vf(false);
            m41637t();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float fM41639vf = f2 + (m41639vf(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fM41639vf / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i5) / ((f * this.f39532t.mo41665vf(this.f39500dt)) + this.f39528qa)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.f39508h = false;
        this.f39512ju.startScroll(i4, scrollY, i5, i6, iMin);
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: vf */
    public C8913a m41640vf(int i, int i2) {
        C8913a c8913a = new C8913a();
        c8913a.f39547a = i;
        c8913a.f39551vf = this.f39532t.mo41669vf((ViewGroup) this, i);
        c8913a.f39548dt = this.f39532t.mo41665vf(i);
        if (i2 < 0 || i2 >= this.f39519mj.size()) {
            this.f39519mj.add(c8913a);
        } else {
            this.f39519mj.add(i2, c8913a);
        }
        return c8913a;
    }

    /* JADX INFO: renamed from: a */
    public void m41634a() {
        int iMo41666vf = this.f39532t.mo41666vf();
        this.f39537vf = iMo41666vf;
        boolean z = this.f39519mj.size() < (this.f39534td * 2) + 1 && this.f39519mj.size() < iMo41666vf;
        int iMax = this.f39500dt;
        int i = 0;
        while (i < this.f39519mj.size()) {
            C8913a c8913a = this.f39519mj.get(i);
            int iMo41667vf = this.f39532t.mo41667vf(c8913a.f39551vf);
            if (iMo41667vf != -1) {
                if (iMo41667vf == -2) {
                    this.f39519mj.remove(i);
                    i--;
                    this.f39532t.mo41672vf((ViewGroup) this, c8913a.f39547a, c8913a.f39551vf);
                    int i2 = this.f39500dt;
                    if (i2 == c8913a.f39547a) {
                        iMax = Math.max(0, Math.min(i2, iMo41666vf - 1));
                    }
                } else {
                    int i3 = c8913a.f39547a;
                    if (i3 != iMo41667vf) {
                        if (i3 == this.f39500dt) {
                            iMax = iMo41667vf;
                        }
                        c8913a.f39547a = iMo41667vf;
                    }
                }
                z = true;
            }
            i++;
        }
        Collections.sort(this.f39519mj, f39487i);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C8917t c8917t = (C8917t) getChildAt(i4).getLayoutParams();
                if (!c8917t.f39559vf) {
                    c8917t.f39558t = 0.0f;
                }
            }
            m41647vf(iMax, false, true);
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m41637t() {
        m41643vf(this.f39500dt);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c5 A[PHI: r7 r10 r15
  0x00c5: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m41643vf(int i) {
        C8913a c8913aM41632a;
        String hexString;
        C8913a c8913aM41640vf;
        C8913a c8913aM41641vf;
        C8913a c8913a;
        int i2 = this.f39500dt;
        if (i2 != i) {
            c8913aM41632a = m41632a(i2);
            this.f39500dt = i;
        } else {
            c8913aM41632a = null;
        }
        if (this.f39532t == null) {
            m41618mj();
            return;
        }
        if (this.f39538ww) {
            m41618mj();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        int i3 = this.f39534td;
        int iMax = Math.max(0, this.f39500dt - i3);
        int iMo41666vf = this.f39532t.mo41666vf();
        int iMin = Math.min(iMo41666vf - 1, this.f39500dt + i3);
        if (iMo41666vf != this.f39537vf) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f39537vf + ", found: " + iMo41666vf + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f39532t.getClass());
        }
        int i4 = 0;
        while (true) {
            if (i4 >= this.f39519mj.size()) {
                break;
            }
            c8913aM41640vf = this.f39519mj.get(i4);
            int i5 = c8913aM41640vf.f39547a;
            int i6 = this.f39500dt;
            if (i5 >= i6) {
                if (i5 != i6) {
                    break;
                }
            } else {
                i4++;
            }
        }
        if (c8913aM41640vf == null && iMo41666vf > 0) {
            c8913aM41640vf = m41640vf(this.f39500dt, i4);
        }
        if (c8913aM41640vf != null) {
            int i7 = i4 - 1;
            C8913a c8913a2 = i7 >= 0 ? this.f39519mj.get(i7) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - c8913aM41640vf.f39548dt) + (getPaddingLeft() / clientWidth);
            float f = 0.0f;
            for (int i8 = this.f39500dt - 1; i8 >= 0; i8--) {
                if (f >= paddingLeft && i8 < iMax) {
                    if (c8913a2 == null) {
                        break;
                    }
                    if (i8 == c8913a2.f39547a && !c8913a2.f39550t) {
                        this.f39519mj.remove(i7);
                        this.f39532t.mo41672vf((ViewGroup) this, i8, c8913a2.f39551vf);
                        i7--;
                        i4--;
                        if (i7 >= 0) {
                            c8913a = this.f39519mj.get(i7);
                        }
                        c8913a2 = c8913a;
                    }
                } else if (c8913a2 != null && i8 == c8913a2.f39547a) {
                    f += c8913a2.f39548dt;
                    i7--;
                    if (i7 >= 0) {
                        c8913a = this.f39519mj.get(i7);
                    }
                    c8913a2 = c8913a;
                } else {
                    f += m41640vf(i8, i7 + 1).f39548dt;
                    i4++;
                    c8913a = i7 >= 0 ? this.f39519mj.get(i7) : null;
                    c8913a2 = c8913a;
                }
            }
            float f2 = c8913aM41640vf.f39548dt;
            int i9 = i4 + 1;
            if (f2 < 2.0f) {
                C8913a c8913a3 = i9 < this.f39519mj.size() ? this.f39519mj.get(i9) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i10 = this.f39500dt;
                while (true) {
                    i10++;
                    if (i10 >= iMo41666vf) {
                        break;
                    }
                    if (f2 >= paddingRight && i10 > iMin) {
                        if (c8913a3 == null) {
                            break;
                        }
                        if (i10 == c8913a3.f39547a && !c8913a3.f39550t) {
                            this.f39519mj.remove(i9);
                            this.f39532t.mo41672vf((ViewGroup) this, i10, c8913a3.f39551vf);
                            if (i9 < this.f39519mj.size()) {
                                c8913a3 = this.f39519mj.get(i9);
                            }
                        }
                    } else if (c8913a3 != null && i10 == c8913a3.f39547a) {
                        f2 += c8913a3.f39548dt;
                        i9++;
                        if (i9 < this.f39519mj.size()) {
                            c8913a3 = this.f39519mj.get(i9);
                        }
                    } else {
                        C8913a c8913aM41640vf2 = m41640vf(i10, i9);
                        i9++;
                        f2 += c8913aM41640vf2.f39548dt;
                        c8913a3 = i9 < this.f39519mj.size() ? this.f39519mj.get(i9) : null;
                    }
                }
            }
            m41626vf(c8913aM41640vf, i4, c8913aM41632a);
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C8917t c8917t = (C8917t) childAt.getLayoutParams();
            c8917t.f39560w = i11;
            if (!c8917t.f39559vf && c8917t.f39558t == 0.0f && (c8913aM41641vf = m41641vf(childAt)) != null) {
                c8917t.f39558t = c8913aM41641vf.f39548dt;
                c8917t.f39557i = c8913aM41641vf.f39547a;
            }
        }
        m41618mj();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            C8913a c8913aM41633a = viewFindFocus != null ? m41633a(viewFindFocus) : null;
            if (c8913aM41633a == null || c8913aM41633a.f39547a != this.f39500dt) {
                for (int i12 = 0; i12 < getChildCount(); i12++) {
                    View childAt2 = getChildAt(i12);
                    C8913a c8913aM41641vf2 = m41641vf(childAt2);
                    if (c8913aM41641vf2 != null && c8913aM41641vf2.f39547a == this.f39500dt && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m41618mj() {
        if (this.f39499dg != 0) {
            ArrayList<View> arrayList = this.f39516ls;
            if (arrayList == null) {
                this.f39516ls = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f39516ls.add(getChildAt(i));
            }
            Collections.sort(this.f39516ls, f39489x);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41626vf(C8913a c8913a, int i, C8913a c8913a2) {
        int i2;
        int i3;
        C8913a c8913a3;
        C8913a c8913a4;
        int iMo41666vf = this.f39532t.mo41666vf();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f39528qa / clientWidth : 0.0f;
        if (c8913a2 != null) {
            int i4 = c8913a2.f39547a;
            int i5 = c8913a.f39547a;
            if (i4 < i5) {
                float fMo41665vf = c8913a2.f39549i + c8913a2.f39548dt + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= c8913a.f39547a && i7 < this.f39519mj.size()) {
                    C8913a c8913a5 = this.f39519mj.get(i7);
                    while (true) {
                        c8913a4 = c8913a5;
                        if (i6 <= c8913a4.f39547a || i7 >= this.f39519mj.size() - 1) {
                            break;
                        }
                        i7++;
                        c8913a5 = this.f39519mj.get(i7);
                    }
                    while (i6 < c8913a4.f39547a) {
                        fMo41665vf += this.f39532t.mo41665vf(i6) + f;
                        i6++;
                    }
                    c8913a4.f39549i = fMo41665vf;
                    fMo41665vf += c8913a4.f39548dt + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.f39519mj.size() - 1;
                float fMo41665vf2 = c8913a2.f39549i;
                while (true) {
                    i4--;
                    if (i4 < c8913a.f39547a || size < 0) {
                        break;
                    }
                    C8913a c8913a6 = this.f39519mj.get(size);
                    while (true) {
                        c8913a3 = c8913a6;
                        if (i4 >= c8913a3.f39547a || size <= 0) {
                            break;
                        }
                        size--;
                        c8913a6 = this.f39519mj.get(size);
                    }
                    while (i4 > c8913a3.f39547a) {
                        fMo41665vf2 -= this.f39532t.mo41665vf(i4) + f;
                        i4--;
                    }
                    fMo41665vf2 -= c8913a3.f39548dt + f;
                    c8913a3.f39549i = fMo41665vf2;
                }
            }
        }
        int size2 = this.f39519mj.size();
        float fMo41665vf3 = c8913a.f39549i;
        int i8 = c8913a.f39547a;
        int i9 = i8 - 1;
        this.f39494c = i8 == 0 ? fMo41665vf3 : -3.4028235E38f;
        int i10 = iMo41666vf - 1;
        this.f39524ot = i8 == i10 ? (c8913a.f39548dt + fMo41665vf3) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            C8913a c8913a7 = this.f39519mj.get(i11);
            while (true) {
                i3 = c8913a7.f39547a;
                if (i9 <= i3) {
                    break;
                }
                fMo41665vf3 -= this.f39532t.mo41665vf(i9) + f;
                i9--;
            }
            fMo41665vf3 -= c8913a7.f39548dt + f;
            c8913a7.f39549i = fMo41665vf3;
            if (i3 == 0) {
                this.f39494c = fMo41665vf3;
            }
            i11--;
            i9--;
        }
        float fMo41665vf4 = c8913a.f39549i + c8913a.f39548dt + f;
        int i12 = c8913a.f39547a + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            C8913a c8913a8 = this.f39519mj.get(i13);
            while (true) {
                i2 = c8913a8.f39547a;
                if (i12 >= i2) {
                    break;
                }
                fMo41665vf4 += this.f39532t.mo41665vf(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.f39524ot = (c8913a8.f39548dt + fMo41665vf4) - 1.0f;
            }
            c8913a8.f39549i = fMo41665vf4;
            fMo41665vf4 += c8913a8.f39548dt + f;
            i13++;
            i12++;
        }
        this.f39509if = false;
    }

    /* JADX INFO: renamed from: com.byazt.me.ViewPager$mj */
    @InterfaceC10114vf(m49241vf = {0, 1, 955, 1384})
    public static class C8916mj extends AbstractC8922vf {
        public static final Parcelable.Creator<C8916mj> CREATOR = new Parcelable.ClassLoaderCreator<C8916mj>() { // from class: com.byazt.me.ViewPager.mj.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public C8916mj createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C8916mj(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public C8916mj createFromParcel(Parcel parcel) {
                return new C8916mj(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public C8916mj[] newArray(int i) {
                return new C8916mj[i];
            }
        };

        /* JADX INFO: renamed from: a */
        public int f39552a;

        /* JADX INFO: renamed from: dt */
        public ClassLoader f39553dt;

        /* JADX INFO: renamed from: t */
        public Parcelable f39554t;

        public C8916mj(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // com.byazt.p518me.AbstractC8922vf, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f39552a);
            parcel.writeParcelable(this.f39554t, i);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f39552a + C3781i.f5608d;
        }

        public C8916mj(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f39552a = parcel.readInt();
            this.f39554t = parcel.readParcelable(classLoader);
            this.f39553dt = classLoader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C8916mj c8916mj = new C8916mj(super.onSaveInstanceState());
        c8916mj.f39552a = this.f39500dt;
        AbstractC8921a abstractC8921a = this.f39532t;
        if (abstractC8921a != null) {
            c8916mj.f39554t = abstractC8921a.m41663a();
        }
        return c8916mj;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C8916mj)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8916mj c8916mj = (C8916mj) parcelable;
        super.onRestoreInstanceState(c8916mj.m41674vf());
        if (this.f39532t != null) {
            m41647vf(c8916mj.f39552a, false, true);
            return;
        }
        this.f39505fo = c8916mj.f39552a;
        this.f39545z = c8916mj.f39554t;
        this.f39514l = c8916mj.f39553dt;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C8917t c8917t = (C8917t) layoutParams;
        boolean zM41620t = c8917t.f39559vf | m41620t(view);
        c8917t.f39559vf = zM41620t;
        if (!this.f39501e) {
            super.addView(view, i, layoutParams);
        } else {
            if (zM41620t) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            c8917t.f39556dt = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    /* JADX INFO: renamed from: t */
    private static boolean m41620t(View view) {
        return view.getClass().getAnnotation(InterfaceC8918vf.class) != null;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f39501e) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* JADX INFO: renamed from: vf */
    public C8913a m41641vf(View view) {
        for (int i = 0; i < this.f39519mj.size(); i++) {
            C8913a c8913a = this.f39519mj.get(i);
            if (this.f39532t.mo41673vf(view, c8913a.f39551vf)) {
                return c8913a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C8913a m41633a(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return m41641vf(view);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C8913a m41632a(int i) {
        for (int i2 = 0; i2 < this.f39519mj.size(); i2++) {
            C8913a c8913a = this.f39519mj.get(i2);
            if (c8913a.f39547a == i) {
                return c8913a;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f39502em = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C8917t c8917t;
        C8917t c8917t2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f39521n = Math.min(measuredWidth / 10, this.f39507gn);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (c8917t2 = (C8917t) childAt.getLayoutParams()) != null && c8917t2.f39559vf) {
                int i6 = c8917t2.f39555a;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) c8917t2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) c8917t2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.f39495cp = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f39525p = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f39501e = true;
        m41637t();
        this.f39501e = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c8917t = (C8917t) childAt2.getLayoutParams()) == null || !c8917t.f39559vf)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c8917t.f39558t), 1073741824), this.f39525p);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f39528qa;
            m41623vf(i, i3, i5, i5);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41623vf(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.f39519mj.isEmpty()) {
            if (!this.f39512ju.isFinished()) {
                this.f39512ju.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        C8913a c8913aM41632a = m41632a(this.f39500dt);
        int iMin = (int) ((c8913aM41632a != null ? Math.min(c8913aM41632a.f39549i, this.f39524ot) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            m41627vf(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        C8913a c8913aM41641vf;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C8917t c8917t = (C8917t) childAt.getLayoutParams();
                if (c8917t.f39559vf) {
                    int i9 = c8917t.f39555a;
                    int i10 = i9 & 7;
                    int i11 = i9 & 112;
                    if (i10 == 1) {
                        iMax = Math.max((i5 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    } else {
                        if (i10 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i10 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i5 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i11 != 16) {
                            iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        } else {
                            if (i11 == 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i11 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i12 = paddingLeft + scrollX;
                            childAt.layout(i12, paddingTop, childAt.getMeasuredWidth() + i12, paddingTop + childAt.getMeasuredHeight());
                            i7++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        }
                        int i13 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i13;
                        int i122 = paddingLeft + scrollX;
                        childAt.layout(i122, paddingTop, childAt.getMeasuredWidth() + i122, paddingTop + childAt.getMeasuredHeight());
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    }
                    int i14 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i14;
                    if (i11 != 16) {
                    }
                    int i132 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i132;
                    int i1222 = paddingLeft + scrollX;
                    childAt.layout(i1222, paddingTop, childAt.getMeasuredWidth() + i1222, paddingTop + childAt.getMeasuredHeight());
                    i7++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i15 = (i5 - paddingLeft) - paddingRight;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt2 = getChildAt(i16);
            if (childAt2.getVisibility() != 8) {
                C8917t c8917t2 = (C8917t) childAt2.getLayoutParams();
                if (!c8917t2.f39559vf && (c8913aM41641vf = m41641vf(childAt2)) != null) {
                    float f = i15;
                    int i17 = ((int) (c8913aM41641vf.f39549i * f)) + paddingLeft;
                    if (c8917t2.f39556dt) {
                        c8917t2.f39556dt = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * c8917t2.f39558t), 1073741824), View.MeasureSpec.makeMeasureSpec((i6 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i17, paddingTop, childAt2.getMeasuredWidth() + i17, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f39510jq = paddingTop;
        this.f39535tn = i6 - paddingBottom;
        this.f39492b = i7;
        if (this.f39502em) {
            z2 = false;
            m41624vf(this.f39500dt, false, 0, false);
        } else {
            z2 = false;
        }
        this.f39502em = z2;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f39508h = true;
        if (!this.f39512ju.isFinished() && this.f39512ju.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f39512ju.getCurrX();
            int currY = this.f39512ju.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!m41614dt(currX)) {
                    this.f39512ju.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            postInvalidateOnAnimation();
            return;
        }
        m41627vf(true);
    }

    /* JADX INFO: renamed from: dt */
    private boolean m41614dt(int i) {
        if (this.f39519mj.size() == 0) {
            if (this.f39502em) {
                return false;
            }
            this.f39511jr = false;
            m41644vf(0, 0.0f, 0);
            if (this.f39511jr) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C8913a c8913aM41616g = m41616g();
        int clientWidth = getClientWidth();
        int i2 = this.f39528qa;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = c8913aM41616g.f39547a;
        float f2 = ((i / f) - c8913aM41616g.f39549i) / (c8913aM41616g.f39548dt + (i2 / f));
        this.f39511jr = false;
        m41644vf(i4, f2, (int) (i3 * f2));
        if (this.f39511jr) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m41644vf(int i, float f, int i2) {
        int iMax;
        int width;
        int left;
        if (this.f39492b > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                C8917t c8917t = (C8917t) childAt.getLayoutParams();
                if (c8917t.f39559vf) {
                    int i4 = c8917t.f39555a & 7;
                    if (i4 == 1) {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    } else {
                        if (i4 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i4 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    }
                    int i5 = iMax;
                    width = paddingLeft;
                    paddingLeft = i5;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = width;
                }
            }
        }
        m41611a(i, f, i2);
        if (this.f39540xp != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                View childAt2 = getChildAt(i6);
                if (!((C8917t) childAt2.getLayoutParams()).f39559vf) {
                    this.f39540xp.mo41658vf(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f39511jr = true;
    }

    /* JADX INFO: renamed from: a */
    private void m41611a(int i, float f, int i2) {
        InterfaceC8914dt interfaceC8914dt = this.f39536u;
        if (interfaceC8914dt != null) {
            interfaceC8914dt.mo41657vf(i, f, i2);
        }
        List<InterfaceC8914dt> list = this.f39522o;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                InterfaceC8914dt interfaceC8914dt2 = this.f39522o.get(i3);
                if (interfaceC8914dt2 != null) {
                    interfaceC8914dt2.mo41657vf(i, f, i2);
                }
            }
        }
        InterfaceC8914dt interfaceC8914dt3 = this.f39491au;
        if (interfaceC8914dt3 != null) {
            interfaceC8914dt3.mo41657vf(i, f, i2);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m41617i(int i) {
        InterfaceC8914dt interfaceC8914dt = this.f39536u;
        if (interfaceC8914dt != null) {
            interfaceC8914dt.mo41656l(i);
        }
        List<InterfaceC8914dt> list = this.f39522o;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                InterfaceC8914dt interfaceC8914dt2 = this.f39522o.get(i2);
                if (interfaceC8914dt2 != null) {
                    interfaceC8914dt2.mo41656l(i);
                }
            }
        }
        InterfaceC8914dt interfaceC8914dt3 = this.f39491au;
        if (interfaceC8914dt3 != null) {
            interfaceC8914dt3.mo41656l(i);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m41630w(int i) {
        InterfaceC8914dt interfaceC8914dt = this.f39536u;
        if (interfaceC8914dt != null) {
            interfaceC8914dt.mo41655ju(i);
        }
        List<InterfaceC8914dt> list = this.f39522o;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                InterfaceC8914dt interfaceC8914dt2 = this.f39522o.get(i2);
                if (interfaceC8914dt2 != null) {
                    interfaceC8914dt2.mo41655ju(i);
                }
            }
        }
        InterfaceC8914dt interfaceC8914dt3 = this.f39491au;
        if (interfaceC8914dt3 != null) {
            interfaceC8914dt3.mo41655ju(i);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41627vf(boolean z) {
        boolean z2 = this.f39497d == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f39512ju.isFinished()) {
                this.f39512ju.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f39512ju.getCurrX();
                int currY = this.f39512ju.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m41614dt(currX);
                    }
                }
            }
        }
        this.f39538ww = false;
        for (int i = 0; i < this.f39519mj.size(); i++) {
            C8913a c8913a = this.f39519mj.get(i);
            if (c8913a.f39550t) {
                c8913a.f39550t = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                postOnAnimation(this.f39542yf);
            } else {
                this.f39542yf.run();
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41628vf(float f, float f2) {
        if (f >= this.f39521n || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.f39521n)) && f2 < 0.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m41612a(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.f39533tc : 0, null);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m41631y();
            return false;
        }
        if (action != 0) {
            if (this.f39544yz) {
                return true;
            }
            if (this.f39518mg) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f39504fj = x;
            this.f39530s = x;
            float y = motionEvent.getY();
            this.f39526po = y;
            this.f39539xj = y;
            this.f39490ab = motionEvent.getPointerId(0);
            this.f39518mg = false;
            this.f39508h = true;
            this.f39512ju.computeScrollOffset();
            if (this.f39497d == 2 && Math.abs(this.f39512ju.getFinalX() - this.f39512ju.getCurrX()) > this.f39493bp) {
                this.f39512ju.abortAnimation();
                this.f39538ww = false;
                m41637t();
                this.f39544yz = true;
                m41619t(true);
                setScrollState(1);
            } else {
                m41627vf(false);
                this.f39544yz = false;
            }
        } else if (action == 2) {
            int i = this.f39490ab;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.f39530s;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.f39526po);
                if (f != 0.0f && !m41628vf(this.f39530s, f) && m41653vf(this, false, (int) f, (int) x2, (int) y2)) {
                    this.f39530s = x2;
                    this.f39539xj = y2;
                    this.f39518mg = true;
                    return false;
                }
                int i2 = this.f39529r;
                if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                    this.f39544yz = true;
                    m41619t(true);
                    setScrollState(1);
                    this.f39530s = f > 0.0f ? this.f39504fj + this.f39529r : this.f39504fj - this.f39529r;
                    this.f39539xj = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i2) {
                    this.f39518mg = true;
                }
                if (this.f39544yz && m41613a(x2)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            m41625vf(motionEvent);
        }
        if (this.f39520mp == null) {
            this.f39520mp = VelocityTracker.obtain();
        }
        this.f39520mp.addMovement(motionEvent);
        return this.f39544yz;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0141  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC8921a abstractC8921a;
        boolean zM41631y;
        int iFindPointerIndex;
        if (this.f39523oi) {
            return true;
        }
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (abstractC8921a = this.f39532t) == null || abstractC8921a.mo41666vf() == 0) {
            return false;
        }
        if (this.f39520mp == null) {
            this.f39520mp = VelocityTracker.obtain();
        }
        this.f39520mp.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f39512ju.abortAnimation();
            this.f39538ww = false;
            m41637t();
            float x = motionEvent.getX();
            this.f39504fj = x;
            this.f39530s = x;
            float y = motionEvent.getY();
            this.f39526po = y;
            this.f39539xj = y;
            this.f39490ab = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex != -1) {
                            this.f39530s = motionEvent.getX(actionIndex);
                            this.f39490ab = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (action == 6) {
                        m41625vf(motionEvent);
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f39490ab);
                        if (iFindPointerIndex2 != -1) {
                            this.f39530s = motionEvent.getX(iFindPointerIndex2);
                        }
                    }
                } else if (this.f39544yz) {
                    m41624vf(this.f39500dt, true, 0, false);
                    zM41631y = m41631y();
                    if (zM41631y) {
                        postInvalidateOnAnimation();
                    }
                }
            } else if (!this.f39544yz) {
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.f39490ab);
                if (iFindPointerIndex3 == -1) {
                    zM41631y = m41631y();
                    if (zM41631y) {
                    }
                } else {
                    float x2 = motionEvent.getX(iFindPointerIndex3);
                    float fAbs = Math.abs(x2 - this.f39530s);
                    float y2 = motionEvent.getY(iFindPointerIndex3);
                    float fAbs2 = Math.abs(y2 - this.f39539xj);
                    if (fAbs > this.f39529r && fAbs > fAbs2) {
                        this.f39544yz = true;
                        m41619t(true);
                        float f = this.f39504fj;
                        this.f39530s = x2 - f > 0.0f ? f + this.f39529r : f - this.f39529r;
                        this.f39539xj = y2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.f39544yz) {
                        zM41631y = m41613a(motionEvent.getX(iFindPointerIndex));
                        if (zM41631y) {
                        }
                    }
                }
            } else if (this.f39544yz && (iFindPointerIndex = motionEvent.findPointerIndex(this.f39490ab)) != -1) {
                zM41631y = m41613a(motionEvent.getX(iFindPointerIndex));
                if (zM41631y) {
                }
            }
        } else if (this.f39544yz) {
            VelocityTracker velocityTracker = this.f39520mp;
            velocityTracker.computeCurrentVelocity(1000, this.f39517m);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f39490ab);
            this.f39538ww = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            C8913a c8913aM41616g = m41616g();
            float f2 = clientWidth;
            int i = c8913aM41616g.f39547a;
            float f3 = ((scrollX / f2) - c8913aM41616g.f39549i) / (c8913aM41616g.f39548dt + (this.f39528qa / f2));
            int iFindPointerIndex4 = motionEvent.findPointerIndex(this.f39490ab);
            if (iFindPointerIndex4 != -1) {
                m41648vf(m41621vf(i, f3, xVelocity, (int) (motionEvent.getX(iFindPointerIndex4) - this.f39504fj)), true, true, xVelocity);
                zM41631y = m41631y();
                if (zM41631y) {
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    private boolean m41631y() {
        this.f39490ab = -1;
        m41615fo();
        this.f39531sh.onRelease();
        this.f39543yq.onRelease();
        return this.f39531sh.isFinished() || this.f39543yq.isFinished();
    }

    /* JADX INFO: renamed from: t */
    private void m41619t(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m41613a(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f39530s - f;
        this.f39530s = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f39494c * clientWidth;
        float f4 = this.f39524ot * clientWidth;
        boolean z3 = false;
        C8913a c8913a = this.f39519mj.get(0);
        ArrayList<C8913a> arrayList = this.f39519mj;
        C8913a c8913a2 = arrayList.get(arrayList.size() - 1);
        if (c8913a.f39547a != 0) {
            f3 = c8913a.f39549i * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (c8913a2.f39547a != this.f39532t.mo41666vf() - 1) {
            f4 = c8913a2.f39549i * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f39531sh.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f39543yq.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f39530s += scrollX - i;
        scrollTo(i, getScrollY());
        m41614dt(i);
        return z3;
    }

    /* JADX INFO: renamed from: g */
    private C8913a m41616g() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.f39528qa / clientWidth : 0.0f;
        int i2 = 0;
        boolean z = true;
        C8913a c8913a = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.f39519mj.size()) {
            C8913a c8913a2 = this.f39519mj.get(i2);
            if (!z && c8913a2.f39547a != (i = i3 + 1)) {
                c8913a2 = this.f39541y;
                c8913a2.f39549i = f + f3 + f2;
                c8913a2.f39547a = i;
                c8913a2.f39548dt = this.f39532t.mo41665vf(i);
                i2--;
            }
            C8913a c8913a3 = c8913a2;
            f = c8913a3.f39549i;
            float f4 = c8913a3.f39548dt + f + f2;
            if (!z && scrollX < f) {
                return c8913a;
            }
            if (scrollX < f4 || i2 == this.f39519mj.size() - 1) {
                return c8913a3;
            }
            int i4 = c8913a3.f39547a;
            float f5 = c8913a3.f39548dt;
            i2++;
            z = false;
            i3 = i4;
            f3 = f5;
            c8913a = c8913a3;
        }
        return c8913a;
    }

    /* JADX INFO: renamed from: vf */
    private int m41621vf(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f39513k || Math.abs(i2) <= this.f39503f) {
            i += (int) (f + (i >= this.f39500dt ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f39519mj.size() <= 0) {
            return i;
        }
        return Math.max(this.f39519mj.get(0).f39547a, Math.min(i, this.f39519mj.get(r4.size() - 1).f39547a));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean zDraw;
        AbstractC8921a abstractC8921a;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC8921a = this.f39532t) != null && abstractC8921a.mo41666vf() > 1)) {
            if (this.f39531sh.isFinished()) {
                zDraw = false;
            } else {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f39494c * width);
                this.f39531sh.setSize(height, width);
                zDraw = this.f39531sh.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f39543yq.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f39524ot + 1.0f)) * width2);
                this.f39543yq.setSize(height2, width2);
                zDraw |= this.f39543yq.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
            if (zDraw) {
                postInvalidateOnAnimation();
                return;
            }
            return;
        }
        this.f39531sh.finish();
        this.f39543yq.finish();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.f39528qa <= 0 || this.f39496cz == null || this.f39519mj.size() <= 0 || this.f39532t == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f3 = this.f39528qa / width;
        int i2 = 0;
        C8913a c8913a = this.f39519mj.get(0);
        float f4 = c8913a.f39549i;
        int size = this.f39519mj.size();
        int i3 = c8913a.f39547a;
        int i4 = this.f39519mj.get(size - 1).f39547a;
        while (i3 < i4) {
            while (true) {
                i = c8913a.f39547a;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                c8913a = this.f39519mj.get(i2);
            }
            if (i3 == i) {
                float f5 = c8913a.f39549i;
                float f6 = c8913a.f39548dt;
                f = (f5 + f6) * width;
                f4 = f5 + f6 + f3;
            } else {
                float fMo41665vf = this.f39532t.mo41665vf(i3);
                f = (f4 + fMo41665vf) * width;
                f4 += fMo41665vf + f3;
            }
            if (this.f39528qa + f > scrollX) {
                f2 = f3;
                this.f39496cz.setBounds(Math.round(f), this.f39510jq, Math.round(this.f39528qa + f), this.f39535tn);
                this.f39496cz.draw(canvas);
            } else {
                f2 = f3;
            }
            if (f > scrollX + r2) {
                return;
            }
            i3++;
            f3 = f2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41625vf(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f39490ab) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f39530s = motionEvent.getX(i);
            this.f39490ab = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f39520mp;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: fo */
    private void m41615fo() {
        this.f39544yz = false;
        this.f39518mg = false;
        VelocityTracker velocityTracker = this.f39520mp;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f39520mp = null;
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f39527pw != z) {
            this.f39527pw = z;
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f39532t == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.f39494c)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.f39524ot));
    }

    /* JADX INFO: renamed from: vf */
    public boolean m41653vf(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m41653vf(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m41652vf(keyEvent);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m41652vf(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                if (keyEvent.hasModifiers(2)) {
                    return m41635dt();
                }
                return m41638t(17);
            }
            if (keyCode == 22) {
                if (keyEvent.hasModifiers(2)) {
                    return m41636i();
                }
                return m41638t(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m41638t(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m41638t(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m41638t(int i) {
        boolean zM41635dt;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            for (ViewParent parent = viewFindFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                if (parent == this) {
                    break;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(viewFindFocus.getClass().getSimpleName());
            for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                sb.append(" => ");
                sb.append(parent2.getClass().getSimpleName());
            }
            C8826qa.m41125dt("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i == 17 || i == 1) {
                zM41635dt = m41635dt();
            } else {
                zM41635dt = (i == 66 || i == 2) ? m41636i() : false;
            }
        } else if (i == 17) {
            int i2 = m41622vf(this.f39506g, viewFindNextFocus).left;
            int i3 = m41622vf(this.f39506g, viewFindFocus).left;
            if (viewFindFocus != null && i2 >= i3) {
                zM41635dt = m41635dt();
            } else {
                zM41635dt = viewFindNextFocus.requestFocus();
            }
        } else if (i == 66) {
            int i4 = m41622vf(this.f39506g, viewFindNextFocus).left;
            int i5 = m41622vf(this.f39506g, viewFindFocus).left;
            if (viewFindFocus == null || i4 > i5) {
                zM41635dt = viewFindNextFocus.requestFocus();
            }
        }
        if (zM41635dt) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zM41635dt;
    }

    /* JADX INFO: renamed from: vf */
    private Rect m41622vf(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m41635dt() {
        int i = this.f39500dt;
        if (i <= 0) {
            return false;
        }
        m41646vf(i - 1, true);
        return true;
    }

    /* JADX INFO: renamed from: i */
    public boolean m41636i() {
        AbstractC8921a abstractC8921a = this.f39532t;
        if (abstractC8921a == null || this.f39500dt >= abstractC8921a.mo41666vf() - 1) {
            return false;
        }
        m41646vf(this.f39500dt + 1, true);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        C8913a c8913aM41641vf;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (c8913aM41641vf = m41641vf(childAt)) != null && c8913aM41641vf.f39547a == this.f39500dt) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C8913a c8913aM41641vf;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c8913aM41641vf = m41641vf(childAt)) != null && c8913aM41641vf.f39547a == this.f39500dt) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        C8913a c8913aM41641vf;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (c8913aM41641vf = m41641vf(childAt)) != null && c8913aM41641vf.f39547a == this.f39500dt && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C8913a c8913aM41641vf;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (c8913aM41641vf = m41641vf(childAt)) != null && c8913aM41641vf.f39547a == this.f39500dt && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C8917t();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C8917t) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C8917t(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: com.byazt.me.ViewPager$w */
    @InterfaceC10114vf(m49241vf = {0, 1, 955, 1262})
    public class C8919w extends DataSetObserver {
        public C8919w() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.m41634a();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.m41634a();
        }
    }

    /* JADX INFO: renamed from: com.byazt.me.ViewPager$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 955, 1263})
    public static class C8917t extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a */
        public int f39555a;

        /* JADX INFO: renamed from: dt */
        public boolean f39556dt;

        /* JADX INFO: renamed from: i */
        public int f39557i;

        /* JADX INFO: renamed from: t */
        public float f39558t;

        /* JADX INFO: renamed from: vf */
        public boolean f39559vf;

        /* JADX INFO: renamed from: w */
        public int f39560w;

        public C8917t() {
            super(-1, -1);
            this.f39558t = 0.0f;
        }

        public C8917t(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f39558t = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f39486a);
            this.f39555a = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: com.byazt.me.ViewPager$y */
    @InterfaceC10114vf(m49241vf = {0, 1, 955, 1265})
    public static class C8920y implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            C8917t c8917t = (C8917t) view.getLayoutParams();
            C8917t c8917t2 = (C8917t) view2.getLayoutParams();
            boolean z = c8917t.f39559vf;
            if (z != c8917t2.f39559vf) {
                return z ? 1 : -1;
            }
            return c8917t.f39557i - c8917t2.f39557i;
        }
    }
}
