package com.tmall.campus.p1481ad;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.enums.AdModule;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseRecyclerAdapter;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BannerUtil;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdBannerAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J*\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0005H\u0016J \u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u001d\u001a\u00020\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/ad/AdBannerAdapter;", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter;", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "()V", "INCREASE_COUNT", "", "node", "", "onItemClickListener", "Lkotlin/Function1;", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "bindData", "itemView", "Landroid/view/View;", "item", "viewType", "position", "getItemCount", "getItemView", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "getRealCount", "getRealPosition", "setAdNode", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAdBannerAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdBannerAdapter.kt\ncom/tmall/campus/ad/AdBannerAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
public class AdBannerAdapter extends BaseRecyclerAdapter<AdResourceCode.ResourceData> {
    public final int INCREASE_COUNT = 2;

    @Nullable
    public String node;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;

    @Nullable
    public final Function1<String, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public int getRealCount() {
        return getData().size();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public int getRealPosition(int position) {
        return BannerUtil.INSTANCE.getRealPosition(true, position, getData().size());
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getData().size() > 1 ? getData().size() + this.INCREASE_COUNT : getData().size();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    @NotNull
    public View getItemView(@NotNull LayoutInflater inflater, @NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        ImageView imageView = new ImageView(parent.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        return imageView;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public void bindData(@NotNull View itemView, @Nullable final AdResourceCode.ResourceData item, int viewType, final int position) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (item != null) {
            String url = item.getUrl();
            if (url != null) {
                View rootView = itemView.getRootView();
                ImageView imageView = rootView instanceof ImageView ? (ImageView) rootView : null;
                if (imageView != null) {
                    ImageViewExtensionsKt.load(imageView, url, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
            }
            View rootView2 = itemView.getRootView();
            Intrinsics.checkNotNullExpressionValue(rootView2, "getRootView(...)");
            ViewExtensionsKt.setOnThrottleClickListener(rootView2, new Function0<Unit>() { // from class: com.tmall.campus.ad.AdBannerAdapter$bindData$1$2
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
                    Function1<String, Unit> onItemClickListener;
                    String route = item.getRoute();
                    if (route != null && (onItemClickListener = this.getOnItemClickListener()) != null) {
                        onItemClickListener.invoke(route);
                    }
                    String str = this.node;
                    if (str != null) {
                        AdBannerAdapter adBannerAdapter = this;
                        int i = position;
                        AdResourceCode.ResourceData resourceData = item;
                        if (Intrinsics.areEqual(str, AdNode.GIRDLE.getNode())) {
                            Logger.INSTANCE.viewClick(AdModule.GRIDLE_ADS.getModule(), BlockEnum.GRIDLE_ADS_OPEN_DETAIL.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(adBannerAdapter.getRealPosition(i)), resourceData));
                            return;
                        }
                        if (Intrinsics.areEqual(str, AdNode.MEMBER.getNode())) {
                            Logger.INSTANCE.viewClick(AdModule.MEMBERCODE_ADS.getModule(), BlockEnum.MEMBERCODE_ADS_OPEN_DETAIL.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(adBannerAdapter.getRealPosition(i)), resourceData));
                            return;
                        }
                        if (Intrinsics.areEqual(str, AdNode.RECOMMAND.getNode())) {
                            Logger.INSTANCE.viewClick(AdModule.AD_ITEMINFO_PAGE.getModule(), BlockEnum.AD_ITEMINFO_PAGE_OPEN_DETAIL.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(adBannerAdapter.getRealPosition(i)), resourceData));
                            return;
                        }
                        if (Intrinsics.areEqual(str, AdNode.INLIST.getNode())) {
                            Logger.INSTANCE.viewClick(AdModule.AD_ITEMFLOW_PAGE.getModule(), BlockEnum.AD_ITEMFLOW_PAGE_OPEN_DETAIL.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(adBannerAdapter.getRealPosition(i)), resourceData));
                            return;
                        }
                        Logger.INSTANCE.viewClick(AdModule.OPERATE_AD_BANNER.getModule() + '_' + adBannerAdapter.node, BlockEnum.OPERATE_AD_BANNER_DETAIL.getBlock() + '_' + adBannerAdapter.node, UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(adBannerAdapter.getRealPosition(i)), resourceData));
                    }
                }
            });
            String str = this.node;
            if (str != null) {
                if (Intrinsics.areEqual(str, AdNode.GIRDLE.getNode())) {
                    Logger.INSTANCE.bindExposureTag(itemView, BlockEnum.GRIDLE_ADS.getBlock(), "tmindex" + getRealPosition(position), BeanUtils.INSTANCE.beanToMap(item));
                    return;
                }
                if (Intrinsics.areEqual(str, AdNode.MEMBER.getNode())) {
                    Logger.INSTANCE.bindExposureTag(itemView, BlockEnum.MEMBERCODE_ADS_OPEN.getBlock(), "tmindex" + getRealPosition(position), BeanUtils.INSTANCE.beanToMap(item));
                    return;
                }
                if (Intrinsics.areEqual(str, AdNode.RECOMMAND.getNode())) {
                    Logger.INSTANCE.bindExposureTag(itemView, BlockEnum.AD_ITEMINFO_PAGE_OPEN.getBlock(), "tmindex" + getRealPosition(position), BeanUtils.INSTANCE.beanToMap(item));
                    return;
                }
                if (Intrinsics.areEqual(str, AdNode.INLIST.getNode())) {
                    Logger.INSTANCE.bindExposureTag(itemView, BlockEnum.AD_ITEMFLOW_PAGE_OPEN.getBlock(), "tmindex" + getRealPosition(position), BeanUtils.INSTANCE.beanToMap(item));
                    return;
                }
                Logger.INSTANCE.bindExposureTag(itemView, BlockEnum.OPERATE_AD_BANNER_OPEN.getBlock() + '_' + this.node, "tmindex" + getRealPosition(position), BeanUtils.INSTANCE.beanToMap(item));
            }
        }
    }

    public final void setAdNode(@Nullable String node) {
        this.node = node;
    }
}
