package com.tmall.campus.profile.p1496ui.notification;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseBottomDialog;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.utils.notification.NotificationUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NotificationSwitchDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/notification/NotificationSwitchDialog;", "Lcom/tmall/campus/ui/base/BaseBottomDialog;", "()V", "clDetailsNotification", "Landroid/view/View;", "clPrivateNotification", "detailLabelTv", "Landroid/widget/TextView;", "detailSwitch", "Landroid/widget/Switch;", "ivClose", "Landroid/widget/ImageView;", "privateSwitch", "viewModel", "Lcom/tmall/campus/profile/ui/notification/NotificationViewModel;", "canCancelableInSide", "", "getDialogLayoutId", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "view", "onDetailSwitchChanged", "onPrivateSwitchChanged", "showConfirmDialog", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SuppressLint({"UseSwitchCompatOrMaterialCode"})
@SourceDebugExtension({"SMAP\nNotificationSwitchDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationSwitchDialog.kt\ncom/tmall/campus/profile/ui/notification/NotificationSwitchDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
public final class NotificationSwitchDialog extends BaseBottomDialog {
    public View clDetailsNotification;
    public View clPrivateNotification;
    public TextView detailLabelTv;
    public Switch detailSwitch;
    public ImageView ivClose;
    public Switch privateSwitch;
    public NotificationViewModel viewModel;

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public boolean canCancelableInSide() {
        return false;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public int getDialogLayoutId() {
        return R$layout.dialog_notification_switch;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initData() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.viewModel = (NotificationViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(NotificationViewModel.class);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseBottomDialog
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.switch_private_notification);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.privateSwitch = (Switch) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.details_switch);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.detailSwitch = (Switch) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.cl_private_notification);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.clPrivateNotification = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.cl_details_notification);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clDetailsNotification = viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.detail_label_tv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.detailLabelTv = (TextView) viewFindViewById6;
        NotificationViewModel notificationViewModel = this.viewModel;
        View view2 = null;
        if (notificationViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            notificationViewModel = null;
        }
        MutableLiveData<Boolean> privateSwitch = notificationViewModel.getPrivateSwitch();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSwitchDialog.initView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Switch r0 = NotificationSwitchDialog.this.privateSwitch;
                Switch r1 = null;
                if (r0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("privateSwitch");
                    r0 = null;
                }
                Intrinsics.checkNotNull(bool);
                r0.setChecked(bool.booleanValue());
                View view3 = NotificationSwitchDialog.this.clDetailsNotification;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clDetailsNotification");
                    view3 = null;
                }
                view3.setEnabled(bool.booleanValue());
                TextView textView = NotificationSwitchDialog.this.detailLabelTv;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("detailLabelTv");
                    textView = null;
                }
                textView.setEnabled(bool.booleanValue());
                Switch r02 = NotificationSwitchDialog.this.detailSwitch;
                if (r02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("detailSwitch");
                } else {
                    r1 = r02;
                }
                r1.setAlpha(bool.booleanValue() ? 1.0f : 0.5f);
            }
        };
        privateSwitch.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.notification.NotificationSwitchDialog$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationSwitchDialog.initView$lambda$0(function1, obj);
            }
        });
        NotificationViewModel notificationViewModel2 = this.viewModel;
        if (notificationViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            notificationViewModel2 = null;
        }
        MutableLiveData<Boolean> detailSwitch = notificationViewModel2.getDetailSwitch();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSwitchDialog.initView.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Switch r0 = NotificationSwitchDialog.this.detailSwitch;
                if (r0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("detailSwitch");
                    r0 = null;
                }
                Intrinsics.checkNotNull(bool);
                r0.setChecked(bool.booleanValue());
            }
        };
        detailSwitch.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.notification.NotificationSwitchDialog$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationSwitchDialog.initView$lambda$1(function12, obj);
            }
        });
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSwitchDialog.initView.3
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
                NotificationSwitchDialog.this.dismiss();
            }
        });
        Switch r5 = this.privateSwitch;
        if (r5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privateSwitch");
            r5 = null;
        }
        r5.setEnabled(false);
        View view3 = this.clPrivateNotification;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clPrivateNotification");
            view3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view3, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSwitchDialog.initView.4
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
                NotificationSwitchDialog.this.onPrivateSwitchChanged();
            }
        });
        View view4 = this.clDetailsNotification;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clDetailsNotification");
        } else {
            view2 = view4;
        }
        ViewExtensionsKt.setOnThrottleClickListener(view2, new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSwitchDialog.initView.5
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
                NotificationSwitchDialog.this.onDetailSwitchChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void onPrivateSwitchChanged() {
        Switch r0 = this.privateSwitch;
        NotificationViewModel notificationViewModel = null;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("privateSwitch");
            r0 = null;
        }
        if (r0.isChecked()) {
            showConfirmDialog();
            return;
        }
        if (NotificationUtils.INSTANCE.isNotificationEnable()) {
            NotificationViewModel notificationViewModel2 = this.viewModel;
            if (notificationViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                notificationViewModel = notificationViewModel2;
            }
            notificationViewModel.updatePrivateSwitch(true);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            JumpPathUtils.INSTANCE.openNotifySettings(activity);
        }
    }

    public final void onDetailSwitchChanged() {
        Switch r0 = this.detailSwitch;
        NotificationViewModel notificationViewModel = null;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("detailSwitch");
            r0 = null;
        }
        boolean zIsChecked = r0.isChecked();
        NotificationViewModel notificationViewModel2 = this.viewModel;
        if (notificationViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            notificationViewModel = notificationViewModel2;
        }
        notificationViewModel.updateDetailsSwitch(!zIsChecked);
    }

    public final void showConfirmDialog() {
        NotificationConfirmDialog notificationConfirmDialog = new NotificationConfirmDialog();
        FragmentManager parentFragmentManager = getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        notificationConfirmDialog.show(parentFragmentManager, "NotificationConfirm");
        dismiss();
    }
}
