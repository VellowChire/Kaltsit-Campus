package com.anythink.core.common.inner.p136ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.anythink.core.common.inner.p124b.AbstractC4692c;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;
import com.anythink.core.p103b.C4461a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseShakeView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    protected ImageView f14154a;

    /* JADX INFO: renamed from: b */
    protected ImageView f14155b;

    /* JADX INFO: renamed from: c */
    ValueAnimator f14156c;

    /* JADX INFO: renamed from: d */
    protected int f14157d;

    /* JADX INFO: renamed from: e */
    protected String f14158e;

    /* JADX INFO: renamed from: f */
    protected String f14159f;

    /* JADX INFO: renamed from: g */
    protected String f14160g;

    /* JADX INFO: renamed from: h */
    protected String f14161h;

    /* JADX INFO: renamed from: i */
    protected Bitmap f14162i;

    /* JADX INFO: renamed from: j */
    protected int f14163j;

    /* JADX INFO: renamed from: k */
    protected InterfaceC4754a f14164k;

    /* JADX INFO: renamed from: l */
    private int f14165l;

    /* JADX INFO: renamed from: m */
    private AbstractC4692c f14166m;

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$a */
    public interface InterfaceC4754a {
        /* JADX INFO: renamed from: a */
        boolean m11106a();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo11105a();

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m11098a(BaseShakeView baseShakeView) {
        int i = baseShakeView.f14165l;
        baseShakeView.f14165l = i + 1;
        return i;
    }

    public BaseShakeView(Context context) {
        super(context);
        this.f14165l = 0;
        this.f14166m = new AbstractC4692c() { // from class: com.anythink.core.common.inner.ui.BaseShakeView.1
            @Override // com.anythink.core.common.inner.p124b.AbstractC4692c
            /* JADX INFO: renamed from: a */
            public final boolean mo10865a() {
                InterfaceC4754a interfaceC4754a;
                if (BaseShakeView.this.hasWindowFocus() && BaseShakeView.this.isShown() && (interfaceC4754a = BaseShakeView.this.f14164k) != null) {
                    return interfaceC4754a.m11106a();
                }
                return false;
            }
        };
        mo11105a();
    }

    public BaseShakeView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14165l = 0;
        this.f14166m = new AbstractC4692c() { // from class: com.anythink.core.common.inner.ui.BaseShakeView.1
            @Override // com.anythink.core.common.inner.p124b.AbstractC4692c
            /* JADX INFO: renamed from: a */
            public final boolean mo10865a() {
                InterfaceC4754a interfaceC4754a;
                if (BaseShakeView.this.hasWindowFocus() && BaseShakeView.this.isShown() && (interfaceC4754a = BaseShakeView.this.f14164k) != null) {
                    return interfaceC4754a.m11106a();
                }
                return false;
            }
        };
        mo11105a();
    }

    public BaseShakeView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14165l = 0;
        this.f14166m = new AbstractC4692c() { // from class: com.anythink.core.common.inner.ui.BaseShakeView.1
            @Override // com.anythink.core.common.inner.p124b.AbstractC4692c
            /* JADX INFO: renamed from: a */
            public final boolean mo10865a() {
                InterfaceC4754a interfaceC4754a;
                if (BaseShakeView.this.hasWindowFocus() && BaseShakeView.this.isShown() && (interfaceC4754a = BaseShakeView.this.f14164k) != null) {
                    return interfaceC4754a.m11106a();
                }
                return false;
            }
        };
        mo11105a();
    }

    @RequiresApi(api = 21)
    public BaseShakeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f14165l = 0;
        this.f14166m = new AbstractC4692c() { // from class: com.anythink.core.common.inner.ui.BaseShakeView.1
            @Override // com.anythink.core.common.inner.p124b.AbstractC4692c
            /* JADX INFO: renamed from: a */
            public final boolean mo10865a() {
                InterfaceC4754a interfaceC4754a;
                if (BaseShakeView.this.hasWindowFocus() && BaseShakeView.this.isShown() && (interfaceC4754a = BaseShakeView.this.f14164k) != null) {
                    return interfaceC4754a.m11106a();
                }
                return false;
            }
        };
        mo11105a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        startShakeIconAnimation();
        m11102c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f14156c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        m11104d();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            m11102c();
        } else {
            m11104d();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            m11102c();
        } else {
            m11104d();
        }
    }

    public void startShakeIconAnimation() {
        ValueAnimator valueAnimatorOfFloat;
        if (this.f14154a != null) {
            ValueAnimator valueAnimator = this.f14156c;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = this.f14157d;
            if (i == 1) {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -25.0f, 0.0f, 25.0f, 0.0f);
                valueAnimatorOfFloat.setDuration(500L);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new C474110());
                valueAnimatorOfFloat.addListener(new C474211());
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC474312());
                this.f14154a.post(new RunnableC474413());
            } else if (i == 2) {
                int iM14640a = C5202p.m14640a(getContext(), 8.0f);
                float f = iM14640a;
                float f2 = -iM14640a;
                valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f, f2, f, f2, iM14640a / 2, r8 / 2, iM14640a / 4, r8 / 4, 0.0f);
                valueAnimatorOfFloat.setDuration(1000L);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new C47517());
                valueAnimatorOfFloat.addListener(new C47528());
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC47539());
            } else {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(-10.0f, 10.0f);
                valueAnimatorOfFloat.setDuration(150L);
                valueAnimatorOfFloat.setRepeatMode(2);
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.addUpdateListener(new C474514());
                valueAnimatorOfFloat.addListener(new C47462());
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC47473());
                this.f14154a.post(new RunnableC47484());
            }
            this.f14156c = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$7 */
    public class C47517 implements ValueAnimator.AnimatorUpdateListener {
        public C47517() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseShakeView.this.f14154a.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$8 */
    public class C47528 extends AnimatorListenerAdapter {
        public C47528() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            BaseShakeView.m11098a(BaseShakeView.this);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$9 */
    public class InterpolatorC47539 implements Interpolator {
        public InterpolatorC47539() {
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            if (BaseShakeView.this.f14165l % 3 == 2) {
                return 0.0f;
            }
            return f;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$10 */
    public class C474110 implements ValueAnimator.AnimatorUpdateListener {
        public C474110() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseShakeView.this.f14154a.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$11 */
    public class C474211 extends AnimatorListenerAdapter {
        public C474211() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            BaseShakeView.m11098a(BaseShakeView.this);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$12 */
    public class InterpolatorC474312 implements Interpolator {
        public InterpolatorC474312() {
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            if (BaseShakeView.this.f14165l % 3 == 2) {
                return 0.0f;
            }
            return f;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$13 */
    public class RunnableC474413 implements Runnable {
        public RunnableC474413() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            int width = (int) (((double) BaseShakeView.this.f14154a.getWidth()) * 0.5d);
            int height = (int) (((double) BaseShakeView.this.f14154a.getHeight()) * 0.5d);
            BaseShakeView.this.f14154a.setPivotX(width);
            BaseShakeView.this.f14154a.setPivotY(height);
        }
    }

    /* JADX INFO: renamed from: a */
    private ValueAnimator m11099a(int i) {
        if (i == 1) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -25.0f, 0.0f, 25.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.addUpdateListener(new C474110());
            valueAnimatorOfFloat.addListener(new C474211());
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC474312());
            this.f14154a.post(new RunnableC474413());
            return valueAnimatorOfFloat;
        }
        if (i == 2) {
            int iM14640a = C5202p.m14640a(getContext(), 8.0f);
            float f = iM14640a;
            float f2 = -iM14640a;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, f, f2, f, f2, iM14640a / 2, r7 / 2, iM14640a / 4, r7 / 4, 0.0f);
            valueAnimatorOfFloat2.setDuration(1000L);
            valueAnimatorOfFloat2.setRepeatCount(-1);
            valueAnimatorOfFloat2.addUpdateListener(new C47517());
            valueAnimatorOfFloat2.addListener(new C47528());
            valueAnimatorOfFloat2.setInterpolator(new InterpolatorC47539());
            return valueAnimatorOfFloat2;
        }
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(-10.0f, 10.0f);
        valueAnimatorOfFloat3.setDuration(150L);
        valueAnimatorOfFloat3.setRepeatMode(2);
        valueAnimatorOfFloat3.setRepeatCount(-1);
        valueAnimatorOfFloat3.addUpdateListener(new C474514());
        valueAnimatorOfFloat3.addListener(new C47462());
        valueAnimatorOfFloat3.setInterpolator(new InterpolatorC47473());
        this.f14154a.post(new RunnableC47484());
        return valueAnimatorOfFloat3;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$14 */
    public class C474514 implements ValueAnimator.AnimatorUpdateListener {
        public C474514() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseShakeView.this.f14154a.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$2 */
    public class C47462 extends AnimatorListenerAdapter {
        public C47462() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            BaseShakeView.m11098a(BaseShakeView.this);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$3 */
    public class InterpolatorC47473 implements Interpolator {
        public InterpolatorC47473() {
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            if ((BaseShakeView.this.f14165l / 2) % 3 == 0) {
                return 0.0f;
            }
            return f;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseShakeView$4 */
    public class RunnableC47484 implements Runnable {
        public RunnableC47484() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImageView imageView = BaseShakeView.this.f14154a;
            if (imageView == null || imageView.getWidth() <= 0 || BaseShakeView.this.f14154a.getHeight() <= 0) {
                return;
            }
            int width = (int) (((double) BaseShakeView.this.f14154a.getWidth()) * 0.8d);
            int height = (int) (((double) BaseShakeView.this.f14154a.getHeight()) * 0.8d);
            BaseShakeView.this.f14154a.setPivotX(width);
            BaseShakeView.this.f14154a.setPivotY(height);
        }
    }

    public void setShakeSetting(AbstractC4683y abstractC4683y, int i) {
        if (abstractC4683y != null) {
            this.f14157d = abstractC4683y.m10727b();
            this.f14158e = abstractC4683y.m10733c();
            this.f14159f = abstractC4683y.m10738d();
            this.f14160g = abstractC4683y.m10743e();
            this.f14161h = abstractC4683y.m10748f();
            this.f14163j = i;
            if (TextUtils.isEmpty(this.f14158e)) {
                m11101b();
            } else {
                C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.inner.ui.BaseShakeView.5
                    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        int iMin;
                        Bitmap bitmapM13512a;
                        try {
                            iMin = Math.min(BaseShakeView.this.getResources().getDisplayMetrics().widthPixels, BaseShakeView.this.getResources().getDisplayMetrics().heightPixels) / 2;
                        } catch (Throwable unused) {
                            iMin = 0;
                        }
                        BaseShakeView baseShakeView = BaseShakeView.this;
                        C5089b c5089bM13499a = C5089b.m13499a(baseShakeView.getContext());
                        C5095e c5095e = new C5095e(3, BaseShakeView.this.f14158e);
                        if (TextUtils.isEmpty(c5095e.f16987h)) {
                            bitmapM13512a = null;
                        } else {
                            bitmapM13512a = c5089bM13499a.m13512a(c5095e.f16987h);
                            if (bitmapM13512a == null || bitmapM13512a.isRecycled()) {
                                bitmapM13512a = c5089bM13499a.m13511a(c5095e, iMin, iMin);
                                if (bitmapM13512a != null && !bitmapM13512a.isRecycled()) {
                                    c5089bM13499a.m13515a(c5095e.f16987h, bitmapM13512a);
                                }
                            }
                        }
                        baseShakeView.f14162i = bitmapM13512a;
                        BaseShakeView.this.m11101b();
                    }
                }, 2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m11101b() {
        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.inner.ui.BaseShakeView.6
            @Override // java.lang.Runnable
            public final void run() {
                BaseShakeView baseShakeView = BaseShakeView.this;
                ImageView imageView = baseShakeView.f14154a;
                if (imageView != null) {
                    Bitmap bitmap = baseShakeView.f14162i;
                    if (bitmap != null) {
                        imageView.setImageBitmap(bitmap);
                    } else {
                        imageView.setImageResource(C5202p.m14641a(baseShakeView.getContext(), "myoffer_shake_icon", "drawable"));
                    }
                }
                BaseShakeView baseShakeView2 = BaseShakeView.this;
                ImageView imageView2 = baseShakeView2.f14155b;
                if (imageView2 != null) {
                    Bitmap bitmap2 = baseShakeView2.f14162i;
                    if (bitmap2 != null) {
                        imageView2.setImageBitmap(bitmap2);
                    } else {
                        imageView2.setImageResource(C5202p.m14641a(baseShakeView2.getContext(), "myoffer_shake_icon", "drawable"));
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private void m11102c() {
        C4461a.m7397a().m7400a(this.f14166m);
    }

    /* JADX INFO: renamed from: d */
    private void m11104d() {
        C4461a.m7397a().m7402b(this.f14166m);
    }
}
