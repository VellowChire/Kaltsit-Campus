package com.taobao.themis.kernel.page;

import android.app.Activity;
import android.net.Uri;
import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.adapter.IGlobalMenuAdapter;
import com.taobao.themis.kernel.adapter.ITMSRUMAdapter;
import com.taobao.themis.kernel.container.ContainerModel;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.container.p1474ui.titlebar.IGlobalMenuPageExtension;
import com.taobao.themis.kernel.extension.controller.EmbedContainerPageExtension;
import com.taobao.themis.kernel.extension.page.AppAPMPageExtension;
import com.taobao.themis.kernel.extension.page.AppCloseAppPageExtension;
import com.taobao.themis.kernel.extension.page.AppPageClosePageExtension;
import com.taobao.themis.kernel.extension.page.DefaultFirstPageExtension;
import com.taobao.themis.kernel.extension.page.DefaultSharePageExtension;
import com.taobao.themis.kernel.extension.page.FromPageExtension;
import com.taobao.themis.kernel.extension.page.IAPMPageExtension;
import com.taobao.themis.kernel.extension.page.OrientationPageExtension;
import com.taobao.themis.kernel.extension.page.PageResizePageExtension;
import com.taobao.themis.kernel.extension.page.SystemWindowPageExtension;
import com.taobao.themis.kernel.extension.page.TMSErrorMessagePageExtension;
import com.taobao.themis.kernel.extension.page.UniAPIPageCloseInterceptor;
import com.taobao.themis.kernel.extension.page.WillBePoppedExtension;
import com.taobao.themis.kernel.extension.page.rum.IRUMPageExtension;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.monitor.IRumPerformanceMonitor;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.lifecycle.APMLifeCycleListener;
import com.taobao.themis.kernel.page.lifecycle.OrientationLifeCycleListener;
import com.taobao.themis.kernel.page.lifecycle.RUMLifeCycleListener;
import com.taobao.themis.kernel.page.lifecycle.SessionLifeCycleListener;
import com.taobao.themis.kernel.page.lifecycle.TitleBarLifeCycleListener;
import com.taobao.themis.kernel.page.lifecycle.UTLifeCycleListener;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.utils.TMSUrlUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSBasePageFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
public class TMSBasePageFactory implements ITMSPageFactory {

    @NotNull
    public final TMSInstance instance;

    /* JADX INFO: compiled from: TMSBasePageFactory.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TMSSolutionType.values().length];
            iArr[TMSSolutionType.UNIAPP.ordinal()] = 1;
            iArr[TMSSolutionType.MINIGAME.ordinal()] = 2;
            iArr[TMSSolutionType.WEB_SINGLE_PAGE.ordinal()] = 3;
            iArr[TMSSolutionType.MIX.ordinal()] = 4;
            iArr[TMSSolutionType.WEEX.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TMSBasePageFactory(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.instance = instance;
    }

    @NotNull
    public final TMSInstance getInstance() {
        return this.instance;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageFactory
    @Nullable
    public ITMSPage createPageById(@NotNull String pageId, @Nullable Window window, @Nullable String str, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        PageModel pageModelFromPages = TMSInstanceExtKt.getPageModelFromPages(this.instance, pageId);
        if (pageModelFromPages == null) {
            return null;
        }
        return createPage(this.instance, pageModelFromPages.copy((8157 & 1) != 0 ? pageModelFromPages.f71323id : null, (8157 & 2) != 0 ? pageModelFromPages.url : str == null ? pageModelFromPages.getUrl() : str, (8157 & 4) != 0 ? pageModelFromPages.version : null, (8157 & 8) != 0 ? pageModelFromPages.renderer : null, (8157 & 16) != 0 ? pageModelFromPages.external : false, (8157 & 32) != 0 ? pageModelFromPages.window : TMSInstanceExtKt.getTargetPageWindow(this.instance, pageId, window), (8157 & 64) != 0 ? pageModelFromPages.queryPass : null, (8157 & 128) != 0 ? pageModelFromPages.autofocus : false, (8157 & 256) != 0 ? pageModelFromPages.pageType : null, (8157 & 512) != 0 ? pageModelFromPages.children : null, (8157 & 1024) != 0 ? pageModelFromPages.groupConfig : null, (8157 & 2048) != 0 ? pageModelFromPages.fallbackStrategy : null, (8157 & 4096) != 0 ? pageModelFromPages.enableFallback : false), jSONObject == null ? new JSONObject() : jSONObject);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPageFactory
    @NotNull
    public ITMSPage createPageByUrl(@NotNull String url, @Nullable Window window, @Nullable JSONObject jSONObject, @Nullable String str) {
        Window window2;
        Intrinsics.checkNotNullParameter(url, "url");
        if (window == null) {
            ContainerModel containerModel = this.instance.getContainerModel();
            window2 = containerModel == null ? null : containerModel.getWindow();
        } else {
            window2 = window;
        }
        return createPage(this.instance, new PageModel(null, url, null, null, false, window2, null, false, null, null, null, null, false, 8157, null), jSONObject == null ? new JSONObject() : jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ITMSPage createPage(@NotNull TMSInstance instance, @NotNull PageModel pageModel, @NotNull JSONObject extraPrams) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(pageModel, "pageModel");
        Intrinsics.checkNotNullParameter(extraPrams, "extraPrams");
        try {
            IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(instance);
            if (iRumPerformanceMonitorRumPerformanceMonitor != null) {
                iRumPerformanceMonitorRumPerformanceMonitor.addPoint("firstPageStartCreate");
            }
            TMSSolutionType solutionType = instance.getSolutionType();
            int i = solutionType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[solutionType.ordinal()];
            boolean zAreEqual = true;
            if (i != 1 && i != 2) {
                String queryParameter = null;
                if (i == 3) {
                    Uri url = TMSUrlUtils.parseUrl(instance.getUrl());
                    if (url != null) {
                        queryParameter = url.getQueryParameter("status_bar_transparent");
                    }
                    zAreEqual = Intrinsics.areEqual("true", queryParameter);
                } else if (i != 4) {
                    if (i == 5) {
                        Uri url2 = TMSUrlUtils.parseUrl(instance.getUrl());
                        if (!Intrinsics.areEqual(url2 == null ? null : url2.getQueryParameter("_wx_statusbar_hidden"), "true")) {
                            if (url2 != null) {
                                queryParameter = url2.getQueryParameter("wx_statusbar_hidden");
                            }
                            if (!Intrinsics.areEqual(queryParameter, "true")) {
                                zAreEqual = false;
                            }
                        }
                    }
                }
            }
            extraPrams.put("statusBarImmersiveEnable", Boolean.valueOf(zAreEqual));
            TMSPage tMSPage = new TMSPage(instance, pageModel, extraPrams);
            if (TMSConfigUtils.enableCreateExtensionBeforeInit()) {
                registerExtension(tMSPage);
                initLifeCycleListener(tMSPage);
                initRenderStateListener(tMSPage);
                tMSPage.init();
            } else {
                tMSPage.init();
                registerExtension(tMSPage);
                initLifeCycleListener(tMSPage);
                initRenderStateListener(tMSPage);
            }
            IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor2 = CommonExtKt.rumPerformanceMonitor(instance);
            if (iRumPerformanceMonitorRumPerformanceMonitor2 != null) {
                iRumPerformanceMonitorRumPerformanceMonitor2.addPoint("pageCreateEnd");
            }
            return tMSPage;
        } catch (Throwable th) {
            IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor3 = CommonExtKt.rumPerformanceMonitor(instance);
            if (iRumPerformanceMonitorRumPerformanceMonitor3 != null) {
                iRumPerformanceMonitorRumPerformanceMonitor3.addPoint("pageCreateEnd");
            }
            throw th;
        }
    }

    public void registerExtension(@NotNull final ITMSPage page) {
        IRUMPageExtension rumPageExtension;
        IGlobalMenuPageExtension globalMenu;
        Intrinsics.checkNotNullParameter(page, "page");
        if (TMSInstanceExtKt.enableLaunchNG(this.instance)) {
            this.instance.getActivityAsync(new TMSInstance.BindActivityListener() { // from class: com.taobao.themis.kernel.page.TMSBasePageFactory.registerExtension.1
                @Override // com.taobao.themis.kernel.TMSInstance.BindActivityListener
                public final void onBindActivity(Activity activity) {
                    IRUMPageExtension rumPageExtension2;
                    ITMSRUMAdapter iTMSRUMAdapter = (ITMSRUMAdapter) TMSAdapterManager.get(ITMSRUMAdapter.class);
                    if (iTMSRUMAdapter == null || (rumPageExtension2 = iTMSRUMAdapter.getRumPageExtension(page)) == null) {
                        return;
                    }
                    page.registerExtension(rumPageExtension2);
                }
            });
        } else {
            ITMSRUMAdapter iTMSRUMAdapter = (ITMSRUMAdapter) TMSAdapterManager.get(ITMSRUMAdapter.class);
            if (iTMSRUMAdapter != null && (rumPageExtension = iTMSRUMAdapter.getRumPageExtension(page)) != null) {
                page.registerExtension(rumPageExtension);
            }
        }
        page.registerExtension(new PageResizePageExtension(page));
        page.registerExtension(new TMSErrorMessagePageExtension(page));
        page.registerExtension(new WillBePoppedExtension(page));
        page.registerExtension(new FromPageExtension(page));
        page.registerExtension(new DefaultFirstPageExtension(page));
        page.registerExtension(new UniAPIPageCloseInterceptor(page));
        if (page.getInstance().getContainerType() == TMSContainerType.GENERIC) {
            page.registerExtension(new AppAPMPageExtension(page));
            page.registerExtension(new SystemWindowPageExtension(page));
            page.registerExtension(new OrientationPageExtension(page));
            page.registerExtension(new AppPageClosePageExtension(page));
            page.registerExtension(new AppCloseAppPageExtension(page));
            IGlobalMenuAdapter iGlobalMenuAdapter = (IGlobalMenuAdapter) TMSAdapterManager.get(IGlobalMenuAdapter.class);
            if (iGlobalMenuAdapter != null && (globalMenu = iGlobalMenuAdapter.getGlobalMenu(page)) != null) {
                page.registerExtension(globalMenu);
            }
        }
        page.registerExtension(new DefaultSharePageExtension(page));
        if (page.getInstance().getContainerType() == TMSContainerType.EMBEDDED) {
            page.registerExtension(new EmbedContainerPageExtension(page));
        }
    }

    public void initLifeCycleListener(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (TMSConfigUtils.enablePageOrientation() || page.getInstance().getSolutionType() == TMSSolutionType.UNIAPP) {
            page.addLifeCycleListener(new OrientationLifeCycleListener());
        }
        page.addLifeCycleListener(new APMLifeCycleListener());
        page.addLifeCycleListener(new RUMLifeCycleListener());
        page.addLifeCycleListener(new SessionLifeCycleListener());
        page.addLifeCycleListener(new UTLifeCycleListener());
        page.addLifeCycleListener(new TitleBarLifeCycleListener());
    }

    public void initRenderStateListener(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (page.getInstance().getStartParams().isFragmentContainer()) {
            page.addRenderListener(new ITMSPage.RenderListener() { // from class: com.taobao.themis.kernel.page.TMSBasePageFactory.initRenderStateListener.1
                @Override // com.taobao.themis.kernel.page.ITMSPage.RenderListener
                public void onRenderReady(@NotNull ITMSPage page2) {
                    Intrinsics.checkNotNullParameter(page2, "page");
                }

                @Override // com.taobao.themis.kernel.page.ITMSPage.RenderListener
                public void onRenderSuccess(@NotNull ITMSPage page2) {
                    Intrinsics.checkNotNullParameter(page2, "page");
                    IAPMPageExtension iAPMPageExtension = (IAPMPageExtension) page2.getExtension(IAPMPageExtension.class);
                    if (iAPMPageExtension == null) {
                        return;
                    }
                    iAPMPageExtension.commitPageAPM();
                }
            });
        }
    }
}
