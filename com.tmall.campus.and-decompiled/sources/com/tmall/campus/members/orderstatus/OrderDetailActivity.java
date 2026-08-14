package com.tmall.campus.members.orderstatus;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.didi.drouter.annotation.Router;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.members.R$id;
import com.tmall.campus.members.R$layout;
import com.tmall.campus.members.R$string;
import com.tmall.campus.p1481ad.CampusAd;
import com.tmall.campus.p1481ad.enums.AdConfigNode;
import com.tmall.campus.p1481ad.enums.AdNode;
import com.tmall.campus.p1481ad.ubixad.utils.ProgramConfigUtils;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.StatusBarUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrderDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/pay/success")
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0011\u0010\fR\u001b\u0010\u0013\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0014\u0010\fR\u001b\u0010\u0016\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0017\u0010\f¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/members/orderstatus/OrderDetailActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "bannerFl", "Landroid/widget/FrameLayout;", "getBannerFl", "()Landroid/widget/FrameLayout;", "bannerFl$delegate", "Lkotlin/Lazy;", "discountAmountTv", "Landroid/widget/TextView;", "getDiscountAmountTv", "()Landroid/widget/TextView;", "discountAmountTv$delegate", "orderInfo", "Lcom/tmall/campus/members/orderstatus/OrderInfo;", "storeNameTv", "getStoreNameTv", "storeNameTv$delegate", "tvFinish", "getTvFinish", "tvFinish$delegate", "tvNextAction", "getTvNextAction", "tvNextAction$delegate", "getLayoutId", "", "getTrackPageName", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "Companion", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class OrderDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public OrderInfo orderInfo;

    /* JADX INFO: renamed from: tvNextAction$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvNextAction = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.members.orderstatus.OrderDetailActivity$tvNextAction$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_next_action);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: discountAmountTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy discountAmountTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.members.orderstatus.OrderDetailActivity$discountAmountTv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.discount_amount_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: storeNameTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy storeNameTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.members.orderstatus.OrderDetailActivity$storeNameTv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.store_name_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: bannerFl$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy bannerFl = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.tmall.campus.members.orderstatus.OrderDetailActivity$bannerFl$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final FrameLayout invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.banner_fl);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (FrameLayout) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvFinish$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvFinish = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.members.orderstatus.OrderDetailActivity$tvFinish$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_finish);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: compiled from: OrderDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/members/orderstatus/OrderDetailActivity$Companion;", "", "()V", "ORDER_INFO", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "orderInfo", "Lcom/tmall/campus/members/orderstatus/OrderInfo;", "biz_members_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context, @NotNull OrderInfo orderInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(orderInfo, "orderInfo");
            Intent intent = new Intent(context, (Class<?>) OrderDetailActivity.class);
            intent.putExtra("orderInfo", orderInfo);
            context.startActivity(intent);
        }
    }

    public final TextView getTvNextAction() {
        return (TextView) this.tvNextAction.getValue();
    }

    public final TextView getDiscountAmountTv() {
        return (TextView) this.discountAmountTv.getValue();
    }

    public final TextView getStoreNameTv() {
        return (TextView) this.storeNameTv.getValue();
    }

    public final FrameLayout getBannerFl() {
        return (FrameLayout) this.bannerFl.getValue();
    }

    public final TextView getTvFinish() {
        return (TextView) this.tvFinish.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_order_details;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.orderInfo = intent != null ? (OrderInfo) intent.getParcelableExtra("orderInfo") : null;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        OrderInfo orderInfo = this.orderInfo;
        String url = orderInfo != null ? orderInfo.getUrl() : null;
        if (url == null || StringsKt__StringsJVMKt.isBlank(url)) {
            ViewExtensionsKt.gone(getTvFinish());
            getTvNextAction().setText(Resource.getString(R$string.btn_complete));
            ViewExtensionsKt.setOnThrottleClickListener(getTvNextAction(), new Function0<Unit>() { // from class: com.tmall.campus.members.orderstatus.OrderDetailActivity.initView.1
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
                    OrderDetailActivity.this.finish();
                }
            });
        } else {
            ViewExtensionsKt.visible(getTvFinish());
            getTvNextAction().setText(Resource.getString(R$string.view_orders));
            ViewExtensionsKt.setOnThrottleClickListener(getTvNextAction(), new Function0<Unit>() { // from class: com.tmall.campus.members.orderstatus.OrderDetailActivity.initView.2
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
                    String url2;
                    OrderInfo orderInfo2 = OrderDetailActivity.this.orderInfo;
                    if (orderInfo2 == null || (url2 = orderInfo2.getUrl()) == null) {
                        return;
                    }
                    OrderDetailActivity orderDetailActivity = OrderDetailActivity.this;
                    Logger.INSTANCE.viewClick("Page_OrderDetails", BlockEnum.MEMBERCODE_VIEW_ORDERS.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, url2));
                    RouterExtensionsKt.openPage(orderDetailActivity, url2);
                }
            });
        }
        ViewExtensionsKt.setOnThrottleClickListener(getTvFinish(), new Function0<Unit>() { // from class: com.tmall.campus.members.orderstatus.OrderDetailActivity.initView.3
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
                OrderDetailActivity.this.finish();
            }
        });
        TextView storeNameTv = getStoreNameTv();
        OrderInfo orderInfo2 = this.orderInfo;
        storeNameTv.setText(orderInfo2 != null ? orderInfo2.getPayeeName() : null);
        OrderInfo orderInfo3 = this.orderInfo;
        String actualPayFeeStr = orderInfo3 != null ? orderInfo3.getActualPayFeeStr() : null;
        OrderInfo orderInfo4 = this.orderInfo;
        String payFeeStr = orderInfo4 != null ? orderInfo4.getPayFeeStr() : null;
        if (actualPayFeeStr != null && actualPayFeeStr.length() != 0 && !Intrinsics.areEqual(actualPayFeeStr, payFeeStr)) {
            getDiscountAmountTv().setText(getString(R$string.amount_display, actualPayFeeStr));
        } else {
            TextView discountAmountTv = getDiscountAmountTv();
            int i = R$string.amount_display;
            Object[] objArr = new Object[1];
            OrderInfo orderInfo5 = this.orderInfo;
            objArr[0] = orderInfo5 != null ? orderInfo5.getPayFeeStr() : null;
            discountAmountTv.setText(getString(i, objArr));
        }
        AdNode adNode = AdNode.PAYSUCCESS;
        String node = adNode.getNode();
        AdConfigNode adConfigNode = AdConfigNode.PAY_SUCCESS_PAGE;
        String adid$default = CampusAd.getAdid$default(node, adConfigNode.getProgramNode(), null, null, 12, null);
        if (adid$default == null || StringsKt__StringsJVMKt.isBlank(adid$default)) {
            return;
        }
        ViewExtensionsKt.visible(getBannerFl());
        CampusAd.showMixAd(this, getBannerFl(), adNode.getNode(), adConfigNode.getProgramNode(), new Function1<Boolean, Unit>() { // from class: com.tmall.campus.members.orderstatus.OrderDetailActivity.initView.4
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
                    ProgramConfigUtils.handleCloseStatus$default(AdConfigNode.PAY_SUCCESS_PAGE.getProgramNode(), null, 2, null);
                }
                ViewExtensionsKt.gone(OrderDetailActivity.this.getBannerFl());
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_OrderDetails";
    }
}
