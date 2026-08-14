package com.taobao.themis.kernel.page;

import android.app.Application;
import androidx.annotation.ColorInt;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.themis.external.embed.StartParams;
import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.adapter.IEnvironmentService;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.extension.page.IFromPageExtension;
import com.taobao.themis.kernel.extension.page.tab.ITabItemPageExtension;
import com.taobao.themis.kernel.extension.page.tab.ITabPageExtension;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.runtime.TMSRenderProtocol;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.utils.TMSCommonUtils;
import com.taobao.themis.utils.TMSScreenUtils;
import io.noties.markwon.image.ImageSizeResolverDef;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageExt.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class PageExtKt {

    /* JADX INFO: compiled from: PageExt.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Window.WindowRatioConfig.values().length];
            iArr[Window.WindowRatioConfig.ALL.ordinal()] = 1;
            iArr[Window.WindowRatioConfig.LANDSCAPE.ordinal()] = 2;
            iArr[Window.WindowRatioConfig.PORTRAIT.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TMSSolutionType.values().length];
            iArr2[TMSSolutionType.UNIAPP.ordinal()] = 1;
            iArr2[TMSSolutionType.MINIGAME.ordinal()] = 2;
            iArr2[TMSSolutionType.CLUSTER_WIDGET.ordinal()] = 3;
            iArr2[TMSSolutionType.WIDGET.ordinal()] = 4;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final boolean isHomePage(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        return iTMSPage.getPageParams().getIsHomePage();
    }

    public static final boolean getNavBarImmersive(@NotNull ITMSPage iTMSPage) {
        Boolean navBarImmersive;
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        Window window = iTMSPage.getPageParams().getPageModel().getWindow();
        if (window == null || (navBarImmersive = window.getNavBarImmersive()) == null) {
            return false;
        }
        return navBarImmersive.booleanValue();
    }

    @NotNull
    public static final Window.Theme getNavBarTheme(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        Window window = iTMSPage.getPageParams().getPageModel().getWindow();
        Window.Theme navBarTheme = window == null ? null : window.getNavBarTheme();
        return navBarTheme == null ? Window.Theme.LIGHT : navBarTheme;
    }

    @ColorInt
    @Nullable
    public static final Integer getPageBgColor(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        Window window = iTMSPage.getPageParams().getPageModel().getWindow();
        if (window == null) {
            return null;
        }
        return window.getPageBgColor();
    }

    @NotNull
    public static final Window.Orientation getOrientation(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        Window window = iTMSPage.getPageParams().getPageModel().getWindow();
        Window.Orientation orientation = window == null ? null : window.getOrientation();
        return orientation == null ? Window.Orientation.PORTRAIT : orientation;
    }

    public static final boolean getStatusBarHide(@NotNull ITMSPage iTMSPage) {
        Boolean statusBarHide;
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        Window window = iTMSPage.getPageParams().getPageModel().getWindow();
        if (window == null || (statusBarHide = window.getStatusBarHide()) == null) {
            return false;
        }
        return statusBarHide.booleanValue();
    }

    public static final boolean getHideHomeIndicator(@NotNull ITMSPage iTMSPage) {
        Boolean hideHomeIndicator;
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        Window window = iTMSPage.getPageParams().getPageModel().getWindow();
        if (window == null || (hideHomeIndicator = window.getHideHomeIndicator()) == null) {
            return false;
        }
        return hideHomeIndicator.booleanValue();
    }

    public static final boolean isForceWindowRatio(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        IEnvironmentService iEnvironmentService = (IEnvironmentService) TMSAdapterManager.get(IEnvironmentService.class);
        if (!TMSCommonUtils.isPadOrFold(iEnvironmentService == null ? null : iEnvironmentService.getApplicationContext())) {
            return false;
        }
        Window window = iTMSPage.getPageParams().getPageModel().getWindow();
        Window.WindowRatioConfig windowRatioConfig = window != null ? window.getWindowRatioConfig() : null;
        int i = windowRatioConfig == null ? -1 : WhenMappings.$EnumSwitchMapping$0[windowRatioConfig.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (getOrientation(iTMSPage) != Window.Orientation.LANDSCAPE) {
                    return false;
                }
            } else if (i != 3 || getOrientation(iTMSPage) != Window.Orientation.PORTRAIT) {
                return false;
            }
        }
        return true;
    }

    public static final int getSafeAreaTop(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        boolean statusBarImmersiveEnable = iTMSPage.getPageParams().getStatusBarImmersiveEnable();
        Application application = iTMSPage.getInstance().getApplication();
        if (iTMSPage.getInstance().getContainerType() != TMSContainerType.EMBEDDED) {
            if (statusBarImmersiveEnable) {
                return TMSScreenUtils.px2dip(application, TMSScreenUtils.getStatusBarHeight(application));
            }
            return 0;
        }
        StartParams startParams = (StartParams) iTMSPage.getInstance().getData(StartParams.class);
        if (startParams == null) {
            startParams = null;
        }
        if (startParams == null) {
            return 0;
        }
        startParams.getSafeArea();
        return 0;
    }

    public static final int getSafeAreaBottom(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        StartParams startParams = (StartParams) iTMSPage.getInstance().getData(StartParams.class);
        if (startParams == null) {
            startParams = null;
        }
        if (startParams == null) {
            return 0;
        }
        startParams.getSafeArea();
        return 0;
    }

    public static final int getSafeAreaLeft(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        StartParams startParams = (StartParams) iTMSPage.getInstance().getData(StartParams.class);
        if (startParams == null) {
            startParams = null;
        }
        if (startParams == null) {
            return 0;
        }
        startParams.getSafeArea();
        return 0;
    }

    public static final int getSafeAreaRight(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        StartParams startParams = (StartParams) iTMSPage.getInstance().getData(StartParams.class);
        if (startParams == null) {
            startParams = null;
        }
        if (startParams == null) {
            return 0;
        }
        startParams.getSafeArea();
        return 0;
    }

    public static final int getTabBarHeight(@NotNull ITMSPage iTMSPage) {
        ITabPageExtension tabPageExtension;
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        if (!iTMSPage.getPageParams().isTabItemPage() || (tabPageExtension = getTabPageExtension(iTMSPage)) == null) {
            return 0;
        }
        return tabPageExtension.getTabBarHeight();
    }

    public static final int getNavBarHeight(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        PageContext pageContext = iTMSPage.getPageContext();
        if (pageContext == null) {
            return 0;
        }
        pageContext.getTitleBar();
        return 0;
    }

    @NotNull
    public static final PageProperties getPageProperties(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        String id = iTMSPage.getPageParams().getPageModel().getId();
        IFromPageExtension iFromPageExtension = (IFromPageExtension) iTMSPage.getExtension(IFromPageExtension.class);
        return new PageProperties(id, iFromPageExtension == null ? null : iFromPageExtension.getFromPageUrl(), iTMSPage.getPageParams().isPreRender());
    }

    public static final String quote(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(DinamicTokenizer.TokenSQ);
        sb.append((Object) str);
        sb.append(DinamicTokenizer.TokenSQ);
        return sb.toString();
    }

    @NotNull
    public static final String getInjectEarlyScript(@NotNull ITMSPage iTMSPage, boolean z) {
        AppManifest manifest;
        AppManifest.AppInfo appInfo;
        AppManifest manifest2;
        AppManifest.Container container;
        AppManifest.Solution solution;
        AppManifest manifest3;
        AppManifest.AppInfo appInfo2;
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        int tabBarHeight = getTabBarHeight(iTMSPage);
        TMSMetaInfoWrapper metaInfo = iTMSPage.getInstance().getMetaInfo();
        String appId = (metaInfo == null || (manifest = metaInfo.getManifest()) == null || (appInfo = manifest.getAppInfo()) == null) ? null : appInfo.getAppId();
        String strName = iTMSPage.getInstance().getSolutionType().name();
        TMSMetaInfoWrapper metaInfo2 = iTMSPage.getInstance().getMetaInfo();
        String type = (metaInfo2 == null || (manifest2 = metaInfo2.getManifest()) == null || (container = manifest2.getContainer()) == null || (solution = container.getSolution()) == null) ? null : solution.getType();
        TMSMetaInfoWrapper metaInfo3 = iTMSPage.getInstance().getMetaInfo();
        JSONObject bizInfo = (metaInfo3 == null || (manifest3 = metaInfo3.getManifest()) == null || (appInfo2 = manifest3.getAppInfo()) == null) ? null : appInfo2.getBizInfo();
        PageProperties pageProperties = getPageProperties(iTMSPage);
        String id = pageProperties.getId();
        String fromURL = pageProperties.getFromURL();
        Application application = iTMSPage.getInstance().getApplication();
        String str = "document.documentElement.style.setProperty('--safe-area-inset-top', '" + getSafeAreaTop(iTMSPage) + "px');\n            document.documentElement.style.setProperty('--safe-area-inset-left', '" + getSafeAreaLeft(iTMSPage) + "px');\n            document.documentElement.style.setProperty('--safe-area-inset-right', '" + getSafeAreaRight(iTMSPage) + "px');\n            document.documentElement.style.setProperty('--safe-area-inset-bottom', '" + getSafeAreaBottom(iTMSPage) + "px');\n            document.documentElement.style.setProperty('--tabbar-height', '" + tabBarHeight + "px');\n            document.documentElement.style.setProperty('--navbar-height', '" + getNavBarHeight(iTMSPage) + "px');\n            document.documentElement.style.setProperty('--statusbar-height', '" + TMSScreenUtils.px2dip(application, TMSScreenUtils.getStatusBarHeight(application)) + "px');";
        StringBuilder sb = new StringBuilder();
        sb.append("javascript:(function() {\n            var appContext = {\n                appId: ");
        sb.append((Object) quote(appId));
        sb.append(",\n                solution: ");
        sb.append((Object) quote(strName));
        sb.append(",\n                UIMode: ");
        sb.append((Object) quote(type));
        sb.append(",\n                bizInfo: ");
        sb.append((Object) (bizInfo != null ? bizInfo.toJSONString() : null));
        sb.append("\n            };\n            \n            var pageContext = {\n                id: ");
        sb.append((Object) quote(id));
        sb.append(",\n                fromURL: ");
        sb.append((Object) quote(fromURL));
        sb.append(",\n                tabBarHeight: ");
        sb.append(tabBarHeight);
        sb.append(",\n                preRender: ");
        sb.append(pageProperties.isPreRender());
        sb.append("\n            };\n\n            window.themis = {\n                appContext: appContext,\n                pageContext: pageContext\n            };\n            \n            ");
        if (z) {
            str = "!(function(){var style=document.createElement(\"style\");style.setAttribute(\"type\",\"text/css\");style.textContent=\":root{--safe-area-inset-top:env(safe-area-inset-top);--safe-area-inset-left:env(safe-area-inset-left);--safe-area-inset-right:env(safe-area-inset-right);--safe-area-inset-bottom:env(safe-area-inset-bottom);--tabbar-height:env(tabbar-height);--navbar-height:env(navbar-height);--statusbar-height:env(statusbar-height)}\";document.head.appendChild(style)})();";
        }
        sb.append(str);
        sb.append("\n        })();");
        return sb.toString();
    }

    public static final void updatePageContextVariable(@NotNull ITMSPage iTMSPage, boolean z, @NotNull TMSRenderProtocol render) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        Intrinsics.checkNotNullParameter(render, "render");
        int tabBarHeight = getTabBarHeight(iTMSPage);
        String fromURL = getPageProperties(iTMSPage).getFromURL();
        if (z) {
            render.updateEnv("tabBarHeight", Integer.valueOf(tabBarHeight));
        } else {
            render.updateEnv("--tabbar-height", tabBarHeight + ImageSizeResolverDef.UNIT_PX);
        }
        render.execJSToRender(StringsKt__IndentKt.trimIndent("\n        if (window.themis && window.themis.pageContext) {\n            window.themis.pageContext.tabBarHeight = " + tabBarHeight + ";\n            window.themis.pageContext.fromURL = " + ((Object) quote(fromURL)) + ";\n        }\n    "), "updatePageContextVariable");
    }

    @Nullable
    public static final ITabPageExtension getTabPageExtension(@NotNull ITMSPage iTMSPage) {
        ITMSPage tabPage;
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        ITabItemPageExtension iTabItemPageExtension = (ITabItemPageExtension) iTMSPage.getExtension(ITabItemPageExtension.class);
        if (iTabItemPageExtension == null || (tabPage = iTabItemPageExtension.getTabPage()) == null) {
            return null;
        }
        return (ITabPageExtension) tabPage.getExtension(ITabPageExtension.class);
    }

    @Nullable
    public static final String generateBusinessId(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        TMSSolutionType solutionType = iTMSPage.getInstance().getSolutionType();
        int i = solutionType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[solutionType.ordinal()];
        if (i == 1) {
            return iTMSPage.getInstance().getUniAppId();
        }
        if (i == 2) {
            return Intrinsics.stringPlus("canvas_", iTMSPage.getInstance().getAppId());
        }
        if (i == 3 || i == 4) {
            return Intrinsics.stringPlus("widget_", iTMSPage.getInstance().getAppId());
        }
        return null;
    }

    @Nullable
    public static final String getMegaNamespace(@NotNull ITMSPage iTMSPage) {
        Intrinsics.checkNotNullParameter(iTMSPage, "<this>");
        TMSSolutionType solutionType = iTMSPage.getInstance().getSolutionType();
        int i = solutionType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[solutionType.ordinal()];
        if (i == 2) {
            return "canvas";
        }
        if (i == 3 || i == 4) {
            return DXMsgConstant.DX_MSG_WIDGET;
        }
        return null;
    }
}
