package com.tmall.campus.home.commodity.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$drawable;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.R$string;
import com.tmall.campus.home.commodity.bean.CommodityInfo;
import com.tmall.campus.home.commodity.manager.PagingManager;
import com.tmall.campus.home.main.HomeModuleType;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdShowType;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommodityAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u001b\u001cB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0010\u001a\u00020\u000e2\n\u0010\u0011\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\u001a\u0010\u0018\u001a\u00020\u000e2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fJ\u001a\u0010\u001a\u001a\u00020\u000e2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/adapter/CommodityAdapter;", "Landroidx/paging/PagingDataAdapter;", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "Lcom/tmall/campus/home/commodity/adapter/CommodityAdapter$ViewHolder;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "horizontalMargin", "", "itemGap", "itemWidth", "onItemClickListener", "Lkotlin/Function1;", "", "", "onOperatingCommodityItemClick", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setOnItemClickListener", "listener", "setOnOperationCommodityClick", "Companion", "ViewHolder", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nCommodityAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommodityAdapter.kt\ncom/tmall/campus/home/commodity/adapter/CommodityAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
public final class CommodityAdapter extends PagingDataAdapter<CommodityInfo, ViewHolder> {

    @NotNull
    public final Context context;
    public final float horizontalMargin;
    public final float itemGap;
    public final float itemWidth;

    @Nullable
    public Function1<? super String, Unit> onItemClickListener;

    @Nullable
    public Function1<? super String, Unit> onOperatingCommodityItemClick;

    @NotNull
    public static final CommodityAdapter$Companion$COMPARATOR$1 COMPARATOR = new DiffUtil.ItemCallback<CommodityInfo>() { // from class: com.tmall.campus.home.commodity.adapter.CommodityAdapter$Companion$COMPARATOR$1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(@NotNull CommodityInfo info0, @NotNull CommodityInfo info1) {
            Intrinsics.checkNotNullParameter(info0, "info0");
            Intrinsics.checkNotNullParameter(info1, "info1");
            return info0.hashCode() == info1.hashCode();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(@NotNull CommodityInfo info0, @NotNull CommodityInfo info1) {
            Intrinsics.checkNotNullParameter(info0, "info0");
            Intrinsics.checkNotNullParameter(info1, "info1");
            return info0.hashCode() == info1.hashCode();
        }
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommodityAdapter(@NotNull Context context) {
        super(COMPARATOR, null, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        float dimens = Resource.getDimens(R$dimen.dp_12);
        this.horizontalMargin = dimens;
        float dimens2 = Resource.getDimens(R$dimen.dp_11);
        this.itemGap = dimens2;
        float f = 2;
        this.itemWidth = ((DeviceUtils.INSTANCE.getScreenWidth() - (dimens * f)) - dimens2) / f;
    }

    public final void setOnItemClickListener(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onItemClickListener = listener;
    }

    public final void setOnOperationCommodityClick(@NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onOperatingCommodityItemClick = listener;
    }

    /* JADX INFO: compiled from: CommodityAdapter.kt */
    @Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001aH\u0002J\u0018\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0018\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001aH\u0002J\u0016\u0010%\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/home/commodity/adapter/CommodityAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/commodity/adapter/CommodityAdapter;Landroid/view/View;)V", "clAdContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clCommodity", "clDiscountType", "clPointGift", "clTags", "ivCommodity", "Landroid/widget/ImageView;", "ivCover", "tvDesc", "Landroid/widget/TextView;", "tvDiscountContent", "tvDiscountPrefix", "tvFlowerNum", "tvPrice", "tvSoldCount", "tvSubsidyDesc", "tvTitle", "bindAd", "", "commodityInfo", "Lcom/tmall/campus/home/commodity/bean/CommodityInfo;", "bindOperatingCommodity", "data", "bindRecommendCommodity", "position", "", "initAdLayoutParams", "adContainer", "showType", "Lcom/tmall/campus/ad/enums/AdShowType;", "splitPrice", "updateCommodity", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nCommodityAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommodityAdapter.kt\ncom/tmall/campus/home/commodity/adapter/CommodityAdapter$ViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,310:1\n1#2:311\n151#3,6:312\n*S KotlinDebug\n*F\n+ 1 CommodityAdapter.kt\ncom/tmall/campus/home/commodity/adapter/CommodityAdapter$ViewHolder\n*L\n280#1:312,6\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {

        @NotNull
        public ConstraintLayout clAdContainer;

        @NotNull
        public ConstraintLayout clCommodity;

        @NotNull
        public ConstraintLayout clDiscountType;

        @NotNull
        public ConstraintLayout clPointGift;

        @NotNull
        public ConstraintLayout clTags;

        @NotNull
        public ImageView ivCommodity;

        @NotNull
        public ImageView ivCover;
        public final /* synthetic */ CommodityAdapter this$0;

        @NotNull
        public TextView tvDesc;

        @NotNull
        public TextView tvDiscountContent;

        @NotNull
        public TextView tvDiscountPrefix;

        @NotNull
        public TextView tvFlowerNum;

        @NotNull
        public TextView tvPrice;

        @NotNull
        public TextView tvSoldCount;

        @NotNull
        public TextView tvSubsidyDesc;

        @NotNull
        public TextView tvTitle;

        /* JADX INFO: compiled from: CommodityAdapter.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AdShowType.values().length];
                try {
                    iArr[AdShowType.OPERATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AdShowType.PROGRAM.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull CommodityAdapter commodityAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = commodityAdapter;
            View viewFindViewById = itemView.findViewById(R$id.iv_cover);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.ivCover = (ImageView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.iv_commodity);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ivCommodity = (ImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.tvTitle = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R$id.tv_price);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvPrice = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R$id.tv_sold_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.tvSoldCount = (TextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R$id.tv_flower_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.tvFlowerNum = (TextView) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(R$id.tv_discount_content);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.tvDiscountContent = (TextView) viewFindViewById7;
            View viewFindViewById8 = itemView.findViewById(R$id.cl_commodity);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.clCommodity = (ConstraintLayout) viewFindViewById8;
            View viewFindViewById9 = itemView.findViewById(R$id.cl_tags);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.clTags = (ConstraintLayout) viewFindViewById9;
            View viewFindViewById10 = itemView.findViewById(R$id.cl_ad_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.clAdContainer = (ConstraintLayout) viewFindViewById10;
            View viewFindViewById11 = itemView.findViewById(R$id.cl_discount_type);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.clDiscountType = (ConstraintLayout) viewFindViewById11;
            View viewFindViewById12 = itemView.findViewById(R$id.tv_discount_prefix);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.tvDiscountPrefix = (TextView) viewFindViewById12;
            View viewFindViewById13 = itemView.findViewById(R$id.cl_point_gift);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
            this.clPointGift = (ConstraintLayout) viewFindViewById13;
            View viewFindViewById14 = itemView.findViewById(R$id.tv_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
            this.tvDesc = (TextView) viewFindViewById14;
            View viewFindViewById15 = itemView.findViewById(R$id.tv_subsidy_desc);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
            this.tvSubsidyDesc = (TextView) viewFindViewById15;
        }

        public final void updateCommodity(@NotNull CommodityInfo data, int position) {
            Intrinsics.checkNotNullParameter(data, "data");
            String type = data.getType();
            if (Intrinsics.areEqual(type, HomeModuleType.TYPE_COMMODITY_OPERATION.getModuleName())) {
                bindOperatingCommodity(data);
            } else if (Intrinsics.areEqual(type, HomeModuleType.TYPE_RECOMMEND_AD.getModuleName()) || Intrinsics.areEqual(type, HomeModuleType.TYPE_INLIST_AD.getModuleName())) {
                bindAd(data);
            } else {
                bindRecommendCommodity(data, position);
            }
        }

        public final void bindOperatingCommodity(final CommodityInfo data) {
            ViewExtensionsKt.gone(this.clCommodity);
            ViewExtensionsKt.gone(this.clAdContainer);
            ViewExtensionsKt.visible(this.ivCover);
            try {
                final CommodityAdapter commodityAdapter = this.this$0;
                ViewGroup.LayoutParams layoutParams = this.ivCover.getLayoutParams();
                String aspectRatio = data.getAspectRatio();
                if (aspectRatio != null) {
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) aspectRatio, SymbolExpUtil.SYMBOL_COLON, 0, false, 6, (Object) null);
                    String strSubstring = aspectRatio.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    int i = Integer.parseInt(strSubstring);
                    Intrinsics.checkNotNullExpressionValue(aspectRatio.substring(iIndexOf$default + 1, aspectRatio.length()), "substring(...)");
                    layoutParams.width = (int) commodityAdapter.itemWidth;
                    layoutParams.height = (int) (commodityAdapter.itemWidth * (Integer.parseInt(r3) / i));
                }
                this.ivCover.setLayoutParams(layoutParams);
                String picUrl = data.getPicUrl();
                if (picUrl != null) {
                    ImageViewExtensionsKt.load(this.ivCover, picUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : new CenterCrop(), (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                }
                View rootView = this.itemView.getRootView();
                Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
                ViewExtensionsKt.setOnThrottleClickListener(rootView, new Function0<Unit>() { // from class: com.tmall.campus.home.commodity.adapter.CommodityAdapter$ViewHolder$bindOperatingCommodity$1$3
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
                        Function1 function1;
                        String url = data.getUrl();
                        if (url != null && (function1 = commodityAdapter.onOperatingCommodityItemClick) != null) {
                            function1.invoke(url);
                        }
                        Logger logger = Logger.INSTANCE;
                        String block = BlockEnum.ITEMINFO.getBlock();
                        Integer index = data.getIndex();
                        logger.viewClick("Page_Home", block, index != null ? UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(index.intValue()), data) : null);
                    }
                });
                Logger logger = Logger.INSTANCE;
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                logger.bindExposureTag(itemView, BlockEnum.ITEMINFO.getBlock(), "tmindex" + data.getIndex(), BeanUtils.INSTANCE.beanToMap(data));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:70:0x019e  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x021e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void bindRecommendCommodity(final CommodityInfo data, final int position) {
            String subsidyDesc;
            ViewExtensionsKt.visible(this.clCommodity);
            ViewExtensionsKt.gone(this.ivCover);
            ViewExtensionsKt.gone(this.clAdContainer);
            ViewGroup.LayoutParams layoutParams = this.ivCommodity.getLayoutParams();
            layoutParams.width = (int) this.this$0.itemWidth;
            layoutParams.height = (int) this.this$0.itemWidth;
            this.ivCommodity.setLayoutParams(layoutParams);
            final CommodityAdapter commodityAdapter = this.this$0;
            String picUrl = data.getPicUrl();
            if (picUrl != null) {
                ImageViewExtensionsKt.load(this.ivCommodity, picUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.ic_default_commodity, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : (int) commodityAdapter.itemWidth, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : (int) commodityAdapter.itemWidth, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            String itemTitle = data.getItemTitle();
            if (itemTitle != null) {
                this.tvTitle.setText(itemTitle);
            }
            if (data.getReservePrice() != null) {
                splitPrice(data);
            }
            String soldQuantity = data.getSoldQuantity();
            if (soldQuantity == null || StringsKt__StringsJVMKt.isBlank(soldQuantity)) {
                ViewExtensionsKt.gone(this.tvSoldCount);
            } else {
                ViewExtensionsKt.visible(this.tvSoldCount);
                this.tvSoldCount.setText(data.getSoldQuantity());
            }
            String pointGiftQuantity = data.getPointGiftQuantity();
            if (pointGiftQuantity == null || StringsKt__StringsJVMKt.isBlank(pointGiftQuantity)) {
                ViewExtensionsKt.gone(this.tvFlowerNum);
            } else {
                ViewExtensionsKt.visible(this.tvFlowerNum);
                this.tvFlowerNum.setText(Resource.getString(R$string.flower_count, data.getPointGiftQuantity()));
            }
            List<CommodityInfo.BenefitPoint> benefitPoints = data.getBenefitPoints();
            if (benefitPoints == null || benefitPoints.isEmpty()) {
                ViewExtensionsKt.gone(this.clTags);
            } else {
                CommodityInfo.BenefitPoint benefitPoint = (CommodityInfo.BenefitPoint) CollectionsKt___CollectionsKt.firstOrNull((List) data.getBenefitPoints());
                String subsidyDesc2 = benefitPoint != null ? benefitPoint.getSubsidyDesc() : null;
                if (subsidyDesc2 != null && !StringsKt__StringsJVMKt.isBlank(subsidyDesc2)) {
                    ViewExtensionsKt.visible(this.clTags);
                    CommodityInfo.BenefitPoint benefitPoint2 = (CommodityInfo.BenefitPoint) CollectionsKt___CollectionsKt.firstOrNull((List) data.getBenefitPoints());
                    String type = benefitPoint2 != null ? benefitPoint2.getType() : null;
                    if (type != null) {
                        int iHashCode = type.hashCode();
                        if (iHashCode != 772813146) {
                            if (iHashCode != 1166678040) {
                                if (iHashCode == 1780523679 && type.equals("POINT_GIFT")) {
                                    String desc = benefitPoint2.getDesc();
                                    if (desc == null || StringsKt__StringsJVMKt.isBlank(desc) || (subsidyDesc = benefitPoint2.getSubsidyDesc()) == null || StringsKt__StringsJVMKt.isBlank(subsidyDesc)) {
                                        ViewExtensionsKt.gone(this.clTags);
                                    } else {
                                        ViewExtensionsKt.visible(this.clTags);
                                    }
                                    ViewExtensionsKt.visible(this.clPointGift);
                                    ViewExtensionsKt.gone(this.clDiscountType);
                                    this.tvDesc.setText(benefitPoint2.getDesc());
                                    this.tvSubsidyDesc.setText(benefitPoint2.getSubsidyDesc());
                                } else {
                                    ViewExtensionsKt.gone(this.clPointGift);
                                    ViewExtensionsKt.visible(this.clDiscountType);
                                    TextView textView = this.tvDiscountPrefix;
                                    Resource resource = Resource.INSTANCE;
                                    textView.setBackground(resource.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_student_exclusive_prefix));
                                    this.tvDiscountContent.setBackground(resource.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_student_exclusive));
                                    this.tvDiscountContent.setTextColor(resource.getColor(R$color.color_FF485E));
                                    this.tvDiscountPrefix.setText(benefitPoint2.getDesc());
                                    this.tvDiscountContent.setText(benefitPoint2.getSubsidyDesc());
                                }
                            } else if (type.equals("EDUCATION_DISCOUNT")) {
                                ViewExtensionsKt.gone(this.clPointGift);
                                ViewExtensionsKt.visible(this.clDiscountType);
                                TextView textView2 = this.tvDiscountPrefix;
                                Resource resource2 = Resource.INSTANCE;
                                textView2.setBackground(resource2.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_education_discount_prefix));
                                this.tvDiscountContent.setBackground(resource2.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_education_discount));
                                this.tvDiscountContent.setTextColor(resource2.getColor(R$color.cb_education_discount));
                                this.tvDiscountPrefix.setText(benefitPoint2.getDesc());
                                this.tvDiscountContent.setText(benefitPoint2.getSubsidyDesc());
                            }
                        } else if (type.equals("STUDENT_EXCLUSIVE")) {
                            ViewExtensionsKt.gone(this.clPointGift);
                            ViewExtensionsKt.visible(this.clDiscountType);
                            TextView textView3 = this.tvDiscountPrefix;
                            Resource resource3 = Resource.INSTANCE;
                            textView3.setBackground(resource3.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_student_exclusive_prefix));
                            this.tvDiscountContent.setBackground(resource3.getDrawable(com.tmall.campus.p1499ui.R$drawable.bg_student_exclusive));
                            this.tvDiscountContent.setTextColor(resource3.getColor(R$color.color_FF485E));
                            this.tvDiscountPrefix.setText(benefitPoint2.getDesc());
                            this.tvDiscountContent.setText(benefitPoint2.getSubsidyDesc());
                        }
                    }
                }
            }
            View rootView = this.itemView.getRootView();
            Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
            ViewExtensionsKt.setOnThrottleClickListener(rootView, new Function0<Unit>() { // from class: com.tmall.campus.home.commodity.adapter.CommodityAdapter$ViewHolder$bindRecommendCommodity$1$4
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
                    String url = data.getUrl();
                    if (url != null) {
                        CommodityAdapter commodityAdapter2 = commodityAdapter;
                        int i = position;
                        CommodityInfo commodityInfo = data;
                        Function1 function1 = commodityAdapter2.onItemClickListener;
                        if (function1 != null) {
                            function1.invoke(url);
                        }
                        Logger.INSTANCE.viewClick("Page_Home", BlockEnum.ITEMFLOW.getBlock(), UTDataUtil.INSTANCE.getArgsData(Integer.valueOf(i), commodityInfo));
                    }
                }
            });
            Logger logger = Logger.INSTANCE;
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            logger.bindExposureTag(itemView, BlockEnum.ITEMFLOW.getBlock(), "tmindex" + position, BeanUtils.INSTANCE.beanToMap(data));
        }

        public final void bindAd(final CommodityInfo commodityInfo) {
            String adId = commodityInfo.getAdId();
            if (adId == null || StringsKt__StringsJVMKt.isBlank(adId)) {
                return;
            }
            ViewExtensionsKt.visible(this.clAdContainer);
            ViewExtensionsKt.gone(this.ivCover);
            ViewExtensionsKt.gone(this.clCommodity);
            String adId2 = commodityInfo.getAdId();
            if (adId2 != null) {
                initAdLayoutParams(this.clAdContainer, CampusAd.INSTANCE.getAdShowType(adId2));
            }
            String adId3 = commodityInfo.getAdId();
            if (adId3 != null) {
                CampusAd.INSTANCE.show(this.this$0.context, this.clAdContainer, adId3, (32 & 8) != 0 ? null : commodityInfo.getLocation(), (32 & 16) != 0 ? null : null, (32 & 32) != 0 ? null : commodityInfo.getTakuData(), (32 & 64) != 0 ? null : new Function1<Boolean, Unit>() { // from class: com.tmall.campus.home.commodity.adapter.CommodityAdapter$ViewHolder$bindAd$2$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        if (z) {
                            ProgramConfigUtils.handleCloseStatus(AdConfigNode.INDEX_ITEM.getProgramNode(), commodityInfo.getLocation());
                        }
                        PagingManager.INSTANCE.remove(commodityInfo);
                    }
                });
            }
        }

        public final void initAdLayoutParams(ConstraintLayout adContainer, AdShowType showType) {
            float dimens;
            float dimens2;
            ViewGroup.LayoutParams layoutParams = adContainer.getLayoutParams();
            layoutParams.width = (int) this.this$0.itemWidth;
            int i = WhenMappings.$EnumSwitchMapping$0[showType.ordinal()];
            if (i == 1) {
                dimens = this.this$0.itemWidth * 25;
                dimens2 = 17.0f;
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                dimens = this.this$0.itemWidth * Resource.getDimens(R$dimen.dp_351);
                dimens2 = Resource.getDimens(R$dimen.dp_170);
            }
            layoutParams.height = (int) (dimens / dimens2);
            adContainer.setLayoutParams(layoutParams);
        }

        public final void splitPrice(CommodityInfo data) {
            String reservePrice = data.getReservePrice();
            if (reservePrice == null || StringsKt__StringsJVMKt.isBlank(reservePrice)) {
                return;
            }
            try {
                String soldQuantity = data.getSoldQuantity();
                if (soldQuantity != null && !StringsKt__StringsJVMKt.isBlank(soldQuantity)) {
                    this.tvPrice.setMaxWidth((int) UnitExtensionsKt.getCorrectDp(89));
                } else {
                    this.tvPrice.setMaxWidth((int) UnitExtensionsKt.getCorrectDp(MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES));
                }
                int length = reservePrice.length();
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (reservePrice.charAt(i) == '.') {
                        break;
                    } else {
                        i++;
                    }
                }
                SpannableString spannableString = new SpannableString(reservePrice);
                float sp = UnitExtensionsKt.getSp(10);
                float sp2 = UnitExtensionsKt.getSp(16);
                Log.d("CommodityAdapter", "splitPrice: " + i);
                if (i != -1) {
                    spannableString.setSpan(new AbsoluteSizeSpan((int) sp2), 0, i, 33);
                    spannableString.setSpan(new AbsoluteSizeSpan((int) sp), i + 1, reservePrice.length(), 33);
                } else {
                    spannableString.setSpan(new AbsoluteSizeSpan((int) sp2), 0, reservePrice.length(), 33);
                }
                this.tvPrice.setText(spannableString);
            } catch (Exception unused) {
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        CommodityInfo item = getItem(position);
        if (item != null) {
            holder.updateCommodity(item, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_commodity, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }
}
