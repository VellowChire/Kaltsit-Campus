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
import com.tmall.campus.logger.Logger;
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

/* JADX INFO: compiled from: WholeLineGroupCouponItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/home/store/retail/WholeLineGroupCouponItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CommonCouponInfo;", "tvCouponValue", "Landroid/widget/TextView;", "tvTitle", "initView", "", "setData", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nWholeLineGroupCouponItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WholeLineGroupCouponItemView.kt\ncom/tmall/campus/home/store/retail/WholeLineGroupCouponItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
public final class WholeLineGroupCouponItemView extends ConstraintLayout {

    @Nullable
    public StoreOperateResourceCode.CommonCouponInfo data;
    public TextView tvCouponValue;
    public TextView tvTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WholeLineGroupCouponItemView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WholeLineGroupCouponItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WholeLineGroupCouponItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    public final void setData(@NotNull StoreOperateResourceCode.CommonCouponInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        updateView(data);
    }

    private final void initView(Context context) {
        final View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_wholeline_group_coupon, (ViewGroup) this, true);
        viewInflate.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_whole_line_group_coupon));
        View viewFindViewById = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_coupon_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvCouponValue = (TextView) viewFindViewById2;
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.store.retail.WholeLineGroupCouponItemView$initView$1$1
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
                String block = BlockEnum.STOREMODULE_GROUP_COUPONS.getBlock();
                StoreOperateResourceCode.CommonCouponInfo commonCouponInfo = this.this$0.data;
                logger.viewClick("Page_Home", block, commonCouponInfo != null ? UTDataUtil.INSTANCE.getArgsData(null, commonCouponInfo) : null);
                StoreOperateResourceCode.CommonCouponInfo commonCouponInfo2 = this.this$0.data;
                if (commonCouponInfo2 == null || (jumpUrl = commonCouponInfo2.getJumpUrl()) == null) {
                    return;
                }
                View view = viewInflate;
                Intrinsics.checkNotNull(view);
                NavigatorHelperKt.openUrl(view, jumpUrl);
            }
        });
    }

    private final void updateView(StoreOperateResourceCode.CommonCouponInfo data) {
        Unit unit;
        Unit unit2;
        String name = data.getName();
        TextView textView = null;
        if (name != null) {
            TextView textView2 = this.tvTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView2 = null;
            }
            textView2.setText(name);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            TextView textView3 = this.tvTitle;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView3 = null;
            }
            ViewExtensionsKt.gone(textView3);
        }
        String couponPrice = data.getCouponPrice();
        if (couponPrice != null) {
            TextView textView4 = this.tvCouponValue;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCouponValue");
                textView4 = null;
            }
            ViewExtensionsKt.visible(textView4);
            TextView textView5 = this.tvCouponValue;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCouponValue");
                textView5 = null;
            }
            textView5.setText(couponPrice);
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 == null) {
            TextView textView6 = this.tvCouponValue;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCouponValue");
            } else {
                textView = textView6;
            }
            ViewExtensionsKt.gone(textView);
        }
    }
}
