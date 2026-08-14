package com.taobao.themis.ability.basic.navbar;

import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.taobao.android.abilityidl.ability.AbsNavBarAbility;
import com.taobao.android.abilityidl.ability.INavBarSetRightItemEvents;
import com.taobao.android.abilityidl.ability.INavBarSetShareConfigEvents;
import com.taobao.android.abilityidl.ability.NavBarColor;
import com.taobao.android.abilityidl.ability.NavBarImmersiveParams;
import com.taobao.android.abilityidl.ability.NavBarSetRightItemParams;
import com.taobao.android.abilityidl.ability.NavBarShareParams;
import com.taobao.android.abilityidl.ability.NavBarTheme;
import com.taobao.android.abilityidl.ability.NavBarTitle;
import com.taobao.android.abilityidl.ability.NavBarTitleImage;
import com.taobao.android.abilityidl.ability.NavBarToggleNavBarVisibilityParams;
import com.taobao.android.abilityidl.callback.IAbilityCallback;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.adapter.IShareAdapter$ShareConfig;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.extension.page.ISharePageExtension;
import com.taobao.themis.kernel.extension.page.ISystemWindowPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.CommonExtKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSNavBarAbility.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0014H\u0016J \u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0017H\u0016J \u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\nH\u0016J \u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010!\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006#"}, m86443d2 = {"Lcom/taobao/themis/ability/basic/navbar/TMSNavBarAbility;", "Lcom/taobao/android/abilityidl/ability/AbsNavBarAbility;", "()V", AKConst.API_HIDE, "", AtomString.ATOM_EXT_context, "Lcom/alibaba/ability/env/IAbilityContext;", "params", "Lcom/taobao/android/abilityidl/ability/NavBarToggleNavBarVisibilityParams;", "callback", "Lcom/taobao/android/abilityidl/callback/IAbilityCallback;", "hideBackButton", "hideRightItem", "hideStatusBar", "setBgColor", "Lcom/taobao/android/abilityidl/ability/NavBarColor;", "setImmersive", "Lcom/taobao/android/abilityidl/ability/NavBarImmersiveParams;", "setRightItem", "Lcom/taobao/android/abilityidl/ability/NavBarSetRightItemParams;", "Lcom/taobao/android/abilityidl/ability/INavBarSetRightItemEvents;", "setShareConfig", "Lcom/taobao/android/abilityidl/ability/NavBarShareParams;", "Lcom/taobao/android/abilityidl/ability/INavBarSetShareConfigEvents;", "setTheme", "Lcom/taobao/android/abilityidl/ability/NavBarTheme;", C3793d.f5684o, "Lcom/taobao/android/abilityidl/ability/NavBarTitle;", "setTitleColor", "setTitleImage", "Lcom/taobao/android/abilityidl/ability/NavBarTitleImage;", "show", C3793d.f5686q, "showStatusBar", "Companion", "themis_ability_basic_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSNavBarAbility extends AbsNavBarAbility {
    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void setShareConfig(@NotNull IAbilityContext context, @NotNull NavBarShareParams params, @NotNull INavBarSetShareConfigEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onResult(false);
            return;
        }
        IShareAdapter$ShareConfig iShareAdapter$ShareConfig = new IShareAdapter$ShareConfig(params.businessId, params.url, params.title, params.text, params.image, params.templateParams, null, null, 192, null);
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        ISharePageExtension iSharePageExtension = (ISharePageExtension) tMSPage.getExtension(ISharePageExtension.class);
        if (iSharePageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound(null));
        } else {
            iSharePageExtension.setShareConfig(iShareAdapter$ShareConfig);
            callback.onResult(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setTheme(@NotNull IAbilityContext context, @NotNull NavBarTheme params, @NotNull IAbilityCallback callback) {
        Window.Theme theme;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        String str = params.theme;
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 3005871) {
            if (iHashCode == 3075958) {
                if (lowerCase.equals("dark")) {
                    theme = Window.Theme.DARK;
                }
            } else {
                theme = (iHashCode == 102970646 && lowerCase.equals(AtomString.ATOM_EXT_light)) ? Window.Theme.LIGHT : null;
            }
        } else if (lowerCase.equals("auto")) {
            theme = Window.Theme.AUTO;
        }
        if (theme == null) {
            callback.onError(ErrorResult.StandardError.paramsInvalid("theme is invalid"));
            return;
        }
        ISystemWindowPageExtension iSystemWindowPageExtension = (ISystemWindowPageExtension) tMSPage.getExtension(ISystemWindowPageExtension.class);
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        if (iSystemWindowPageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
            return;
        }
        Window window = tMSPage.getPageParams().getPageModel().getWindow();
        if (window != null) {
            window.setNavBarTheme(theme);
        }
        if (iSystemWindowPageExtension == null) {
            return;
        }
        iSystemWindowPageExtension.setStatusBarDarkFont(theme == Window.Theme.LIGHT);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void setTitle(@NotNull IAbilityContext context, @NotNull NavBarTitle params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void setTitleColor(@NotNull IAbilityContext context, @NotNull NavBarColor params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void setTitleImage(@NotNull IAbilityContext context, @NotNull NavBarTitleImage params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void setBgColor(@NotNull IAbilityContext context, @NotNull NavBarColor params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void hide(@NotNull IAbilityContext context, @NotNull NavBarToggleNavBarVisibilityParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void show(@NotNull IAbilityContext context, @NotNull NavBarToggleNavBarVisibilityParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void showStatusBar(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        ISystemWindowPageExtension iSystemWindowPageExtension = (ISystemWindowPageExtension) tMSPage.getExtension(ISystemWindowPageExtension.class);
        if (iSystemWindowPageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
            return;
        }
        Window window = tMSPage.getPageParams().getPageModel().getWindow();
        if (window != null) {
            window.setStatusBarHide(Boolean.FALSE);
        }
        iSystemWindowPageExtension.setStatusBarHide(false);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void hideStatusBar(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        ISystemWindowPageExtension iSystemWindowPageExtension = (ISystemWindowPageExtension) tMSPage.getExtension(ISystemWindowPageExtension.class);
        if (iSystemWindowPageExtension == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
            return;
        }
        Window window = tMSPage.getPageParams().getPageModel().getWindow();
        if (window != null) {
            window.setStatusBarHide(Boolean.TRUE);
        }
        iSystemWindowPageExtension.setStatusBarHide(true);
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void setRightItem(@NotNull IAbilityContext context, @NotNull NavBarSetRightItemParams params, @NotNull INavBarSetRightItemEvents callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound(null));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound(null));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound(null));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void hideRightItem(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void showBackButton(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void hideBackButton(@NotNull IAbilityContext context, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
    }

    @Override // com.taobao.android.abilityidl.ability.AbsNavBarAbility
    public void setImmersive(@NotNull IAbilityContext context, @NotNull NavBarImmersiveParams params, @NotNull IAbilityCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (CommonExtKt.getTMSInstance(context) == null) {
            callback.onError(ErrorResult.StandardError.containerInstanceNotFound("容器实例未找到"));
            return;
        }
        ITMSPage tMSPage = CommonExtKt.getTMSPage(context);
        if (tMSPage == null) {
            callback.onError(ErrorResult.StandardError.containerPageNotFound("容器页面未找到"));
            return;
        }
        PageContext pageContext = tMSPage.getPageContext();
        if (pageContext == null) {
            callback.onError(ErrorResult.StandardError.containerExtensionNotFound("容器能力未实现"));
            return;
        }
        boolean z = params.immersive;
        Window window = tMSPage.getPageParams().getPageModel().getWindow();
        if (window != null) {
            window.setNavBarImmersive(Boolean.valueOf(z));
        }
        pageContext.getTitleBar();
        IPageContainer mPageContainer = pageContext.getMPageContainer();
        if (mPageContainer == null) {
            return;
        }
        mPageContainer.setTitleBarImmersive(z);
    }
}
