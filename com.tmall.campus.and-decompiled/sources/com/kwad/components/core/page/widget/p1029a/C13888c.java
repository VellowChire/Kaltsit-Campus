package com.kwad.components.core.page.widget.p1029a;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.amap.api.maps.model.WeightedLatLng;
import com.kwad.components.core.page.widget.p1029a.C13894i;
import com.kwad.sdk.lib.p1161ad.desigin.KSCoordinatorLayout;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13888c<V extends View> extends KSCoordinatorLayout.Behavior<V> {
    private float agL;
    private int agM;
    private boolean agN;
    private int agO;
    protected int agP;
    private int agQ;
    private int agR;
    protected int agS;
    private float agT;
    private boolean agU;
    private boolean agV;
    protected C13894i agW;
    private boolean agX;
    private boolean agY;
    private int agZ;
    private boolean aha;
    private int ahb;
    private WeakReference<V> ahc;
    protected WeakReference<View> ahd;
    private a ahe;
    protected int ahf;
    private boolean ahg;
    private Map<View, Integer> ahh;
    protected boolean ahm;
    private C13888c<V>.c ahn;
    private int mActivePointerId;
    private VelocityTracker mVelocityTracker;
    private boolean agK = true;
    private int mState = 4;
    protected float ahi = 1.0f;
    protected float ahj = 1.0f;
    protected float ahk = 0.5f;
    protected float ahl = 0.5f;
    private final C13894i.a aho = new C13894i.a() { // from class: com.kwad.components.core.page.widget.a.c.2
        @Override // com.kwad.components.core.page.widget.p1029a.C13894i.a
        public final boolean tryCaptureView(@NonNull View view, int i) {
            View view2;
            if (C13888c.this.mState == 1 || C13888c.this.ahg) {
                return false;
            }
            return ((C13888c.this.mState == 3 && C13888c.this.mActivePointerId == i && (view2 = C13888c.this.ahd.get()) != null && view2.canScrollVertically(-1)) || C13888c.this.ahc == null || C13888c.this.ahc.get() != view) ? false : true;
        }

        @Override // com.kwad.components.core.page.widget.p1029a.C13894i.a
        /* JADX INFO: renamed from: bH */
        public final void mo64426bH(int i) {
            C13888c.this.m64419bG(i);
        }

        @Override // com.kwad.components.core.page.widget.p1029a.C13894i.a
        public final void onViewDragStateChanged(int i) {
            if (i == 1) {
                C13888c.this.m64418bE(1);
            }
        }

        @Override // com.kwad.components.core.page.widget.p1029a.C13894i.a
        public final void onViewReleased(@NonNull View view, float f, float f2) {
            int iM64424vl = 0;
            int i = 6;
            if (f2 < 0.0f) {
                if (!C13888c.this.agK) {
                    if (view.getTop() > C13888c.this.agR) {
                        iM64424vl = C13888c.this.agR;
                    }
                } else if (C13888c.this.m64421e(view, f2)) {
                    iM64424vl = C13888c.this.agQ;
                } else {
                    iM64424vl = C13888c.this.agS;
                    i = 4;
                }
                i = 3;
            } else if (C13888c.this.agU && C13888c.this.m64420d(view, f2) && (view.getTop() > C13888c.this.agS || Math.abs(f) < Math.abs(f2))) {
                iM64424vl = C13888c.this.ahb;
                i = 5;
            } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                int top2 = view.getTop();
                if (!C13888c.this.agK) {
                    if (top2 < C13888c.this.agR) {
                        if (top2 < Math.abs(top2 - C13888c.this.agS)) {
                            i = 3;
                        } else {
                            iM64424vl = C13888c.this.agR;
                        }
                    } else if (Math.abs(top2 - C13888c.this.agR) < Math.abs(top2 - C13888c.this.agS)) {
                        iM64424vl = C13888c.this.agR;
                    } else {
                        iM64424vl = C13888c.this.agS;
                        i = 4;
                    }
                } else if (C13888c.this.m64421e(view, f2)) {
                    iM64424vl = C13888c.this.agQ;
                    i = 3;
                } else {
                    iM64424vl = C13888c.this.agS;
                    i = 4;
                }
            } else if (C13888c.this.m64421e(view, f2)) {
                iM64424vl = C13888c.this.m64424vl();
                i = 3;
            } else {
                iM64424vl = C13888c.this.agS;
                i = 4;
            }
            if (C13888c.this.agW.settleCapturedViewAt(view.getLeft(), iM64424vl)) {
                C13888c.this.m64418bE(2);
                C13888c c13888c = C13888c.this;
                c13888c.ahn = new c(view, i);
                ViewCompat.postOnAnimation(view, C13888c.this.ahn);
                return;
            }
            C13888c.this.m64418bE(i);
        }

        @Override // com.kwad.components.core.page.widget.p1029a.C13894i.a
        /* JADX INFO: renamed from: bI */
        public final int mo64427bI(int i) {
            return MathUtils.clamp(i, C13888c.this.m64424vl(), C13888c.this.agU ? C13888c.this.ahb : C13888c.this.agS);
        }

        @Override // com.kwad.components.core.page.widget.p1029a.C13894i.a
        /* JADX INFO: renamed from: E */
        public final int mo64425E(@NonNull View view) {
            return view.getLeft();
        }

        @Override // com.kwad.components.core.page.widget.p1029a.C13894i.a
        /* JADX INFO: renamed from: vm */
        public final int mo64428vm() {
            if (C13888c.this.agU) {
                return C13888c.this.ahb;
            }
            return C13888c.this.agS;
        }
    };

    /* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.c$a */
    public interface a {
        /* JADX INFO: renamed from: bA */
        void mo64386bA(int i);

        /* JADX INFO: renamed from: i */
        void mo64387i(float f);
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(KSCoordinatorLayout kSCoordinatorLayout, V v) {
        return new b(super.onSaveInstanceState(kSCoordinatorLayout, v), this.mState);
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final void onRestoreInstanceState(@NonNull KSCoordinatorLayout kSCoordinatorLayout, @NonNull V v, @NonNull Parcelable parcelable) {
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(kSCoordinatorLayout, v, bVar.getSuperState());
        int i = bVar.mState;
        if (i == 1 || i == 2) {
            this.mState = 4;
        } else {
            this.mState = i;
        }
        m64405bF(this.mState);
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final boolean onLayoutChild(KSCoordinatorLayout kSCoordinatorLayout, V v, int i) {
        if (ViewCompat.getFitsSystemWindows(kSCoordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        int top2 = v.getTop();
        kSCoordinatorLayout.onLayoutChild(v, i);
        int height = kSCoordinatorLayout.getHeight();
        this.ahb = height;
        if (this.agN) {
            if (this.agO == 0) {
                this.agO = 64;
            }
            this.agP = Math.max(this.agO, height - ((kSCoordinatorLayout.getWidth() * 9) / 16));
        } else {
            this.agP = this.agM;
        }
        this.agQ = Math.max(0, this.ahb - v.getHeight());
        this.agR = this.ahb / 2;
        m64414vk();
        v.getTop();
        int i2 = this.mState;
        if (i2 == 3) {
            ViewCompat.offsetTopAndBottom(v, m64424vl());
        } else if (i2 == 6) {
            ViewCompat.offsetTopAndBottom(v, this.agR);
        } else if (this.agU && i2 == 5) {
            ViewCompat.offsetTopAndBottom(v, this.ahb);
        } else if (i2 == 4) {
            ViewCompat.offsetTopAndBottom(v, this.agS);
        } else if (i2 == 1 || i2 == 2) {
            ViewCompat.offsetTopAndBottom(v, top2 - v.getTop());
        }
        if (this.agW == null) {
            this.agW = C13894i.m64446a(kSCoordinatorLayout, this.aho);
        }
        this.ahc = new WeakReference<>(v);
        this.ahd = new WeakReference<>(m64400D(v));
        return true;
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(KSCoordinatorLayout kSCoordinatorLayout, V v, MotionEvent motionEvent) {
        C13894i c13894i;
        if (!v.isShown()) {
            this.agX = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            reset();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.ahf = (int) motionEvent.getY();
            WeakReference<View> weakReference = this.ahd;
            View view = weakReference != null ? weakReference.get() : null;
            if (view != null && kSCoordinatorLayout.isPointInChildBounds(view, x, this.ahf)) {
                this.mActivePointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.ahg = true;
            }
            this.agX = (this.agY || this.mActivePointerId != -1 || kSCoordinatorLayout.isPointInChildBounds(v, x, this.ahf)) ? false : true;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.ahg = false;
            this.mActivePointerId = -1;
            if (this.agX) {
                this.agX = false;
                return false;
            }
        }
        if (!this.agX && (c13894i = this.agW) != null && c13894i.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.ahd;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.agX || this.mState == 1 || kSCoordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.agW == null || Math.abs(((float) this.ahf) - motionEvent.getY()) <= ((float) this.agW.getTouchSlop())) ? false : true;
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final boolean onTouchEvent(@NonNull KSCoordinatorLayout kSCoordinatorLayout, V v, @NonNull MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.mState == 1 && actionMasked == 0) {
            return true;
        }
        C13894i c13894i = this.agW;
        if (c13894i != null) {
            c13894i.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            reset();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked == 2 && !this.agX && this.agW != null && Math.abs(this.ahf - motionEvent.getY()) > this.agW.getTouchSlop()) {
            this.agW.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.agX;
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(@NonNull KSCoordinatorLayout kSCoordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
        this.agZ = 0;
        this.aha = false;
        return (i & 2) != 0;
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final void onNestedPreScroll(@NonNull KSCoordinatorLayout kSCoordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        if (i3 != 1 && view == this.ahd.get()) {
            int top2 = v.getTop();
            int i4 = top2 - i2;
            if (i2 > 0) {
                if (i4 < m64424vl()) {
                    int iM64424vl = top2 - m64424vl();
                    iArr[1] = iM64424vl;
                    ViewCompat.offsetTopAndBottom(v, -iM64424vl);
                    m64418bE(3);
                } else {
                    iArr[1] = i2;
                    ViewCompat.offsetTopAndBottom(v, -i2);
                    m64418bE(1);
                }
            } else if (i2 < 0 && !view.canScrollVertically(-1)) {
                int i5 = this.agS;
                if (i4 <= i5 || this.agU) {
                    iArr[1] = i2;
                    ViewCompat.offsetTopAndBottom(v, -i2);
                    m64418bE(1);
                } else {
                    int i6 = top2 - i5;
                    iArr[1] = i6;
                    ViewCompat.offsetTopAndBottom(v, -i6);
                    m64418bE(4);
                }
            }
            m64419bG(v.getTop());
            this.agZ = i2;
            this.aha = true;
        }
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final void onStopNestedScroll(@NonNull KSCoordinatorLayout kSCoordinatorLayout, @NonNull V v, @NonNull View view, int i) {
        int iM64424vl;
        int i2 = 3;
        if (v.getTop() == m64424vl()) {
            m64418bE(3);
            return;
        }
        if (this.ahe != null) {
            this.ahd.get();
        }
        if (view == this.ahd.get() && this.aha) {
            if (this.agZ > 0) {
                if (m64421e(v, getYVelocity())) {
                    iM64424vl = m64424vl();
                } else {
                    iM64424vl = this.agS;
                    i2 = 4;
                }
            } else if (this.agU && m64420d(v, getYVelocity())) {
                iM64424vl = this.ahb;
                i2 = 5;
            } else if (this.agZ == 0) {
                int top2 = v.getTop();
                if (this.agK) {
                    if (m64421e(v, getYVelocity())) {
                        iM64424vl = this.agQ;
                    } else {
                        iM64424vl = this.agS;
                        i2 = 4;
                    }
                } else {
                    int i3 = this.agR;
                    if (top2 < i3) {
                        if (top2 < Math.abs(top2 - this.agS)) {
                            iM64424vl = 0;
                        } else {
                            iM64424vl = this.agR;
                        }
                    } else if (Math.abs(top2 - i3) < Math.abs(top2 - this.agS)) {
                        iM64424vl = this.agR;
                    } else {
                        iM64424vl = this.agS;
                        i2 = 4;
                    }
                    i2 = 6;
                }
            } else if (m64421e(v, getYVelocity())) {
                iM64424vl = m64424vl();
            } else {
                iM64424vl = this.agS;
                i2 = 4;
            }
            if (this.agW.smoothSlideViewTo(v, v.getLeft(), iM64424vl)) {
                m64418bE(2);
                ViewCompat.postOnAnimation(v, new c(v, i2));
            } else {
                m64418bE(i2);
            }
            this.aha = false;
        }
    }

    @Override // com.kwad.sdk.lib.ad.desigin.KSCoordinatorLayout.Behavior
    public final boolean onNestedPreFling(@NonNull KSCoordinatorLayout kSCoordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2) {
        if (view == this.ahd.get()) {
            return this.mState != 3 || super.onNestedPreFling(kSCoordinatorLayout, v, view, f, f2);
        }
        return false;
    }

    /* JADX INFO: renamed from: bD */
    public final void m64417bD(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (this.agN) {
                return;
            } else {
                this.agN = true;
            }
        } else {
            if (!this.agN && this.agM == i) {
                return;
            }
            this.agN = false;
            this.agM = Math.max(0, i);
            this.agS = this.ahb - i;
        }
        if (this.mState != 4 || (weakReference = this.ahc) == null || (v = weakReference.get()) == null) {
            return;
        }
        v.requestLayout();
    }

    /* JADX INFO: renamed from: aW */
    public final void m64416aW(boolean z) {
        this.agU = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m64415a(a aVar) {
        this.ahe = aVar;
    }

    public final void setState(final int i) {
        if (i == this.mState) {
            return;
        }
        WeakReference<V> weakReference = this.ahc;
        if (weakReference == null) {
            if (i == 4 || i == 3 || i == 6 || (this.agU && i == 5)) {
                this.mState = i;
                m64405bF(i);
                return;
            }
            return;
        }
        final V v = weakReference.get();
        if (v == null) {
            return;
        }
        ViewParent parent = v.getParent();
        if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(v)) {
            v.post(new Runnable() { // from class: com.kwad.components.core.page.widget.a.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    C13888c.this.m64423l(v, i);
                }
            });
        } else {
            m64423l(v, i);
        }
    }

    /* JADX INFO: renamed from: bE */
    public final void m64418bE(int i) {
        a aVar;
        if (this.mState == i) {
            return;
        }
        this.mState = i;
        m64405bF(i);
        if (i == 6 || i == 3) {
            m64403aX(true);
        } else if (i == 5 || i == 4) {
            m64403aX(false);
        }
        if (this.ahc.get() == null || (aVar = this.ahe) == null) {
            return;
        }
        aVar.mo64386bA(i);
    }

    /* JADX INFO: renamed from: vk */
    private void m64414vk() {
        if (this.agK) {
            this.agS = Math.max(this.ahb - this.agP, this.agQ);
        } else {
            this.agS = this.ahb - this.agP;
        }
    }

    private void reset() {
        this.mActivePointerId = -1;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m64420d(View view, float f) {
        if (this.agV) {
            return true;
        }
        return view.getTop() >= this.agS && Math.abs((((float) view.getTop()) + (f * 0.1f)) - ((float) this.agS)) / ((float) this.agM) > this.ahl;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m64421e(View view, float f) {
        if (view.getTop() > this.agS) {
            return false;
        }
        int iM64424vl = m64424vl();
        float f2 = iM64424vl;
        float fMax = Math.max(f2, view.getTop() + (f * (this.ahm ? this.ahj : this.ahi)));
        if (fMax == f2) {
            return true;
        }
        int i = this.agS;
        int i2 = i - iM64424vl;
        if (!this.ahm) {
            f2 = i;
        }
        float fAbs = Math.abs(fMax - f2) / i2;
        return this.ahm ? fAbs <= this.ahl : fAbs >= this.ahk;
    }

    /* JADX INFO: renamed from: bF */
    private void m64405bF(int i) {
        if (i == 3) {
            this.ahm = true;
        } else if (i == 4 || i == 5 || i == 6) {
            this.ahm = false;
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: D */
    private View m64400D(View view) {
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            if (view.getVisibility() == 0) {
                return view;
            }
            return null;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewM64400D = m64400D(viewGroup.getChildAt(i));
                if (viewM64400D != null) {
                    return viewM64400D;
                }
            }
        }
        return null;
    }

    private float getYVelocity() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.agL);
        return this.mVelocityTracker.getYVelocity(this.mActivePointerId);
    }

    /* JADX INFO: renamed from: vl */
    public final int m64424vl() {
        if (this.agK) {
            return this.agQ;
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m64423l(View view, int i) {
        int iM64424vl;
        int i2;
        if (i == 4) {
            iM64424vl = this.agS;
        } else if (i == 6) {
            iM64424vl = this.agR;
            if (this.agK && iM64424vl <= (i2 = this.agQ)) {
                i = 3;
                iM64424vl = i2;
            }
        } else if (i == 3) {
            iM64424vl = m64424vl();
        } else if (this.agU && i == 5) {
            iM64424vl = this.ahb;
        } else {
            throw new IllegalArgumentException("Illegal mState argument: " + i);
        }
        if (this.agW.smoothSlideViewTo(view, view.getLeft(), iM64424vl)) {
            m64418bE(2);
            ViewCompat.postOnAnimation(view, new c(view, i));
        } else {
            m64418bE(i);
        }
    }

    /* JADX INFO: renamed from: bG */
    public final void m64419bG(int i) {
        int iM64424vl;
        if (this.ahc.get() == null || this.ahe == null) {
            return;
        }
        int i2 = this.agS;
        if (i > i2) {
            iM64424vl = this.ahb - i2;
        } else {
            iM64424vl = i2 - m64424vl();
        }
        if (iM64424vl != 0) {
            this.agT = (this.agS - i) / iM64424vl;
        }
        this.ahe.mo64387i(this.agT);
    }

    /* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.c$c */
    public class c implements Runnable {
        private final int ahs;
        private final View mView;

        public c(View view, int i) {
            this.mView = view;
            this.ahs = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C13894i c13894i = C13888c.this.agW;
            if (c13894i != null && c13894i.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.mView, this);
                return;
            }
            C13888c.this.m64418bE(this.ahs);
            if (C13888c.this.ahn == this) {
                C13888c.this.ahn = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.c$b */
    public static class b extends AbsSavedState {
        public static final Parcelable.Creator<b> CREATOR = new Parcelable.ClassLoaderCreator<b>() { // from class: com.kwad.components.core.page.widget.a.c.b.1
            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Object createFromParcel(Parcel parcel) {
                return m64429a(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final /* synthetic */ b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return m64430a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Object[] newArray(int i) {
                return m64431bJ(i);
            }

            /* JADX INFO: renamed from: a */
            private static b m64430a(Parcel parcel, ClassLoader classLoader) {
                return new b(parcel, classLoader);
            }

            /* JADX INFO: renamed from: a */
            private static b m64429a(Parcel parcel) {
                return new b(parcel, (ClassLoader) null);
            }

            /* JADX INFO: renamed from: bJ */
            private static b[] m64431bJ(int i) {
                return new b[i];
            }
        };
        final int mState;

        public b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.mState = parcel.readInt();
        }

        public b(Parcelable parcelable, int i) {
            super(parcelable);
            this.mState = i;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mState);
        }
    }

    @SuppressLint({"ObsoleteSdkInt"})
    /* JADX INFO: renamed from: aX */
    private void m64403aX(boolean z) {
        WeakReference<V> weakReference = this.ahc;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof KSCoordinatorLayout) {
            KSCoordinatorLayout kSCoordinatorLayout = (KSCoordinatorLayout) parent;
            int childCount = kSCoordinatorLayout.getChildCount();
            if (z) {
                if (this.ahh != null) {
                    return;
                } else {
                    this.ahh = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = kSCoordinatorLayout.getChildAt(i);
                if (childAt != this.ahc.get()) {
                    if (!z) {
                        Map<View, Integer> map = this.ahh;
                        if (map != null && map.containsKey(childAt)) {
                            ViewCompat.setImportantForAccessibility(childAt, this.ahh.get(childAt).intValue());
                        }
                    } else {
                        this.ahh.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        ViewCompat.setImportantForAccessibility(childAt, 4);
                    }
                }
            }
            if (z) {
                return;
            }
            this.ahh = null;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m64422k(@FloatRange(from = 0.0d, fromInclusive = false, m28to = WeightedLatLng.DEFAULT_INTENSITY, toInclusive = false) float f) {
        this.ahl = 0.8f;
    }
}
