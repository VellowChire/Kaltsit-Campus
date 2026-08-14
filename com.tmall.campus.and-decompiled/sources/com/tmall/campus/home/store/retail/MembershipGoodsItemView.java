package com.tmall.campus.home.store.retail;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.home.store.StoreOperationMapper;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MembershipGoodsItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0012\u0010\u0015\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/MembershipGoodsItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$MembershipPriceItem;", "ivGoods", "Landroid/widget/ImageView;", "tvGoodsTitle", "Landroid/widget/TextView;", "tvPrice", "init", "", "setData", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMembershipGoodsItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipGoodsItemView.kt\ncom/tmall/campus/home/store/retail/MembershipGoodsItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public final class MembershipGoodsItemView extends ConstraintLayout {

    @Nullable
    public StoreOperateResourceCode.MembershipPriceItem data;
    public ImageView ivGoods;
    public TextView tvGoodsTitle;
    public TextView tvPrice;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MembershipGoodsItemView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MembershipGoodsItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MembershipGoodsItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public final void setData(@Nullable StoreOperateResourceCode.MembershipPriceItem data) {
        this.data = data;
        updateView(data);
    }

    private final void init(Context context) {
        final View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_membership_goods, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_final_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvPrice = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_goods_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvGoodsTitle = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_goods);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivGoods = (ImageView) viewFindViewById3;
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.store.retail.MembershipGoodsItemView$init$1$1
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
                String nonPaidMemberJumpUrl = StoreOperationMapper.INSTANCE.getNonPaidMemberJumpUrl();
                if (nonPaidMemberJumpUrl != null) {
                    View view = viewInflate;
                    Intrinsics.checkNotNull(view);
                    NavigatorHelperKt.openUrl(view, nonPaidMemberJumpUrl);
                }
            }
        });
    }

    public final void updateView(StoreOperateResourceCode.MembershipPriceItem data) {
        Unit unit;
        Unit unit2;
        ImageView imageView;
        if (data != null) {
            String promotionPrice = data.getPromotionPrice();
            if (promotionPrice != null) {
                TextView textView = this.tvPrice;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
                    textView = null;
                }
                ViewExtensionsKt.visible(textView);
                TextView textView2 = this.tvPrice;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
                    textView2 = null;
                }
                textView2.setText(promotionPrice);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                TextView textView3 = this.tvPrice;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
                    textView3 = null;
                }
                ViewExtensionsKt.gone(textView3);
            }
            String itemTitle = data.getItemTitle();
            if (itemTitle != null) {
                TextView textView4 = this.tvGoodsTitle;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvGoodsTitle");
                    textView4 = null;
                }
                ViewExtensionsKt.visible(textView4);
                TextView textView5 = this.tvGoodsTitle;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvGoodsTitle");
                    textView5 = null;
                }
                textView5.setText(itemTitle);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                TextView textView6 = this.tvGoodsTitle;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvGoodsTitle");
                    textView6 = null;
                }
                ViewExtensionsKt.gone(textView6);
            }
            String picUrl = data.getPicUrl();
            if (picUrl != null) {
                ImageView imageView2 = this.ivGoods;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivGoods");
                    imageView = null;
                } else {
                    imageView = imageView2;
                }
                ImageViewExtensionsKt.load(imageView, picUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
        }
    }
}
