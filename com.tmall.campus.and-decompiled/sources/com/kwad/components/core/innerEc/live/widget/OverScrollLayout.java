package com.kwad.components.core.innerEc.live.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParentHelper;

/* JADX INFO: loaded from: classes5.dex */
public class OverScrollLayout extends FrameLayout implements NestedScrollingParent2 {
    private boolean aap;
    private boolean aaq;
    private boolean aar;
    private InterfaceC13734a aas;
    private InterfaceC13735b aat;
    public C13736a<ScrollState> aau;
    private OverScrollType aav;
    private final NestedScrollingParentHelper mNestedScrollingParentHelper;

    /* JADX INFO: renamed from: mn */
    private ValueAnimator f59220mn;

    public enum ScrollState {
        START_REFRESHING,
        REFRESHING,
        SCROLL_UP,
        SCROLL_DOWN,
        START_LOAD_MORE,
        LOADING_MORE
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.OverScrollLayout$a */
    public interface InterfaceC13734a {
    }

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.OverScrollLayout$b */
    public interface InterfaceC13735b {
        /* JADX INFO: renamed from: tk */
        boolean m63813tk();
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m63805a(OverScrollLayout overScrollLayout, View view, float f) {
        return m63808b(view, f);
    }

    public OverScrollLayout(@NonNull Context context) {
        super(context);
        this.aap = false;
        this.aaq = false;
        this.aau = C13736a.m63816h(null);
        this.aav = OverScrollType.BOTH_UP_AND_DOWN_DRAG;
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
    }

    public OverScrollLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.aap = false;
        this.aaq = false;
        this.aau = C13736a.m63816h(null);
        this.aav = OverScrollType.BOTH_UP_AND_DOWN_DRAG;
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
    }

    public OverScrollLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aap = false;
        this.aaq = false;
        this.aau = C13736a.m63816h(null);
        this.aav = OverScrollType.BOTH_UP_AND_DOWN_DRAG;
        this.mNestedScrollingParentHelper = new NestedScrollingParentHelper(this);
    }

    public void setOnTargetViewOffsetListener(@Nullable InterfaceC13734a interfaceC13734a) {
        this.aas = interfaceC13734a;
    }

    public void setOverScrollType(OverScrollType overScrollType) {
        this.aav = overScrollType;
    }

    public void setOnTargetViewStopListener(@Nullable InterfaceC13735b interfaceC13735b) {
        this.aat = interfaceC13735b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m63811tj();
    }

    /* JADX INFO: renamed from: tj */
    private void m63811tj() {
        ValueAnimator valueAnimator = this.f59220mn;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f59220mn.removeAllListeners();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i) {
        return onStartNestedScroll(view, view2, i, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i, int i2) {
        this.aap = this.aap || i2 == 0;
        this.aaq = this.aaq || i2 == 1;
        return (i & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i) {
        onNestedScrollAccepted(view, view2, i, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i, int i2) {
        this.mNestedScrollingParentHelper.onNestedScrollAccepted(view, view2, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(@NonNull View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        return this.aav.isDownDragEnable() ? i < 0 : this.aav.isUpDragEnable() && i > 0;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(@NonNull View view, int i) {
        this.mNestedScrollingParentHelper.onStopNestedScroll(view, i);
        if (i == 0) {
            this.aap = false;
        }
        if (i == 1) {
            this.aaq = false;
        }
        if (this.aap || this.aaq || view.getTranslationY() == 0.0f) {
            return;
        }
        if (this.aar) {
            InterfaceC13735b interfaceC13735b = this.aat;
            if (interfaceC13735b != null) {
                view.getTranslationY();
                if (interfaceC13735b.m63813tk()) {
                    return;
                }
            }
            m63812z(view);
            return;
        }
        m63812z(view);
    }

    /* JADX INFO: renamed from: z */
    private void m63812z(@NonNull final View view) {
        float translationY = view.getTranslationY();
        m63811tj();
        final boolean z = translationY < 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m63809c(view, translationY), 0.0f);
        this.f59220mn = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        this.f59220mn.setInterpolator(new DecelerateInterpolator());
        this.f59220mn.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.core.innerEc.live.widget.OverScrollLayout.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Float f = (Float) valueAnimator.getAnimatedValue();
                OverScrollLayout overScrollLayout = OverScrollLayout.this;
                View view2 = view;
                overScrollLayout.m63810k(view2, OverScrollLayout.m63805a(overScrollLayout, view2, f.floatValue()) * (z ? -1 : 1));
            }
        });
        this.f59220mn.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.core.innerEc.live.widget.OverScrollLayout.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                OverScrollLayout.this.m63810k(view, 0);
            }
        });
        this.f59220mn.start();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr) {
        onNestedPreScroll(view, i, i2, iArr, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        int translationY = (int) view.getTranslationY();
        if (translationY > 0 && i2 > 0) {
            if (translationY - i2 <= 0) {
                i2 = translationY;
            }
            iArr[1] = i2;
            m63810k(view, translationY - i2);
            return;
        }
        if (translationY >= 0 || i2 >= 0) {
            return;
        }
        if (translationY - i2 >= 0) {
            i2 = translationY;
        }
        iArr[1] = i2;
        m63810k(view, translationY - i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4) {
        onNestedScroll(view, i, i2, i3, i4, 0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4, int i5) {
        m63806a(view, i2, i4, i5, new int[2]);
    }

    /* JADX INFO: renamed from: a */
    private void m63806a(@NonNull View view, int i, int i2, int i3, @NonNull int[] iArr) {
        if (i3 != 0) {
            return;
        }
        int translationY = (int) view.getTranslationY();
        if (translationY == 0) {
            if (i2 < 0) {
                this.aau.onNext(ScrollState.START_REFRESHING);
            } else if (i2 != 0) {
                this.aau.onNext(ScrollState.START_LOAD_MORE);
            } else if (i >= 0) {
                this.aau.onNext(ScrollState.SCROLL_DOWN);
            } else {
                this.aau.onNext(ScrollState.SCROLL_UP);
            }
        } else if (translationY > 0) {
            this.aau.onNext(ScrollState.REFRESHING);
        } else {
            this.aau.onNext(ScrollState.LOADING_MORE);
        }
        if (translationY >= 0 && i2 < 0) {
            if (this.aav.isDownDragEnable()) {
                iArr[1] = i2;
                m63810k(view, m63808b(view, (-m63809c(view, translationY)) + i2));
                return;
            } else {
                getParent().requestDisallowInterceptTouchEvent(false);
                return;
            }
        }
        if (translationY > 0 || i2 <= 0) {
            return;
        }
        if (this.aav.isUpDragEnable()) {
            iArr[1] = i2;
            m63810k(view, -m63808b(view, m63809c(view, translationY) + i2));
        } else {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m63808b(@NonNull View view, float f) {
        float height = view.getHeight();
        float f2 = 1.8f * height;
        return (int) (height - ((f2 * height) / (Math.abs(f) + f2)));
    }

    /* JADX INFO: renamed from: c */
    private static int m63809c(@NonNull View view, float f) {
        float height = view.getHeight();
        float f2 = 1.8f * height;
        return (int) (((f2 * height) / (height - Math.abs(f))) - f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m63810k(@NonNull View view, int i) {
        view.setTranslationY(i);
    }

    public boolean getIsNeedControlBounceBack() {
        return this.aar;
    }

    public void setIsNeedControlBounceBack(boolean z) {
        this.aar = z;
    }

    public void setEnableOverScroll(boolean z) {
        setOverScrollMode(z ? 0 : 2);
    }

    public enum OverScrollType {
        ONLY_UP_DRAG,
        ONLY_DOWN_DRAG,
        BOTH_UP_AND_DOWN_DRAG,
        NONE;

        public final boolean isUpDragEnable() {
            return this == ONLY_UP_DRAG || this == BOTH_UP_AND_DOWN_DRAG;
        }

        public final boolean isDownDragEnable() {
            return this == ONLY_DOWN_DRAG || this == BOTH_UP_AND_DOWN_DRAG;
        }
    }
}
