package com.tmall.campus.profile.p1496ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.widget.SettingsItemView;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PrivacySettingActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/PrivacySettingActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "()V", "advertisementView", "Lcom/tmall/campus/ui/widget/SettingsItemView;", "getAdvertisementView", "()Lcom/tmall/campus/ui/widget/SettingsItemView;", "advertisementView$delegate", "Lkotlin/Lazy;", "blackUser", "getBlackUser", "blackUser$delegate", "recommendView", "getRecommendView", "recommendView$delegate", "getLayoutId", "", "getTrackPageName", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "manageAdvertisement", "manageRecommendation", "startWork", "toBlackUser", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PrivacySettingActivity extends BaseScreenshotActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: recommendView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy recommendView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.PrivacySettingActivity$recommendView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_recommendation);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: advertisementView$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy advertisementView = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.PrivacySettingActivity$advertisementView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_advertisement);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: blackUser$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy blackUser = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.PrivacySettingActivity$blackUser$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_black_user);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
    }

    public final SettingsItemView getRecommendView() {
        return (SettingsItemView) this.recommendView.getValue();
    }

    public final SettingsItemView getAdvertisementView() {
        return (SettingsItemView) this.advertisementView.getValue();
    }

    public final SettingsItemView getBlackUser() {
        return (SettingsItemView) this.blackUser.getValue();
    }

    /* JADX INFO: compiled from: PrivacySettingActivity.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/PrivacySettingActivity$Companion;", "", "()V", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) PrivacySettingActivity.class));
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_privacy_setting;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        toBlackUser();
        manageAdvertisement();
        manageRecommendation();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_About";
    }

    public final void toBlackUser() {
        getBlackUser().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.PrivacySettingActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrivacySettingActivity.toBlackUser$lambda$0(this.f$0, view);
            }
        });
    }

    public static final void toBlackUser$lambda$0(PrivacySettingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.viewClick$default(Logger.INSTANCE, "Page_Setting", BlockEnum.SETTING_BLOCK_LIST.getBlock(), null, 4, null);
        BlackUserSettingActivity.INSTANCE.start(this$0);
    }

    public final void manageAdvertisement() {
        getAdvertisementView().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.PrivacySettingActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrivacySettingActivity.manageAdvertisement$lambda$2$lambda$1(this.f$0, view);
            }
        });
    }

    public static final void manageAdvertisement$lambda$2$lambda$1(PrivacySettingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AdvertisementSettingActivity.INSTANCE.start(this$0);
    }

    public final void manageRecommendation() {
        getRecommendView().setOnItemClickListener(new View.OnClickListener() { // from class: com.tmall.campus.profile.ui.PrivacySettingActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrivacySettingActivity.manageRecommendation$lambda$4$lambda$3(this.f$0, view);
            }
        });
    }

    public static final void manageRecommendation$lambda$4$lambda$3(PrivacySettingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecommendSettingActivity.INSTANCE.start(this$0);
    }
}
