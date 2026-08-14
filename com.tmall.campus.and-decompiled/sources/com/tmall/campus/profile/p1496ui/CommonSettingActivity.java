package com.tmall.campus.profile.p1496ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Switch;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.PreferenceInfo;
import com.tmall.campus.user.preference.CommonPreferences;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommonSettingActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0003J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/CommonSettingActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "()V", "profileId", "", "settingViewModel", "Lcom/tmall/campus/profile/ui/SettingsViewModel;", "getSettingViewModel", "()Lcom/tmall/campus/profile/ui/SettingsViewModel;", "settingViewModel$delegate", "Lkotlin/Lazy;", "switch", "Landroid/widget/Switch;", "getSwitch", "()Landroid/widget/Switch;", "switch$delegate", "getLayoutId", "", "getTrackPageName", "initSwitchListener", "", "initView", "startWork", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommonSettingActivity extends BaseScreenshotActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String profileId;

    /* JADX INFO: renamed from: switch$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy switch = LazyKt__LazyJVMKt.lazy(new Function0<Switch>() { // from class: com.tmall.campus.profile.ui.CommonSettingActivity$switch$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Switch invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.switch_auto_play);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (Switch) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: settingViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy settingViewModel = LazyKt__LazyJVMKt.lazy(new Function0<SettingsViewModel>() { // from class: com.tmall.campus.profile.ui.CommonSettingActivity$settingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsViewModel invoke() {
            return (SettingsViewModel) new ViewModelProvider(this.this$0).get(SettingsViewModel.class);
        }
    });

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return null;
    }

    public final Switch getSwitch() {
        return (Switch) this.switch.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SettingsViewModel getSettingViewModel() {
        return (SettingsViewModel) this.settingViewModel.getValue();
    }

    /* JADX INFO: compiled from: CommonSettingActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/CommonSettingActivity$Companion;", "", "()V", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) CommonSettingActivity.class));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_common_setting;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initSwitchListener();
        MutableLiveData<PreferenceInfo> mobileNetPreferenceLiveData = UserCenter.INSTANCE.getMobileNetPreferenceLiveData();
        final Function1<PreferenceInfo, Unit> function1 = new Function1<PreferenceInfo, Unit>() { // from class: com.tmall.campus.profile.ui.CommonSettingActivity.initView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PreferenceInfo preferenceInfo) {
                invoke2(preferenceInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable PreferenceInfo preferenceInfo) {
                if (preferenceInfo == null) {
                    return;
                }
                CommonSettingActivity.this.getSwitch().setChecked(Intrinsics.areEqual(preferenceInfo.getPreference(), Boolean.TRUE));
                CommonSettingActivity.this.profileId = preferenceInfo.getProfileId();
            }
        };
        mobileNetPreferenceLiveData.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.CommonSettingActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CommonSettingActivity.initView$lambda$0(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void initSwitchListener() {
        ViewExtensionsKt.setOnThrottleClickListener(getSwitch(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.CommonSettingActivity.initSwitchListener.1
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
                boolean zIsChecked = CommonSettingActivity.this.getSwitch().isChecked();
                String str = CommonSettingActivity.this.profileId;
                if (str != null) {
                    CommonSettingActivity.this.getSettingViewModel().updateCommonStatus(str, "vidAutoplayOnMobileNet", zIsChecked);
                }
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        super.startWork();
        CommonPreferences.INSTANCE.loadCommonPreference("vidAutoplayOnMobileNet");
    }
}
