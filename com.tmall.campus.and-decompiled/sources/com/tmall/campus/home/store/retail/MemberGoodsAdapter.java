package com.tmall.campus.home.store.retail;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.R$string;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MemberGoodsAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\t\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002'(B\u0007¢\u0006\u0004\b%\u0010&J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R6\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/MemberGoodsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "getItemLayoutResId", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "getItemCount", "Landroid/widget/TextView;", "textView", "calculateDisplay", "(Landroid/widget/TextView;)V", "", "isTextFullyVisible", "(Landroid/widget/TextView;)Z", "Lkotlin/Function2;", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPriceItem;", "onStoreOperateItemClick", "Lkotlin/jvm/functions/Function2;", "getOnStoreOperateItemClick", "()Lkotlin/jvm/functions/Function2;", "setOnStoreOperateItemClick", "(Lkotlin/jvm/functions/Function2;)V", "", "data", "Ljava/util/List;", "dataSize", "Ljava/lang/Integer;", "<init>", "()V", "Companion", "StoreMemberGoodsHolder", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class MemberGoodsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    @NotNull
    public final List<StoreOperateResourceCode.MembershipPriceItem> data = new ArrayList();

    @Nullable
    public Integer dataSize;

    @Nullable
    public Function2<? super StoreOperateResourceCode.MembershipPriceItem, ? super Integer, Unit> onStoreOperateItemClick;

    @Nullable
    public final Function2<StoreOperateResourceCode.MembershipPriceItem, Integer, Unit> getOnStoreOperateItemClick() {
        return this.onStoreOperateItemClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(getItemLayoutResId(), parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new StoreMemberGoodsHolder(this, viewInflate);
    }

    private final int getItemLayoutResId() {
        Integer num = this.dataSize;
        return (num != null && num.intValue() == 1) ? R$layout.item_store_member_goods_single : R$layout.item_store_member_goods;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.setIsRecyclable(false);
        StoreMemberGoodsHolder storeMemberGoodsHolder = holder instanceof StoreMemberGoodsHolder ? (StoreMemberGoodsHolder) holder : null;
        StoreOperateResourceCode.MembershipPriceItem membershipPriceItem = this.data.get(position);
        if (membershipPriceItem != null) {
            if (storeMemberGoodsHolder != null) {
                storeMemberGoodsHolder.bindData(membershipPriceItem, position);
            }
            Logger logger = Logger.INSTANCE;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            logger.bindExposureTag(itemView, BlockEnum.STOREMODULE_MEMBER.getBlock(), "tmindex" + position, BeanUtils.INSTANCE.beanToMap(membershipPriceItem));
        }
    }

    /* JADX INFO: compiled from: MemberGoodsAdapter.kt */
    @Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u000eH\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/MemberGoodsAdapter$StoreMemberGoodsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/store/retail/MemberGoodsAdapter;Landroid/view/View;)V", "ivGoods", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "tvGoodsTitle", "Landroid/widget/TextView;", "tvOfferTag", "tvOriginalPrice", "tvReceivePrice", "bindData", "", "priceItem", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPriceItem;", "position", "", "calItemWidth", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nMemberGoodsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberGoodsAdapter.kt\ncom/tmall/campus/home/store/retail/MemberGoodsAdapter$StoreMemberGoodsHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
    public final class StoreMemberGoodsHolder extends RecyclerView.ViewHolder {
        public final ImageView ivGoods;
        public final /* synthetic */ MemberGoodsAdapter this$0;
        public final TextView tvGoodsTitle;
        public final TextView tvOfferTag;
        public final TextView tvOriginalPrice;
        public final TextView tvReceivePrice;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StoreMemberGoodsHolder(@NotNull MemberGoodsAdapter memberGoodsAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = memberGoodsAdapter;
            this.ivGoods = (ImageView) itemView.findViewById(R$id.iv_goods);
            this.tvGoodsTitle = (TextView) itemView.findViewById(R$id.tv_goods_title);
            this.tvReceivePrice = (TextView) itemView.findViewById(R$id.tv_received_price);
            this.tvOriginalPrice = (TextView) itemView.findViewById(R$id.tv_goods_original_price);
            this.tvOfferTag = (TextView) itemView.findViewById(R$id.tv_offer_tag);
        }

        public final void bindData(@NotNull final StoreOperateResourceCode.MembershipPriceItem priceItem, final int position) {
            Intrinsics.checkNotNullParameter(priceItem, "priceItem");
            String picUrl = priceItem.getPicUrl();
            if (picUrl != null && picUrl.length() != 0) {
                ImageView imageView = this.ivGoods;
                FitCenter fitCenter = new FitCenter();
                Intrinsics.checkNotNull(imageView);
                ImageViewExtensionsKt.load(imageView, picUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 10 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : fitCenter, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            String itemTitle = priceItem.getItemTitle();
            if (itemTitle != null) {
                this.tvGoodsTitle.setText(itemTitle);
            }
            String promotionPrice = priceItem.getPromotionPrice();
            if (promotionPrice != null) {
                this.tvReceivePrice.setText(promotionPrice);
            }
            String ordinaryPrice = priceItem.getOrdinaryPrice();
            if (ordinaryPrice != null) {
                MemberGoodsAdapter memberGoodsAdapter = this.this$0;
                this.tvOriginalPrice.setText(Resource.getString(R$string.store_membership_origin_price, ordinaryPrice));
                TextView tvOriginalPrice = this.tvOriginalPrice;
                Intrinsics.checkNotNullExpressionValue(tvOriginalPrice, "tvOriginalPrice");
                memberGoodsAdapter.calculateDisplay(tvOriginalPrice);
                TextView tvOriginalPrice2 = this.tvOriginalPrice;
                Intrinsics.checkNotNullExpressionValue(tvOriginalPrice2, "tvOriginalPrice");
                TextViewExtensionsKt.addStrikeThrough(tvOriginalPrice2);
            }
            String discountDesc = priceItem.getDiscountDesc();
            if (discountDesc == null || discountDesc.length() == 0) {
                TextView tvOfferTag = this.tvOfferTag;
                Intrinsics.checkNotNullExpressionValue(tvOfferTag, "tvOfferTag");
                ViewExtensionsKt.gone(tvOfferTag);
            } else {
                this.tvOfferTag.setText(discountDesc);
                TextView tvOfferTag2 = this.tvOfferTag;
                Intrinsics.checkNotNullExpressionValue(tvOfferTag2, "tvOfferTag");
                ViewExtensionsKt.visible(tvOfferTag2);
            }
            calItemWidth();
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            final MemberGoodsAdapter memberGoodsAdapter2 = this.this$0;
            ViewExtensionsKt.setOnThrottleClickListener(itemView, new Function0<Unit>() { // from class: com.tmall.campus.home.store.retail.MemberGoodsAdapter$StoreMemberGoodsHolder$bindData$4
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
                    Function2<StoreOperateResourceCode.MembershipPriceItem, Integer, Unit> onStoreOperateItemClick = memberGoodsAdapter2.getOnStoreOperateItemClick();
                    if (onStoreOperateItemClick != null) {
                        onStoreOperateItemClick.mo86887invoke(priceItem, Integer.valueOf(position));
                    }
                }
            });
        }

        public final void calItemWidth() {
            int screenWidth = DeviceUtils.INSTANCE.getScreenWidth() - AppInfo.getAppContext().getResources().getDimensionPixelSize(this.this$0.getItemCount() > 3 ? R$dimen.dp_36 : R$dimen.dp_48);
            int size = this.this$0.data.size();
            int i = (int) (screenWidth / (size <= 3 ? size : 3.25f));
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = i;
            this.itemView.setLayoutParams(layoutParams2);
            this.itemView.requestLayout();
        }
    }

    public final void calculateDisplay(final TextView textView) {
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.home.store.retail.MemberGoodsAdapter.calculateDisplay.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                textView.setVisibility(MemberGoodsAdapter.this.isTextFullyVisible(textView) ? 0 : 8);
                textView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    public final boolean isTextFullyVisible(TextView textView) {
        Layout layout = textView.getLayout();
        return layout != null && layout.getEllipsisCount(0) == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }
}
