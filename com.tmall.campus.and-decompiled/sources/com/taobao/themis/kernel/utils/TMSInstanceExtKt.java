package com.taobao.themis.kernel.utils;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.module.builtin.WXDomModule;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.external.embed.SinglePageStartParams;
import com.taobao.themis.external.embed.StartParams;
import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.TMSInstanceBinder;
import com.taobao.themis.kernel.adapter.INavigatorAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.ContainerModel;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.TabBar;
import com.taobao.themis.kernel.metaInfo.manifest.TabBarItem;
import com.taobao.themis.kernel.runtime.TMSRenderOptions;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSInstanceExt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0000*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u000b\u001a\u0004\u0018\u00010\t*\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\r\u0010\u0003\u001a\u0011\u0010\u000e\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0017\u001a\u00020\u0016*\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u0019\u001a\u00020\u0016*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0018\u001a\u0011\u0010\u001a\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u0003\u001a\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u000f\u001a\u0011\u0010\u001c\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u0003¨\u0006\u001d"}, m86443d2 = {"Lcom/taobao/themis/kernel/TMSInstance;", "", "isMiniGame", "(Lcom/taobao/themis/kernel/TMSInstance;)Z", "Landroid/content/Context;", "getInstance", "(Landroid/content/Context;)Lcom/taobao/themis/kernel/TMSInstance;", "", "pageId", "Lcom/taobao/themis/kernel/container/Window;", AtomString.ATOM_EXT_window, "getTargetPageWindow", "(Lcom/taobao/themis/kernel/TMSInstance;Ljava/lang/String;Lcom/taobao/themis/kernel/container/Window;)Lcom/taobao/themis/kernel/container/Window;", "isTinyApp", "getThemisUserAgent", "(Lcom/taobao/themis/kernel/TMSInstance;)Ljava/lang/String;", "Lcom/taobao/themis/kernel/metaInfo/manifest/TabBarItem;", "getTabItemFromTabBar", "(Lcom/taobao/themis/kernel/TMSInstance;Ljava/lang/String;)Lcom/taobao/themis/kernel/metaInfo/manifest/TabBarItem;", "Lcom/taobao/themis/kernel/container/PageModel;", "getPageModelFromPages", "(Lcom/taobao/themis/kernel/TMSInstance;Ljava/lang/String;)Lcom/taobao/themis/kernel/container/PageModel;", "", "downgradeUniApp", "(Lcom/taobao/themis/kernel/TMSInstance;)V", "autoReload", "embedBgTransparent", "getFrameworkVersion", "enableLaunchNG", "themis_kernel_release"}, m86444k = 2, m86445mv = {1, 6, 0})
public final class TMSInstanceExtKt {
    public static final boolean isMiniGame(@NotNull TMSInstance tMSInstance) {
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        return tMSInstance.getSolutionType() == TMSSolutionType.MINIGAME;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final TMSInstance getInstance(@NotNull Context context) {
        TMSInstanceBinder tMSInstanceBinder;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context instanceof MutableContextWrapper) {
            try {
                Object baseContext = ((MutableContextWrapper) context).getBaseContext();
                if (baseContext == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.taobao.themis.kernel.TMSInstanceBinder");
                }
                tMSInstanceBinder = (TMSInstanceBinder) baseContext;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            tMSInstanceBinder = context instanceof TMSInstanceBinder ? (TMSInstanceBinder) context : null;
        }
        if (tMSInstanceBinder == null) {
            return null;
        }
        return tMSInstanceBinder.getTMSInstance();
    }

    @Nullable
    public static final Window getTargetPageWindow(@NotNull TMSInstance tMSInstance, @Nullable String str, @Nullable Window window) {
        Object next;
        PageModel pageModel;
        Object next2;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        ContainerModel containerModel = tMSInstance.getContainerModel();
        if (containerModel == null) {
            return null;
        }
        if (str == null) {
            pageModel = null;
        } else {
            List<PageModel> pages = containerModel.getPages();
            if (pages == null) {
                pageModel = null;
            } else {
                Iterator<T> it = pages.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((PageModel) next).getId(), str)) {
                        break;
                    }
                }
                pageModel = (PageModel) next;
            }
            if (pageModel == null) {
                Iterator<T> it2 = containerModel.getExternalRegisteredPages().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    if (Intrinsics.areEqual(((PageModel) next2).getId(), str)) {
                        break;
                    }
                }
                pageModel = (PageModel) next2;
            }
        }
        Window.Companion companion = Window.Companion;
        Window window2 = containerModel.getWindow();
        if (window2 == null) {
            window2 = new Window(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }
        Window window3 = pageModel != null ? pageModel.getWindow() : null;
        if (window3 == null) {
            window3 = new Window(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
        }
        return companion.merge(companion.merge(window2, window3), window == null ? new Window(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null) : window);
    }

    public static final boolean isTinyApp(@NotNull TMSInstance tMSInstance) {
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        TMSMetaInfoWrapper metaInfo = tMSInstance.getMetaInfo();
        return Intrinsics.areEqual(metaInfo == null ? null : metaInfo.getBizType(), "TinyApp");
    }

    @NotNull
    public static final String getThemisUserAgent(@NotNull TMSInstance tMSInstance) {
        String str;
        String customUserAgent;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        boolean zIsTinyApp = isTinyApp(tMSInstance);
        ArrayList arrayList = new ArrayList();
        if (zIsTinyApp) {
            arrayList.add("TinyApp");
        }
        if (!arrayList.isEmpty()) {
            str = "Themis/1.7.159 (" + CollectionsKt___CollectionsKt.joinToString$default(arrayList, ";", null, null, 0, null, null, 62, null) + DinamicTokenizer.TokenRPR;
        } else {
            str = "Themis/1.7.159";
        }
        StartParams startParams = (StartParams) tMSInstance.getData(StartParams.class);
        if (startParams == null) {
            startParams = null;
        }
        if (startParams == null || (customUserAgent = startParams.getCustomUserAgent()) == null) {
            return str;
        }
        return str + ' ' + customUserAgent;
    }

    @Nullable
    public static final TabBarItem getTabItemFromTabBar(@NotNull TMSInstance tMSInstance, @NotNull String pageId) {
        TabBar tabBar;
        List<TabBarItem> items;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        ContainerModel containerModel = tMSInstance.getContainerModel();
        Object obj = null;
        if (containerModel == null || (tabBar = containerModel.getTabBar()) == null || (items = tabBar.getItems()) == null) {
            return null;
        }
        Iterator<T> it = items.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((TabBarItem) next).getPageId(), pageId)) {
                obj = next;
                break;
            }
        }
        return (TabBarItem) obj;
    }

    @Nullable
    public static final PageModel getPageModelFromPages(@NotNull TMSInstance tMSInstance, @NotNull String pageId) {
        Object next;
        PageModel pageModel;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        ContainerModel containerModel = tMSInstance.getContainerModel();
        Object obj = null;
        if (containerModel != null) {
            List<PageModel> pages = containerModel.getPages();
            if (pages == null) {
                pageModel = null;
            } else {
                Iterator<T> it = pages.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.areEqual(((PageModel) next).getId(), pageId)) {
                        break;
                    }
                }
                pageModel = (PageModel) next;
            }
            if (pageModel == null) {
                Iterator<T> it2 = containerModel.getExternalRegisteredPages().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((PageModel) next2).getId(), pageId)) {
                        obj = next2;
                        break;
                    }
                }
            } else {
                obj = pageModel;
            }
        }
        return (PageModel) obj;
    }

    public static final void downgradeUniApp(@NotNull TMSInstance tMSInstance) {
        String string;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        if (TMSConfigUtils.enableDowngradeUniAppWhenMainfestHasError() && tMSInstance.getContainerType() == TMSContainerType.GENERIC) {
            TMSUniAppUtils tMSUniAppUtils = TMSUniAppUtils.INSTANCE;
            String url = tMSInstance.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "this.url");
            String pageRendererFromQuery = tMSUniAppUtils.getPageRendererFromQuery(url);
            Uri.Builder builderBuildUpon = TMSUrlUtils.parseUrl(tMSInstance.getUrl()).buildUpon();
            if (Intrinsics.areEqual(pageRendererFromQuery, "weex")) {
                string = builderBuildUpon.appendQueryParameter("weex_force_tms", "true").appendQueryParameter("tms_force_weex", "true").appendQueryParameter("wh_weex", "true").appendQueryParameter("weex_mode", WXDomModule.NAME).build().toString();
            } else {
                string = builderBuildUpon.appendQueryParameter("tms_force_h5", "true").build().toString();
            }
            String str = string;
            Intrinsics.checkNotNullExpressionValue(str, "when (renderer) {\n      …    .toString()\n        }");
            INavigatorAdapter iNavigatorAdapter = (INavigatorAdapter) TMSAdapterManager.get(INavigatorAdapter.class);
            if (iNavigatorAdapter != null) {
                Activity activity = tMSInstance.getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "this.activity");
                Bundle extras = tMSInstance.getActivity().getIntent().getExtras();
                if (extras != null) {
                    extras.remove("oriUrl");
                }
                Unit unit = Unit.INSTANCE;
                Boolean bool = Boolean.TRUE;
                iNavigatorAdapter.openURL(activity, str, extras, null, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("skipAllProcessor", bool), TuplesKt.m86450to("className", tMSInstance.getActivity().getClass().getName()), TuplesKt.m86450to("disableTransition", bool)));
            }
            tMSInstance.getActivity().finish();
        }
    }

    public static final void autoReload(@NotNull final TMSInstance tMSInstance) {
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        if (Intrinsics.areEqual(TMSUrlUtils.getUrlParamByKey(tMSInstance.getUrl(), "tms_auto_reload"), "true")) {
            TMSLogger.m78603e("TMSInstanceExt", "has auto-reloaded once, skip");
        } else {
            CommonExtKt.runInMainThread(new Function0<Unit>() { // from class: com.taobao.themis.kernel.utils.TMSInstanceExtKt.autoReload.1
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
                    Object objM87511constructorimpl;
                    TMSInstance tMSInstance2 = tMSInstance;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        TMSRenderOptions tMSRenderOptions = new TMSRenderOptions();
                        tMSRenderOptions.url = Uri.parse(tMSInstance2.getUrl()).buildUpon().appendQueryParameter("tms_auto_reload", "true").build().toString();
                        tMSInstance2.reload(tMSRenderOptions);
                        objM87511constructorimpl = Result.m87511constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM87514exceptionOrNullimpl = Result.m87514exceptionOrNullimpl(objM87511constructorimpl);
                    if (thM87514exceptionOrNullimpl == null) {
                        return;
                    }
                    TMSLogger.m78605e("TMSInstanceExt", thM87514exceptionOrNullimpl);
                }
            });
        }
    }

    public static final boolean embedBgTransparent(@NotNull TMSInstance tMSInstance) {
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        StartParams startParams = (StartParams) tMSInstance.getData(StartParams.class);
        if (startParams == null || !(startParams instanceof SinglePageStartParams)) {
            startParams = null;
        }
        SinglePageStartParams singlePageStartParams = (SinglePageStartParams) startParams;
        if (singlePageStartParams == null) {
            return false;
        }
        return Intrinsics.areEqual(singlePageStartParams.getBgTransparent(), Boolean.TRUE);
    }

    @Nullable
    public static final String getFrameworkVersion(@NotNull TMSInstance tMSInstance) {
        String appVersion;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        TMSMetaInfoWrapper frameworkInfo = tMSInstance.getFrameworkInfo();
        if (frameworkInfo != null && (appVersion = frameworkInfo.getAppVersion()) != null) {
            return appVersion;
        }
        String extra = tMSInstance.getLaunchMonitorData().getExtra("frameworkVersion");
        if (extra == null) {
            return null;
        }
        return extra;
    }

    public static final boolean enableLaunchNG(@NotNull TMSInstance tMSInstance) {
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        return Intrinsics.areEqual(tMSInstance.getStartParams().getExtraData().getString("enableLaunchNG"), "true");
    }
}
