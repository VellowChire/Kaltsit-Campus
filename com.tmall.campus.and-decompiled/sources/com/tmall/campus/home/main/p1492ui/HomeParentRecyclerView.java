package com.tmall.campus.home.main.p1492ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.anythink.core.common.p115b.C4541e;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.commodity.p1491ui.CommodityRecyclerView;
import com.tmall.campus.home.commodity.p1491ui.FlingHelper;
import com.tmall.campus.home.main.adapter.HomeItemListAdapter;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.DeviceUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HomeParentRecyclerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u000e\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0007H\u0002J\b\u0010'\u001a\u00020%H\u0002J\u0012\u0010(\u001a\u00020\u00142\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0018\u0010+\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0016J\n\u0010-\u001a\u0004\u0018\u00010.H\u0002J\u0006\u0010/\u001a\u00020%J\u000e\u00100\u001a\u00020%2\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u00101\u001a\u00020\u00142\u0006\u00102\u001a\u00020*H\u0002J\b\u00103\u001a\u00020\u0014H\u0002J\u0006\u00104\u001a\u00020%J\u0012\u00105\u001a\u00020\u00142\b\u00102\u001a\u0004\u0018\u00010*H\u0016J*\u00106\u001a\u00020\u00142\b\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010:\u001a\u00020\u0014H\u0016J\"\u0010;\u001a\u00020\u00142\b\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u001aH\u0016J*\u0010<\u001a\u00020%2\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00072\u0006\u0010:\u001a\u00020?H\u0016J(\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u0007H\u0014J$\u0010E\u001a\u00020\u00142\b\u0010F\u001a\u0004\u0018\u0001082\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010G\u001a\u00020\u0007H\u0016J\u0010\u0010H\u001a\u00020\u00142\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020\u0007H\u0016J\u0010\u0010K\u001a\u00020\u00142\u0006\u0010L\u001a\u00020\u0007H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, m86443d2 = {"Lcom/tmall/campus/home/main/ui/HomeParentRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TAG", "", "canScrollVertically", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getCanScrollVertically", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setCanScrollVertically", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "flingHelper", "Lcom/tmall/campus/home/commodity/ui/FlingHelper;", "isStartFling", "", "()Z", "setStartFling", "(Z)V", "lastXInterceptX", "lastY", "", "lastYInterceptY", "maxDistance", "totalDy", "getTotalDy", "()I", "setTotalDy", "(I)V", "touchSlop", "velocityY", "childFling", "", "velY", "dispatchChildFling", "dispatchTouchEvent", C4541e.f11120a, "Landroid/view/MotionEvent;", "fling", "velX", "getChildRecyclerView", "Lcom/tmall/campus/home/commodity/ui/CommodityRecyclerView;", "initItemOffset", "initLayoutManager", "isChildConsumeTouch", "event", "isScrollBottom", "locateToCommodity", "onInterceptTouchEvent", "onNestedFling", "target", "Landroid/view/View;", "velocityX", "consumed", "onNestedPreFling", "onNestedPreScroll", "dx", "dy", "", "onSizeChanged", "w", IAdInterListener.AdReqParam.HEIGHT, "oldw", "oldh", "onStartNestedScroll", "child", "nestedScrollAxes", "onTouchEvent", "scrollToPosition", "position", "shouldChildScroll", "deltaY", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class HomeParentRecyclerView extends RecyclerView {

    @NotNull
    public final String TAG;

    @NotNull
    public AtomicBoolean canScrollVertically;

    @NotNull
    public final FlingHelper flingHelper;
    public boolean isStartFling;
    public int lastXInterceptX;
    public float lastY;
    public int lastYInterceptY;
    public int maxDistance;
    public int totalDy;
    public final int touchSlop;
    public int velocityY;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HomeParentRecyclerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HomeParentRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@Nullable View target, float velocityX, float velocityY, boolean consumed) {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public HomeParentRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "HomeParentRecyclerView";
        FlingHelper flingHelper = new FlingHelper(context);
        this.flingHelper = flingHelper;
        this.touchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.maxDistance = flingHelper.getVelocityByDistance(((double) DeviceUtils.INSTANCE.getScreenHeight()) * ((double) 4));
        this.canScrollVertically = new AtomicBoolean(true);
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.home.main.ui.HomeParentRecyclerView.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, newState);
                if (newState == 0) {
                    HomeParentRecyclerView.this.dispatchChildFling();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                if (HomeParentRecyclerView.this.getIsStartFling()) {
                    HomeParentRecyclerView.this.setTotalDy(0);
                    HomeParentRecyclerView.this.setStartFling(false);
                }
                HomeParentRecyclerView homeParentRecyclerView = HomeParentRecyclerView.this;
                homeParentRecyclerView.setTotalDy(homeParentRecyclerView.getTotalDy() + dy);
            }
        });
    }

    public /* synthetic */ HomeParentRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final int getTotalDy() {
        return this.totalDy;
    }

    public final void setTotalDy(int i) {
        this.totalDy = i;
    }

    /* JADX INFO: renamed from: isStartFling, reason: from getter */
    public final boolean getIsStartFling() {
        return this.isStartFling;
    }

    public final void setStartFling(boolean z) {
        this.isStartFling = z;
    }

    @NotNull
    public final AtomicBoolean getCanScrollVertically() {
        return this.canScrollVertically;
    }

    public final void setCanScrollVertically(@NotNull AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter(atomicBoolean, "<set-?>");
        this.canScrollVertically = atomicBoolean;
    }

    public final void initLayoutManager(@NotNull final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.tmall.campus.home.main.ui.HomeParentRecyclerView$initLayoutManager$linearLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean supportsPredictiveItemAnimations() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                CommodityRecyclerView childRecyclerView = this.getChildRecyclerView();
                return this.getCanScrollVertically().get() || childRecyclerView == null || childRecyclerView.isScrollTop();
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public void onLayoutChildren(@Nullable RecyclerView.Recycler recycler, @Nullable RecyclerView.State state) {
                try {
                    super.onLayoutChildren(recycler, state);
                } catch (Exception e) {
                    e.printStackTrace();
                    Logger.e$default(Logger.INSTANCE, this.TAG, "onLayoutChildren:Exception：" + e.getMessage(), null, 4, null);
                }
            }
        };
        linearLayoutManager.setOrientation(1);
        setLayoutManager(linearLayoutManager);
    }

    public final void initItemOffset() {
        addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.tmall.campus.home.main.ui.HomeParentRecyclerView.initItemOffset.1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                RecyclerView.ViewHolder childViewHolder = parent.getChildViewHolder(view);
                if (childAdapterPosition == 0 && (childViewHolder instanceof HomeItemListAdapter.NormalBannerHolder)) {
                    outRect.bottom = (int) Resource.getDimens(R$dimen.dp_m_60);
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent e) {
        if (e != null && e.getAction() == 0) {
            this.velocityY = 0;
            stopScroll();
        }
        if (e != null && e.getAction() != 2) {
            this.lastY = 0.0f;
        }
        try {
            return super.dispatchTouchEvent(e);
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(@Nullable MotionEvent event) {
        if (event == null) {
            return super.onInterceptTouchEvent(null);
        }
        boolean zOnInterceptTouchEvent = !isChildConsumeTouch(event) ? super.onInterceptTouchEvent(event) : false;
        if (zOnInterceptTouchEvent || getChildRecyclerView() != null || event.getAction() != 2 || Math.abs(((int) event.getY()) - this.lastYInterceptY) <= this.touchSlop) {
            return zOnInterceptTouchEvent;
        }
        return true;
    }

    public final boolean isChildConsumeTouch(MotionEvent event) {
        int x = (int) event.getX();
        int y = (int) event.getY();
        int i = x - this.lastXInterceptX;
        int i2 = y - this.lastYInterceptY;
        if (event.getAction() != 2) {
            this.lastXInterceptX = x;
            this.lastYInterceptY = y;
            return false;
        }
        if (Math.abs(i2) <= Math.abs(i) || Math.abs(i2) <= this.touchSlop) {
            return false;
        }
        return shouldChildScroll(i2);
    }

    public final boolean shouldChildScroll(int deltaY) {
        if (getChildRecyclerView() == null) {
            return false;
        }
        if (isScrollBottom()) {
            if (deltaY > 0) {
                return !r0.isScrollTop();
            }
            return deltaY < 0;
        }
        if (deltaY > 0) {
            return !r0.isScrollTop();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.lastY == 0.0f) {
            this.lastY = e.getY();
        }
        CommodityRecyclerView childRecyclerView = getChildRecyclerView();
        if (isScrollBottom() && childRecyclerView != null) {
            this.canScrollVertically.set(false);
            childRecyclerView.scrollBy(0, (int) (this.lastY - e.getY()));
        }
        if (e.getAction() == 1) {
            this.canScrollVertically.set(true);
        }
        this.lastY = e.getY();
        try {
            return super.onTouchEvent(e);
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final void dispatchChildFling() {
        int i;
        if (isScrollBottom() && (i = this.velocityY) != 0) {
            double splineFlingDistance = this.flingHelper.getSplineFlingDistance(i);
            int i2 = this.totalDy;
            if (splineFlingDistance > i2) {
                childFling(this.flingHelper.getVelocityByDistance(splineFlingDistance - ((double) i2)));
            }
        }
        this.totalDy = 0;
        this.velocityY = 0;
    }

    public final void childFling(int velY) {
        CommodityRecyclerView childRecyclerView = getChildRecyclerView();
        if (childRecyclerView != null) {
            childRecyclerView.fling(0, velY);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int velX, int velY) {
        boolean zFling = super.fling(velX, velY);
        if (!zFling || velY <= 0) {
            this.velocityY = 0;
        } else {
            this.isStartFling = true;
            this.velocityY = velY;
        }
        return zFling;
    }

    public final boolean isScrollBottom() {
        return true ^ canScrollVertically(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommodityRecyclerView getChildRecyclerView() {
        if (getAdapter() == null || !(getAdapter() instanceof HomeItemListAdapter)) {
            return null;
        }
        RecyclerView.Adapter adapter = getAdapter();
        HomeItemListAdapter homeItemListAdapter = adapter instanceof HomeItemListAdapter ? (HomeItemListAdapter) adapter : null;
        if (homeItemListAdapter != null) {
            return homeItemListAdapter.getChildRecyclerView();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(final int position) {
        CommodityRecyclerView childRecyclerView = getChildRecyclerView();
        if (childRecyclerView != null) {
            childRecyclerView.scrollToPosition(position);
        }
        postDelayed(new Runnable() { // from class: com.tmall.campus.home.main.ui.HomeParentRecyclerView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                HomeParentRecyclerView.scrollToPosition$lambda$1(this.f$0, position);
            }
        }, 50L);
    }

    public static final void scrollToPosition$lambda$1(HomeParentRecyclerView this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        super.scrollToPosition(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(@Nullable View child, @Nullable View target, int nestedScrollAxes) {
        return target != null && (target instanceof CommodityRecyclerView);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(@Nullable View target, int dx, int dy, @NotNull int[] consumed) {
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        CommodityRecyclerView childRecyclerView = getChildRecyclerView();
        boolean z = dy > 0 && !isScrollBottom();
        boolean z2 = dy < 0 && childRecyclerView != null && childRecyclerView.isScrollTop();
        if (z || z2) {
            scrollBy(0, dy);
            consumed[1] = dy;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@Nullable View target, float velocityX, float velocityY) {
        CommodityRecyclerView childRecyclerView = getChildRecyclerView();
        boolean z = velocityY > 0.0f && !isScrollBottom();
        boolean z2 = velocityY < 0.0f && childRecyclerView != null && childRecyclerView.isScrollTop();
        if (!z && !z2) {
            return false;
        }
        fling(0, (int) velocityY);
        return true;
    }

    public final void locateToCommodity() {
        try {
            RecyclerView.Adapter adapter = getAdapter();
            HomeItemListAdapter homeItemListAdapter = adapter instanceof HomeItemListAdapter ? (HomeItemListAdapter) adapter : null;
            Integer numValueOf = homeItemListAdapter != null ? Integer.valueOf(homeItemListAdapter.getCommodityHolderPosition()) : null;
            if (numValueOf != null && numValueOf.intValue() != -1 && getLayoutManager() != null && (getLayoutManager() instanceof LinearLayoutManager)) {
                smoothScrollToPosition(numValueOf.intValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        HomeItemListAdapter.CommodityModuleHolder commodityModuleHolder;
        super.onSizeChanged(w, h, oldw, oldh);
        RecyclerView.Adapter adapter = getAdapter();
        HomeItemListAdapter homeItemListAdapter = adapter instanceof HomeItemListAdapter ? (HomeItemListAdapter) adapter : null;
        if (homeItemListAdapter == null || (commodityModuleHolder = homeItemListAdapter.getCommodityModuleHolder()) == null) {
            return;
        }
        commodityModuleHolder.reLayoutCommodityView();
    }
}
