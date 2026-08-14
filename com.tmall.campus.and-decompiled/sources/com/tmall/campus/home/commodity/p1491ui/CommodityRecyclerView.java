package com.tmall.campus.home.commodity.p1491ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.main.p1492ui.HomeParentRecyclerView;
import com.tmall.campus.utils.DeviceUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityRecyclerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\"\u001a\u00020\u0018H\u0002J\u0012\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\n\u0010&\u001a\u0004\u0018\u00010\u0014H\u0002J\u0018\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0016J\b\u0010*\u001a\u00020\u0018H\u0002J\u0006\u0010+\u001a\u00020\fR\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/ui/CommodityRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TAG", "", "isStartFling", "", "()Z", "setStartFling", "(Z)V", "mFlingHelper", "Lcom/tmall/campus/home/commodity/ui/FlingHelper;", "mMaxDistance", "mParentRecyclerView", "Lcom/tmall/campus/home/main/ui/HomeParentRecyclerView;", "mVelocityY", "onTopReachListener", "Lkotlin/Function1;", "", "getOnTopReachListener", "()Lkotlin/jvm/functions/Function1;", "setOnTopReachListener", "(Lkotlin/jvm/functions/Function1;)V", "totalDy", "getTotalDy", "()I", "setTotalDy", "(I)V", "dispatchParentFling", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "findParentRecyclerView", "fling", "velocityX", "velocityY", "initScrollListener", "isScrollTop", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommodityRecyclerView extends RecyclerView {

    @NotNull
    public final String TAG;
    public boolean isStartFling;

    @NotNull
    public final FlingHelper mFlingHelper;
    public int mMaxDistance;

    @Nullable
    public HomeParentRecyclerView mParentRecyclerView;
    public int mVelocityY;

    @Nullable
    public Function1<? super Boolean, Unit> onTopReachListener;
    public int totalDy;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommodityRecyclerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommodityRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CommodityRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        FlingHelper flingHelper = new FlingHelper(context);
        this.mFlingHelper = flingHelper;
        this.TAG = "CommodityRecyclerView";
        this.mMaxDistance = flingHelper.getVelocityByDistance(DeviceUtils.INSTANCE.getScreenHeight() * 4);
        setOverScrollMode(2);
        initScrollListener();
        setNestedScrollingEnabled(false);
    }

    public /* synthetic */ CommodityRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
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

    @Nullable
    public final Function1<Boolean, Unit> getOnTopReachListener() {
        return this.onTopReachListener;
    }

    public final void setOnTopReachListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onTopReachListener = function1;
    }

    public final void initScrollListener() {
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.home.commodity.ui.CommodityRecyclerView.initScrollListener.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                if (CommodityRecyclerView.this.getIsStartFling()) {
                    CommodityRecyclerView.this.setTotalDy(0);
                    CommodityRecyclerView.this.setStartFling(false);
                }
                CommodityRecyclerView commodityRecyclerView = CommodityRecyclerView.this;
                commodityRecyclerView.setTotalDy(commodityRecyclerView.getTotalDy() + dy);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                if (newState == 0) {
                    CommodityRecyclerView.this.dispatchParentFling();
                }
                super.onScrollStateChanged(recyclerView, newState);
            }
        });
    }

    public final void dispatchParentFling() {
        int i;
        this.mParentRecyclerView = findParentRecyclerView();
        Log.d(this.TAG, "dispatchParentFling: " + this.mParentRecyclerView + ' ' + this.mVelocityY);
        HomeParentRecyclerView homeParentRecyclerView = this.mParentRecyclerView;
        if (homeParentRecyclerView == null || !isScrollTop() || (i = this.mVelocityY) == 0) {
            return;
        }
        double splineFlingDistance = this.mFlingHelper.getSplineFlingDistance(i);
        if (splineFlingDistance > Math.abs(this.totalDy)) {
            homeParentRecyclerView.fling(0, -this.mFlingHelper.getVelocityByDistance(splineFlingDistance + ((double) this.totalDy)));
        }
        this.totalDy = 0;
        this.mVelocityY = 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        Log.d(this.TAG, "dispatchTouchEvent: ");
        if (ev != null && ev.getAction() == 0) {
            this.mVelocityY = 0;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int velocityX, int velocityY) {
        if (!isAttachedToWindow()) {
            return false;
        }
        boolean zFling = super.fling(velocityX, velocityY);
        if (!zFling || velocityY >= 0) {
            this.mVelocityY = 0;
        } else {
            this.isStartFling = true;
            this.mVelocityY = velocityY;
        }
        return zFling;
    }

    public final boolean isScrollTop() {
        return !canScrollVertically(-1);
    }

    public final HomeParentRecyclerView findParentRecyclerView() {
        ViewParent parent = getParent();
        while (!(parent instanceof HomeParentRecyclerView)) {
            parent = parent != null ? parent.getParent() : null;
        }
        return (HomeParentRecyclerView) parent;
    }
}
