package com.tmall.campus.home.store.retail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.R$drawable;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.store.NavigatorHelperKt;
import com.tmall.campus.home.store.StoreOperateResourceCode;
import com.tmall.campus.home.store.StoreOperationMapper;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WholeLineCouponPackItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\u0014\u001a\u00020\u0013H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/WholeLineCouponPackItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "type", "", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Ljava/lang/String;Landroid/util/AttributeSet;I)V", "data", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CommonCouponInfo;", "rootView", "Landroid/view/View;", "tvCouponValue", "Landroid/widget/TextView;", "tvTitle", "setData", "", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WholeLineCouponPackItemView extends ConstraintLayout {

    @Nullable
    public StoreOperateResourceCode.CommonCouponInfo data;

    @NotNull
    public final View rootView;

    @NotNull
    public final TextView tvCouponValue;

    @NotNull
    public final TextView tvTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WholeLineCouponPackItemView(@NotNull Context context, @NotNull final String type, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        final View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_wholeline_coupon_pack, (ViewGroup) this, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R$id.tv_coupon_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvCouponValue = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById2;
        viewInflate.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_whole_line_coupon));
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.store.retail.WholeLineCouponPackItemView$1$1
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
                Logger logger = Logger.INSTANCE;
                String block = (Intrinsics.areEqual(type, "PACK") ? BlockEnum.STOREMODULE_COUPON_PACK : BlockEnum.STOREMODULE_COUPON_CENTER).getBlock();
                StoreOperateResourceCode.CommonCouponInfo commonCouponInfo = this.data;
                logger.viewClick("Page_Home", block, commonCouponInfo != null ? UTDataUtil.INSTANCE.getArgsData(null, commonCouponInfo) : null);
                String couponPackJumpUrl = Intrinsics.areEqual(type, "PACK") ? StoreOperationMapper.INSTANCE.getCouponPackJumpUrl() : StoreOperationMapper.INSTANCE.getCouponCenterJumpUrl();
                if (couponPackJumpUrl != null) {
                    NavigatorHelperKt.openUrl(viewInflate, couponPackJumpUrl);
                }
            }
        });
    }

    public /* synthetic */ WholeLineCouponPackItemView(Context context, String str, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i2 & 4) != 0 ? null : attributeSet, (i2 & 8) != 0 ? 0 : i);
    }

    public final void setData(@NotNull StoreOperateResourceCode.CommonCouponInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        updateView();
    }

    private final void updateView() {
        Unit unit;
        StoreOperateResourceCode.CommonCouponInfo commonCouponInfo = this.data;
        if (commonCouponInfo != null) {
            String name = commonCouponInfo.getName();
            Unit unit2 = null;
            if (name != null) {
                ViewExtensionsKt.visible(this.tvTitle);
                this.tvTitle.setText(name);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                ViewExtensionsKt.gone(this.tvTitle);
            }
            String couponPrice = commonCouponInfo.getCouponPrice();
            if (couponPrice != null) {
                ViewExtensionsKt.visible(this.tvCouponValue);
                this.tvCouponValue.setText(couponPrice);
                unit2 = Unit.INSTANCE;
            }
            if (unit2 == null) {
                ViewExtensionsKt.gone(this.tvCouponValue);
            }
        }
    }
}
