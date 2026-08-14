package com.taobao.android.dinamicx.widget.recycler.stacklayoutmanager;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public class StackLayoutManager extends RecyclerView.LayoutManager {
    private final boolean isInfinite;
    private final boolean isPageMode;
    private ItemChangedListener itemChangedListener;
    private int itemPosition;
    private final StackDefaultAnimator mAnimation;
    private boolean mFixScrolling;
    private ScrollOrientation mFlingOrientation;
    private final StackDefaultLayout mLayout;
    private int mScrollOffset;
    private final ScrollOrientation mScrollOrientation;
    private final int mVisibleCount;

    public interface ItemChangedListener {
        void onItemChanged(int i);
    }

    public enum ScrollOrientation {
        RIGHT,
        LEFT,
        BOTTOM,
        TOP,
        NONE
    }

    public StackLayoutManager(StackLayoutConfig stackLayoutConfig) {
        this(stackLayoutConfig.orientation, stackLayoutConfig.visibleCount, stackLayoutConfig.space, stackLayoutConfig.isPageMode, stackLayoutConfig.isInfinite, stackLayoutConfig.mMinScale, stackLayoutConfig.mMinAlpha);
    }

    public StackLayoutManager(ScrollOrientation scrollOrientation, int i, float f, boolean z, boolean z2, float f2, float f3) {
        this.mFixScrolling = false;
        this.itemPosition = -1;
        this.mScrollOrientation = scrollOrientation;
        this.mVisibleCount = i;
        this.isInfinite = z2 && (scrollOrientation == ScrollOrientation.LEFT || scrollOrientation == ScrollOrientation.TOP);
        this.isPageMode = z;
        this.mLayout = new StackDefaultLayout(scrollOrientation, i, f);
        this.mAnimation = new StackDefaultAnimator(scrollOrientation, i, f2, f3);
        int i2 = C199633.f71245x6d7960cb[scrollOrientation.ordinal()];
        if (i2 == 1 || i2 == 2) {
            this.mScrollOffset = 0;
        } else {
            this.mScrollOffset = Integer.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.dinamicx.widget.recycler.stacklayoutmanager.StackLayoutManager$3 */
    public static /* synthetic */ class C199633 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$android$dinamicx$widget$recycler$stacklayoutmanager$StackLayoutManager$ScrollOrientation */
        static final /* synthetic */ int[] f71245x6d7960cb;

        static {
            int[] iArr = new int[ScrollOrientation.values().length];
            f71245x6d7960cb = iArr;
            try {
                iArr[ScrollOrientation.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71245x6d7960cb[ScrollOrientation.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71245x6d7960cb[ScrollOrientation.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71245x6d7960cb[ScrollOrientation.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void setItemChangedListener(ItemChangedListener itemChangedListener) {
        this.itemChangedListener = itemChangedListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        StackDefaultLayout stackDefaultLayout = this.mLayout;
        if (stackDefaultLayout == null) {
            return;
        }
        stackDefaultLayout.requestLayout();
        removeAndRecycleAllViews(recycler);
        if (getItemCount() > 0) {
            this.mScrollOffset = getValidOffset(this.mScrollOffset);
            if (this.isInfinite) {
                loadItemViewInfinite(recycler);
            } else {
                loadItemView(recycler);
            }
        }
        updatePositionRecordAndNotify(getItemCount() > 0 ? getFirstVisibleItemPosition() % getItemCount() : getFirstVisibleItemPosition());
    }

    private void loadItemView(RecyclerView.Recycler recycler) {
        int firstVisibleItemPosition = getFirstVisibleItemPosition();
        int iMin = Math.min(getLastVisibleItemPosition(), getItemCount() - 1);
        float firstVisibleItemMovePercent = getFirstVisibleItemMovePercent();
        for (int i = iMin; i >= firstVisibleItemPosition; i--) {
            View viewForPosition = recycler.getViewForPosition(i);
            if (viewForPosition != null) {
                addView(viewForPosition);
                measureChild(viewForPosition, 0, 0);
                int i2 = i - firstVisibleItemPosition;
                this.mLayout.doLayout(this, this.mScrollOffset, firstVisibleItemMovePercent, viewForPosition, i2, this.mAnimation);
                this.mAnimation.doAnimation(firstVisibleItemMovePercent, viewForPosition, i2);
            }
        }
        int i3 = firstVisibleItemPosition - 1;
        if (i3 >= 0) {
            resetAndRecyclerView(recycler, recycler.getViewForPosition(i3));
        }
        int i4 = iMin + 1;
        if (i4 < getItemCount()) {
            resetAndRecyclerView(recycler, recycler.getViewForPosition(i4));
        }
    }

    private void resetAndRecyclerView(RecyclerView.Recycler recycler, View view) {
        if (view != null) {
            resetViewAnimateProperty(view);
            removeAndRecycleView(view, recycler);
        }
    }

    private void loadItemViewInfinite(RecyclerView.Recycler recycler) {
        int firstVisibleItemPosition = getFirstVisibleItemPosition();
        int lastVisibleItemPosition = getLastVisibleItemPosition();
        float firstVisibleItemMovePercent = getFirstVisibleItemMovePercent();
        for (int i = lastVisibleItemPosition; i >= firstVisibleItemPosition; i--) {
            View viewForPosition = recycler.getViewForPosition(i % getItemCount());
            if (viewForPosition != null) {
                addView(viewForPosition);
                measureChild(viewForPosition, 0, 0);
                int i2 = i - firstVisibleItemPosition;
                this.mLayout.doLayout(this, this.mScrollOffset, firstVisibleItemMovePercent, viewForPosition, i2, this.mAnimation);
                this.mAnimation.doAnimation(firstVisibleItemMovePercent, viewForPosition, i2);
            }
        }
        int i3 = firstVisibleItemPosition - 1;
        if (i3 >= 0) {
            resetAndRecyclerView(recycler, recycler.getViewForPosition(i3 % getItemCount()));
        }
        int i4 = lastVisibleItemPosition + 1;
        if (i4 < getItemCount()) {
            resetAndRecyclerView(recycler, recycler.getViewForPosition(i4 % getItemCount()));
        }
    }

    private void resetViewAnimateProperty(View view) {
        view.setRotationY(0.0f);
        view.setRotationX(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getFirstVisibleItemPosition() {
        double dFloor;
        double itemCount;
        double dCeil;
        if (getWidth() == 0 || getHeight() == 0) {
            return 0;
        }
        int i = C199633.f71245x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i == 1) {
            dFloor = Math.floor((((double) this.mScrollOffset) * 1.0d) / ((double) getWidth()));
        } else if (i != 2) {
            if (i == 3) {
                itemCount = getItemCount() - 1;
                dCeil = Math.ceil((((double) this.mScrollOffset) * 1.0d) / ((double) getWidth()));
            } else {
                itemCount = getItemCount() - 1;
                dCeil = Math.ceil((((double) this.mScrollOffset) * 1.0d) / ((double) getHeight()));
            }
            dFloor = itemCount - dCeil;
        } else {
            dFloor = Math.floor((((double) this.mScrollOffset) * 1.0d) / ((double) getHeight()));
        }
        return (int) dFloor;
    }

    private int getLastVisibleItemPosition() {
        int firstVisibleItemPosition = getFirstVisibleItemPosition();
        if (this.isInfinite) {
            return firstVisibleItemPosition + this.mVisibleCount;
        }
        return Math.min(firstVisibleItemPosition + this.mVisibleCount, getItemCount() - 1);
    }

    public float getFirstVisibleItemMovePercent() {
        float width;
        int width2;
        if (getWidth() == 0 || getHeight() == 0) {
            return 0.0f;
        }
        int i = C199633.f71245x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i == 1) {
            width = (this.mScrollOffset % getWidth()) * 1.0f;
            width2 = getWidth();
        } else {
            if (i != 2) {
                if (i == 3) {
                    float width3 = 1.0f - (((this.mScrollOffset % getWidth()) * 1.0f) / getWidth());
                    if (width3 == 1.0f) {
                        return 0.0f;
                    }
                    return width3;
                }
                float height = 1.0f - (((this.mScrollOffset % getHeight()) * 1.0f) / getHeight());
                if (height == 1.0f) {
                    return 0.0f;
                }
                return height;
            }
            width = (this.mScrollOffset % getHeight()) * 1.0f;
            width2 = getHeight();
        }
        return width / width2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePositionRecordAndNotify(int i) {
        ItemChangedListener itemChangedListener = this.itemChangedListener;
        if (itemChangedListener == null || !this.isPageMode || i == this.itemPosition) {
            return;
        }
        this.itemPosition = i;
        itemChangedListener.onItemChanged(i);
    }

    private int getValidOffset(int i) {
        int i2 = C199633.f71245x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i2 == 1 || i2 == 3) {
            return Math.max(Math.min(getWidth() * (getItemCount() - 1) * (this.isInfinite ? 500 : 1), i), 0);
        }
        return Math.max(Math.min(getHeight() * (getItemCount() - 1) * (this.isInfinite ? 500 : 1), i), 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return handleScrollBy(i, recycler);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return handleScrollBy(i, recycler);
    }

    private int handleScrollBy(int i, RecyclerView.Recycler recycler) {
        int i2 = this.mScrollOffset + i;
        int validOffset = getValidOffset(i2);
        this.mScrollOffset = validOffset;
        int i3 = (validOffset - i2) + i;
        if (i3 == 0) {
            return 0;
        }
        detachAndScrapAttachedViews(recycler);
        if (this.isInfinite) {
            loadItemViewInfinite(recycler);
        } else {
            loadItemView(recycler);
        }
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(final RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        recyclerView.setOnFlingListener(new RecyclerView.OnFlingListener() { // from class: com.taobao.android.dinamicx.widget.recycler.stacklayoutmanager.StackLayoutManager.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
            public boolean onFling(int i, int i2) {
                if (StackLayoutManager.this.isPageMode) {
                    int i3 = C199633.f71245x6d7960cb[StackLayoutManager.this.mScrollOrientation.ordinal()];
                    if (i3 == 1 || i3 == 3) {
                        if (i > 0) {
                            StackLayoutManager.this.mFlingOrientation = ScrollOrientation.LEFT;
                        } else if (i < 0) {
                            StackLayoutManager.this.mFlingOrientation = ScrollOrientation.RIGHT;
                        } else {
                            StackLayoutManager.this.mFlingOrientation = ScrollOrientation.NONE;
                        }
                        if (StackLayoutManager.this.mScrollOffset >= 1 && StackLayoutManager.this.mScrollOffset < StackLayoutManager.this.getWidth() * (StackLayoutManager.this.getItemCount() - 1)) {
                            StackLayoutManager.this.mFixScrolling = true;
                        }
                    } else {
                        if (i2 > 0) {
                            StackLayoutManager.this.mFlingOrientation = ScrollOrientation.TOP;
                        } else if (i2 < 0) {
                            StackLayoutManager.this.mFlingOrientation = ScrollOrientation.BOTTOM;
                        } else {
                            StackLayoutManager.this.mFlingOrientation = ScrollOrientation.NONE;
                        }
                        if (StackLayoutManager.this.mScrollOffset >= 1 && StackLayoutManager.this.mScrollOffset < StackLayoutManager.this.getHeight() * (StackLayoutManager.this.getItemCount() - 1)) {
                            StackLayoutManager.this.mFixScrolling = true;
                        }
                    }
                    StackLayoutManager.this.calculateAndScrollToTarget(recyclerView);
                }
                return StackLayoutManager.this.isPageMode;
            }
        });
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.taobao.android.dinamicx.widget.recycler.stacklayoutmanager.StackLayoutManager.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                super.onScrollStateChanged(recyclerView2, i);
                if (i != 0) {
                    if (i == 1) {
                        StackLayoutManager.this.mFixScrolling = false;
                        return;
                    }
                    return;
                }
                StackLayoutManager stackLayoutManager = StackLayoutManager.this;
                stackLayoutManager.updatePositionRecordAndNotify(stackLayoutManager.getItemCount() > 0 ? StackLayoutManager.this.getFirstVisibleItemPosition() % StackLayoutManager.this.getItemCount() : StackLayoutManager.this.getFirstVisibleItemPosition());
                if (!StackLayoutManager.this.mFixScrolling) {
                    StackLayoutManager.this.mFixScrolling = true;
                    StackLayoutManager.this.calculateAndScrollToTarget(recyclerView);
                } else {
                    StackLayoutManager.this.mFixScrolling = false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculateAndScrollToTarget(RecyclerView recyclerView) {
        if (!this.isPageMode || getFirstVisibleItemMovePercent() == 0.0f) {
            return;
        }
        this.mFixScrolling = true;
        scrollToCenter(calculateCenterPosition(getFirstVisibleItemPosition()), recyclerView, Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int calculateCenterPosition(int i) {
        ScrollOrientation scrollOrientation = this.mFlingOrientation;
        int i2 = C199633.f71245x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i2 == 1) {
            if (scrollOrientation == ScrollOrientation.LEFT) {
                return i + 1;
            }
            if (scrollOrientation == ScrollOrientation.RIGHT) {
                return i;
            }
        } else {
            if (i2 == 2) {
                if (scrollOrientation != ScrollOrientation.TOP) {
                    return i + 1;
                }
                if (scrollOrientation == ScrollOrientation.BOTTOM) {
                    return i;
                }
            } else if (i2 != 3) {
                if (i2 == 4) {
                }
                return ((double) getFirstVisibleItemMovePercent()) >= 0.5d ? i : i + 1;
            }
            if (scrollOrientation == ScrollOrientation.BOTTOM) {
                return i + 1;
            }
            if (scrollOrientation == ScrollOrientation.TOP) {
                return i;
            }
            if (((double) getFirstVisibleItemMovePercent()) >= 0.5d) {
            }
        }
        if (scrollOrientation == ScrollOrientation.RIGHT) {
            return i + 1;
        }
        if (scrollOrientation == ScrollOrientation.LEFT) {
            return i;
        }
        if (scrollOrientation != ScrollOrientation.TOP) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        ScrollOrientation scrollOrientation = this.mScrollOrientation;
        return scrollOrientation == ScrollOrientation.RIGHT || scrollOrientation == ScrollOrientation.LEFT;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        ScrollOrientation scrollOrientation = this.mScrollOrientation;
        return scrollOrientation == ScrollOrientation.BOTTOM || scrollOrientation == ScrollOrientation.TOP;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i) {
        if (i < 0 || i >= getItemCount()) {
            throw new ArrayIndexOutOfBoundsException("$position is out of bound [0..$itemCount-1]");
        }
        this.mFixScrolling = true;
        this.mScrollOffset = getPositionOffset(i);
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        super.smoothScrollToPosition(recyclerView, state, i);
        if (i < 0 || i >= getItemCount()) {
            throw new ArrayIndexOutOfBoundsException("$position is out of bound [0..$itemCount-1]");
        }
        this.mFixScrolling = true;
        scrollToCenter(i, recyclerView, Boolean.TRUE);
    }

    private void scrollToCenter(int i, RecyclerView recyclerView, Boolean bool) {
        int positionOffset = getPositionOffset(i);
        int i2 = C199633.f71245x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i2 == 1 || i2 == 3) {
            if (bool.booleanValue()) {
                recyclerView.smoothScrollBy(positionOffset - this.mScrollOffset, 0);
                return;
            } else {
                recyclerView.scrollBy(positionOffset - this.mScrollOffset, 0);
                return;
            }
        }
        if (bool.booleanValue()) {
            recyclerView.smoothScrollBy(0, positionOffset - this.mScrollOffset);
        } else {
            recyclerView.scrollBy(0, positionOffset - this.mScrollOffset);
        }
    }

    private int getPositionOffset(int i) {
        int width;
        int itemCount;
        int width2;
        int i2 = C199633.f71245x6d7960cb[this.mScrollOrientation.ordinal()];
        if (i2 == 1) {
            width = getWidth();
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    itemCount = (getItemCount() - 1) - i;
                    width2 = getWidth();
                } else {
                    itemCount = (getItemCount() - 1) - i;
                    width2 = getHeight();
                }
                return itemCount * width2;
            }
            width = getHeight();
        }
        return i * width;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void requestLayout() {
        super.requestLayout();
        StackDefaultLayout stackDefaultLayout = this.mLayout;
        if (stackDefaultLayout != null) {
            stackDefaultLayout.requestLayout();
        }
    }
}
