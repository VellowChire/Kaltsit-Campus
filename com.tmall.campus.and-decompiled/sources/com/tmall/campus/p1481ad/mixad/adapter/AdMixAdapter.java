package com.tmall.campus.p1481ad.mixad.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSON;
import com.anythink.nativead.api.NativeAd;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.R$id;
import com.tmall.campus.p1481ad.R$layout;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.enums.AdModule;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1481ad.takuad.feedad.util.TakuFeedAdCacheUtil;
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

/* JADX INFO: compiled from: AdMixAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001/B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J*\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0016J\b\u0010 \u001a\u00020\u0007H\u0016J \u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\b\u0010&\u001a\u00020\u0007H\u0016J\u0010\u0010'\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0016J$\u0010(\u001a\u00020\u000e2\u0012\u0010)\u001a\u000e0*R\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0007H\u0016J$\u0010+\u001a\u000e0*R\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\u0010\u0010,\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010-\u001a\u00020\u000e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010.\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, m86443d2 = {"Lcom/tmall/campus/ad/mixad/adapter/AdMixAdapter;", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter;", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "INCREASE_COUNT", "", "isShowProgramAdTag", "", "node", "", "onItemClickListener", "Lkotlin/Function1;", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onProgramAdCloseListener", "Lkotlin/Function0;", "getOnProgramAdCloseListener", "()Lkotlin/jvm/functions/Function0;", "setOnProgramAdCloseListener", "(Lkotlin/jvm/functions/Function0;)V", "programNode", "bindData", "itemView", "Landroid/view/View;", "item", "viewType", "position", "getItemCount", "getItemView", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "getRealCount", "getRealPosition", "onBindViewHolder", "holder", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter$ViewHolder;", "onCreateViewHolder", "setAdNode", "setProgramNode", "updateProgramAdTag", "ItemViewHolder", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public class AdMixAdapter extends BaseRecyclerAdapter<AdResourceCode.ResourceData> {
    public final int INCREASE_COUNT;

    @NotNull
    public final Context context;
    public boolean isShowProgramAdTag;

    @Nullable
    public String node;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;

    @Nullable
    public Function0<Unit> onProgramAdCloseListener;

    @Nullable
    public String programNode;

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter
    public void bindData(@NotNull View itemView, @Nullable AdResourceCode.ResourceData item, int viewType, int position) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public AdMixAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.INCREASE_COUNT = 2;
        this.isShowProgramAdTag = true;
    }

    @Nullable
    public final Function1<String, Unit> getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public final void setOnItemClickListener(@Nullable Function1<? super String, Unit> function1) {
        this.onItemClickListener = function1;
    }

    @Nullable
    public final Function0<Unit> getOnProgramAdCloseListener() {
        return this.onProgramAdCloseListener;
    }

    public final void setOnProgramAdCloseListener(@Nullable Function0<Unit> function0) {
        this.onProgramAdCloseListener = function0;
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
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        return imageView;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getData().size() > 1 ? getData().size() + this.INCREASE_COUNT : getData().size();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public BaseRecyclerAdapter<AdResourceCode.ResourceData>.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(this.context).inflate(R$layout.item_mix_view, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ItemViewHolder(this, viewInflate);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseRecyclerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull BaseRecyclerAdapter<AdResourceCode.ResourceData>.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ItemViewHolder) {
            ((ItemViewHolder) holder).updateItemView(getData().get(getRealPosition(position)), position);
        }
    }

    /* JADX INFO: compiled from: AdMixAdapter.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u000e0\u0001R\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u000eR\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/ad/mixad/adapter/AdMixAdapter$ItemViewHolder;", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter$ViewHolder;", "Lcom/tmall/campus/ui/base/BaseRecyclerAdapter;", "Lcom/tmall/campus/ad/bean/AdResourceCode$ResourceData;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/ad/mixad/adapter/AdMixAdapter;Landroid/view/View;)V", "llMix", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "updateItemView", "", "adResource", "position", "", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nAdMixAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdMixAdapter.kt\ncom/tmall/campus/ad/mixad/adapter/AdMixAdapter$ItemViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,173:1\n1#2:174\n*E\n"})
    public final class ItemViewHolder extends BaseRecyclerAdapter<AdResourceCode.ResourceData>.ViewHolder {
        public final LinearLayout llMix;
        public final /* synthetic */ AdMixAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(@NotNull AdMixAdapter adMixAdapter, View itemView) {
            super(adMixAdapter, itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = adMixAdapter;
            this.llMix = (LinearLayout) itemView.findViewById(R$id.ll_mix);
        }

        public final void updateItemView(@Nullable final AdResourceCode.ResourceData adResource, final int position) {
            if ((adResource != null ? adResource.getUbixData() : null) == null) {
                if ((adResource != null ? adResource.getTakuAdData() : null) == null) {
                    ImageView imageView = new ImageView(this.this$0.context);
                    imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    this.llMix.addView(imageView);
                    if (adResource != null) {
                        final AdMixAdapter adMixAdapter = this.this$0;
                        String url = adResource.getUrl();
                        if (url != null) {
                            ImageViewExtensionsKt.load(imageView, url, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                        }
                        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ad.mixad.adapter.AdMixAdapter$ItemViewHolder$updateItemView$1$2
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
                                String route = adResource.getRoute();
                                if (route != null && (onItemClickListener = adMixAdapter.getOnItemClickListener()) != null) {
                                    onItemClickListener.invoke(route);
                                }
                                String str = adMixAdapter.node;
                                if (str != null) {
                                    AdResourceCode.ResourceData resourceData = adResource;
                                    AdMixAdapter adMixAdapter2 = adMixAdapter;
                                    int i = position;
                                    AdResourceCode.ResourceData resourceData2 = adResource;
                                    if (Intrinsics.areEqual(str, AdNode.GIRDLE.getNode())) {
                                        String jSONString = JSON.toJSONString(resourceData);
                                        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                                        com.tmall.campus.p1481ad.miaozhen.ViewExtensionsKt.reportMiaoZhenClick(3305, jSONString, resourceData.getMiaozhenActivityId(), resourceData.getMiaozhenSpid(), resourceData.getMiaozhenStatistics());
                                        Logger.INSTANCE.viewClick(AdModule.GRIDLE_ADS.getModule(), BlockEnum.GRIDLE_ADS_OPEN_DETAIL.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(adMixAdapter2.getRealPosition(i)), resourceData2));
                                        return;
                                    }
                                    if (Intrinsics.areEqual(str, AdNode.MEMBER.getNode())) {
                                        Logger.INSTANCE.viewClick(AdModule.MEMBERCODE_ADS.getModule(), BlockEnum.MEMBERCODE_ADS_OPEN_DETAIL.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(adMixAdapter2.getRealPosition(i)), resourceData2));
                                        return;
                                    }
                                    if (Intrinsics.areEqual(str, AdNode.RECOMMAND.getNode())) {
                                        Logger.INSTANCE.viewClick(AdModule.AD_ITEMINFO_PAGE.getModule(), BlockEnum.AD_ITEMINFO_PAGE_OPEN_DETAIL.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(adMixAdapter2.getRealPosition(i)), resourceData2));
                                        return;
                                    }
                                    if (Intrinsics.areEqual(str, AdNode.INLIST.getNode())) {
                                        Logger.INSTANCE.viewClick(AdModule.AD_ITEMFLOW_PAGE.getModule(), BlockEnum.AD_ITEMFLOW_PAGE_OPEN_DETAIL.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(adMixAdapter2.getRealPosition(i)), resourceData2));
                                        return;
                                    }
                                    Logger.INSTANCE.viewClick(AdModule.OPERATE_AD_BANNER.getModule() + '_' + adMixAdapter2.node, BlockEnum.OPERATE_AD_BANNER_DETAIL.getBlock() + '_' + adMixAdapter2.node, UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(adMixAdapter2.getRealPosition(i)), resourceData2));
                                }
                            }
                        });
                        String str = adMixAdapter.node;
                        if (str != null) {
                            if (Intrinsics.areEqual(str, AdNode.GIRDLE.getNode())) {
                                Logger logger = Logger.INSTANCE;
                                View itemView = this.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                logger.bindExposureTag(itemView, BlockEnum.GRIDLE_ADS.getBlock(), "tmindex" + adMixAdapter.getRealPosition(position), BeanUtils.INSTANCE.beanToMap(adResource));
                                return;
                            }
                            if (Intrinsics.areEqual(str, AdNode.MEMBER.getNode())) {
                                Logger logger2 = Logger.INSTANCE;
                                View itemView2 = this.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                                logger2.bindExposureTag(itemView2, BlockEnum.MEMBERCODE_ADS_OPEN.getBlock(), "tmindex" + adMixAdapter.getRealPosition(position), BeanUtils.INSTANCE.beanToMap(adResource));
                                return;
                            }
                            if (Intrinsics.areEqual(str, AdNode.RECOMMAND.getNode())) {
                                Logger logger3 = Logger.INSTANCE;
                                View itemView3 = this.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                                logger3.bindExposureTag(itemView3, BlockEnum.AD_ITEMINFO_PAGE_OPEN.getBlock(), "tmindex" + adMixAdapter.getRealPosition(position), BeanUtils.INSTANCE.beanToMap(adResource));
                                return;
                            }
                            if (Intrinsics.areEqual(str, AdNode.INLIST.getNode())) {
                                Logger logger4 = Logger.INSTANCE;
                                View itemView4 = this.itemView;
                                Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
                                logger4.bindExposureTag(itemView4, BlockEnum.AD_ITEMFLOW_PAGE_OPEN.getBlock(), "tmindex" + adMixAdapter.getRealPosition(position), BeanUtils.INSTANCE.beanToMap(adResource));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            boolean z = true;
            if ((position == 0 || position == (this.this$0.getData().size() + this.this$0.INCREASE_COUNT) - 1) && this.this$0.getData().size() != 1) {
                z = false;
            }
            boolean z2 = z;
            TakuFeedAdCacheUtil takuFeedAdCacheUtil = TakuFeedAdCacheUtil.INSTANCE;
            Context context = this.this$0.context;
            LinearLayout llMix = this.llMix;
            Intrinsics.checkNotNullExpressionValue(llMix, "llMix");
            NativeAd takuAdData = adResource.getTakuAdData();
            String str2 = this.this$0.programNode;
            boolean z3 = this.this$0.isShowProgramAdTag;
            final AdMixAdapter adMixAdapter2 = this.this$0;
            takuFeedAdCacheUtil.showAd(context, llMix, takuAdData, str2, z3, z2, new Function0<Unit>() { // from class: com.tmall.campus.ad.mixad.adapter.AdMixAdapter$ItemViewHolder$updateItemView$2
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
                    Function0<Unit> onProgramAdCloseListener = adMixAdapter2.getOnProgramAdCloseListener();
                    if (onProgramAdCloseListener != null) {
                        onProgramAdCloseListener.invoke();
                    }
                }
            });
        }
    }

    public final void setProgramNode(@Nullable String programNode) {
        this.programNode = programNode;
    }

    public final void setAdNode(@Nullable String node) {
        this.node = node;
    }

    public final void updateProgramAdTag(boolean isShowProgramAdTag) {
        this.isShowProgramAdTag = isShowProgramAdTag;
    }
}
