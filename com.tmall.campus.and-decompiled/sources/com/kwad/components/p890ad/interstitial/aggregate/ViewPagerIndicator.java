package com.kwad.components.p890ad.interstitial.aggregate;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: loaded from: classes5.dex */
public class ViewPagerIndicator extends View {

    /* JADX INFO: renamed from: lU */
    private int f55854lU;
    private final Context mContext;

    /* JADX INFO: renamed from: ma */
    private int f55855ma;

    /* JADX INFO: renamed from: mb */
    private int f55856mb;

    /* JADX INFO: renamed from: mc */
    private int f55857mc;

    /* JADX INFO: renamed from: md */
    private float f55858md;

    /* JADX INFO: renamed from: me */
    private float f55859me;

    /* JADX INFO: renamed from: mf */
    private Paint f55860mf;

    /* JADX INFO: renamed from: mg */
    private float f55861mg;

    /* JADX INFO: renamed from: mh */
    private float f55862mh;

    /* JADX INFO: renamed from: mi */
    private float f55863mi;

    /* JADX INFO: renamed from: mj */
    private int f55864mj;

    /* JADX INFO: renamed from: mk */
    private Paint f55865mk;

    /* JADX INFO: renamed from: ml */
    private float f55866ml;

    /* JADX INFO: renamed from: mm */
    private InterfaceC13176a f55867mm;

    /* JADX INFO: renamed from: mn */
    private ValueAnimator f55868mn;

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.aggregate.ViewPagerIndicator$a */
    public interface InterfaceC13176a {
        /* JADX INFO: renamed from: T */
        void mo60173T(int i);
    }

    public ViewPagerIndicator(Context context) {
        this(context, null);
    }

    public ViewPagerIndicator(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewPagerIndicator(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        setWillNotDraw(false);
        m60164a(context, attributeSet, i);
        m60170dL();
    }

    @SuppressLint({"CustomViewStyleable"})
    /* JADX INFO: renamed from: a */
    private void m60164a(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_ViewPagerIndicator, i, 0);
        this.f55859me = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_ViewPagerIndicator_ksad_dot_distance, C14445a.m66635a(this.mContext, 5.0f));
        this.f55861mg = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_ViewPagerIndicator_ksad_dot_height, C14445a.m66635a(this.mContext, 6.0f));
        this.f55862mh = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_ViewPagerIndicator_ksad_dot_selected_width, C14445a.m66635a(this.mContext, 50.0f));
        this.f55863mi = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_ViewPagerIndicator_ksad_dot_unselected_width, C14445a.m66635a(this.mContext, 6.0f));
        this.f55856mb = typedArrayObtainStyledAttributes.getColor(C14385R.styleable.ksad_ViewPagerIndicator_ksad_default_color, getResources().getColor(C14385R.color.ksad_88_white));
        this.f55855ma = typedArrayObtainStyledAttributes.getColor(C14385R.styleable.ksad_ViewPagerIndicator_ksad_height_color, getResources().getColor(C14385R.color.ksad_white));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: dL */
    private void m60170dL() {
        Paint paint = new Paint(1);
        this.f55860mf = paint;
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        this.f55860mf.setStrokeWidth(1.0f);
        this.f55860mf.setColor(this.f55856mb);
        Paint paint2 = new Paint(1);
        this.f55865mk = paint2;
        paint2.setStyle(style);
        this.f55865mk.setStrokeWidth(1.0f);
        this.f55865mk.setColor(this.f55855ma);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? (int) this.f55861mg : 0;
        }
        if (mode != 1073741824) {
            if (mode == Integer.MIN_VALUE) {
                if (this.f55857mc > 1) {
                    size = (int) (this.f55862mh + ((r6 - 1) * (this.f55859me + this.f55863mi)));
                } else {
                    size = (int) this.f55862mh;
                }
            } else {
                size = 0;
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m60165a(canvas);
        m60168b(canvas);
    }

    /* JADX INFO: renamed from: a */
    private void m60165a(Canvas canvas) {
        RectF rectF = new RectF();
        for (int i = 0; i < this.f55857mc; i++) {
            int i2 = this.f55854lU;
            if (i < i2 && i != i2 - 1) {
                float f = this.f55859me;
                float f2 = this.f55863mi;
                float f3 = i * (f + f2);
                rectF.left = f3;
                rectF.right = f3 + f2;
                this.f55860mf.setColor(this.f55856mb);
            } else if (i == i2 - 1) {
                float f4 = this.f55859me;
                float f5 = this.f55863mi;
                float f6 = i * (f4 + f5);
                rectF.left = f6;
                rectF.right = f6 + f5 + ((this.f55862mh - f5) * (1.0f - this.f55858md));
                this.f55860mf.setColor(this.f55856mb);
            } else if (i == i2) {
                float f7 = i2 != 0 ? this.f55858md : 1.0f;
                float f8 = this.f55859me;
                float f9 = this.f55863mi;
                float f10 = this.f55862mh;
                float f11 = ((i - 1) * (f8 + f9)) + f9 + ((f10 - f9) * (1.0f - f7)) + f8;
                rectF.left = f11;
                rectF.right = f11 + (f7 * (f10 - f9)) + f9;
                this.f55860mf.setColor(this.f55856mb);
            } else {
                float f12 = this.f55859me;
                float f13 = this.f55863mi;
                float f14 = ((i - 1) * (f12 + f13)) + f12 + this.f55862mh;
                rectF.left = f14;
                rectF.right = f14 + f13;
                this.f55860mf.setColor(this.f55856mb);
            }
            rectF.top = 0.0f;
            float f15 = this.f55861mg;
            rectF.bottom = 0.0f + f15;
            canvas.drawRoundRect(rectF, f15 / 2.0f, f15 / 2.0f, this.f55860mf);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m60168b(Canvas canvas) {
        if (this.f55866ml > 0.0f) {
            int i = this.f55854lU;
            float f = this.f55859me;
            float f2 = this.f55863mi;
            RectF rectF = new RectF(i * (f + f2), 0.0f, (i * (f + f2)) + this.f55866ml, this.f55861mg);
            float f3 = this.f55861mg;
            canvas.drawRoundRect(rectF, f3 / 2.0f, f3 / 2.0f, this.f55865mk);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m60160V(final int i) {
        if (this.f55864mj <= 0) {
            setVisibility(8);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f55863mi, this.f55862mh);
        this.f55868mn = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(((long) this.f55864mj) * 1000);
        this.f55868mn.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.interstitial.aggregate.ViewPagerIndicator.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewPagerIndicator.this.f55866ml = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewPagerIndicator.this.invalidate();
            }
        });
        this.f55868mn.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.interstitial.aggregate.ViewPagerIndicator.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (ViewPagerIndicator.this.f55867mm != null) {
                    ViewPagerIndicator.this.f55867mm.mo60173T(i);
                }
            }
        });
        this.f55868mn.start();
    }

    @RequiresApi(api = 19)
    /* JADX INFO: renamed from: dM */
    public final void m60171dM() {
        ValueAnimator valueAnimator = this.f55868mn;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @RequiresApi(api = 19)
    /* JADX INFO: renamed from: dN */
    public final void m60172dN() {
        ValueAnimator valueAnimator = this.f55868mn;
        if (valueAnimator != null) {
            valueAnimator.resume();
        }
    }

    public void setViewPager(ViewPager viewPager) {
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter == null) {
            return;
        }
        int count = adapter.getCount();
        this.f55857mc = count;
        if (count <= 1) {
            return;
        }
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.kwad.components.ad.interstitial.aggregate.ViewPagerIndicator.3
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                ViewPagerIndicator.this.f55866ml = 0.0f;
                ViewPagerIndicator.this.f55854lU = i;
                ViewPagerIndicator.this.f55858md = f;
                ViewPagerIndicator.this.invalidate();
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                ViewPagerIndicator.this.f55854lU = i;
                ViewPagerIndicator.this.f55858md = 1.0f;
                ViewPagerIndicator.this.invalidate();
                if (i < ViewPagerIndicator.this.f55857mc - 1) {
                    ViewPagerIndicator.this.m60160V(i);
                }
            }
        });
        m60160V(this.f55854lU);
    }

    public void setAdShowTime(int i) {
        this.f55864mj = i;
    }

    public void setPlayProgressListener(InterfaceC13176a interfaceC13176a) {
        this.f55867mm = interfaceC13176a;
    }
}
