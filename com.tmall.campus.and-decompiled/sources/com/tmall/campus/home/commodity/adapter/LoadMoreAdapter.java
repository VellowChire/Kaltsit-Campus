package com.tmall.campus.home.commodity.adapter;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.paging.CombinedLoadStates;
import androidx.paging.LoadState;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.p1499ui.R$anim;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoadMoreAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0019B\u0017\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000eH\u0016J\u001c\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J\u0014\u0010\u0016\u001a\u00020\u00052\n\u0010\u0017\u001a\u00060\u0002R\u00020\u0000H\u0016J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/adapter/LoadMoreAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/home/commodity/adapter/LoadMoreAdapter$LoadingViewHolder;", "retry", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "TAG", "", "combinedLoadStates", "Landroidx/paging/CombinedLoadStates;", "getRetry", "()Lkotlin/jvm/functions/Function0;", "getItemCount", "", "onBindViewHolder", "viewHolder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onViewAttachedToWindow", "holder", "updateLoadState", "LoadingViewHolder", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LoadMoreAdapter extends RecyclerView.Adapter<LoadingViewHolder> {

    @NotNull
    public final String TAG;

    @Nullable
    public CombinedLoadStates combinedLoadStates;

    @Nullable
    public final Function0<Unit> retry;

    /* JADX WARN: Multi-variable type inference failed */
    public LoadMoreAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public LoadMoreAdapter(@Nullable Function0<Unit> function0) {
        this.retry = function0;
        this.TAG = "LoadMoreAdapter";
    }

    public /* synthetic */ LoadMoreAdapter(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function0);
    }

    @Nullable
    public final Function0<Unit> getRetry() {
        return this.retry;
    }

    public final void updateLoadState(@NotNull CombinedLoadStates combinedLoadStates) {
        Intrinsics.checkNotNullParameter(combinedLoadStates, "combinedLoadStates");
        this.combinedLoadStates = combinedLoadStates;
        notifyDataSetChanged();
    }

    /* JADX INFO: compiled from: LoadMoreAdapter.kt */
    @Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/adapter/LoadMoreAdapter$LoadingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/commodity/adapter/LoadMoreAdapter;Landroid/view/View;)V", "groupLoading", "Landroidx/constraintlayout/widget/Group;", "kotlin.jvm.PlatformType", "ivLoading", "Landroid/widget/ImageView;", "tvNoMoreData", "Landroid/widget/TextView;", "tvRetry", "showErrorUI", "", "showLoadingUI", "showNotLoadingUI", "updateLoadState", "loadState", "Landroidx/paging/LoadState;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class LoadingViewHolder extends RecyclerView.ViewHolder {
        public final Group groupLoading;
        public final ImageView ivLoading;
        public final /* synthetic */ LoadMoreAdapter this$0;
        public final TextView tvNoMoreData;
        public final TextView tvRetry;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingViewHolder(@NotNull final LoadMoreAdapter loadMoreAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = loadMoreAdapter;
            this.ivLoading = (ImageView) itemView.findViewById(R$id.iv_loading);
            this.groupLoading = (Group) itemView.findViewById(R$id.group_loading);
            this.tvNoMoreData = (TextView) itemView.findViewById(R$id.tv_no_more_data);
            TextView tvRetry = (TextView) itemView.findViewById(R$id.tv_retry);
            this.tvRetry = tvRetry;
            Log.d(loadMoreAdapter.TAG, "LoadingViewHolder: " + this + "@LoadMoreAdapter " + this);
            Intrinsics.checkNotNullExpressionValue(tvRetry, "tvRetry");
            ViewExtensionsKt.setOnThrottleClickListener(tvRetry, new Function0<Unit>() { // from class: com.tmall.campus.home.commodity.adapter.LoadMoreAdapter.LoadingViewHolder.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function0<Unit> retry = loadMoreAdapter.getRetry();
                    if (retry != null) {
                        retry.invoke();
                    }
                }
            });
        }

        public final void updateLoadState(@NotNull LoadState loadState) {
            Intrinsics.checkNotNullParameter(loadState, "loadState");
            if (loadState instanceof LoadState.Loading) {
                showLoadingUI();
            } else if (loadState instanceof LoadState.NotLoading) {
                showNotLoadingUI();
            } else if (loadState instanceof LoadState.Error) {
                showErrorUI();
            }
        }

        public final void showLoadingUI() {
            TextView tvRetry = this.tvRetry;
            Intrinsics.checkNotNullExpressionValue(tvRetry, "tvRetry");
            ViewExtensionsKt.gone(tvRetry);
            TextView tvNoMoreData = this.tvNoMoreData;
            Intrinsics.checkNotNullExpressionValue(tvNoMoreData, "tvNoMoreData");
            ViewExtensionsKt.gone(tvNoMoreData);
            Group groupLoading = this.groupLoading;
            Intrinsics.checkNotNullExpressionValue(groupLoading, "groupLoading");
            ViewExtensionsKt.visible(groupLoading);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.itemView.getContext(), R$anim.anim_loading);
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            this.ivLoading.startAnimation(animationLoadAnimation);
        }

        public final void showNotLoadingUI() {
            Log.d(this.this$0.TAG, "showNotLoadingUI: ");
            Group groupLoading = this.groupLoading;
            Intrinsics.checkNotNullExpressionValue(groupLoading, "groupLoading");
            ViewExtensionsKt.gone(groupLoading);
            TextView tvRetry = this.tvRetry;
            Intrinsics.checkNotNullExpressionValue(tvRetry, "tvRetry");
            ViewExtensionsKt.gone(tvRetry);
            TextView tvNoMoreData = this.tvNoMoreData;
            Intrinsics.checkNotNullExpressionValue(tvNoMoreData, "tvNoMoreData");
            ViewExtensionsKt.visible(tvNoMoreData);
        }

        public final void showErrorUI() {
            Group groupLoading = this.groupLoading;
            Intrinsics.checkNotNullExpressionValue(groupLoading, "groupLoading");
            ViewExtensionsKt.gone(groupLoading);
            TextView tvNoMoreData = this.tvNoMoreData;
            Intrinsics.checkNotNullExpressionValue(tvNoMoreData, "tvNoMoreData");
            ViewExtensionsKt.gone(tvNoMoreData);
            TextView tvRetry = this.tvRetry;
            Intrinsics.checkNotNullExpressionValue(tvRetry, "tvRetry");
            ViewExtensionsKt.visible(tvRetry);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NotNull LoadingViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull LoadingViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        CombinedLoadStates combinedLoadStates = this.combinedLoadStates;
        if (combinedLoadStates != null) {
            viewHolder.updateLoadState(combinedLoadStates.getAppend());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public LoadingViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.footer_refresh_loading, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new LoadingViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        CombinedLoadStates combinedLoadStates = this.combinedLoadStates;
        if (combinedLoadStates != null) {
            if (!Intrinsics.areEqual(combinedLoadStates != null ? combinedLoadStates.getRefresh() : null, LoadState.Loading.INSTANCE)) {
                return 1;
            }
        }
        return 0;
    }
}
