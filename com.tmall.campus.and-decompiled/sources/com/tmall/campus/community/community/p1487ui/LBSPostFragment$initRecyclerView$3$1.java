package com.tmall.campus.community.community.p1487ui;

import androidx.recyclerview.widget.RecyclerView;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.adapter.loadState.LoadState;
import com.tmall.common.community.VideoAutoPlayManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LBSPostFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m86443d2 = {"<anonymous>", "", AdvanceSetting.NETWORK_TYPE, "Lcom/tmall/campus/ui/adapter/loadState/LoadState;", "kotlin.jvm.PlatformType", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LBSPostFragment$initRecyclerView$3$1 extends Lambda implements Function1<LoadState, Unit> {
    final /* synthetic */ LBSPostFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LBSPostFragment$initRecyclerView$3$1(LBSPostFragment lBSPostFragment) {
        super(1);
        this.this$0 = lBSPostFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(LoadState loadState) {
        invoke2(loadState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(LoadState loadState) {
        this.this$0.hideLoading();
        this.this$0.stopRefresh();
        QuickAdapterHelper quickAdapterHelper = this.this$0.adapterHelper;
        RecyclerView recyclerView = null;
        if (quickAdapterHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterHelper");
            quickAdapterHelper = null;
        }
        Intrinsics.checkNotNull(loadState);
        quickAdapterHelper.setTrailingLoadState(loadState);
        RecyclerView recyclerView2 = this.this$0.rvCommunity;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
        } else {
            recyclerView = recyclerView2;
        }
        final LBSPostFragment lBSPostFragment = this.this$0;
        recyclerView.post(new Runnable() { // from class: com.tmall.campus.community.community.ui.LBSPostFragment$initRecyclerView$3$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                LBSPostFragment$initRecyclerView$3$1.invoke$lambda$0(lBSPostFragment);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(LBSPostFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VideoAutoPlayManager videoAutoPlayManager = this$0.getVideoAutoPlayManager();
        RecyclerView recyclerView = this$0.rvCommunity;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvCommunity");
            recyclerView = null;
        }
        videoAutoPlayManager.pauseAllVideos(recyclerView);
        this$0.checkAndPlayVisibleVideo();
    }
}
