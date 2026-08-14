package com.kwad.components.core.page.widget.p1029a;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.VelocityTrackerCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ScrollerCompat;
import java.util.Arrays;

/* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C13894i {
    private static final Interpolator ahI = new Interpolator() { // from class: com.kwad.components.core.page.widget.a.i.1
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private final a ahJ;
    private final ViewGroup ahK;
    private int ahL;
    private float[] ahM;
    private float[] ahN;
    private float[] ahO;
    private float[] ahP;
    private int[] ahQ;
    private int[] ahR;
    private int[] ahS;
    private int ahT;
    private float ahU;
    private float ahV;
    private int ahW;
    private int ahX;
    private ScrollerCompat ahY;
    private View ahZ;
    private boolean aib;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private int duration = 0;
    private int mActivePointerId = -1;
    private final Runnable aia = new Runnable() { // from class: com.kwad.components.core.page.widget.a.i.2
        @Override // java.lang.Runnable
        public final void run() {
            C13894i.this.m64466bN(0);
        }
    };

    /* JADX INFO: renamed from: com.kwad.components.core.page.widget.a.i$a */
    public static abstract class a {
        public static int getOrderedChildIndex(int i) {
            return i;
        }

        /* JADX INFO: renamed from: E */
        public int mo64425E(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: bH */
        public void mo64426bH(int i) {
        }

        /* JADX INFO: renamed from: bI */
        public int mo64427bI(int i) {
            return 0;
        }

        public void onViewDragStateChanged(int i) {
        }

        public void onViewReleased(View view, float f, float f2) {
        }

        public abstract boolean tryCaptureView(View view, int i);

        /* JADX INFO: renamed from: vm */
        public int mo64428vm() {
            return 0;
        }
    }

    private C13894i(Context context, ViewGroup viewGroup, a aVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.ahK = viewGroup;
        this.ahJ = aVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.ahW = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.ahU = viewConfiguration.getScaledMaximumFlingVelocity();
        this.ahV = viewConfiguration.getScaledMinimumFlingVelocity();
        this.ahY = ScrollerCompat.create(context, ahI);
    }

    /* JADX INFO: renamed from: a */
    public static C13894i m64446a(ViewGroup viewGroup, a aVar) {
        return new C13894i(viewGroup.getContext(), viewGroup, aVar);
    }

    public final void captureChildView(View view, int i) {
        if (view.getParent() != this.ahK) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.ahK + ")");
        }
        this.ahZ = view;
        this.mActivePointerId = i;
        m64466bN(1);
    }

    public final int getTouchSlop() {
        return this.mTouchSlop;
    }

    private void cancel() {
        this.mActivePointerId = -1;
        m64464vp();
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public final boolean smoothSlideViewTo(View view, int i, int i2) {
        this.ahZ = view;
        this.mActivePointerId = -1;
        boolean zM64449a = m64449a(i, i2, 0, 0);
        if (!zM64449a && this.ahL == 0 && this.ahZ != null) {
            this.ahZ = null;
        }
        return zM64449a;
    }

    public final boolean settleCapturedViewAt(int i, int i2) {
        if (!this.aib) {
            throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
        }
        return m64449a(i, i2, (int) VelocityTrackerCompat.getXVelocity(this.mVelocityTracker, this.mActivePointerId), (int) VelocityTrackerCompat.getYVelocity(this.mVelocityTracker, this.mActivePointerId));
    }

    /* JADX INFO: renamed from: a */
    private boolean m64449a(int i, int i2, int i3, int i4) {
        int left = this.ahZ.getLeft();
        int top2 = this.ahZ.getTop();
        int i5 = i - left;
        int i6 = i2 - top2;
        if (i5 == 0 && i6 == 0) {
            this.ahY.abortAnimation();
            m64466bN(0);
            return false;
        }
        int i7 = this.duration;
        this.ahY.startScroll(left, top2, i5, i6, i7 == 0 ? m64452b(this.ahZ, i5, i6, i3, i4) : i7);
        m64466bN(2);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private int m64452b(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int iM64458c = m64458c(i3, (int) this.ahV, (int) this.ahU);
        int iM64458c2 = m64458c(i4, (int) this.ahV, (int) this.ahU);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iM64458c);
        int iAbs4 = Math.abs(iM64458c2);
        int i5 = iAbs3 + iAbs4;
        int i6 = iAbs + iAbs2;
        if (iM64458c != 0) {
            f = iAbs3;
            f2 = i5;
        } else {
            f = iAbs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (iM64458c2 != 0) {
            f3 = iAbs4;
            f4 = i5;
        } else {
            f3 = iAbs2;
            f4 = i6;
        }
        return (int) ((m64451b(i, iM64458c, 0) * f5) + (m64451b(i2, iM64458c2, this.ahJ.mo64428vm()) * (f3 / f4)));
    }

    /* JADX INFO: renamed from: b */
    private int m64451b(int i, int i2, int i3) {
        int iAbs;
        if (i == 0) {
            return 0;
        }
        int width = this.ahK.getWidth();
        float f = width / 2;
        float fM64461l = f + (m64461l(Math.min(1.0f, Math.abs(i) / width)) * f);
        int iAbs2 = Math.abs(i2);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fM64461l / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(iAbs, 600);
    }

    /* JADX INFO: renamed from: c */
    private static int m64458c(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        return iAbs > i3 ? i > 0 ? i3 : -i3 : i;
    }

    /* JADX INFO: renamed from: a */
    private static float m64445a(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        return fAbs > f3 ? f > 0.0f ? f3 : -f3 : f;
    }

    /* JADX INFO: renamed from: l */
    private static float m64461l(float f) {
        return (float) Math.sin((float) (((double) (f - 0.5f)) * 0.4712389167638204d));
    }

    public final boolean continueSettling(boolean z) {
        if (this.ahL == 2) {
            boolean zComputeScrollOffset = this.ahY.computeScrollOffset();
            int currX = this.ahY.getCurrX();
            int currY = this.ahY.getCurrY();
            int left = currX - this.ahZ.getLeft();
            int top2 = currY - this.ahZ.getTop();
            if (left != 0) {
                ViewCompat.offsetLeftAndRight(this.ahZ, left);
            }
            if (top2 != 0) {
                ViewCompat.offsetTopAndBottom(this.ahZ, top2);
            }
            if (left != 0 || top2 != 0) {
                this.ahJ.mo64426bH(currY);
            }
            if (zComputeScrollOffset && currX == this.ahY.getFinalX() && currY == this.ahY.getFinalY()) {
                this.ahY.abortAnimation();
            } else if (!zComputeScrollOffset) {
            }
            this.ahK.post(this.aia);
        }
        return this.ahL == 2;
    }

    /* JADX INFO: renamed from: g */
    private void m64459g(float f, float f2) {
        this.aib = true;
        this.ahJ.onViewReleased(this.ahZ, f, f2);
        this.aib = false;
        if (this.ahL == 1) {
            m64466bN(0);
        }
    }

    /* JADX INFO: renamed from: vp */
    private void m64464vp() {
        float[] fArr = this.ahM;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.ahN, 0.0f);
        Arrays.fill(this.ahO, 0.0f);
        Arrays.fill(this.ahP, 0.0f);
        Arrays.fill(this.ahQ, 0);
        Arrays.fill(this.ahR, 0);
        Arrays.fill(this.ahS, 0);
        this.ahT = 0;
    }

    /* JADX INFO: renamed from: bL */
    private void m64455bL(int i) {
        float[] fArr = this.ahM;
        if (fArr == null) {
            return;
        }
        fArr[i] = 0.0f;
        this.ahN[i] = 0.0f;
        this.ahO[i] = 0.0f;
        this.ahP[i] = 0.0f;
        this.ahQ[i] = 0;
        this.ahR[i] = 0;
        this.ahS[i] = 0;
        this.ahT = (~(1 << i)) & this.ahT;
    }

    /* JADX INFO: renamed from: bM */
    private void m64456bM(int i) {
        float[] fArr = this.ahM;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.ahN;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.ahO;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.ahP;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.ahQ;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.ahR;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.ahS;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.ahM = fArr2;
            this.ahN = fArr3;
            this.ahO = fArr4;
            this.ahP = fArr5;
            this.ahQ = iArr;
            this.ahR = iArr2;
            this.ahS = iArr3;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m64447a(float f, float f2, int i) {
        m64456bM(i);
        float[] fArr = this.ahM;
        this.ahO[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.ahN;
        this.ahP[i] = f2;
        fArr2[i] = f2;
        this.ahQ[i] = m64463p((int) f, (int) f2);
        this.ahT |= 1 << i;
    }

    /* JADX INFO: renamed from: i */
    private void m64460i(MotionEvent motionEvent) {
        int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = MotionEventCompat.getPointerId(motionEvent, i);
            float x = MotionEventCompat.getX(motionEvent, i);
            float y = MotionEventCompat.getY(motionEvent, i);
            this.ahO[pointerId] = x;
            this.ahP[pointerId] = y;
        }
    }

    private boolean isPointerDown(int i) {
        return ((1 << i) & this.ahT) != 0;
    }

    /* JADX INFO: renamed from: bN */
    public final void m64466bN(int i) {
        this.ahK.removeCallbacks(this.aia);
        if (this.ahL != i) {
            this.ahL = i;
            this.ahJ.onViewDragStateChanged(i);
            if (this.ahL == 0) {
                this.ahZ = null;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m64462m(View view, int i) {
        if (view == this.ahZ && this.mActivePointerId == i) {
            return true;
        }
        if (view == null || !this.ahJ.tryCaptureView(view, i)) {
            return false;
        }
        this.mActivePointerId = i;
        captureChildView(view, i);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean shouldInterceptTouchEvent(MotionEvent motionEvent) {
        View viewFindTopChildUnder;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = MotionEventCompat.getPointerId(motionEvent, 0);
            m64447a(x, y, pointerId);
            View viewFindTopChildUnder2 = findTopChildUnder((int) x, (int) y);
            if (viewFindTopChildUnder2 == this.ahZ && this.ahL == 2) {
                m64462m(viewFindTopChildUnder2, pointerId);
            }
            int i = this.ahQ[pointerId];
        } else if (actionMasked == 1) {
            cancel();
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId2 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                    float x2 = MotionEventCompat.getX(motionEvent, actionIndex);
                    float y2 = MotionEventCompat.getY(motionEvent, actionIndex);
                    m64447a(x2, y2, pointerId2);
                    int i2 = this.ahL;
                    if (i2 != 0 && i2 == 2 && (viewFindTopChildUnder = findTopChildUnder((int) x2, (int) y2)) == this.ahZ) {
                        m64462m(viewFindTopChildUnder, pointerId2);
                    }
                } else if (actionMasked == 6) {
                    m64455bL(MotionEventCompat.getPointerId(motionEvent, actionIndex));
                }
            }
        } else if (this.ahM != null && this.ahN != null) {
            int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
            for (int i3 = 0; i3 < pointerCount; i3++) {
                int pointerId3 = MotionEventCompat.getPointerId(motionEvent, i3);
                if (m64457bO(pointerId3)) {
                    float x3 = MotionEventCompat.getX(motionEvent, i3);
                    float y3 = MotionEventCompat.getY(motionEvent, i3);
                    float f = x3 - this.ahM[pointerId3];
                    float f2 = y3 - this.ahN[pointerId3];
                    View viewFindTopChildUnder3 = findTopChildUnder((int) x3, (int) y3);
                    boolean z = viewFindTopChildUnder3 != null && m64450a(viewFindTopChildUnder3, f, f2);
                    if (z) {
                        viewFindTopChildUnder3.getLeft();
                        this.ahJ.mo64425E(viewFindTopChildUnder3);
                        int top2 = viewFindTopChildUnder3.getTop();
                        int iMo64427bI = this.ahJ.mo64427bI(((int) f2) + top2);
                        int iMo64428vm = this.ahJ.mo64428vm();
                        if (iMo64428vm == 0 || (iMo64428vm > 0 && iMo64427bI == top2)) {
                            break;
                        }
                        m64453b(f, f2, pointerId3);
                        if (this.ahL == 1 || (z && m64462m(viewFindTopChildUnder3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m64460i(motionEvent);
        }
        return this.ahL == 1;
    }

    public final void processTouchEvent(MotionEvent motionEvent) {
        float x;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int i = 0;
        if (actionMasked == 0) {
            float x2 = motionEvent.getX();
            float y = motionEvent.getY();
            int pointerId = MotionEventCompat.getPointerId(motionEvent, 0);
            View viewFindTopChildUnder = findTopChildUnder((int) x2, (int) y);
            m64447a(x2, y, pointerId);
            m64462m(viewFindTopChildUnder, pointerId);
            int i2 = this.ahQ[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.ahL == 1) {
                m64465vq();
            }
            cancel();
            return;
        }
        float y2 = 0.0f;
        if (actionMasked == 2) {
            if (this.ahL == 1) {
                if (m64457bO(this.mActivePointerId)) {
                    int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.mActivePointerId);
                    try {
                        x = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                        try {
                            y2 = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                        } catch (IllegalArgumentException unused) {
                        }
                    } catch (IllegalArgumentException unused2) {
                        x = 0.0f;
                    }
                    float[] fArr = this.ahO;
                    int i3 = this.mActivePointerId;
                    int i4 = (int) (x - fArr[i3]);
                    int i5 = (int) (y2 - this.ahP[i3]);
                    m64454b(this.ahZ.getLeft() + i4, this.ahZ.getTop() + i5, i4, i5);
                    m64460i(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = MotionEventCompat.getPointerCount(motionEvent);
            while (i < pointerCount) {
                int pointerId2 = MotionEventCompat.getPointerId(motionEvent, i);
                if (m64457bO(pointerId2)) {
                    float x3 = MotionEventCompat.getX(motionEvent, i);
                    float y3 = MotionEventCompat.getY(motionEvent, i);
                    float f = x3 - this.ahM[pointerId2];
                    float f2 = y3 - this.ahN[pointerId2];
                    m64453b(f, f2, pointerId2);
                    if (this.ahL == 1) {
                        break;
                    }
                    View viewFindTopChildUnder2 = findTopChildUnder((int) x3, (int) y3);
                    if (m64450a(viewFindTopChildUnder2, f, f2) && m64462m(viewFindTopChildUnder2, pointerId2)) {
                        break;
                    }
                }
                i++;
            }
            m64460i(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.ahL == 1) {
                m64459g(0.0f, 0.0f);
            }
            cancel();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
            float x4 = MotionEventCompat.getX(motionEvent, actionIndex);
            float y4 = MotionEventCompat.getY(motionEvent, actionIndex);
            m64447a(x4, y4, pointerId3);
            if (this.ahL == 0) {
                m64462m(findTopChildUnder((int) x4, (int) y4), pointerId3);
                return;
            } else {
                if (isCapturedViewUnder((int) x4, (int) y4)) {
                    m64462m(this.ahZ, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = MotionEventCompat.getPointerId(motionEvent, actionIndex);
        if (this.ahL == 1 && pointerId4 == this.mActivePointerId) {
            int pointerCount2 = MotionEventCompat.getPointerCount(motionEvent);
            while (true) {
                if (i >= pointerCount2) {
                    break;
                }
                int pointerId5 = MotionEventCompat.getPointerId(motionEvent, i);
                if (pointerId5 != this.mActivePointerId) {
                    View viewFindTopChildUnder3 = findTopChildUnder((int) MotionEventCompat.getX(motionEvent, i), (int) MotionEventCompat.getY(motionEvent, i));
                    View view = this.ahZ;
                    if (viewFindTopChildUnder3 == view && m64462m(view, pointerId5)) {
                        if (this.mActivePointerId == -1) {
                            break;
                        }
                    }
                }
                i++;
            }
            m64465vq();
        }
        m64455bL(pointerId4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX INFO: renamed from: b */
    private void m64453b(float f, float f2, int i) {
        boolean zM64448a = m64448a(f, f2, i, 1);
        ?? r0 = zM64448a;
        if (m64448a(f2, f, i, 4)) {
            r0 = (zM64448a ? 1 : 0) | 4;
        }
        ?? r02 = r0;
        if (m64448a(f, f2, i, 2)) {
            r02 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r03 = r02;
        if (m64448a(f2, f, i, 8)) {
            r03 = (r02 == true ? 1 : 0) | 8;
        }
        if (r03 != 0) {
            int[] iArr = this.ahR;
            iArr[i] = iArr[i] | r03;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m64448a(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.ahQ[i] & i2) == i2 && (this.ahX & i2) != 0 && (this.ahS[i] & i2) != i2) {
            int i3 = this.ahR[i];
            if ((i3 & i2) != i2) {
                int i4 = this.mTouchSlop;
                if ((fAbs > i4 || fAbs2 > i4) && (i3 & i2) == 0 && fAbs > i4) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m64450a(View view, float f, float f2) {
        return view != null && this.ahJ.mo64428vm() > 0 && Math.abs(f2) > ((float) this.mTouchSlop);
    }

    /* JADX INFO: renamed from: vq */
    private void m64465vq() {
        this.mVelocityTracker.computeCurrentVelocity(1000, this.ahU);
        m64459g(m64445a(VelocityTrackerCompat.getXVelocity(this.mVelocityTracker, this.mActivePointerId), this.ahV, this.ahU), m64445a(VelocityTrackerCompat.getYVelocity(this.mVelocityTracker, this.mActivePointerId), this.ahV, this.ahU));
    }

    /* JADX INFO: renamed from: b */
    private void m64454b(int i, int i2, int i3, int i4) {
        int left = this.ahZ.getLeft();
        int top2 = this.ahZ.getTop();
        if (i3 != 0) {
            ViewCompat.offsetLeftAndRight(this.ahZ, this.ahJ.mo64425E(this.ahZ) - left);
        }
        if (i4 != 0) {
            i2 = this.ahJ.mo64427bI(i2);
            ViewCompat.offsetTopAndBottom(this.ahZ, i2 - top2);
        }
        if (i3 == 0 && i4 == 0) {
            return;
        }
        this.ahJ.mo64426bH(i2);
    }

    private boolean isCapturedViewUnder(int i, int i2) {
        return isViewUnder(this.ahZ, i, i2);
    }

    private static boolean isViewUnder(View view, int i, int i2) {
        return view != null && i >= view.getLeft() && i < view.getRight() && i2 >= view.getTop() && i2 < view.getBottom();
    }

    private View findTopChildUnder(int i, int i2) {
        for (int childCount = this.ahK.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.ahK.getChildAt(a.getOrderedChildIndex(childCount));
            if (i >= childAt.getLeft() && i < childAt.getRight() && i2 >= childAt.getTop() && i2 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    private int m64463p(int i, int i2) {
        int i3 = i < this.ahK.getLeft() + this.ahW ? 1 : 0;
        if (i2 < this.ahK.getTop() + this.ahW) {
            i3 |= 4;
        }
        if (i > this.ahK.getRight() - this.ahW) {
            i3 |= 2;
        }
        return i2 > this.ahK.getBottom() - this.ahW ? i3 | 8 : i3;
    }

    /* JADX INFO: renamed from: bO */
    private boolean m64457bO(int i) {
        if (isPointerDown(i)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }
}
