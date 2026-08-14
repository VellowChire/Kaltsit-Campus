package com.tmall.campus.cashier;

import android.view.View;
import android.widget.TextView;
import com.didi.drouter.annotation.Router;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.utils.StatusBarUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PaySuccessActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/cashier/success")
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/cashier/PaySuccessActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "completeTv", "Landroid/widget/TextView;", "getCompleteTv", "()Landroid/widget/TextView;", "completeTv$delegate", "Lkotlin/Lazy;", "getLayoutId", "", "getTrackPageName", "", "initView", "", "campus_cashier_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PaySuccessActivity extends BaseActivity {

    /* JADX INFO: renamed from: completeTv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy completeTv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.cashier.PaySuccessActivity$completeTv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.complete_tv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    public final TextView getCompleteTv() {
        return (TextView) this.completeTv.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_pay_success;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, false);
        getCompleteTv().setOnClickListener(new View.OnClickListener() { // from class: com.tmall.campus.cashier.PaySuccessActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaySuccessActivity.initView$lambda$0(this.f$0, view);
            }
        });
    }

    public static final void initView$lambda$0(PaySuccessActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_PaySuccess";
    }
}
