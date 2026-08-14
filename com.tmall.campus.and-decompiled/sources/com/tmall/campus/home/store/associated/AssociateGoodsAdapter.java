package com.tmall.campus.home.store.associated;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.anythink.core.p212d.p214b.C5255e;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.R$string;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.associated.AssociatedStoreList;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.extensions.TextViewExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AssociateGoodsAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u001e\u0010\u0013\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/home/store/associated/AssociateGoodsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tmall/campus/home/store/associated/AssociateGoodsAdapter$ViewHolder;", "()V", "data", "", "Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStoreItem;", "storeJumpUrl", "", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setData", "", "ViewHolder", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AssociateGoodsAdapter extends RecyclerView.Adapter<ViewHolder> {

    @NotNull
    public final List<AssociatedStoreList.AssociatedStoreItem> data = new ArrayList();

    @Nullable
    public String storeJumpUrl;

    public final void setData(@NotNull List<AssociatedStoreList.AssociatedStoreItem> data, @Nullable String storeJumpUrl) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data.clear();
        this.data.addAll(data);
        this.storeJumpUrl = storeJumpUrl;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_associate_goods, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindData(this.data.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    /* JADX INFO: compiled from: AssociateGoodsAdapter.kt */
    @Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0007*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/home/store/associated/AssociateGoodsAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tmall/campus/home/store/associated/AssociateGoodsAdapter;Landroid/view/View;)V", "ivGoods", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "maskView", "tvGoodsTitle", "Landroid/widget/TextView;", "tvOriginalPrice", "tvPlaceholder", "tvPrice", "tvPromotion", "bindData", "", "item", "Lcom/tmall/campus/home/store/associated/AssociatedStoreList$AssociatedStoreItem;", "setGoodsPrice", "textView", C5255e.a.f18114h, "", "showPrice", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final ImageView ivGoods;
        public final View maskView;
        public final /* synthetic */ AssociateGoodsAdapter this$0;
        public final TextView tvGoodsTitle;
        public final TextView tvOriginalPrice;
        public final TextView tvPlaceholder;
        public final TextView tvPrice;
        public final TextView tvPromotion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull final AssociateGoodsAdapter associateGoodsAdapter, final View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = associateGoodsAdapter;
            this.ivGoods = (ImageView) itemView.findViewById(R$id.iv_goods);
            this.tvGoodsTitle = (TextView) itemView.findViewById(R$id.tv_goods_name);
            this.tvPromotion = (TextView) itemView.findViewById(R$id.tv_promotion);
            this.tvPrice = (TextView) itemView.findViewById(R$id.tv_price);
            this.tvOriginalPrice = (TextView) itemView.findViewById(R$id.tv_original_price);
            this.maskView = itemView.findViewById(R$id.view_mask);
            this.tvPlaceholder = (TextView) itemView.findViewById(R$id.tv_goods_placeholder);
            ViewExtensionsKt.setOnThrottleClickListener(itemView, new Function0<Unit>() { // from class: com.tmall.campus.home.store.associated.AssociateGoodsAdapter.ViewHolder.1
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
                    String str = associateGoodsAdapter.storeJumpUrl;
                    if (str != null) {
                        NavigatorHelperKt.openUrl(itemView, str);
                    }
                }
            });
        }

        public final void bindData(@NotNull AssociatedStoreList.AssociatedStoreItem item) {
            Unit unit;
            Intrinsics.checkNotNullParameter(item, "item");
            String img = item.getImg();
            if (img == null || img.length() == 0) {
                ImageView ivGoods = this.ivGoods;
                Intrinsics.checkNotNullExpressionValue(ivGoods, "ivGoods");
                ViewExtensionsKt.gone(ivGoods);
                View maskView = this.maskView;
                Intrinsics.checkNotNullExpressionValue(maskView, "maskView");
                ViewExtensionsKt.visible(maskView);
                TextView tvPlaceholder = this.tvPlaceholder;
                Intrinsics.checkNotNullExpressionValue(tvPlaceholder, "tvPlaceholder");
                ViewExtensionsKt.visible(tvPlaceholder);
                this.tvPlaceholder.setText(item.getName());
            } else {
                ImageView ivGoods2 = this.ivGoods;
                Intrinsics.checkNotNullExpressionValue(ivGoods2, "ivGoods");
                ViewExtensionsKt.visible(ivGoods2);
                View maskView2 = this.maskView;
                Intrinsics.checkNotNullExpressionValue(maskView2, "maskView");
                ViewExtensionsKt.gone(maskView2);
                TextView tvPlaceholder2 = this.tvPlaceholder;
                Intrinsics.checkNotNullExpressionValue(tvPlaceholder2, "tvPlaceholder");
                ViewExtensionsKt.gone(tvPlaceholder2);
                ImageView ivGoods3 = this.ivGoods;
                Intrinsics.checkNotNullExpressionValue(ivGoods3, "ivGoods");
                ImageViewExtensionsKt.load(ivGoods3, item.getImg(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            String name = item.getName();
            Unit unit2 = null;
            if (name != null) {
                TextView tvGoodsTitle = this.tvGoodsTitle;
                Intrinsics.checkNotNullExpressionValue(tvGoodsTitle, "tvGoodsTitle");
                ViewExtensionsKt.visible(tvGoodsTitle);
                this.tvGoodsTitle.setText(name);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                TextView tvGoodsTitle2 = this.tvGoodsTitle;
                Intrinsics.checkNotNullExpressionValue(tvGoodsTitle2, "tvGoodsTitle");
                ViewExtensionsKt.gone(tvGoodsTitle2);
            }
            String detailDesc = item.getDetailDesc();
            if (detailDesc != null) {
                TextView tvPromotion = this.tvPromotion;
                Intrinsics.checkNotNullExpressionValue(tvPromotion, "tvPromotion");
                ViewExtensionsKt.visible(tvPromotion);
                this.tvPromotion.setText(detailDesc);
                unit2 = Unit.INSTANCE;
            }
            if (unit2 == null) {
                TextView tvPromotion2 = this.tvPromotion;
                Intrinsics.checkNotNullExpressionValue(tvPromotion2, "tvPromotion");
                ViewExtensionsKt.gone(tvPromotion2);
            }
            showPrice(item);
        }

        public final void showPrice(AssociatedStoreList.AssociatedStoreItem item) {
            String originalPrice;
            String price = item.getPrice();
            if (price != null && !StringsKt__StringsJVMKt.isBlank(price) && (originalPrice = item.getOriginalPrice()) != null && !StringsKt__StringsJVMKt.isBlank(originalPrice)) {
                if (!Intrinsics.areEqual(item.getPrice(), item.getOriginalPrice())) {
                    TextView tvPrice = this.tvPrice;
                    Intrinsics.checkNotNullExpressionValue(tvPrice, "tvPrice");
                    ViewExtensionsKt.visible(tvPrice);
                    TextView tvOriginalPrice = this.tvOriginalPrice;
                    Intrinsics.checkNotNullExpressionValue(tvOriginalPrice, "tvOriginalPrice");
                    ViewExtensionsKt.visible(tvOriginalPrice);
                    this.tvPrice.setGravity(GravityCompat.END);
                    TextView tvPrice2 = this.tvPrice;
                    Intrinsics.checkNotNullExpressionValue(tvPrice2, "tvPrice");
                    setGoodsPrice(tvPrice2, Resource.getString(R$string.store_membership_origin_price, item.getPrice()));
                    this.tvOriginalPrice.setText(Resource.getString(R$string.store_membership_origin_price, item.getOriginalPrice()));
                    TextView tvOriginalPrice2 = this.tvOriginalPrice;
                    Intrinsics.checkNotNullExpressionValue(tvOriginalPrice2, "tvOriginalPrice");
                    TextViewExtensionsKt.addStrikeThrough(tvOriginalPrice2);
                    return;
                }
                TextView tvPrice3 = this.tvPrice;
                Intrinsics.checkNotNullExpressionValue(tvPrice3, "tvPrice");
                ViewExtensionsKt.visible(tvPrice3);
                TextView tvOriginalPrice3 = this.tvOriginalPrice;
                Intrinsics.checkNotNullExpressionValue(tvOriginalPrice3, "tvOriginalPrice");
                ViewExtensionsKt.gone(tvOriginalPrice3);
                TextView tvPrice4 = this.tvPrice;
                Intrinsics.checkNotNullExpressionValue(tvPrice4, "tvPrice");
                setGoodsPrice(tvPrice4, Resource.getString(R$string.store_membership_origin_price, item.getPrice()));
                this.tvPrice.setGravity(17);
                return;
            }
            String originalPrice2 = item.getOriginalPrice();
            if (originalPrice2 != null && !StringsKt__StringsJVMKt.isBlank(originalPrice2)) {
                TextView tvPrice5 = this.tvPrice;
                Intrinsics.checkNotNullExpressionValue(tvPrice5, "tvPrice");
                ViewExtensionsKt.visible(tvPrice5);
                TextView tvOriginalPrice4 = this.tvOriginalPrice;
                Intrinsics.checkNotNullExpressionValue(tvOriginalPrice4, "tvOriginalPrice");
                ViewExtensionsKt.gone(tvOriginalPrice4);
                TextView tvPrice6 = this.tvPrice;
                Intrinsics.checkNotNullExpressionValue(tvPrice6, "tvPrice");
                setGoodsPrice(tvPrice6, Resource.getString(R$string.store_membership_origin_price, item.getOriginalPrice()));
                this.tvPrice.setGravity(17);
                return;
            }
            TextView tvPrice7 = this.tvPrice;
            Intrinsics.checkNotNullExpressionValue(tvPrice7, "tvPrice");
            ViewExtensionsKt.gone(tvPrice7);
            TextView tvOriginalPrice5 = this.tvOriginalPrice;
            Intrinsics.checkNotNullExpressionValue(tvOriginalPrice5, "tvOriginalPrice");
            ViewExtensionsKt.gone(tvOriginalPrice5);
        }

        public final void setGoodsPrice(TextView textView, String price) {
            SpannableString spannableString = new SpannableString(price);
            spannableString.setSpan(new AbsoluteSizeSpan(10, true), 0, 1, 33);
            spannableString.setSpan(new AbsoluteSizeSpan(12, true), 1, price.length(), 33);
            textView.setText(spannableString);
        }
    }
}
