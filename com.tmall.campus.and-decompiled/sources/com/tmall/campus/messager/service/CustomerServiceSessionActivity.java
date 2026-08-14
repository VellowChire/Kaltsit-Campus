package com.tmall.campus.messager.service;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.Messager;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CustomerServiceSessionActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/chat/customerServiceList")
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/messager/service/CustomerServiceSessionActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "customerServiceSessionFragment", "Lcom/tmall/campus/messager/service/CustomerServiceSessionFragment;", "llLeft", "Landroid/view/ViewGroup;", "getLlLeft", "()Landroid/view/ViewGroup;", "llLeft$delegate", "Lkotlin/Lazy;", "llRight", "getLlRight", "llRight$delegate", "unReadTv", "Landroid/widget/TextView;", "getUnReadTv", "()Landroid/widget/TextView;", "unReadTv$delegate", "getLayoutId", "", "getTrackPageName", "", "initView", "", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CustomerServiceSessionActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: unReadTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy unReadTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionActivity$unReadTv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.unread_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: llRight$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy llRight = LazyKt__LazyJVMKt.lazy(new Function0<ViewGroup>() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionActivity$llRight$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ViewGroup invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.cl_right);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ViewGroup) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: llLeft$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy llLeft = LazyKt__LazyJVMKt.lazy(new Function0<ViewGroup>() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionActivity$llLeft$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ViewGroup invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.ll_left);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ViewGroup) viewFindViewById;
        }
    });

    @NotNull
    public final CustomerServiceSessionFragment customerServiceSessionFragment = CustomerServiceSessionFragment.INSTANCE.newInstance();

    /* JADX INFO: compiled from: CustomerServiceSessionActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/messager/service/CustomerServiceSessionActivity$Companion;", "", "()V", "MAX_MSG_COUNT", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            DRouter.build("/chat/customerServiceList").start(context);
        }
    }

    public final TextView getUnReadTv() {
        return (TextView) this.unReadTv.getValue();
    }

    public final ViewGroup getLlRight() {
        return (ViewGroup) this.llRight.getValue();
    }

    public final ViewGroup getLlLeft() {
        return (ViewGroup) this.llLeft.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_shop_session;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        getSupportFragmentManager().beginTransaction().replace(R$id.container, this.customerServiceSessionFragment).commitAllowingStateLoss();
        MutableLiveData<Integer> unReadCustomerServiceMessageCount = Messager.INSTANCE.getUnReadCustomerServiceMessageCount();
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionActivity.initView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                Intrinsics.checkNotNull(num);
                if (num.intValue() <= 0) {
                    ViewExtensionsKt.gone(CustomerServiceSessionActivity.this.getUnReadTv());
                } else if (num.intValue() > 99) {
                    CustomerServiceSessionActivity.this.getUnReadTv().setText("99+");
                    ViewExtensionsKt.visible(CustomerServiceSessionActivity.this.getUnReadTv());
                } else {
                    CustomerServiceSessionActivity.this.getUnReadTv().setText(String.valueOf(num));
                    ViewExtensionsKt.visible(CustomerServiceSessionActivity.this.getUnReadTv());
                }
            }
        };
        unReadCustomerServiceMessageCount.observe(this, new Observer() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CustomerServiceSessionActivity.initView$lambda$0(function1, obj);
            }
        });
        getLlRight().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceSessionActivity.initView$lambda$1(this.f$0, view);
            }
        });
        getLlLeft().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.service.CustomerServiceSessionActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerServiceSessionActivity.initView$lambda$2(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void initView$lambda$1(CustomerServiceSessionActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.customerServiceSessionFragment.clearRedPoint();
        Logger.viewClick$default(Logger.INSTANCE, "page_customer_service_list", BlockEnum.CUSTOMER_SERVICE_INFO_CLEAN.getBlock(), null, 4, null);
    }

    public static final void initView$lambda$2(CustomerServiceSessionActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.onBackPressed();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_customer_service_list";
    }
}
