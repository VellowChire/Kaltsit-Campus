package com.tmall.campus.community.community.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseRecyclerAdapter;
import com.tmall.campus.p1499ui.bean.PartnerSquareBannerResourceCode;
import com.tmall.campus.p1499ui.util.BannerUtil;
import com.tmall.campus.route.INavigator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FindTabBannerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J(\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J \u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/community/community/adapter/FindTabBannerAdapter;", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter;", "Lcom/tmall/campus/ui/bean/PartnerSquareBannerResourceCode$BannerInfo;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "navigator", "Lcom/tmall/campus/route/INavigator;", "getNavigator", "()Lcom/tmall/campus/route/INavigator;", "navigator$delegate", "Lkotlin/Lazy;", "bindData", "", "itemView", "Landroid/view/View;", "item", "viewType", "", "position", "getItemCount", "getItemView", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "getRealCount", "getRealPosition", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nFindTabBannerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FindTabBannerAdapter.kt\ncom/tmall/campus/community/community/adapter/FindTabBannerAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class FindTabBannerAdapter extends BaseRecyclerAdapter<PartnerSquareBannerResourceCode.BannerInfo> {

    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: navigator$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy navigator;

    public FindTabBannerAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.navigator = LazyKt__LazyJVMKt.lazy(new Function0<INavigator>() { // from class: com.tmall.campus.community.community.adapter.FindTabBannerAdapter$navigator$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final INavigator invoke() {
                return (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final INavigator getNavigator() {
        return (INavigator) this.navigator.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public int getRealCount() {
        return getData().size();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public int getRealPosition(int position) {
        return BannerUtil.INSTANCE.getRealPosition(true, position, getData().size());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    @NotNull
    public View getItemView(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ImageView imageView = new ImageView(parent.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return imageView;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public void bindData(@NotNull View itemView, @NotNull final PartnerSquareBannerResourceCode.BannerInfo item, int viewType, int position) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        String picUrl = item.getPicUrl();
        if (picUrl != null) {
            View rootView = itemView.getRootView();
            ImageView imageView = rootView instanceof ImageView ? (ImageView) rootView : null;
            if (imageView != null) {
                ImageViewExtensionsKt.load(imageView, picUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
        }
        View rootView2 = itemView.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView2, "getRootView(...)");
        ViewExtensionsKt.setOnThrottleClickListener(rootView2, new Function0<Unit>() { // from class: com.tmall.campus.community.community.adapter.FindTabBannerAdapter$bindData$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                FindTabBannerAdapter findTabBannerAdapter;
                INavigator navigator;
                String jumpUrl = item.getJumpUrl();
                if (jumpUrl == null || (navigator = (findTabBannerAdapter = this).getNavigator()) == null) {
                    return;
                }
                Context context = findTabBannerAdapter.context;
                Uri uri = Uri.parse(jumpUrl);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                navigator.openPage(context, uri);
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getData().size() > 1 ? getData().size() + 2 : getData().size();
    }
}
