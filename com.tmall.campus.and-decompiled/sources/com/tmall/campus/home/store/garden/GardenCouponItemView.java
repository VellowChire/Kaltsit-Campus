package com.tmall.campus.home.store.garden;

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
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GardenCouponItemView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u0013\u001a\u00020\u0012H\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/home/store/garden/GardenCouponItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "data", "Lcom/tmall/campus/home/store/StoreOperateResourceCode$CouponCenterInfo;", "rootView", "Landroid/view/View;", "tvBtn", "Landroid/widget/TextView;", "tvCouponValue", "tvTitle", "setData", "", "updateView", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nGardenCouponItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GardenCouponItemView.kt\ncom/tmall/campus/home/store/garden/GardenCouponItemView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class GardenCouponItemView extends ConstraintLayout {

    @Nullable
    public StoreOperateResourceCode.CouponCenterInfo data;

    @NotNull
    public final View rootView;

    @NotNull
    public final TextView tvBtn;

    @NotNull
    public final TextView tvCouponValue;

    @NotNull
    public final TextView tvTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GardenCouponItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GardenCouponItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GardenCouponItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        final View viewInflate = LayoutInflater.from(context).inflate(R$layout.item_garden_coupon, (ViewGroup) this, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.rootView = viewInflate;
        viewInflate.setBackground(Resource.INSTANCE.getDrawable(R$drawable.bg_garden_coupon));
        View viewFindViewById = viewInflate.findViewById(R$id.tv_coupon_value);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvCouponValue = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_btn_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvBtn = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById3;
        View rootView = viewInflate.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        ViewExtensionsKt.setOnThrottleClickListener(rootView, new Function0<Unit>() { // from class: com.tmall.campus.home.store.garden.GardenCouponItemView$1$1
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
                StoreOperateResourceCode.CouponCenterInfo couponCenterInfo = this.this$0.data;
                if (couponCenterInfo == null || (jumpUrl = couponCenterInfo.getJumpUrl()) == null) {
                    return;
                }
                NavigatorHelperKt.openUrl(viewInflate, jumpUrl);
            }
        });
    }

    public /* synthetic */ GardenCouponItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setData(@NotNull StoreOperateResourceCode.CouponCenterInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        updateView();
    }

    private final void updateView() {
        StoreOperateResourceCode.CouponCenterInfo couponCenterInfo = this.data;
        if (couponCenterInfo != null) {
            String displayAmount = couponCenterInfo.getDisplayAmount();
            if (displayAmount != null) {
                this.tvCouponValue.setText(displayAmount);
            }
            String name = couponCenterInfo.getName();
            if (name != null) {
                this.tvTitle.setText(name);
            }
        }
    }
}
