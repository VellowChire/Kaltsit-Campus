package com.tmall.campus.profile.p1496ui.notification;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.didi.drouter.annotation.Router;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.widget.SettingsItemView;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.profile.p1496ui.widget.ProfileConfigView;
import com.tmall.campus.user.biz.ProfileKeysInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NotificationSettingsActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/notification/settings")
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0016\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\b\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0002J\b\u0010$\u001a\u00020\u001dH\u0016J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001bH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/notification/NotificationSettingsActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "itemSwitch", "Lcom/tmall/campus/ui/widget/SettingsItemView;", "getItemSwitch", "()Lcom/tmall/campus/ui/widget/SettingsItemView;", "itemSwitch$delegate", "Lkotlin/Lazy;", "llOtherContainer", "Landroid/widget/LinearLayout;", "getLlOtherContainer", "()Landroid/widget/LinearLayout;", "llOtherContainer$delegate", "tvOther", "Landroid/widget/TextView;", "getTvOther", "()Landroid/widget/TextView;", "tvOther$delegate", "viewModel", "Lcom/tmall/campus/profile/ui/notification/NotificationViewModel;", "getViewModel", "()Lcom/tmall/campus/profile/ui/notification/NotificationViewModel;", "viewModel$delegate", "getLayoutId", "", "getTrackPageName", "", "initView", "", "loadOtherConfigItems", "items", "", "Lcom/tmall/campus/user/biz/ProfileKeysInfo$ProfileItemInfo;", "onSwitchChanged", "showSwitchDialog", "startWork", "updateSwitchLabel", "label", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNotificationSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationSettingsActivity.kt\ncom/tmall/campus/profile/ui/notification/NotificationSettingsActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1855#2,2:84\n*S KotlinDebug\n*F\n+ 1 NotificationSettingsActivity.kt\ncom/tmall/campus/profile/ui/notification/NotificationSettingsActivity\n*L\n73#1:84,2\n*E\n"})
public final class NotificationSettingsActivity extends BaseActivity {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<NotificationViewModel>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final NotificationViewModel invoke() {
            return (NotificationViewModel) new ViewModelProvider(this.this$0).get(NotificationViewModel.class);
        }
    });

    /* JADX INFO: renamed from: itemSwitch$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy itemSwitch = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity$itemSwitch$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SettingsItemView invoke() {
            return (SettingsItemView) this.this$0.findViewById(R$id.item_switch);
        }
    });

    /* JADX INFO: renamed from: llOtherContainer$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy llOtherContainer = LazyKt__LazyJVMKt.lazy(new Function0<LinearLayout>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity$llOtherContainer$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            return (LinearLayout) this.this$0.findViewById(R$id.ll_other_container);
        }
    });

    /* JADX INFO: renamed from: tvOther$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvOther = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity$tvOther$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.tv_other);
        }
    });

    public final NotificationViewModel getViewModel() {
        return (NotificationViewModel) this.viewModel.getValue();
    }

    public final SettingsItemView getItemSwitch() {
        Object value = this.itemSwitch.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SettingsItemView) value;
    }

    public final LinearLayout getLlOtherContainer() {
        Object value = this.llOtherContainer.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final TextView getTvOther() {
        Object value = this.tvOther.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        super.initView();
        getItemSwitch().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationSettingsActivity.initView$lambda$0(this.f$0, view);
            }
        });
    }

    public static final void initView$lambda$0(NotificationSettingsActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showSwitchDialog();
    }

    public final void showSwitchDialog() {
        NotificationSwitchDialog notificationSwitchDialog = new NotificationSwitchDialog();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        notificationSwitchDialog.show(supportFragmentManager, "NotificationSwitch");
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_notification_settings;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        super.startWork();
        MutableLiveData<Boolean> privateSwitch = getViewModel().getPrivateSwitch();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity.startWork.1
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
                NotificationSettingsActivity.this.onSwitchChanged();
            }
        };
        privateSwitch.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationSettingsActivity.startWork$lambda$1(function1, obj);
            }
        });
        MutableLiveData<Boolean> detailSwitch = getViewModel().getDetailSwitch();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity.startWork.2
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
                NotificationSettingsActivity.this.onSwitchChanged();
            }
        };
        detailSwitch.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationSettingsActivity.startWork$lambda$2(function12, obj);
            }
        });
        MutableLiveData<List<ProfileKeysInfo.ProfileItemInfo>> otherConfigList = getViewModel().getOtherConfigList();
        final Function1<List<? extends ProfileKeysInfo.ProfileItemInfo>, Unit> function13 = new Function1<List<? extends ProfileKeysInfo.ProfileItemInfo>, Unit>() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity.startWork.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ProfileKeysInfo.ProfileItemInfo> list) {
                invoke2((List<ProfileKeysInfo.ProfileItemInfo>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<ProfileKeysInfo.ProfileItemInfo> list) {
                NotificationSettingsActivity notificationSettingsActivity = NotificationSettingsActivity.this;
                Intrinsics.checkNotNull(list);
                notificationSettingsActivity.loadOtherConfigItems(list);
            }
        };
        otherConfigList.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.notification.NotificationSettingsActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NotificationSettingsActivity.startWork$lambda$3(function13, obj);
            }
        });
        getViewModel().initSwitchFromConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startWork$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void startWork$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void startWork$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void onSwitchChanged() {
        Boolean value = getViewModel().getPrivateSwitch().getValue();
        if (value == null) {
            value = Boolean.FALSE;
        }
        boolean zBooleanValue = value.booleanValue();
        Boolean value2 = getViewModel().getDetailSwitch().getValue();
        if (value2 == null) {
            value2 = Boolean.FALSE;
        }
        boolean zBooleanValue2 = value2.booleanValue();
        if (zBooleanValue && zBooleanValue2) {
            String string = getString(R$string.notification_settings_opened);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            updateSwitchLabel(string);
        } else if (zBooleanValue) {
            String string2 = getString(R$string.notification_settings_part_opened);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            updateSwitchLabel(string2);
        } else {
            String string3 = getString(R$string.notification_settings_closed);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            updateSwitchLabel(string3);
        }
    }

    public final void updateSwitchLabel(String label) {
        getItemSwitch().setRightContent(label);
    }

    public final void loadOtherConfigItems(List<ProfileKeysInfo.ProfileItemInfo> items) {
        if (items.isEmpty()) {
            ViewExtensionsKt.gone(getTvOther());
        } else {
            ViewExtensionsKt.visible(getTvOther());
        }
        getLlOtherContainer().removeAllViews();
        for (ProfileKeysInfo.ProfileItemInfo profileItemInfo : items) {
            ProfileConfigView profileConfigView = new ProfileConfigView(this);
            profileConfigView.setProfileItem(profileItemInfo);
            getLlOtherContainer().addView(profileConfigView);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_notification_settings";
    }
}
