package com.tmall.campus.home.store.retail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.home.store.StoreOperationMapper;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TakeawayCouponItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0012\u0010\u0015\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/TakeawayCouponItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CommonCouponInfo;", "tvBtnText", "Landroid/widget/TextView;", "tvCouponValue", "tvPrice", "tvTitle", "init", "", "setData", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTakeawayCouponItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TakeawayCouponItemView.kt\ncom/tmall/campus/home/store/retail/TakeawayCouponItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
public final class TakeawayCouponItemView extends ConstraintLayout {

    @Nullable
    public StoreOperateResourceCode.CommonCouponInfo data;
    public TextView tvBtnText;
    public TextView tvCouponValue;
    public TextView tvPrice;
    public TextView tvTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TakeawayCouponItemView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TakeawayCouponItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakeawayCouponItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context);
    }

    public final void setData(@Nullable StoreOperateResourceCode.CommonCouponInfo data) {
        this.data = data;
        updateView(data);
    }

    private final void init(Context context) {
        final View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_coupon, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_coupon_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvCouponValue = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_price);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvPrice = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_btn_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.tvBtnText = (TextView) viewFindViewById4;
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.store.retail.TakeawayCouponItemView$init$1$1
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
                String jumpUrl;
                Logger logger = Logger.INSTANCE;
                String block = BlockEnum.STOREMODULE_TAKEAWAY_COUPONS.getBlock();
                StoreOperateResourceCode.CommonCouponInfo commonCouponInfo = this.this$0.data;
                logger.viewClick("Page_Home", block, commonCouponInfo != null ? UTDataUtil.INSTANCE.getArgsData(null, commonCouponInfo) : null);
                StoreOperateResourceCode.CommonCouponInfo commonCouponInfo2 = this.this$0.data;
                String couponPackJumpUrl = Intrinsics.areEqual(commonCouponInfo2 != null ? commonCouponInfo2.getType() : null, "PACK") ? StoreOperationMapper.INSTANCE.getCouponPackJumpUrl() : StoreOperationMapper.INSTANCE.getCouponCenterJumpUrl();
                StoreOperateResourceCode.CommonCouponInfo commonCouponInfo3 = this.this$0.data;
                if (commonCouponInfo3 != null && (jumpUrl = commonCouponInfo3.getJumpUrl()) != null) {
                    couponPackJumpUrl = jumpUrl;
                }
                if (couponPackJumpUrl != null) {
                    View view = viewInflate;
                    Intrinsics.checkNotNull(view);
                    NavigatorHelperKt.openUrl(view, couponPackJumpUrl);
                }
            }
        });
    }

    public final void updateView(StoreOperateResourceCode.CommonCouponInfo data) {
        Unit unit;
        Unit unit2;
        if (data != null) {
            TextView textView = null;
            if (Intrinsics.areEqual(data.getType(), "CENTER") || Intrinsics.areEqual(data.getType(), "TAKEAWAY_COUPON")) {
                TextView textView2 = this.tvPrice;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
                    textView2 = null;
                }
                ViewExtensionsKt.gone(textView2);
                TextView textView3 = this.tvBtnText;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBtnText");
                    textView3 = null;
                }
                textView3.setText(Resource.getString(R$string.store_receive_coupon));
            } else {
                TextView textView4 = this.tvPrice;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
                    textView4 = null;
                }
                ViewExtensionsKt.visible(textView4);
                String price = data.getPrice();
                if (price != null) {
                    TextView textView5 = this.tvPrice;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvPrice");
                        textView5 = null;
                    }
                    textView5.setText(Resource.getString(R$string.store_goods_price, price));
                }
                TextView textView6 = this.tvBtnText;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBtnText");
                    textView6 = null;
                }
                textView6.setText(Resource.getString(com.tmall.campus.home.R$string.store_coupon_center_shopping));
            }
            String name = data.getName();
            if (name != null) {
                TextView textView7 = this.tvTitle;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                    textView7 = null;
                }
                ViewExtensionsKt.visible(textView7);
                TextView textView8 = this.tvTitle;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                    textView8 = null;
                }
                textView8.setText(name);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                TextView textView9 = this.tvTitle;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                    textView9 = null;
                }
                ViewExtensionsKt.gone(textView9);
            }
            String couponPrice = data.getCouponPrice();
            if (couponPrice != null) {
                TextView textView10 = this.tvCouponValue;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCouponValue");
                    textView10 = null;
                }
                ViewExtensionsKt.visible(textView10);
                TextView textView11 = this.tvCouponValue;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCouponValue");
                    textView11 = null;
                }
                textView11.setText(couponPrice);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                TextView textView12 = this.tvCouponValue;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCouponValue");
                } else {
                    textView = textView12;
                }
                ViewExtensionsKt.gone(textView);
            }
        }
    }
}
