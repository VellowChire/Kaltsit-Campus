package com.taobao.android.dinamicx.widget.recycler;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.taobao.android.dinamic.C19660R;
import com.taobao.android.dinamicx.DXContainerBaseConfig;
import com.taobao.android.dinamicx.DXRecyclerEmptyLayout;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.view.CLipRadiusHandler;
import com.taobao.android.dinamicx.widget.recycler.nested.DXNestedScrollerView;
import com.taobao.android.dinamicx.widget.recycler.refresh.TBAbsRefreshHeader;
import com.taobao.android.dinamicx.widget.recycler.refresh.TBSwipeRefreshLayout;
import com.taobao.android.dinamicx.widget.recycler.view.DXRecyclerView;
import com.taobao.android.dinamicx.widget.refresh.header.DXAbsRefreshHeader;
import com.taobao.android.dinamicx.widget.refresh.header.DXLoadMoreHeader;
import com.taobao.android.dinamicx.widget.refresh.header.DXRefreshHeader;
import com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout;
import com.taobao.android.dinamicx.widget.refresh.layout.constant.DXRefreshState;
import com.taobao.android.dinamicx.widget.refresh.layout.listener.OnRefreshStateChangeListener;
import com.taobao.android.dinamicx.widget.refresh.layout.simple.DXSimpleBoundaryDecider;
import com.taobao.android.dinamicx.widget.refresh.utils.DXRefreshLayoutAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class WaterfallLayout implements IEleSectionHeightListener, TBSwipeRefreshLayout.OnChildScrollUpCallback {
    private String bizType;
    private int columnCount;
    private int columnGap;
    private int columnWidth;
    private boolean disableBounces;
    private boolean disableStickyRecycle;
    private DXContainerBaseConfig dxContainerBaseConfig;
    private DXNestedScrollerView dxNestedScrollerView;
    private boolean enableLeftGapWhenSingleColumn;
    private boolean enableLoadMore;
    private boolean enablePullLoadMore;
    private boolean enablePullRefresh;
    public boolean isReachBottomEdge;
    public boolean isReachTopEdge;
    private int leftGap;
    private String[] loadMoreTips;
    private OnRefreshStateChangeListener mDxOnRefreshStateChangeListener;
    private DXAbsRefreshHeader mDxRefreshHeader;
    private DXRefreshLayout mDxRefreshLayout;
    private RecyclerView.LayoutManager mLayoutManager;
    private RecyclerView mRecycler;

    @ColorInt
    private int mRefreshColor;
    private TBSwipeRefreshLayout mRefreshLayout;
    private int mRefreshSize;
    private WaterfallLayoutRelativeLayout mRoot;
    private SpaceItemDecoration mSpaceDecoration;
    private StickyItemDecoration mStickyDecoration;
    private StickyLayout mStickyLayout;
    private int marginLeft;
    private int marginRight;
    private boolean needItemAnimation;
    private RecyclerView.OnScrollListener onScrollListener;
    private DXRecyclerLayoutOnTouchListener onTouchListener;
    private int orientation;
    private int paddingBottom;
    private int paddingLeft;
    private int paddingRight;
    private int paddingTop;
    private TBSwipeRefreshLayout.OnPullRefreshListener pullRefreshListener;
    private TBSwipeRefreshLayout.OnPushLoadMoreListener pushLoadMoreListener;
    private String[] refreshTips;
    private int rightGap;
    private TBAbsRefreshHeader tbAbsRefreshHeader;

    public void setDxNestedScrollerView(DXNestedScrollerView dXNestedScrollerView) {
    }

    private WaterfallLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z, boolean z2, String[] strArr, String[] strArr2, boolean z3, TBAbsRefreshHeader tBAbsRefreshHeader, DXNestedScrollerView dXNestedScrollerView, boolean z4, boolean z5, int i12, boolean z6, boolean z7, DXAbsRefreshHeader dXAbsRefreshHeader, @ColorInt int i13, int i14, DXContainerBaseConfig dXContainerBaseConfig, String str) {
        this.isReachBottomEdge = false;
        this.isReachTopEdge = true;
        this.columnCount = i;
        this.columnWidth = i2;
        this.columnGap = i3;
        this.leftGap = i4;
        this.rightGap = i5;
        this.paddingLeft = i6;
        this.paddingRight = i7;
        this.paddingTop = i8;
        this.paddingBottom = i9;
        this.marginLeft = i10;
        this.marginRight = i11;
        this.enablePullRefresh = z;
        this.enableLoadMore = z2;
        this.refreshTips = strArr;
        this.loadMoreTips = strArr2;
        this.disableBounces = z3;
        this.tbAbsRefreshHeader = tBAbsRefreshHeader;
        this.dxNestedScrollerView = dXNestedScrollerView;
        this.enableLeftGapWhenSingleColumn = z4;
        this.needItemAnimation = z5;
        this.orientation = i12;
        this.disableStickyRecycle = z6;
        this.enablePullLoadMore = z7;
        this.mDxRefreshHeader = dXAbsRefreshHeader;
        this.mRefreshColor = i13;
        this.mRefreshSize = i14;
        this.dxContainerBaseConfig = dXContainerBaseConfig;
        this.bizType = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void refresh(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z, boolean z2, String[] strArr, String[] strArr2, boolean z3, boolean z4, @ColorInt int i12, int i13, boolean z5) {
        int i14;
        boolean z6;
        if (this.mRoot != null) {
            if (this.marginLeft != i10 || this.marginRight != i11) {
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
                marginLayoutParams.leftMargin = i10;
                marginLayoutParams.rightMargin = i11;
                this.mRoot.setLayoutParams(marginLayoutParams);
            }
            if (this.paddingLeft != i6 || this.paddingBottom != i9 || this.paddingRight != i7 || this.paddingTop != i8) {
                this.mRoot.setPadding(i6, i8, i7, i9);
            }
        }
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.mRefreshLayout;
        if (tBSwipeRefreshLayout != null) {
            if (z) {
                tBSwipeRefreshLayout.enablePullRefresh(true);
            } else {
                tBSwipeRefreshLayout.enablePullRefresh(false);
            }
            if (z2) {
                this.mRefreshLayout.enableLoadMore(true);
            } else {
                this.mRefreshLayout.enableLoadMore(false);
            }
            this.mRefreshLayout.setLoadMoreTips(strArr2);
            this.mRefreshLayout.setRefreshTips(strArr);
            this.mRefreshLayout.setOnChildScrollUpCallback(this);
        }
        if (this.mRecycler != null) {
            StickyItemDecoration stickyItemDecoration = this.mStickyDecoration;
            if (stickyItemDecoration != null) {
                stickyItemDecoration.clearStickyStatus();
            }
            if (this.columnGap == i3 && this.leftGap == i4 && this.rightGap == i5) {
                i14 = i;
                if (this.columnCount == i14) {
                    z6 = z3;
                }
                if (!z6) {
                    this.mRecycler.setOverScrollMode(2);
                } else {
                    this.mRecycler.setOverScrollMode(0);
                }
                if (this.columnCount != i14) {
                    this.columnCount = i14;
                    if (z5 && (this.mLayoutManager instanceof StaggeredGridLayoutManager) && !DXScreenConfig.isPhone()) {
                        ((StaggeredGridLayoutManager) this.mLayoutManager).setSpanCount(i14);
                    } else {
                        RecyclerView.LayoutManager layoutManagerOnCreateLayoutManager = onCreateLayoutManager();
                        this.mLayoutManager = layoutManagerOnCreateLayoutManager;
                        this.mRecycler.setLayoutManager(layoutManagerOnCreateLayoutManager);
                    }
                }
            } else {
                i14 = i;
            }
            this.mRecycler.removeItemDecoration(this.mSpaceDecoration);
            z6 = z3;
            SpaceItemDecoration spaceItemDecoration = new SpaceItemDecoration(i3, i4, i5, i, z4);
            this.mSpaceDecoration = spaceItemDecoration;
            this.mRecycler.addItemDecoration(spaceItemDecoration);
            if (!z6) {
            }
            if (this.columnCount != i14) {
            }
        } else {
            i14 = i;
            z6 = z3;
        }
        this.columnCount = i14;
        this.columnWidth = i2;
        this.columnGap = i3;
        this.leftGap = i4;
        this.rightGap = i5;
        this.paddingLeft = i6;
        this.paddingRight = i7;
        this.paddingTop = i8;
        this.paddingBottom = i9;
        this.marginLeft = i10;
        this.marginRight = i11;
        this.enablePullRefresh = z;
        this.enableLoadMore = z2;
        this.refreshTips = strArr;
        this.loadMoreTips = strArr2;
        this.disableBounces = z6;
        this.mRefreshColor = i12;
        this.mRefreshSize = i13;
        DXRefreshLayout dXRefreshLayout = this.mDxRefreshLayout;
        if (dXRefreshLayout != null) {
            updateDxRefreshLayout(dXRefreshLayout);
        }
    }

    public View createView(Context context) {
        return createView(context, false);
    }

    public View createView(Context context, boolean z) {
        ViewGroup viewGroupCreateDXRefreshLayout;
        WaterfallLayoutRelativeLayout waterfallLayoutRelativeLayout = new WaterfallLayoutRelativeLayout(context);
        this.mRoot = waterfallLayoutRelativeLayout;
        waterfallLayoutRelativeLayout.setTranslationY(-1.0f);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        marginLayoutParams.leftMargin = this.marginLeft;
        marginLayoutParams.rightMargin = this.marginRight;
        this.mRoot.setLayoutParams(marginLayoutParams);
        this.mRoot.setPadding(this.paddingLeft, this.paddingTop, this.paddingRight, this.paddingBottom);
        View viewCreateRefreshContent = createRefreshContent(context);
        RecyclerView recyclerView = this.mRecycler;
        if (!z) {
            viewGroupCreateDXRefreshLayout = createTBRefreshLayout(context, viewCreateRefreshContent);
        } else {
            viewGroupCreateDXRefreshLayout = createDXRefreshLayout(context, viewCreateRefreshContent, recyclerView);
        }
        this.mRoot.addView(viewGroupCreateDXRefreshLayout, -1, -1);
        if (this.dxNestedScrollerView.getmRootList() == null) {
            this.dxNestedScrollerView.addView(this.mRoot);
            this.dxNestedScrollerView.setRoot(recyclerView);
            return this.dxNestedScrollerView;
        }
        DXNestedScrollerView dXNestedScrollerView = this.dxNestedScrollerView;
        if (dXNestedScrollerView != null && dXNestedScrollerView.getmChildList() == null) {
            this.dxNestedScrollerView.setCurrentChild(recyclerView);
        }
        return this.mRoot;
    }

    private View createRefreshContent(Context context) {
        DXRecyclerView dXRecyclerViewCreateDXRecyclerView = createDXRecyclerView(context);
        StickyItemDecoration stickyItemDecoration = new StickyItemDecoration(this.disableStickyRecycle);
        this.mStickyDecoration = stickyItemDecoration;
        dXRecyclerViewCreateDXRecyclerView.addItemDecoration(stickyItemDecoration);
        SpaceItemDecoration spaceItemDecoration = new SpaceItemDecoration(this.columnGap, this.leftGap, this.rightGap, this.columnCount, this.enableLeftGapWhenSingleColumn);
        this.mSpaceDecoration = spaceItemDecoration;
        dXRecyclerViewCreateDXRecyclerView.addItemDecoration(spaceItemDecoration);
        this.mRecycler = dXRecyclerViewCreateDXRecyclerView;
        RecyclerView.OnScrollListener onScrollListener = this.onScrollListener;
        if (onScrollListener != null) {
            dXRecyclerViewCreateDXRecyclerView.addOnScrollListener(onScrollListener);
        }
        prepareRecycler(dXRecyclerViewCreateDXRecyclerView, context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(dXRecyclerViewCreateDXRecyclerView);
        StickyLayout stickyLayout = new StickyLayout(context);
        this.mStickyLayout = stickyLayout;
        stickyLayout.setRecyclerView(this.mRecycler);
        frameLayout.addView(this.mStickyLayout, -1, -1);
        this.mStickyDecoration.setSectionLayout(this.mStickyLayout);
        this.mStickyLayout.setHeightUpdateListener(this);
        return frameLayout;
    }

    private ViewGroup createTBRefreshLayout(Context context, View view) {
        TBSwipeRefreshLayout tBSwipeRefreshLayout = new TBSwipeRefreshLayout(context);
        this.mRefreshLayout = tBSwipeRefreshLayout;
        tBSwipeRefreshLayout.setOnChildScrollUpCallback(this);
        TBAbsRefreshHeader tBAbsRefreshHeader = this.tbAbsRefreshHeader;
        if (tBAbsRefreshHeader != null) {
            this.mRefreshLayout.setHeaderView(tBAbsRefreshHeader);
        }
        if (this.enablePullRefresh) {
            this.mRefreshLayout.enablePullRefresh(true);
        }
        if (this.enableLoadMore) {
            this.mRefreshLayout.enableLoadMore(true);
        }
        TBSwipeRefreshLayout.OnPushLoadMoreListener onPushLoadMoreListener = this.pushLoadMoreListener;
        if (onPushLoadMoreListener != null) {
            this.mRefreshLayout.setOnPushLoadMoreListener(onPushLoadMoreListener);
        }
        TBSwipeRefreshLayout.OnPullRefreshListener onPullRefreshListener = this.pullRefreshListener;
        if (onPullRefreshListener != null) {
            this.mRefreshLayout.setOnPullRefreshListener(onPullRefreshListener);
        }
        this.mRefreshLayout.setLoadMoreTips(this.loadMoreTips);
        this.mRefreshLayout.setRefreshTips(this.refreshTips);
        this.mRefreshLayout.addView(view);
        return this.mRefreshLayout;
    }

    private ViewGroup createDXRefreshLayout(Context context, View view, final RecyclerView recyclerView) {
        DXRefreshLayout dXRefreshLayout = new DXRefreshLayout(context);
        this.mDxRefreshLayout = dXRefreshLayout;
        updateDxRefreshLayout(dXRefreshLayout);
        this.mDxRefreshLayout.setEnableScrollContentWhenLoaded(true);
        this.mDxRefreshLayout.setScrollBoundaryDecider(new DXSimpleBoundaryDecider() { // from class: com.taobao.android.dinamicx.widget.recycler.WaterfallLayout.1
            @Override // com.taobao.android.dinamicx.widget.refresh.layout.simple.DXSimpleBoundaryDecider, com.taobao.android.dinamicx.widget.refresh.layout.listener.DXScrollBoundaryDecider
            public boolean canRefresh(View view2) {
                return super.canRefresh(recyclerView);
            }

            @Override // com.taobao.android.dinamicx.widget.refresh.layout.simple.DXSimpleBoundaryDecider, com.taobao.android.dinamicx.widget.refresh.layout.listener.DXScrollBoundaryDecider
            public boolean canLoadMore(View view2) {
                return super.canLoadMore(recyclerView);
            }
        });
        this.mDxRefreshLayout.setRefreshContent(view);
        return this.mDxRefreshLayout;
    }

    private void updateDxRefreshLayout(DXRefreshLayout dXRefreshLayout) {
        Context context;
        if (dXRefreshLayout == null || (context = dXRefreshLayout.getContext()) == null) {
            return;
        }
        if (this.enablePullLoadMore) {
            if (this.mDxRefreshHeader == null) {
                this.mDxRefreshHeader = new DXLoadMoreHeader(context);
            }
            dXRefreshLayout.setEnablePullLoadMore(true);
        } else {
            dXRefreshLayout.setEnablePullLoadMore(false);
            if (this.enablePullRefresh) {
                if (this.mDxRefreshHeader == null) {
                    this.mDxRefreshHeader = new DXRefreshHeader(context, this.tbAbsRefreshHeader);
                }
                dXRefreshLayout.setHeaderHeightPx((int) context.getResources().getDimension(C19660R.dimen.uik_refresh_header_height));
                dXRefreshLayout.setEnableRefresh(true);
            } else {
                dXRefreshLayout.setEnableRefresh(false);
            }
        }
        if (DXConfigCenter.fixRefreshLayoutLoadMoreGesture()) {
            dXRefreshLayout.setEnableLoadMore(false);
        } else {
            dXRefreshLayout.setEnableLoadMore(true);
        }
        DXAbsRefreshHeader dXAbsRefreshHeader = this.mDxRefreshHeader;
        if (dXAbsRefreshHeader != null) {
            dXAbsRefreshHeader.setRefreshTips(this.refreshTips);
            this.mDxRefreshHeader.setRefreshColor(this.mRefreshColor);
            this.mDxRefreshHeader.setRefreshSize(this.mRefreshSize);
            dXRefreshLayout.setRefreshHeader(this.mDxRefreshHeader);
        }
        OnRefreshStateChangeListener onRefreshStateChangeListener = this.mDxOnRefreshStateChangeListener;
        if (onRefreshStateChangeListener != null) {
            DXAbsRefreshHeader dXAbsRefreshHeader2 = this.mDxRefreshHeader;
            if (dXAbsRefreshHeader2 != null) {
                dXAbsRefreshHeader2.setOnStateChangedListener(onRefreshStateChangeListener);
            }
            dXRefreshLayout.setOnRefreshListener(this.mDxOnRefreshStateChangeListener);
        }
    }

    public boolean isReachTop() {
        return this.isReachTopEdge;
    }

    public boolean isReachBottom() {
        return this.isReachBottomEdge;
    }

    public void setReachBottomEdge(boolean z) {
        this.isReachBottomEdge = z;
    }

    public void setReachTopEdge(boolean z) {
        this.isReachTopEdge = z;
    }

    public RecyclerView getRecycler() {
        return this.mRecycler;
    }

    public RelativeLayout getRoot() {
        return this.mRoot;
    }

    public TBSwipeRefreshLayout getRefreshLayout() {
        return this.mRefreshLayout;
    }

    public void setAdapter(BaseStickyAdapter baseStickyAdapter) {
        this.mRecycler.setAdapter(baseStickyAdapter);
        baseStickyAdapter.setRecyclerView(this.mRecycler);
        this.mStickyDecoration.setSectionAdapter(baseStickyAdapter);
    }

    public void prepareRecycler(RecyclerView recyclerView, Context context) {
        this.mRecycler = recyclerView;
        if (this.needItemAnimation) {
            recyclerView.setItemAnimator(new DefaultItemAnimator());
        } else {
            recyclerView.setItemAnimator(null);
        }
        recyclerView.setHasFixedSize(true);
        if (this.disableBounces) {
            recyclerView.setOverScrollMode(2);
        }
        this.mLayoutManager = onCreateLayoutManager();
        recyclerView.setDescendantFocusability(131072);
        recyclerView.setLayoutManager(this.mLayoutManager);
        recyclerView.setClipToPadding(false);
        recyclerView.setSaveEnabled(false);
    }

    public DXRecyclerView createDXRecyclerView(Context context) {
        DXRecyclerView waterFallLayoutCustomRecyclerView;
        DXContainerBaseConfig dXContainerBaseConfig = this.dxContainerBaseConfig;
        return (dXContainerBaseConfig == null || (waterFallLayoutCustomRecyclerView = dXContainerBaseConfig.getWaterFallLayoutCustomRecyclerView(context)) == null) ? new DXRecyclerView(context) : waterFallLayoutCustomRecyclerView;
    }

    public RecyclerView.LayoutManager onCreateLayoutManager() {
        ScrollStaggeredGridLayoutManager waterFallLayoutCustomLayoutManager;
        DXContainerBaseConfig dXContainerBaseConfig = this.dxContainerBaseConfig;
        if (dXContainerBaseConfig != null && (waterFallLayoutCustomLayoutManager = dXContainerBaseConfig.getWaterFallLayoutCustomLayoutManager(this.columnCount, this.orientation, this)) != null) {
            return waterFallLayoutCustomLayoutManager;
        }
        if (this.orientation == 0) {
            return new ScrollStaggeredGridLayoutManager(this.columnCount, 0, this);
        }
        return new ScrollStaggeredGridLayoutManager(this.columnCount, 1, this);
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.IEleSectionHeightListener
    public void onSectionHeightUpdated() {
        this.mRecycler.removeItemDecoration(this.mStickyDecoration);
        this.mRecycler.addItemDecoration(this.mStickyDecoration);
    }

    public void stopRefresh() {
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.mRefreshLayout;
        if (tBSwipeRefreshLayout != null) {
            tBSwipeRefreshLayout.setRefreshing(false);
            return;
        }
        DXRefreshLayout dXRefreshLayout = this.mDxRefreshLayout;
        if (dXRefreshLayout != null) {
            dXRefreshLayout.autoRefresh();
        }
    }

    public void startRefresh() {
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.mRefreshLayout;
        if (tBSwipeRefreshLayout != null) {
            tBSwipeRefreshLayout.setAutoRefreshing(true);
            return;
        }
        DXRefreshLayout dXRefreshLayout = this.mDxRefreshLayout;
        if (dXRefreshLayout != null) {
            dXRefreshLayout.finishRefresh();
        }
    }

    public void startPullLoadMore() {
        DXRefreshLayout dXRefreshLayout = this.mDxRefreshLayout;
        if (dXRefreshLayout == null) {
            return;
        }
        dXRefreshLayout.autoPullDownLoadMore();
    }

    public void stopPullLoadMore() {
        DXRefreshLayout dXRefreshLayout = this.mDxRefreshLayout;
        if (dXRefreshLayout == null) {
            return;
        }
        dXRefreshLayout.finishPullDownLoadMore();
    }

    public void failPullLoadMore() {
        DXRefreshLayout dXRefreshLayout = this.mDxRefreshLayout;
        if (dXRefreshLayout == null) {
            return;
        }
        dXRefreshLayout.failPullDownLoadMore();
    }

    public void noDataPullLoadMore() {
        DXRefreshLayout dXRefreshLayout = this.mDxRefreshLayout;
        if (dXRefreshLayout == null) {
            return;
        }
        dXRefreshLayout.noDataPullDownLoadMore();
    }

    public boolean isPullLoading() {
        DXRefreshLayout dXRefreshLayout = this.mDxRefreshLayout;
        if (dXRefreshLayout == null) {
            return false;
        }
        return dXRefreshLayout.isPullDownLoading();
    }

    public boolean isPullNoData() {
        DXRefreshLayout dXRefreshLayout = this.mDxRefreshLayout;
        if (dXRefreshLayout == null) {
            return false;
        }
        return dXRefreshLayout.isPullDownNoData();
    }

    public void setOnRefreshListener(final TBSwipeRefreshLayout.OnPullRefreshListener onPullRefreshListener) {
        this.pullRefreshListener = onPullRefreshListener;
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.mRefreshLayout;
        if (tBSwipeRefreshLayout != null) {
            tBSwipeRefreshLayout.setOnPullRefreshListener(onPullRefreshListener);
        } else if (this.mDxRefreshLayout != null) {
            if (onPullRefreshListener != null) {
                setOnRefreshStateChangeListener(new OnRefreshStateChangeListener() { // from class: com.taobao.android.dinamicx.widget.recycler.WaterfallLayout.2
                    @Override // com.taobao.android.dinamicx.widget.refresh.layout.listener.OnRefreshListener
                    public void onRefresh(@NonNull DXRefreshLayout dXRefreshLayout) {
                        onPullRefreshListener.onRefresh();
                    }

                    @Override // com.taobao.android.dinamicx.widget.refresh.layout.listener.OnStateChangedListener
                    public void onStateChanged(@NonNull DXRefreshLayout dXRefreshLayout, @NonNull DXRefreshState dXRefreshState, @NonNull DXRefreshState dXRefreshState2) {
                        TBSwipeRefreshLayout.OnPullRefreshListener onPullRefreshListener2 = onPullRefreshListener;
                        TBAbsRefreshHeader.RefreshState refreshState = TBAbsRefreshHeader.RefreshState.NONE;
                        onPullRefreshListener2.onRefreshStateChanged(DXRefreshLayoutAdapter.dxRefreshHeaderStateToTBHeaderState(dXRefreshState, refreshState), DXRefreshLayoutAdapter.dxRefreshHeaderStateToTBHeaderState(dXRefreshState2, refreshState));
                    }
                });
            } else {
                setOnRefreshStateChangeListener(null);
            }
        }
    }

    private void setOnRefreshStateChangeListener(OnRefreshStateChangeListener onRefreshStateChangeListener) {
        DXRefreshLayout dXRefreshLayout = this.mDxRefreshLayout;
        if (dXRefreshLayout != null) {
            this.mDxOnRefreshStateChangeListener = onRefreshStateChangeListener;
            dXRefreshLayout.setOnRefreshListener(onRefreshStateChangeListener);
            DXAbsRefreshHeader dXAbsRefreshHeader = this.mDxRefreshHeader;
            if (dXAbsRefreshHeader != null) {
                dXAbsRefreshHeader.setOnStateChangedListener(onRefreshStateChangeListener);
            }
        }
    }

    public void setOnLoadMoreListener(TBSwipeRefreshLayout.OnPushLoadMoreListener onPushLoadMoreListener) {
        this.pushLoadMoreListener = onPushLoadMoreListener;
        TBSwipeRefreshLayout tBSwipeRefreshLayout = this.mRefreshLayout;
        if (tBSwipeRefreshLayout != null) {
            tBSwipeRefreshLayout.setOnPushLoadMoreListener(onPushLoadMoreListener);
        }
    }

    public void setOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        this.onScrollListener = onScrollListener;
        RecyclerView recyclerView = this.mRecycler;
        if (recyclerView != null) {
            recyclerView.clearOnScrollListeners();
            this.mRecycler.addOnScrollListener(onScrollListener);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.recycler.refresh.TBSwipeRefreshLayout.OnChildScrollUpCallback
    public boolean canChildScrollUp(TBSwipeRefreshLayout tBSwipeRefreshLayout) {
        if (!DXConfigCenter.isFixSwipeRefreshReachTop(this.bizType)) {
            return !this.isReachTopEdge;
        }
        RecyclerView recycler = getRecycler();
        if (recycler == null) {
            return true;
        }
        if (recycler == this.dxNestedScrollerView.getmChildList()) {
            return !this.dxNestedScrollerView.isChildReachTop();
        }
        RecyclerView.LayoutManager layoutManager = recycler.getLayoutManager();
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return true;
        }
        RecyclerView.Adapter adapter = recycler.getAdapter();
        if (!(adapter instanceof RecyclerAdapter)) {
            return true;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        int[] iArr = new int[staggeredGridLayoutManager.getSpanCount()];
        staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(iArr);
        int i = iArr[0];
        if (i < 0 || adapter.getItemCount() == 0) {
            return true;
        }
        if (i == 0) {
            return !this.dxNestedScrollerView.isChildReachTop();
        }
        for (int i2 = 0; i2 < i && i <= adapter.getItemCount(); i2++) {
            if (!(((RecyclerAdapter) adapter).getItem(i2, true) instanceof DXRecyclerEmptyLayout)) {
                return true;
            }
        }
        return !this.dxNestedScrollerView.isChildReachTop();
    }

    public void setClipRadiusHandler(WaterfallLayoutClipRadiusHandler waterfallLayoutClipRadiusHandler) {
        WaterfallLayoutRelativeLayout waterfallLayoutRelativeLayout = this.mRoot;
        if (waterfallLayoutRelativeLayout != null) {
            waterfallLayoutRelativeLayout.setClipRadiusHandler(waterfallLayoutClipRadiusHandler);
        }
    }

    public CLipRadiusHandler getCLipRadiusHandler() {
        WaterfallLayoutRelativeLayout waterfallLayoutRelativeLayout = this.mRoot;
        if (waterfallLayoutRelativeLayout != null) {
            return waterfallLayoutRelativeLayout.getCLipRadiusHandler();
        }
        return null;
    }

    public class WaterfallLayoutRelativeLayout extends RelativeLayout {
        private CLipRadiusHandler cLipRadiusHandler;

        public WaterfallLayoutRelativeLayout(Context context) {
            super(context);
        }

        public WaterfallLayoutRelativeLayout(Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public WaterfallLayoutRelativeLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
        }

        public void setClipRadiusHandler(CLipRadiusHandler cLipRadiusHandler) {
            this.cLipRadiusHandler = cLipRadiusHandler;
        }

        public CLipRadiusHandler getCLipRadiusHandler() {
            return this.cLipRadiusHandler;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            CLipRadiusHandler cLipRadiusHandler = this.cLipRadiusHandler;
            if (cLipRadiusHandler == null) {
                super.dispatchDraw(canvas);
            } else {
                if (cLipRadiusHandler.isUseClipOutLine()) {
                    super.dispatchDraw(canvas);
                    return;
                }
                this.cLipRadiusHandler.beforeDispatchDraw(this, canvas);
                super.dispatchDraw(canvas);
                this.cLipRadiusHandler.afterDispatchDraw(this, canvas);
            }
        }
    }

    public static class WaterfallLayoutClipRadiusHandler extends CLipRadiusHandler {
        @Override // com.taobao.android.dinamicx.view.CLipRadiusHandler
        public boolean isSupportClipOutline() {
            return super.isSupportClipOutline() && !"VTR-AL00".equals(Build.MODEL);
        }
    }

    public static class Builder {
        private String bizType;
        private int columnGap;
        private boolean disableBounces;
        private boolean disableStickyRecycle;
        private DXAbsRefreshHeader dxAbsRefreshHeader;
        private DXContainerBaseConfig dxContainerBaseConfig;
        private DXNestedScrollerView dxNestedScrollerView;
        private boolean enableLeftGapWhenSingleColumn;
        private boolean enableLoadMore;
        private boolean enablePullLoadMore;
        private boolean enablePullRefresh;
        private int leftGap;
        private String[] loadMoreTips;
        private int marginLeft;
        private int marginRight;
        private boolean needItemAnimation;
        private int orientation;
        private int paddingBottom;
        private int paddingLeft;
        private int paddingRight;
        private int paddingTop;

        @ColorInt
        private int refreshTipColor;
        private int refreshTipSize;
        private String[] refreshTips;
        private int rightGap;
        private TBAbsRefreshHeader tbAbsRefreshHeader;
        private int columnCount = 1;
        private int columnWidth = -1;

        public Builder columnCount(int i) {
            this.columnCount = i;
            return this;
        }

        public Builder columnWidth(int i) {
            this.columnWidth = i;
            return this;
        }

        public Builder columnGap(int i) {
            this.columnGap = i;
            return this;
        }

        public Builder marginLeft(int i) {
            this.marginLeft = i;
            return this;
        }

        public Builder marginRight(int i) {
            this.marginRight = i;
            return this;
        }

        public Builder leftGap(int i) {
            this.leftGap = i;
            return this;
        }

        public Builder rightGap(int i) {
            this.rightGap = i;
            return this;
        }

        public Builder paddingLeft(int i) {
            this.paddingLeft = i;
            return this;
        }

        public Builder paddingRight(int i) {
            this.paddingRight = i;
            return this;
        }

        public Builder paddingTop(int i) {
            this.paddingTop = i;
            return this;
        }

        public Builder paddingBottom(int i) {
            this.paddingBottom = i;
            return this;
        }

        public Builder enableLoadMore(boolean z) {
            this.enableLoadMore = z;
            return this;
        }

        public Builder enablePullRefresh(boolean z) {
            this.enablePullRefresh = z;
            return this;
        }

        public Builder disableBounces(boolean z) {
            this.disableBounces = z;
            return this;
        }

        public Builder needItemAnimation(boolean z) {
            this.needItemAnimation = z;
            return this;
        }

        public Builder refreshTips(String[] strArr) {
            this.refreshTips = strArr;
            return this;
        }

        public Builder refreshTipColor(@ColorInt int i) {
            this.refreshTipColor = i;
            return this;
        }

        public Builder refreshTipSize(int i) {
            this.refreshTipSize = i;
            return this;
        }

        public Builder loadMoreTips(String[] strArr) {
            this.loadMoreTips = strArr;
            return this;
        }

        public Builder tbAbsRefreshHeader(TBAbsRefreshHeader tBAbsRefreshHeader) {
            this.tbAbsRefreshHeader = tBAbsRefreshHeader;
            return this;
        }

        public Builder dxNestedScrollerView(DXNestedScrollerView dXNestedScrollerView) {
            this.dxNestedScrollerView = dXNestedScrollerView;
            return this;
        }

        public Builder enableLeftGapWhenSingleColumn(boolean z) {
            this.enableLeftGapWhenSingleColumn = z;
            return this;
        }

        public Builder withOrientation(int i) {
            this.orientation = i;
            return this;
        }

        public Builder disableStickyRecycler(boolean z) {
            this.disableStickyRecycle = z;
            return this;
        }

        public Builder enablePullLoadMore(boolean z) {
            this.enablePullLoadMore = z;
            return this;
        }

        public Builder dxAbsRefreshHeader(DXAbsRefreshHeader dXAbsRefreshHeader) {
            this.dxAbsRefreshHeader = dXAbsRefreshHeader;
            return this;
        }

        public Builder withContainerBaseConfig(DXContainerBaseConfig dXContainerBaseConfig) {
            this.dxContainerBaseConfig = dXContainerBaseConfig;
            return this;
        }

        public Builder bizType(String str) {
            this.bizType = str;
            return this;
        }

        public WaterfallLayout build() {
            return new WaterfallLayout(this.columnCount, this.columnWidth, this.columnGap, this.leftGap, this.rightGap, this.paddingLeft, this.paddingRight, this.paddingTop, this.paddingBottom, this.marginLeft, this.marginRight, this.enablePullRefresh, this.enableLoadMore, this.refreshTips, this.loadMoreTips, this.disableBounces, this.tbAbsRefreshHeader, this.dxNestedScrollerView, this.enableLeftGapWhenSingleColumn, this.needItemAnimation, this.orientation, this.disableStickyRecycle, this.enablePullLoadMore, this.dxAbsRefreshHeader, this.refreshTipColor, this.refreshTipSize, this.dxContainerBaseConfig, this.bizType);
        }
    }

    public RecyclerView.OnScrollListener getOnScrollListener() {
        return this.onScrollListener;
    }

    public DXRecyclerLayoutOnTouchListener getOnTouchListener() {
        return this.onTouchListener;
    }

    public void setOnTouchListener(DXRecyclerLayoutOnTouchListener dXRecyclerLayoutOnTouchListener) {
        this.onTouchListener = dXRecyclerLayoutOnTouchListener;
        RecyclerView recyclerView = this.mRecycler;
        if (recyclerView != null) {
            recyclerView.setOnTouchListener(dXRecyclerLayoutOnTouchListener);
        }
    }
}
