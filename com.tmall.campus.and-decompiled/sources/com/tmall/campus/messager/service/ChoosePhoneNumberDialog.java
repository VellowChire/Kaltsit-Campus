package com.tmall.campus.messager.service;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.service.api.CustomerPhone;
import com.tmall.campus.messager.service.api.CustomerServiceInfo;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.route.JumpPathUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ChoosePhoneNumberDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/messager/service/ChoosePhoneNumberDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "tvCancel", "Landroid/widget/TextView;", "canCancelableOutside", "", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "view", "Landroid/view/View;", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nChoosePhoneNumberDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChoosePhoneNumberDialog.kt\ncom/tmall/campus/messager/service/ChoosePhoneNumberDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1855#2,2:103\n1855#2,2:105\n*S KotlinDebug\n*F\n+ 1 ChoosePhoneNumberDialog.kt\ncom/tmall/campus/messager/service/ChoosePhoneNumberDialog\n*L\n49#1:103,2\n69#1:105,2\n*E\n"})
public final class ChoosePhoneNumberDialog extends BaseBottomDialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public TextView tvCancel;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableOutside() {
        return true;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
    }

    /* JADX INFO: compiled from: ChoosePhoneNumberDialog.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/messager/service/ChoosePhoneNumberDialog$Companion;", "", "Lcom/tmall/campus/messager/service/api/CustomerServiceInfo;", "numbers", "Lcom/tmall/campus/messager/service/ChoosePhoneNumberDialog;", "newInstance", "(Lcom/tmall/campus/messager/service/api/CustomerServiceInfo;)Lcom/tmall/campus/messager/service/ChoosePhoneNumberDialog;", "", "KEY_PHONE_NUMBER", "Ljava/lang/String;", "KEY_SERVICE_INFO", "<init>", "()V", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final ChoosePhoneNumberDialog newInstance(@Nullable CustomerServiceInfo numbers) {
            ChoosePhoneNumberDialog choosePhoneNumberDialog = new ChoosePhoneNumberDialog();
            Bundle bundle = new Bundle();
            bundle.putSerializable("CustomerServiceInfo", numbers);
            choosePhoneNumberDialog.setArguments(bundle);
            return choosePhoneNumberDialog;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_choose_phone_number;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        List<CustomerPhone> customerPhoneList;
        List<CustomerPhone> listReversed;
        final String phone;
        ArrayList<String> stringArrayList;
        List<String> listReversed2;
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvCancel = (TextView) viewFindViewById;
        TextView textView = null;
        if (view instanceof ViewGroup) {
            Bundle arguments = getArguments();
            if (arguments != null && (stringArrayList = arguments.getStringArrayList("numbers")) != null && (listReversed2 = CollectionsKt___CollectionsKt.reversed(stringArrayList)) != null) {
                for (final String str : listReversed2) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    View viewInflate = getLayoutInflater().inflate(R$layout.item_phone_number, viewGroup, false);
                    Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView2 = (TextView) viewInflate;
                    textView2.setText(str);
                    ViewExtensionsKt.setOnThrottleClickListener(textView2, new Function0<Unit>() { // from class: com.tmall.campus.messager.service.ChoosePhoneNumberDialog$initView$1$1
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
                            Context context = this.this$0.getContext();
                            if (context != null) {
                                String str2 = str;
                                JumpPathUtils jumpPathUtils = JumpPathUtils.INSTANCE;
                                Intrinsics.checkNotNull(str2);
                                jumpPathUtils.openTelCall(context, str2);
                            }
                            this.this$0.dismiss();
                        }
                    });
                    viewGroup.addView(textView2, 0, new ViewGroup.LayoutParams(-1, -2));
                }
            }
            Bundle arguments2 = getArguments();
            CustomerServiceInfo customerServiceInfo = (CustomerServiceInfo) (arguments2 != null ? arguments2.getSerializable("CustomerServiceInfo") : null);
            if (customerServiceInfo != null && (customerPhoneList = customerServiceInfo.getCustomerPhoneList()) != null && (listReversed = CollectionsKt___CollectionsKt.reversed(customerPhoneList)) != null) {
                for (CustomerPhone customerPhone : listReversed) {
                    ViewGroup viewGroup2 = (ViewGroup) view;
                    View viewInflate2 = getLayoutInflater().inflate(R$layout.item_phone_number, viewGroup2, false);
                    Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView3 = (TextView) viewInflate2;
                    if (customerPhone != null && (phone = customerPhone.getPhone()) != null) {
                        textView3.setText((customerPhone.getPhoneDesc() == null ? "" : customerPhone.getPhoneDesc() + ':') + phone);
                        ViewExtensionsKt.setOnThrottleClickListener(textView3, new Function0<Unit>() { // from class: com.tmall.campus.messager.service.ChoosePhoneNumberDialog$initView$2$1$1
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
                                Context context = this.this$0.getContext();
                                if (context != null) {
                                    JumpPathUtils.INSTANCE.openTelCall(context, phone);
                                }
                                this.this$0.dismiss();
                            }
                        });
                        viewGroup2.addView(textView3, 0, new ViewGroup.LayoutParams(-1, -2));
                    }
                }
            }
        }
        TextView textView4 = this.tvCancel;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
        } else {
            textView = textView4;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.messager.service.ChoosePhoneNumberDialog.initView.3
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
                ChoosePhoneNumberDialog.this.dismiss();
            }
        });
    }
}
