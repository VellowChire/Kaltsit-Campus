package com.taobao.android.dinamicx.widget.recycler.nested;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DXRecyclerEmptyLayout;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.dinamicx.widget.DXTemplateWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.recycler.RecyclerAdapter;
import com.taobao.android.dinamicx.widget.recycler.view.DXRecyclerView;
import com.taobao.android.dinamicx.widget.utils.DXUtils;

/* JADX INFO: loaded from: classes6.dex */
public class DXNestedScrollerView extends FrameLayout implements NestedScrollingParent2, IDXNestedScrollingWrapper {
    private int childIndex;
    private int childScrollState;
    private float downY;
    private boolean fixVerticalScrollConflict;
    private boolean isChildReachTop;
    public boolean isDraggingToRefresh;
    private int mAction;
    private int mAxes;
    private RecyclerView mChildList;
    private int mListHeadY;
    private OnScrollListener mOnScrollListener;
    private RecyclerView mRootList;
    private int stickyHeight;
    private SparseIntArray tabHeightMap;

    public interface OnScrollListener {
        void onScrollStateChanged(ViewGroup viewGroup, ViewGroup viewGroup2, int i);
    }

    private void handlerExposure() {
    }

    public DXNestedScrollerView(@NonNull Context context) {
        super(context);
        this.fixVerticalScrollConflict = true;
        this.mListHeadY = 0;
        this.isDraggingToRefresh = false;
        this.childIndex = -1;
        this.mAction = -1;
        this.tabHeightMap = new SparseIntArray();
        this.stickyHeight = 0;
        this.childScrollState = 0;
        this.isChildReachTop = true;
    }

    public DXNestedScrollerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.fixVerticalScrollConflict = true;
        this.mListHeadY = 0;
        this.isDraggingToRefresh = false;
        this.childIndex = -1;
        this.mAction = -1;
        this.tabHeightMap = new SparseIntArray();
        this.stickyHeight = 0;
        this.childScrollState = 0;
        this.isChildReachTop = true;
    }

    public DXNestedScrollerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.fixVerticalScrollConflict = true;
        this.mListHeadY = 0;
        this.isDraggingToRefresh = false;
        this.childIndex = -1;
        this.mAction = -1;
        this.tabHeightMap = new SparseIntArray();
        this.stickyHeight = 0;
        this.childScrollState = 0;
        this.isChildReachTop = true;
    }

    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.mOnScrollListener = onScrollListener;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(@Nullable View view, @NonNull View view2, int i, int i2) {
        return (i != 2 || this.mRootList == null || this.mChildList == null) ? false : true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i, int i2) {
        this.mAxes = i;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(@NonNull View view, int i) {
        this.mAxes = 0;
        if (i == 0) {
            handlerScrolled();
        }
        if (1 == i) {
            handlerScrolled();
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(@NonNull View view, int i, int i2, int i3, int i4, int i5) {
        if (i2 != 0 || i4 == 0) {
            return;
        }
        ViewCompat.stopNestedScroll(view, 1);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(@NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
        int viewTop;
        try {
            RecyclerView recyclerView = this.mChildList;
            if (recyclerView == null || (viewTop = getViewTop(this.mRootList, recyclerView)) == Integer.MAX_VALUE || view != this.mRootList) {
                return;
            }
            onParentScrolling(viewTop, i2, iArr);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    private int getViewTop(View view, View view2) {
        if (view2 == null) {
            return Integer.MAX_VALUE;
        }
        if (view2.getParent() == view) {
            return view2.getTop();
        }
        if (view2.getParent() instanceof View) {
            return getViewTop(view, (View) view2.getParent());
        }
        return getViewTop(view, null);
    }

    public void setFixVerticalScrollConflict(boolean z) {
        this.fixVerticalScrollConflict = z;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.fixVerticalScrollConflict) {
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.downY = y;
            } else if (action == 2) {
                requestDisallowInterceptTouchEvent(this.mRootList.canScrollVertically(((int) (y - this.downY)) * (-1)));
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    private void onParentScrolling(int i, int i2, int[] iArr) {
        RecyclerView recyclerView;
        int i3 = this.stickyHeight;
        if (i != i3) {
            if (i < i3) {
                iArr[1] = i2;
                this.mRootList.scrollBy(0, i - i3);
                this.isChildReachTop = false;
                return;
            }
            if (i2 > 0) {
                int i4 = i - i3;
                if (i4 < i2) {
                    if (DXConfigCenter.fixStickyNestedScroll()) {
                        scrollBy(this.mRootList, i4);
                        scrollBy(this.mChildList, i2 - i4);
                        iArr[1] = i2;
                    } else {
                        iArr[1] = i2 - i4;
                    }
                }
            } else if (i2 < 0 && !isReachTop(this.mChildList)) {
                if (!DXConfigCenter.fixNestedscorllviewScroll()) {
                    this.mRootList.scrollBy(0, i - this.stickyHeight);
                }
                scrollBy(this.mChildList, i2);
                iArr[1] = i2;
            }
            this.isChildReachTop = true;
            return;
        }
        if (i2 > 0 && (recyclerView = this.mChildList) != null) {
            if (recyclerView.canScrollVertically(i2)) {
                scrollBy(this.mChildList, i2);
            } else {
                RecyclerView recyclerView2 = this.mRootList;
                if (recyclerView2 != null) {
                    recyclerView2.stopScroll();
                }
                this.mChildList.stopScroll();
            }
            iArr[1] = i2;
            return;
        }
        if (i2 < 0) {
            RecyclerView recyclerView3 = this.mChildList;
            if (recyclerView3 != null && !isReachTop(recyclerView3)) {
                iArr[1] = i2;
                scrollBy(this.mChildList, i2);
                return;
            }
            this.isChildReachTop = true;
            RecyclerView recyclerView4 = this.mChildList;
            if (recyclerView4 != null) {
                ViewCompat.stopNestedScroll(recyclerView4, 1);
            }
            ViewCompat.stopNestedScroll(this.mRootList, 1);
            onChildScrollStateChange(0);
            return;
        }
        RecyclerView recyclerView5 = this.mChildList;
        if (recyclerView5 != null) {
            ViewCompat.stopNestedScroll(recyclerView5, 1);
        }
        ViewCompat.stopNestedScroll(this.mRootList, 1);
    }

    public boolean isChildReachTop() {
        return this.isChildReachTop;
    }

    public void setChildReachTop(boolean z) {
        this.isChildReachTop = z;
    }

    private boolean isReachTop(RecyclerView recyclerView) {
        View nativeView;
        if (recyclerView == null) {
            return false;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (!(layoutManager instanceof StaggeredGridLayoutManager) || !(adapter instanceof RecyclerAdapter)) {
            return false;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        int[] iArr = new int[staggeredGridLayoutManager.getSpanCount()];
        staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
        int i = iArr[0];
        int i2 = 0;
        while (i2 < layoutManager.getChildCount()) {
            View viewFindViewByPosition = layoutManager.findViewByPosition(i2);
            DXWidgetNode item = ((RecyclerAdapter) adapter).getItem(i2);
            if (viewFindViewByPosition != null && !(item instanceof DXRecyclerEmptyLayout)) {
                boolean z = i <= i2 && viewFindViewByPosition.getTop() == 0;
                if (!DXConfigCenter.isFixTmallMultiTabSticky() || i2 != 0 || !(item instanceof DXTemplateWidgetNode) || !((DXTemplateWidgetNode) item).isSticky() || (nativeView = item.getDXRuntimeContext().getNativeView()) == null) {
                    return z;
                }
                ViewGroup.LayoutParams layoutParams = nativeView.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    return z;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredHeight = marginLayoutParams.topMargin + nativeView.getMeasuredHeight() + marginLayoutParams.bottomMargin;
                if (layoutManager.findViewByPosition(i2 + 1) != null) {
                    return i <= i2 && viewFindViewByPosition.getTop() == measuredHeight;
                }
                return z;
            }
            i2++;
        }
        return iArr[0] == 0;
    }

    private void scrollBy(ViewGroup viewGroup, int i) {
        if (viewGroup == this.mChildList) {
            this.isChildReachTop = false;
        }
        viewGroup.scrollBy(0, i);
        handlerScrolling(viewGroup);
        handlerExposure();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(@NonNull View view, float f, float f2) {
        return super.onNestedPreFling(view, f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(@NonNull View view, float f, float f2, boolean z) {
        return super.onNestedFling(view, f, f2, z);
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.mAxes;
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.nested.IDXNestedScrollingWrapper
    public void setRoot(ViewGroup viewGroup) {
        RecyclerView recyclerView = (RecyclerView) viewGroup;
        this.mRootList = recyclerView;
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.taobao.android.dinamicx.widget.recycler.nested.DXNestedScrollerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView2, int i) {
                super.onScrollStateChanged(recyclerView2, i);
                DXNestedScrollerView.this.handlerRootScroll(i);
            }
        });
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.nested.IDXNestedScrollingWrapper
    public void setCurrentChild(ViewGroup viewGroup) {
        if (viewGroup != null) {
            this.mChildList = (RecyclerView) viewGroup;
        }
    }

    public void clearChildList() {
        this.mChildList = null;
    }

    private void handlerScrolling(ViewGroup viewGroup) {
        int i = this.mAction;
        if (i == 2) {
            OnScrollListener onScrollListener = this.mOnScrollListener;
            if (onScrollListener != null) {
                onScrollListener.onScrollStateChanged(this.mRootList, this.mChildList, 1);
            }
            if (viewGroup == null || viewGroup != this.mChildList) {
                return;
            }
            onChildScrollStateChange(1);
            return;
        }
        if (i == 1) {
            OnScrollListener onScrollListener2 = this.mOnScrollListener;
            if (onScrollListener2 != null) {
                onScrollListener2.onScrollStateChanged(this.mRootList, this.mChildList, 2);
            }
            if (viewGroup == null || viewGroup != this.mChildList) {
                return;
            }
            onChildScrollStateChange(2);
        }
    }

    private void handlerScrolled() {
        OnScrollListener onScrollListener = this.mOnScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(this.mRootList, this.mChildList, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerRootScroll(int i) {
        OnScrollListener onScrollListener = this.mOnScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(this.mRootList, this.mChildList, i);
        }
    }

    public void stopAllScroll() {
        RecyclerView recyclerView = this.mChildList;
        if (recyclerView != null) {
            recyclerView.stopScroll();
        }
        RecyclerView recyclerView2 = this.mRootList;
        if (recyclerView2 != null) {
            recyclerView2.stopScroll();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.isDraggingToRefresh) {
            return;
        }
        handlerExposure();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.mAction = motionEvent.getAction();
        return super.dispatchTouchEvent(motionEvent);
    }

    public RecyclerView getmRootList() {
        return this.mRootList;
    }

    public RecyclerView getmChildList() {
        return this.mChildList;
    }

    public int getChildIndex() {
        return this.childIndex;
    }

    public void setChildIndex(int i) {
        this.childIndex = i;
    }

    public void setStickyHeight(int i) {
        setStickyHeight(i, false);
    }

    public void setStickyHeight(int i, boolean z) {
        if (this.stickyHeight <= 0 || z) {
            this.stickyHeight = i;
        }
    }

    public void resetStickyHeight() {
        this.stickyHeight = 0;
    }

    public int getStickyHeight() {
        return this.stickyHeight;
    }

    public void dispatchChildScrollStateChange(int i) {
        int viewTop;
        if (isOpenChildScrollStateChange() && (viewTop = getViewTop(this.mRootList, this.mChildList)) != Integer.MAX_VALUE) {
            if (viewTop < this.stickyHeight) {
                onChildScrollStateChange(0);
            } else {
                onChildScrollStateChange(i);
            }
        }
    }

    private void onChildScrollStateChange(int i) {
        if (isOpenChildScrollStateChange() && this.childScrollState != i) {
            this.childScrollState = i;
            RecyclerView recyclerView = this.mChildList;
            if (recyclerView instanceof DXRecyclerView) {
                ((DXRecyclerView) recyclerView).onScrollStateChangedExtra(i);
            }
        }
    }

    private boolean isOpenChildScrollStateChange() {
        DXRuntimeContext dXRuntimeContext;
        if (DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            return true;
        }
        RecyclerView recyclerView = this.mChildList;
        if (!(recyclerView instanceof DXRecyclerView)) {
            return false;
        }
        DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView((DXRecyclerView) recyclerView);
        if ((nodeFromTagWidgetNodeOnView instanceof DXRecyclerLayout) && (dXRuntimeContext = ((DXRecyclerLayout) nodeFromTagWidgetNodeOnView).getDXRuntimeContext()) != null) {
            return DXConfigCenter.isOpenFixNestedScrollState(dXRuntimeContext.getBizType());
        }
        return false;
    }
}
