package com.tmall.campus.profile.p1496ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseScreenshotActivity;
import com.tmall.campus.p1499ui.widget.SettingsItemView;
import com.tmall.campus.permission.PrivacyLinkProvider;
import com.tmall.campus.profile.R$id;
import com.tmall.campus.profile.R$layout;
import com.tmall.campus.profile.R$string;
import com.tmall.campus.route.RouterExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AboutAppActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0017J\b\u0010\u0018\u001a\u00020\u0016H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/AboutAppActivity;", "Lcom/tmall/campus/ui/base/BaseScreenshotActivity;", "()V", "itemPrivacyPolicy", "Lcom/tmall/campus/ui/widget/SettingsItemView;", "getItemPrivacyPolicy", "()Lcom/tmall/campus/ui/widget/SettingsItemView;", "itemPrivacyPolicy$delegate", "Lkotlin/Lazy;", "itemUserAgreement", "getItemUserAgreement", "itemUserAgreement$delegate", "tvVersion", "Landroid/widget/TextView;", "getTvVersion", "()Landroid/widget/TextView;", "tvVersion$delegate", "getLayoutId", "", "getTrackPageName", "", WeexContainerFragment.KEY_INIT_DATA, "", "initView", "startWork", "Companion", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AboutAppActivity extends BaseScreenshotActivity {

    /* JADX INFO: renamed from: tvVersion$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvVersion = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.profile.ui.AboutAppActivity$tvVersion$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TextView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_version);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (TextView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: itemUserAgreement$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy itemUserAgreement = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.AboutAppActivity$itemUserAgreement$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_user_agreement);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (SettingsItemView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: itemPrivacyPolicy$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy itemPrivacyPolicy = LazyKt__LazyJVMKt.lazy(new Function0<SettingsItemView>() { // from class: com.tmall.campus.profile.ui.AboutAppActivity$itemPrivacyPolicy$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SettingsItemView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.item_privacy_policy);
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

    public final TextView getTvVersion() {
        return (TextView) this.tvVersion.getValue();
    }

    public final SettingsItemView getItemUserAgreement() {
        return (SettingsItemView) this.itemUserAgreement.getValue();
    }

    public final SettingsItemView getItemPrivacyPolicy() {
        return (SettingsItemView) this.itemPrivacyPolicy.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_about_app;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    @SuppressLint({"SetTextI18n"})
    public void initView() {
        getTvVersion().setText(getResources().getString(R$string.version_tag) + getIntent().getStringExtra("version"));
        ViewExtensionsKt.setOnThrottleClickListener(getItemUserAgreement(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.AboutAppActivity.initView.1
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
                RouterExtensionsKt.openWebViewUrl((Activity) AboutAppActivity.this, PrivacyLinkProvider.INSTANCE.getUserServiceLink());
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getItemPrivacyPolicy(), new Function0<Unit>() { // from class: com.tmall.campus.profile.ui.AboutAppActivity.initView.2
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
                RouterExtensionsKt.openWebViewUrl((Activity) AboutAppActivity.this, PrivacyLinkProvider.INSTANCE.getPrivacyLink());
            }
        });
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "Page_About";
    }
}
