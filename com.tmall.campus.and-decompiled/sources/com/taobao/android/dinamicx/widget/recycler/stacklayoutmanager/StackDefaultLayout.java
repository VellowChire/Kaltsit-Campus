package com.taobao.android.dinamicx.widget.recycler.stacklayoutmanager;

import android.view.View;
import android.view.ViewGroup;
import com.taobao.android.dinamicx.widget.recycler.stacklayoutmanager.StackLayoutManager;

/* JADX INFO: loaded from: classes6.dex */
public class StackDefaultLayout {
    protected StackLayoutManager.ScrollOrientation mScrollOrientation;
    protected float mSpace;
    protected int mStackCount;
    private boolean mHasMeasureItemSize = false;
    private int mWidthSpace = 0;
    private int mHeightSpace = 0;
    private int mStartMargin = 0;
    private int mWidth = 0;
    private int mHeight = 0;
    private int mScrollOffset = 0;

    public StackDefaultLayout(StackLayoutManager.ScrollOrientation scrollOrientation, int i, float f) {
        this.mScrollOrientation = scrollOrientation;
        this.mStackCount = i;
        this.mSpace = f;
    }

    public void doLayout(StackLayoutManager stackLayoutManager, int i, float f, View view, int i2, StackDefaultAnimator stackDefaultAnimator) {
        int afterFirstVisibleItemLeft;
        int afterFirstVisibleItemTop;
        this.mWidth = stackLayoutManager.getWidth();
        this.mHeight = stackLayoutManager.getHeight();
        this.mScrollOffset = i;
        View childAt = ((ViewGroup) view).getChildAt(0);
        if (childAt != null) {
            childAt.setClickable(true);
            childAt.setFocusable(true);
        }
        int decoratedMeasuredWidth = childAt == null ? stackLayoutManager.getDecoratedMeasuredWidth(view) : childAt.getMeasuredWidth();
        int decoratedMeasuredHeight = childAt == null ? stackLayoutManager.getDecoratedMeasuredHeight(view) : childAt.getMeasuredHeight();
        if (!this.mHasMeasureItemSize) {
            this.mWidthSpace = this.mWidth - decoratedMeasuredWidth;
            this.mHeightSpace = this.mHeight - decoratedMeasuredHeight;
            this.mStartMargin = getStartMargin();
            this.mHasMeasureItemSize = true;
        }
        if (i2 == 0) {
            afterFirstVisibleItemLeft = getFirstVisibleItemLeft();
            afterFirstVisibleItemTop = getFirstVisibleItemTop();
        } else {
            afterFirstVisibleItemLeft = getAfterFirstVisibleItemLeft(i2, f);
            afterFirstVisibleItemTop = getAfterFirstVisibleItemTop(i2, f);
        }
        float fScale = stackDefaultAnimator.scale(f, i2);
        int i3 = C199601.f71244x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i3 == 1) {
            afterFirstVisibleItemLeft += (int) ((decoratedMeasuredWidth * (1.0f - fScale)) / 2.0f);
        } else if (i3 == 2) {
            afterFirstVisibleItemLeft -= (int) ((decoratedMeasuredWidth * (1.0f - fScale)) / 2.0f);
        } else if (i3 == 3) {
            afterFirstVisibleItemTop += (int) ((decoratedMeasuredWidth * (1.0f - fScale)) / 2.0f);
        } else if (i3 == 4) {
            afterFirstVisibleItemTop -= (int) ((decoratedMeasuredHeight * (1.0f - fScale)) / 2.0f);
        }
        int i4 = afterFirstVisibleItemTop;
        stackLayoutManager.layoutDecorated(view, afterFirstVisibleItemLeft, i4, afterFirstVisibleItemLeft + decoratedMeasuredWidth, i4 + decoratedMeasuredHeight);
    }

    /* JADX INFO: renamed from: com.taobao.android.dinamicx.widget.recycler.stacklayoutmanager.StackDefaultLayout$1 */
    public static /* synthetic */ class C199601 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$android$dinamicx$widget$recycler$stacklayoutmanager$StackLayoutManager$ScrollOrientation */
        static final /* synthetic */ int[] f71244x6d7960cb;

        static {
            int[] iArr = new int[StackLayoutManager.ScrollOrientation.values().length];
            f71244x6d7960cb = iArr;
            try {
                iArr[StackLayoutManager.ScrollOrientation.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71244x6d7960cb[StackLayoutManager.ScrollOrientation.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71244x6d7960cb[StackLayoutManager.ScrollOrientation.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71244x6d7960cb[StackLayoutManager.ScrollOrientation.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void requestLayout() {
        this.mHasMeasureItemSize = false;
    }

    private int getFirstVisibleItemLeft() {
        int i = C199601.f71244x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i == 1) {
            return this.mStartMargin - (this.mScrollOffset % this.mWidth);
        }
        if (i == 2) {
            int i2 = this.mScrollOffset;
            int i3 = this.mWidth;
            if (i2 % i3 == 0) {
                return this.mStartMargin;
            }
            return this.mStartMargin + (i3 - (i2 % i3));
        }
        return this.mWidthSpace / 2;
    }

    private int getFirstVisibleItemTop() {
        int i = C199601.f71244x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i == 3) {
            return this.mStartMargin - (this.mScrollOffset % this.mHeight);
        }
        if (i == 4) {
            int i2 = this.mScrollOffset;
            int i3 = this.mHeight;
            if (i2 % i3 == 0) {
                return this.mStartMargin;
            }
            return this.mStartMargin + (i3 - (i2 % i3));
        }
        return this.mHeightSpace / 2;
    }

    private int getAfterFirstVisibleItemLeft(int i, float f) {
        int i2 = C199601.f71244x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i2 == 1) {
            return (int) (this.mStartMargin + (this.mSpace * (i - f)));
        }
        if (i2 == 2) {
            return (int) (this.mStartMargin - (this.mSpace * (i - f)));
        }
        return this.mWidthSpace / 2;
    }

    private int getAfterFirstVisibleItemTop(int i, float f) {
        int i2 = C199601.f71244x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i2 == 3) {
            return (int) (this.mStartMargin + (this.mSpace * (i - f)));
        }
        if (i2 == 4) {
            return (int) (this.mStartMargin - (this.mSpace * (i - f)));
        }
        return this.mHeightSpace / 2;
    }

    private int getStartMargin() {
        float f;
        float f2;
        int iMax;
        float f3;
        float f4;
        float f5;
        int iMax2;
        int i = C199601.f71244x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i != 1) {
            if (i == 2) {
                f4 = this.mWidthSpace;
                f5 = this.mSpace;
                iMax2 = Math.max(0, this.mStackCount - 1);
            } else if (i == 3) {
                f = this.mHeightSpace;
                f2 = this.mSpace;
                iMax = Math.max(0, this.mStackCount - 1);
            } else {
                f4 = this.mHeightSpace;
                f5 = this.mSpace;
                iMax2 = Math.max(0, this.mStackCount - 1);
            }
            f3 = f4 + (f5 * iMax2);
            return (int) (f3 / 2.0f);
        }
        f = this.mWidthSpace;
        f2 = this.mSpace;
        iMax = Math.max(0, this.mStackCount - 1);
        f3 = f - (f2 * iMax);
        return (int) (f3 / 2.0f);
    }
}
