package com.tmall.campus.profile.p1496ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.anythink.core.api.ATSDK;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.PreferenceInfo;
import com.tmall.campus.user.preference.CommonPreferences;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.ubixnow.core.api.UMNAdManager;
import com.ubixnow.core.api.UMNPrivacyConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdvertisementSettingActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\nH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0003J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0012\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0002J\u0017\u0010\u001a\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u0016H\u0016J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001cH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/profile/ui/AdvertisementSettingActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "()V", "adSwitch", "Landroid/widget/Switch;", "getAdSwitch", "()Landroid/widget/Switch;", "adSwitch$delegate", "Lkotlin/Lazy;", "profileId", "", "settingViewModel", "Lcom/tmall/campus/profile/ui/SettingsViewModel;", "getSettingViewModel", "()Lcom/tmall/campus/profile/ui/SettingsViewModel;", "settingViewModel$delegate", "switchListener", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "getLayoutId", "", "getTrackPageName", "initSwitchListener", "", "initView", "registerSwitchListener", "listener", "setAdPersonalized", "switch", "", "(Ljava/lang/Boolean;)V", "startWork", "updateLimitPersonalAds", "isOpen", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AdvertisementSettingActivity extends BaseScreenshotActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public String profileId;
    public CompoundButton.OnCheckedChangeListener switchListener;

    /* JADX INFO: renamed from: adSwitch$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy adSwitch = LazyKt__LazyJVMKt.lazy(new Function0<Switch>() { // from class: com.tmall.campus.profile.ui.AdvertisementSettingActivity$adSwitch$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Switch invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.switch_advertisement);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (Switch) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: settingViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy settingViewModel = LazyKt__LazyJVMKt.lazy(new Function0<SettingsViewModel>() { // from class: com.tmall.campus.profile.ui.AdvertisementSettingActivity$settingViewModel$2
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

    public final Switch getAdSwitch() {
        return (Switch) this.adSwitch.getValue();
    }

    public final SettingsViewModel getSettingViewModel() {
        return (SettingsViewModel) this.settingViewModel.getValue();
    }

    /* JADX INFO: compiled from: AdvertisementSettingActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/AdvertisementSettingActivity$Companion;", "", "()V", "TAG", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) AdvertisementSettingActivity.class));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_advertisement_settings;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initSwitchListener();
        MutableLiveData<PreferenceInfo> advertisementLiveData = UserCenter.INSTANCE.getAdvertisementLiveData();
        final Function1<PreferenceInfo, Unit> function1 = new Function1<PreferenceInfo, Unit>() { // from class: com.tmall.campus.profile.ui.AdvertisementSettingActivity.initView.1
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
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = null;
                if (preferenceInfo != null) {
                    AdvertisementSettingActivity.this.getAdSwitch().setChecked(Intrinsics.areEqual(preferenceInfo.getPreference(), Boolean.TRUE));
                    AdvertisementSettingActivity.this.profileId = preferenceInfo.getProfileId();
                    AdvertisementSettingActivity.this.setAdPersonalized(preferenceInfo.getPreference());
                    AdvertisementSettingActivity advertisementSettingActivity = AdvertisementSettingActivity.this;
                    CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = advertisementSettingActivity.switchListener;
                    if (onCheckedChangeListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("switchListener");
                    } else {
                        onCheckedChangeListener = onCheckedChangeListener2;
                    }
                    advertisementSettingActivity.registerSwitchListener(onCheckedChangeListener);
                    return;
                }
                AdvertisementSettingActivity advertisementSettingActivity2 = AdvertisementSettingActivity.this;
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener3 = advertisementSettingActivity2.switchListener;
                if (onCheckedChangeListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("switchListener");
                } else {
                    onCheckedChangeListener = onCheckedChangeListener3;
                }
                advertisementSettingActivity2.registerSwitchListener(onCheckedChangeListener);
            }
        };
        advertisementLiveData.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.AdvertisementSettingActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AdvertisementSettingActivity.initView$lambda$0(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_advertisesetting";
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void initSwitchListener() {
        this.switchListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.tmall.campus.profile.ui.AdvertisementSettingActivity$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                AdvertisementSettingActivity.initSwitchListener$lambda$1(this.f$0, compoundButton, z);
            }
        };
        getAdSwitch().setOnTouchListener(new View.OnTouchListener() { // from class: com.tmall.campus.profile.ui.AdvertisementSettingActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AdvertisementSettingActivity.initSwitchListener$lambda$2(this.f$0, view, motionEvent);
            }
        });
    }

    public static final void initSwitchListener$lambda$1(AdvertisementSettingActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.d("AdvertisementSettingActivity", "initSwitchListener: " + z);
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) null, (CoroutineStart) null, (Function2) new AdvertisementSettingActivity$initSwitchListener$1$1(z, this$0, null), 3, (Object) null);
    }

    public static final boolean initSwitchListener$lambda$2(final AdvertisementSettingActivity this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() != 0 || !this$0.getAdSwitch().isChecked()) {
            return false;
        }
        ConfirmDialog confirmDialogCreate = ConfirmDialog.INSTANCE.create(null, Resource.getString(R$string.personal_advertisement_alert), Resource.getString(R$string.think_about), Resource.getString(R$string.confirm_close));
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        confirmDialogCreate.show(supportFragmentManager, (String) null);
        confirmDialogCreate.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.profile.ui.AdvertisementSettingActivity$initSwitchListener$2$1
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
                    return;
                }
                Logger.viewClick$default(Logger.INSTANCE, "page_advertisesetting", BlockEnum.MYSPACE_ADS_MANAGEMENT_CLOSE.getBlock(), null, 4, null);
                String str = this.this$0.profileId;
                if (str != null) {
                    this.this$0.getSettingViewModel().updateCommonStatus(str, "openProfileAdvertisement", false);
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerSwitchListener(CompoundButton.OnCheckedChangeListener listener) {
        getAdSwitch().setOnCheckedChangeListener(listener);
    }

    public final void setAdPersonalized(Boolean bool) {
        Unit unit;
        if (bool != null) {
            updateLimitPersonalAds(bool.booleanValue());
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            updateLimitPersonalAds(true);
        }
    }

    public final void updateLimitPersonalAds(final boolean isOpen) {
        UMNAdManager.updatePrivacyConfig(new UMNPrivacyConfig() { // from class: com.tmall.campus.profile.ui.AdvertisementSettingActivity.updateLimitPersonalAds.1
            @Override // com.ubixnow.core.api.UMNPrivacyConfig
            /* JADX INFO: renamed from: isLimitPersonalAds, reason: from getter */
            public boolean get$isOpen() {
                return isOpen;
            }
        });
        ATSDK.setPersonalizedAdStatus(isOpen ? 1 : 2);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        super.startWork();
        CommonPreferences.INSTANCE.loadCommonPreference("openProfileAdvertisement");
    }
}
