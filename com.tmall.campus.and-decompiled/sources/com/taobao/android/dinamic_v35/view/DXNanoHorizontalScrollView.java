package com.taobao.android.dinamic_v35.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DXNanoHorizontalScrollView extends HorizontalScrollView {
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SCROLLING = 1;
    private static final long SCROLL_THRESHOLD_TIME = 500;
    private final ArrayList<Integer> childViewLeftInfos;
    private boolean[] childVisibilityStates;
    protected LinearLayout container;
    private int contentOffset;
    protected int currentPage;
    private int currentScrollerState;
    private int downX;
    private boolean enableSmoothScroll;
    private Handler handler;
    private boolean isContainerInit;
    private boolean needScrollAfterLayout;
    private OnLayoutListener onLayoutListener;
    private OnPageChangeListener onPageChangeListener;
    private OnScrollChangeListener onScrollChangeListener;
    private OnScrollStateChangeListener onStateChangeListener;
    private OnVisibilityChangeListener onVisibilityChangeListener;
    protected boolean openPageSlider;
    private final Runnable scrollStoppedRunnable;
    private int subChildCount;
    private VelocityTracker velocityTracker;

    public interface OnLayoutListener {
        void onLayout(View view, int i, int i2, int i3, int i4);
    }

    public interface OnPageChangeListener {
        void onPageSelected(int i);
    }

    public interface OnScrollChangeListener {
        void onScrollChange(int i, int i2, int i3, int i4);
    }

    public interface OnScrollStateChangeListener {
        void onStateChanged(int i);
    }

    public interface OnVisibilityChangeListener {
        void onInvisible(View view, int i);

        void onVisible(View view, int i);
    }

    public boolean[] getChildVisibilityStates() {
        return this.childVisibilityStates;
    }

    public DXNanoHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.currentPage = 0;
        this.downX = 0;
        this.subChildCount = 0;
        this.childViewLeftInfos = new ArrayList<>();
        this.currentScrollerState = 0;
        this.handler = null;
        this.scrollStoppedRunnable = new Runnable() { // from class: com.taobao.android.dinamic_v35.view.DXNanoHorizontalScrollView.1
            @Override // java.lang.Runnable
            public void run() {
                DXNanoHorizontalScrollView.this.setState(0);
            }
        };
        init(context);
    }

    public DXNanoHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.currentPage = 0;
        this.downX = 0;
        this.subChildCount = 0;
        this.childViewLeftInfos = new ArrayList<>();
        this.currentScrollerState = 0;
        this.handler = null;
        this.scrollStoppedRunnable = new Runnable() { // from class: com.taobao.android.dinamic_v35.view.DXNanoHorizontalScrollView.1
            @Override // java.lang.Runnable
            public void run() {
                DXNanoHorizontalScrollView.this.setState(0);
            }
        };
        init(context);
    }

    public DXNanoHorizontalScrollView(Context context) {
        super(context);
        this.currentPage = 0;
        this.downX = 0;
        this.subChildCount = 0;
        this.childViewLeftInfos = new ArrayList<>();
        this.currentScrollerState = 0;
        this.handler = null;
        this.scrollStoppedRunnable = new Runnable() { // from class: com.taobao.android.dinamic_v35.view.DXNanoHorizontalScrollView.1
            @Override // java.lang.Runnable
            public void run() {
                DXNanoHorizontalScrollView.this.setState(0);
            }
        };
        init(context);
    }

    private void init(Context context) {
        setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.container = linearLayout;
        super.addView(linearLayout);
        this.isContainerInit = true;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.isContainerInit) {
            this.container.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        if (this.isContainerInit) {
            this.container.addView(view);
        } else {
            super.addView(view);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        if (this.isContainerInit) {
            this.container.addView(view, i);
        } else {
            super.addView(view, i);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (this.isContainerInit) {
            this.container.addView(view, layoutParams);
        } else {
            super.addView(view, layoutParams);
        }
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        LinearLayout linearLayout = this.container;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        LinearLayout linearLayout = this.container;
        if (linearLayout != null) {
            linearLayout.removeView(view);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        LinearLayout linearLayout = this.container;
        if (linearLayout != null) {
            linearLayout.removeViewAt(i);
        }
    }

    public int getContainerWidth() {
        LinearLayout linearLayout = this.container;
        if (linearLayout != null) {
            return linearLayout.getMeasuredWidth();
        }
        return 0;
    }

    public int getContainerHeight() {
        LinearLayout linearLayout = this.container;
        if (linearLayout != null) {
            return linearLayout.getMeasuredHeight();
        }
        return 0;
    }

    public View getRealChildAt(int i) {
        LinearLayout linearLayout = this.container;
        if (linearLayout != null) {
            return linearLayout.getChildAt(i);
        }
        return null;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.onStateChangeListener != null) {
            if (this.currentScrollerState == 0) {
                setState(1);
            }
            this.handler.removeCallbacks(this.scrollStoppedRunnable);
            this.handler.postDelayed(this.scrollStoppedRunnable, 500L);
        }
        OnScrollChangeListener onScrollChangeListener = this.onScrollChangeListener;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.onScrollChange(i, i2, i3, i4);
        }
        checkVisibility();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        OnLayoutListener onLayoutListener = this.onLayoutListener;
        if (onLayoutListener != null) {
            onLayoutListener.onLayout(this, i, i2, i3, i4);
        }
        boolean[] zArr = this.childVisibilityStates;
        if (zArr == null || zArr.length != this.container.getChildCount()) {
            this.childVisibilityStates = new boolean[this.container.getChildCount()];
        }
        if (this.openPageSlider) {
            getChildInfo();
            if (this.needScrollAfterLayout) {
                scrollToPosition(this.currentPage);
                this.needScrollAfterLayout = false;
            }
        }
        if (this.needScrollAfterLayout) {
            this.needScrollAfterLayout = false;
            if (this.enableSmoothScroll) {
                scrollTo(this.contentOffset, 0);
            } else {
                smoothScrollTo(this.contentOffset, 0);
            }
        }
        checkVisibility();
    }

    public void getChildInfo() {
        LinearLayout linearLayout = this.container;
        if (linearLayout != null) {
            this.subChildCount = linearLayout.getChildCount();
            for (int i = 0; i < this.subChildCount; i++) {
                if (this.container.getChildAt(i).getMeasuredWidth() > 0) {
                    this.childViewLeftInfos.add(Integer.valueOf(this.container.getChildAt(i).getLeft()));
                }
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.openPageSlider) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.downX = (int) motionEvent.getX();
        } else if (action == 1 || action == 3) {
            this.velocityTracker.computeCurrentVelocity(1000);
            int xVelocity = (int) this.velocityTracker.getXVelocity();
            if (Math.abs(xVelocity) > 400) {
                if (xVelocity < 0) {
                    smoothScrollToNextPage();
                } else {
                    smoothScrollToPrePage();
                }
            } else if (Math.abs(motionEvent.getX() - this.downX) <= getWidth() / 3.0f) {
                smoothScrollToCurrent();
            } else if (motionEvent.getX() - this.downX > 0.0f) {
                smoothScrollToPrePage();
            } else {
                smoothScrollToNextPage();
            }
            this.velocityTracker.clear();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    private void smoothScrollToCurrent() {
        smoothScrollTo(this.childViewLeftInfos.get(this.currentPage).intValue() - 10, 0);
    }

    private void smoothScrollToNextPage() {
        int i = this.currentPage;
        if (i < this.subChildCount - 1) {
            int i2 = i + 1;
            this.currentPage = i2;
            smoothScrollTo(this.childViewLeftInfos.get(i2).intValue(), 0);
            OnPageChangeListener onPageChangeListener = this.onPageChangeListener;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(this.currentPage);
            }
        }
    }

    private void smoothScrollToPrePage() {
        int i = this.currentPage;
        if (i > 0) {
            int i2 = i - 1;
            this.currentPage = i2;
            smoothScrollTo(this.childViewLeftInfos.get(i2).intValue(), 0);
            OnPageChangeListener onPageChangeListener = this.onPageChangeListener;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(this.currentPage);
            }
        }
    }

    public void nextPage() {
        smoothScrollToNextPage();
    }

    public void prePage() {
        smoothScrollToPrePage();
    }

    public void smoothScrollToPosition(int i) {
        if (i < 0 || i >= this.subChildCount) {
            return;
        }
        smoothScrollTo(this.childViewLeftInfos.get(i).intValue(), 0);
        this.currentPage = i;
        OnPageChangeListener onPageChangeListener = this.onPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
    }

    public void scrollToPosition(int i) {
        if (i < 0 || i >= this.subChildCount) {
            return;
        }
        smoothScrollTo(this.childViewLeftInfos.get(i).intValue(), 0);
        this.currentPage = i;
        OnPageChangeListener onPageChangeListener = this.onPageChangeListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(i);
        }
    }

    public void setCurrentPage(int i) {
        this.currentPage = i;
        this.needScrollAfterLayout = true;
    }

    public OnPageChangeListener getOnPageChangeListener() {
        return this.onPageChangeListener;
    }

    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.onPageChangeListener = onPageChangeListener;
    }

    public void resetVisibilityStates() {
        boolean[] zArr = this.childVisibilityStates;
        if (zArr != null) {
            int length = zArr.length;
            boolean z = false;
            for (int i = 0; i < length; i++) {
                boolean[] zArr2 = this.childVisibilityStates;
                if (zArr2[i]) {
                    zArr2[i] = false;
                    z = true;
                }
            }
            if (z) {
                requestLayout();
            }
        }
    }

    public void setContentOffset(int i, boolean z) {
        this.contentOffset = i;
        this.enableSmoothScroll = z;
        this.needScrollAfterLayout = true;
    }

    public OnLayoutListener getOnLayoutListener() {
        return this.onLayoutListener;
    }

    public void setOnLayoutListener(OnLayoutListener onLayoutListener) {
        this.onLayoutListener = onLayoutListener;
    }

    private void checkVisibility() {
        if (this.onVisibilityChangeListener == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        for (int i = 0; i < this.container.getChildCount(); i++) {
            View childAt = this.container.getChildAt(i);
            boolean z = childAt.getLeft() - scrollX < width && childAt.getRight() - scrollX > 0;
            boolean[] zArr = this.childVisibilityStates;
            if (z != zArr[i]) {
                zArr[i] = z;
                if (z) {
                    this.onVisibilityChangeListener.onVisible(childAt, i);
                } else {
                    this.onVisibilityChangeListener.onInvisible(childAt, i);
                }
            }
        }
    }

    public OnScrollChangeListener getOnScrollChangeListener() {
        return this.onScrollChangeListener;
    }

    public void setOnScrollChangeListener(OnScrollChangeListener onScrollChangeListener) {
        this.onScrollChangeListener = onScrollChangeListener;
    }

    public void setOnStateChangeListener(OnScrollStateChangeListener onScrollStateChangeListener) {
        this.handler = new Handler(Looper.getMainLooper());
        this.onStateChangeListener = onScrollStateChangeListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i) {
        this.currentScrollerState = i;
        if (i == 0) {
            onScrollStopped();
        } else {
            if (i != 1) {
                return;
            }
            onScrollStarted();
        }
    }

    private void onScrollStarted() {
        OnScrollStateChangeListener onScrollStateChangeListener = this.onStateChangeListener;
        if (onScrollStateChangeListener != null) {
            onScrollStateChangeListener.onStateChanged(1);
        }
    }

    private void onScrollStopped() {
        OnScrollStateChangeListener onScrollStateChangeListener = this.onStateChangeListener;
        if (onScrollStateChangeListener != null) {
            onScrollStateChangeListener.onStateChanged(0);
        }
    }

    public void setOnVisibilityChangeListener(OnVisibilityChangeListener onVisibilityChangeListener) {
        this.onVisibilityChangeListener = onVisibilityChangeListener;
    }
}
