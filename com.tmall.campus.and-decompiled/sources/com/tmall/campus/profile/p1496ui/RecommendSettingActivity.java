package com.tmall.campus.profile.p1496ui;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.UserPreferenceInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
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

/* JADX INFO: compiled from: RecommendSettingActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\u0012\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u000fH\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/RecommendSettingActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "()V", "recommendSwitch", "Landroid/widget/Switch;", "getRecommendSwitch", "()Landroid/widget/Switch;", "recommendSwitch$delegate", "Lkotlin/Lazy;", "settingViewModel", "Lcom/tmall/campus/profile/ui/SettingsViewModel;", "getSettingViewModel", "()Lcom/tmall/campus/profile/ui/SettingsViewModel;", "settingViewModel$delegate", "switchListener", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "getLayoutId", "", "getTrackPageName", "", "initSwitchListener", "", "initView", "registerSwitchListener", "listener", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class RecommendSettingActivity extends BaseScreenshotActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: recommendSwitch$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy recommendSwitch = LazyKt__LazyJVMKt.lazy(new Function0<Switch>() { // from class: com.tmall.campus.profile.ui.RecommendSettingActivity$recommendSwitch$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Switch invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.switch_recommend);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (Switch) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: settingViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy settingViewModel = LazyKt__LazyJVMKt.lazy(new Function0<SettingsViewModel>() { // from class: com.tmall.campus.profile.ui.RecommendSettingActivity$settingViewModel$2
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
    public CompoundButton.OnCheckedChangeListener switchListener;

    public final Switch getRecommendSwitch() {
        return (Switch) this.recommendSwitch.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SettingsViewModel getSettingViewModel() {
        return (SettingsViewModel) this.settingViewModel.getValue();
    }

    /* JADX INFO: compiled from: RecommendSettingActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/RecommendSettingActivity$Companion;", "", "()V", "TAG", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) RecommendSettingActivity.class));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_recommendation_settings;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        initSwitchListener();
        MutableLiveData<UserPreferenceInfo> userRecommendStatusLiveData = UserCenter.INSTANCE.getUserRecommendStatusLiveData();
        final Function1<UserPreferenceInfo, Unit> function1 = new Function1<UserPreferenceInfo, Unit>() { // from class: com.tmall.campus.profile.ui.RecommendSettingActivity.initView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserPreferenceInfo userPreferenceInfo) {
                invoke2(userPreferenceInfo);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable UserPreferenceInfo userPreferenceInfo) {
                Log.d("RecommendSettingActivity", "initView: " + userPreferenceInfo);
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = null;
                if (userPreferenceInfo != null) {
                    RecommendSettingActivity.this.getRecommendSwitch().setChecked(userPreferenceInfo.getItemRecommend());
                    RecommendSettingActivity recommendSettingActivity = RecommendSettingActivity.this;
                    CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = recommendSettingActivity.switchListener;
                    if (onCheckedChangeListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("switchListener");
                    } else {
                        onCheckedChangeListener = onCheckedChangeListener2;
                    }
                    recommendSettingActivity.registerSwitchListener(onCheckedChangeListener);
                    return;
                }
                RecommendSettingActivity recommendSettingActivity2 = RecommendSettingActivity.this;
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener3 = recommendSettingActivity2.switchListener;
                if (onCheckedChangeListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("switchListener");
                } else {
                    onCheckedChangeListener = onCheckedChangeListener3;
                }
                recommendSettingActivity2.registerSwitchListener(onCheckedChangeListener);
            }
        };
        userRecommendStatusLiveData.observe(this, new Observer() { // from class: com.tmall.campus.profile.ui.RecommendSettingActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RecommendSettingActivity.initView$lambda$0(function1, obj);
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
        return "Page_RecommendSetting";
    }

    private final void initSwitchListener() {
        this.switchListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.tmall.campus.profile.ui.RecommendSettingActivity$$ExternalSyntheticLambda1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                RecommendSettingActivity.initSwitchListener$lambda$1(this.f$0, compoundButton, z);
            }
        };
    }

    public static final void initSwitchListener$lambda$1(RecommendSettingActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.d("RecommendSettingActivity", "initSwitchListener: " + z);
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this$0, (CoroutineContext) null, (CoroutineStart) null, (Function2) new RecommendSettingActivity$initSwitchListener$1$1(z, this$0, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerSwitchListener(CompoundButton.OnCheckedChangeListener listener) {
        getRecommendSwitch().setOnCheckedChangeListener(listener);
    }
}
