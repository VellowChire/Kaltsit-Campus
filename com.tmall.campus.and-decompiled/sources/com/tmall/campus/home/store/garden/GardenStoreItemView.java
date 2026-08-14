package com.tmall.campus.home.store.garden;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$drawable;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.StoreUIExtensionsKt;
import com.tmall.campus.home.store.garden.GardenStoreList;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GardenStoreItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\nJ\b\u0010\u0013\u001a\u00020\u0012H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/store/garden/GardenStoreItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "Lcom/tmall/campus/home/store/garden/GardenStoreList$GardenStoreInfo;", "ivCoupon", "Landroidx/appcompat/widget/AppCompatImageView;", "ivStore", "tvPromotion", "Landroid/widget/TextView;", "tvStoreName", "setData", "", "updateView", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nGardenStoreItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GardenStoreItemView.kt\ncom/tmall/campus/home/store/garden/GardenStoreItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class GardenStoreItemView extends ConstraintLayout {

    @Nullable
    public GardenStoreList.GardenStoreInfo data;

    @NotNull
    public final AppCompatImageView ivCoupon;

    @NotNull
    public final AppCompatImageView ivStore;

    @NotNull
    public final TextView tvPromotion;

    @NotNull
    public final TextView tvStoreName;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GardenStoreItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GardenStoreItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GardenStoreItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_garden_store, (ViewGroup) this, true);
        setLayoutParams(new ConstraintLayout.LayoutParams((int) StoreUIExtensionsKt.getMargin78(), -2));
        View viewFindViewById = viewInflate.findViewById(R$id.iv_store);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivStore = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_store_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvStoreName = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_promotion);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvPromotion = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.iv_coupon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivCoupon = (AppCompatImageView) viewFindViewById4;
    }

    public /* synthetic */ GardenStoreItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setData(@Nullable GardenStoreList.GardenStoreInfo data) {
        this.data = data;
        updateView();
    }

    private final void updateView() {
        String desc;
        GardenStoreList.GardenStoreInfo gardenStoreInfo = this.data;
        if (gardenStoreInfo != null) {
            ImageViewExtensionsKt.load(this.ivStore, String.valueOf(gardenStoreInfo.getStorePicUrl()), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            String storeName = gardenStoreInfo.getStoreName();
            if (storeName != null) {
                this.tvStoreName.setText(storeName);
            }
            GardenStoreList.PromotionTag promotionTag = gardenStoreInfo.getPromotionTag();
            Unit unit = null;
            if (Intrinsics.areEqual(promotionTag != null ? promotionTag.getType() : null, "COUPON")) {
                ViewExtensionsKt.visible(this.ivCoupon);
                this.tvPromotion.setMaxWidth((int) Resource.getDimens(R$dimen.dp_60));
                this.tvPromotion.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_half_round_promotion));
            } else {
                ViewExtensionsKt.gone(this.ivCoupon);
                this.tvPromotion.setMaxWidth((int) Resource.getDimens(R$dimen.dp_75));
                this.tvPromotion.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_round_promotion));
            }
            GardenStoreList.PromotionTag promotionTag2 = gardenStoreInfo.getPromotionTag();
            if (promotionTag2 != null && (desc = promotionTag2.getDesc()) != null) {
                ViewExtensionsKt.visible(this.tvPromotion);
                this.tvPromotion.setText(desc);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                ViewExtensionsKt.invisible(this.tvPromotion);
            }
        }
    }
}
