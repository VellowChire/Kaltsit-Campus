package com.taobao.android.abilitykit.ability.pop.render.util;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.abilitykit.ability.pop.PopConfiguration;
import com.taobao.android.abilitykit.ability.pop.animation.AnimatorWrapper;
import com.taobao.android.abilitykit.ability.pop.render.util.IGestureAnimation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public class GestureHandler implements IGestureHandler {
    public static final String ON_TOUCH_POSITION_CHANGED = "onPositionChanged";

    @NonNull
    private final Callback mCallback;
    private boolean mCloseBlocked;
    private float mDownTouchX;
    private float mDownTouchY;

    @NonNull
    private final IGestureAnimation mGestureAnimation;
    private int mInitSize;
    private boolean mIsAxisX;
    private boolean mIsBlockClose;
    private boolean mIsNegative;
    private int mMaxSize;
    private VelocityTracker mVelocityTracker;
    private final float mCloseTriggerVelocity = PopConfiguration.getGestureVelocity();
    private final float mCloseTriggerDistance = 0.1f;
    private int mState = 0;
    private float mDownTransPos = 0.0f;
    boolean mInterceptPan = false;
    private float startPoint = 0.0f;
    private float touchedViewDownY = Float.MIN_VALUE;
    private float touchedViewDownX = Float.MIN_VALUE;

    public interface Callback {
        void onCloseBlocked(@NonNull View view);

        void onFrameChange(float f, float f2, int i, int i2, boolean z, String str);

        boolean onInterceptScroll(boolean z, float f, int i, View view);

        void onPanAnimationEnd();

        void onPanAnimationStart(AnimatorWrapper animatorWrapper);

        void onStateChanged(@NonNull View view, int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
        public static final int ANIMATING = 4;
        public static final int CLOSED = 3;
        public static final int COLLAPSE = 2;
        public static final int EXPAND = 1;
        public static final int INIT = 0;
    }

    public GestureHandler(@NonNull Callback callback, @NonNull IGestureAnimation iGestureAnimation, boolean z, boolean z2, boolean z3) {
        this.mCallback = callback;
        this.mIsBlockClose = z;
        this.mGestureAnimation = iGestureAnimation;
        this.mIsAxisX = z2;
        this.mIsNegative = z3;
        iGestureAnimation.updateAxis(z2);
    }

    public void updateDirection(boolean z, boolean z2) {
        this.mIsAxisX = z;
        this.mIsNegative = z2;
        this.mGestureAnimation.updateAxis(z);
    }

    public void update(int i, int i2) {
        this.mState = 0;
        this.mInitSize = i;
        this.mMaxSize = i2;
        int i3 = this.mIsNegative ? -1 : 1;
        this.mGestureAnimation.updateLimitSize(i * i3, i3 * i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    @Override // com.taobao.android.abilitykit.ability.pop.render.util.IGestureHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent, View view) {
        float rawY;
        float f;
        float fMin;
        if (!this.mInterceptPan) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.mIsAxisX) {
            rawY = motionEvent.getRawX();
            f = this.mDownTouchX;
        } else {
            rawY = motionEvent.getRawY();
            f = this.mDownTouchY;
        }
        float f2 = rawY - f;
        if (actionMasked == 1) {
            this.mInterceptPan = false;
            handlePan(view, f2);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.mVelocityTracker = null;
            }
        } else if (actionMasked == 2) {
            setVelocityTrackerOnMove(motionEvent);
            if (this.mIsNegative) {
                fMin = Math.max(-this.mMaxSize, Math.min(0.0f, f2 + this.mDownTransPos));
            } else {
                fMin = Math.min(this.mMaxSize, Math.max(0.0f, f2 + this.mDownTransPos));
            }
            float f3 = this.touchedViewDownX;
            if (f3 != Float.MIN_VALUE) {
                float f4 = this.touchedViewDownY;
                if (f4 != Float.MIN_VALUE) {
                    this.mCallback.onFrameChange(f3, f4, view.getWidth(), view.getHeight(), false, "onPositionChanged");
                    this.touchedViewDownX = Float.MIN_VALUE;
                    this.touchedViewDownY = Float.MIN_VALUE;
                }
            }
            if (this.mIsAxisX) {
                view.setTranslationX(fMin);
            } else {
                view.setTranslationY(fMin);
            }
            this.mCallback.onFrameChange(view.getX(), view.getY(), view.getWidth(), view.getHeight(), false, "onPositionChanged");
        } else if (actionMasked == 3) {
        }
        return true;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.util.IGestureHandler
    public boolean onInterceptTouchEvent(MotionEvent motionEvent, @Nullable View view) {
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (actionMasked == 0) {
            this.startPoint = this.mIsAxisX ? motionEvent.getX() : motionEvent.getY();
            this.mDownTouchX = rawX;
            this.mDownTouchY = rawY;
            this.touchedViewDownY = view.getY();
            this.touchedViewDownX = view.getX();
            this.mDownTransPos = this.mIsAxisX ? view.getTranslationX() : view.getTranslationY();
            this.mInterceptPan = false;
            return false;
        }
        float f = rawX - this.mDownTouchX;
        float f2 = rawY - this.mDownTouchY;
        float f3 = this.mIsAxisX ? f : f2;
        if (needSkip(view, f3)) {
            return false;
        }
        if (Math.abs(f3) >= ViewConfiguration.get(view.getContext().getApplicationContext()).getScaledTouchSlop() * ((this.mMaxSize - this.mInitSize <= 0 || this.mState == 1) ? 5.0f : 0.5f)) {
            if (!((Math.abs(f2) <= Math.abs(f)) ^ this.mIsAxisX)) {
                this.mDownTouchX = rawX;
                this.mDownTouchY = rawY;
                this.mInterceptPan = true;
                return true;
            }
        }
        return false;
    }

    private boolean needSkip(@Nullable View view, float f) {
        if (view == null || this.mCallback.onInterceptScroll(this.mIsAxisX, this.startPoint, (int) f, view) || this.mGestureAnimation.isAnimating()) {
            return true;
        }
        if (this.mState == 1) {
            if (this.mIsNegative ^ (f < 0.0f)) {
                return true;
            }
        }
        return false;
    }

    private void setVelocityTrackerOnMove(MotionEvent motionEvent) {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
    }

    private float computeVelocity() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000);
        return this.mIsAxisX ? this.mVelocityTracker.getXVelocity() : this.mVelocityTracker.getYVelocity();
    }

    private final void handlePan(@NonNull View view, float f) {
        float fComputeVelocity = computeVelocity();
        if ((this.mIsNegative ^ (f > 0.0f)) && (fComputeVelocity >= this.mCloseTriggerVelocity || Math.abs(f) >= this.mMaxSize * 0.1f)) {
            if (!this.mIsBlockClose) {
                updateState(3, view, fComputeVelocity);
                return;
            }
            this.mCloseBlocked = true;
        }
        if (this.mIsNegative ^ (f < 0.0f)) {
            updateState(1, view, fComputeVelocity);
        } else if (1 == this.mState) {
            updateState(1, view, fComputeVelocity);
        } else {
            updateState(2, view, fComputeVelocity);
        }
    }

    private void updateState(final int i, @NonNull final View view, float f) {
        IGestureAnimation.ICallback iCallback = new IGestureAnimation.ICallback() { // from class: com.taobao.android.abilitykit.ability.pop.render.util.GestureHandler.1
            @Override // com.taobao.android.abilitykit.ability.pop.render.util.IGestureAnimation.ICallback
            public void onAnimationStart(AnimatorWrapper animatorWrapper) {
                GestureHandler.this.mCallback.onPanAnimationStart(animatorWrapper);
            }

            @Override // com.taobao.android.abilitykit.ability.pop.render.util.IGestureAnimation.ICallback
            public void onAnimationEnd() {
                GestureHandler.this.mCallback.onPanAnimationEnd();
                GestureHandler.this.mCallback.onStateChanged(view, i);
                if (GestureHandler.this.mCloseBlocked) {
                    GestureHandler.this.mCallback.onCloseBlocked(view);
                    GestureHandler.this.mCloseBlocked = false;
                }
                GestureHandler.this.mState = i;
            }

            @Override // com.taobao.android.abilitykit.ability.pop.render.util.IGestureAnimation.ICallback
            public void onPositionChange(float f2, float f3, boolean z, String str) {
                GestureHandler.this.mCallback.onFrameChange(f2, f3, view.getWidth(), view.getHeight(), z, str);
            }
        };
        if (i == 1) {
            this.mGestureAnimation.expand(view, f, iCallback);
        } else if (i == 2) {
            this.mGestureAnimation.collapse(view, f, iCallback);
        } else if (i == 3) {
            this.mGestureAnimation.close(view, f, iCallback);
        }
        this.mState = 4;
    }
}
