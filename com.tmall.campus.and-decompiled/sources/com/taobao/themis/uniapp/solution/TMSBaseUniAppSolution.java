package com.taobao.themis.uniapp.solution;

import android.app.Activity;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.container.TMSContainerHelper;
import com.taobao.themis.container.app.page.swiper.SwiperListenerExtension;
import com.taobao.themis.container.splash.DefaultSplashView;
import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.adapter.IBizLaunchAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.ContainerModel;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.container.p1474ui.splash.ISplashView;
import com.taobao.themis.kernel.extension.instance.IExtension;
import com.taobao.themis.kernel.extension.instance.PreRenderPoolExtension;
import com.taobao.themis.kernel.launcher.ITMSLaunchListener;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.metaInfo.manifest.QueryPass;
import com.taobao.themis.kernel.monitor.IPerformanceMonitor;
import com.taobao.themis.kernel.page.ITMSPageFactory;
import com.taobao.themis.kernel.runtime.TMSRenderOptions;
import com.taobao.themis.kernel.solution.TMSBaseSolution;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.TMSABTestUtils;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.uniapp.launch.TMSUniAppInstanceControlStep;
import com.taobao.themis.uniapp.launch.TMSUniPageStep;
import com.taobao.themis.uniapp.solution.extension.instance.TMSUniAppDowngradeToWebExtension;
import com.taobao.themis.utils.TBSystemBarUtils;
import com.taobao.themis.web.solution.TMSWaitUCReadyStep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSBaseUniAppSolution.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016¨\u0006\u001a"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/TMSBaseUniAppSolution;", "Lcom/taobao/themis/kernel/solution/TMSBaseSolution;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "(Lcom/taobao/themis/kernel/TMSInstance;)V", "createLaunchListener", "Lcom/taobao/themis/kernel/TMSInstance$ILaunchListener;", "createLauncher", "Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;", "createPageFactory", "Lcom/taobao/themis/kernel/page/ITMSPageFactory;", "generateContainerModel", "Lcom/taobao/themis/kernel/container/ContainerModel;", "generateSplashView", "Lcom/taobao/themis/kernel/container/ui/splash/ISplashView;", "splashViewContainer", "Landroid/view/ViewGroup;", "getInstanceExtension", "", "Lcom/taobao/themis/kernel/extension/instance/IExtension;", "getSolutionType", "Lcom/taobao/themis/kernel/solution/TMSSolutionType;", ProtocolConst.KEY_RELOAD, "", "renderOptions", "Lcom/taobao/themis/kernel/runtime/TMSRenderOptions;", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public abstract class TMSBaseUniAppSolution extends TMSBaseSolution {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSBaseUniAppSolution(@NotNull TMSInstance instance) {
        super(instance);
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // com.taobao.themis.kernel.solution.TMSBaseSolution
    @NotNull
    public TMSBaseLauncher createLauncher() {
        return new TMSBaseLauncher(this.mInstance) { // from class: com.taobao.themis.uniapp.solution.TMSBaseUniAppSolution.createLauncher.1
            @Override // com.taobao.themis.kernel.launcher.TMSBaseLauncher, com.taobao.themis.kernel.launcher.ITMSLauncher
            public void start(@NotNull ITMSLaunchListener listener) {
                TMSBaseLaunchStep tMSBaseLaunchStepCreateBizLaunchStep;
                IPerformanceMonitor performanceMonitor;
                Intrinsics.checkNotNullParameter(listener, "listener");
                super.start(listener);
                TMSInstance mInstance = this.mInstance;
                Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
                TMSResourceStepGroup tMSResourceStepGroup = new TMSResourceStepGroup(mInstance, this, listener);
                IBizLaunchAdapter iBizLaunchAdapter = (IBizLaunchAdapter) TMSAdapterManager.get(IBizLaunchAdapter.class);
                if (iBizLaunchAdapter == null) {
                    tMSBaseLaunchStepCreateBizLaunchStep = null;
                } else {
                    TMSInstance mInstance2 = this.mInstance;
                    Intrinsics.checkNotNullExpressionValue(mInstance2, "mInstance");
                    tMSBaseLaunchStepCreateBizLaunchStep = iBizLaunchAdapter.createBizLaunchStep(mInstance2, this);
                }
                if (tMSBaseLaunchStepCreateBizLaunchStep != null) {
                    tMSResourceStepGroup.setNext(tMSBaseLaunchStepCreateBizLaunchStep);
                } else {
                    tMSBaseLaunchStepCreateBizLaunchStep = tMSResourceStepGroup;
                }
                boolean zEnableWaitWebReady = TMSConfigUtils.enableWaitWebReady();
                if (zEnableWaitWebReady) {
                    TMSWaitUCReadyStep tMSWaitUCReadyStep = new TMSWaitUCReadyStep(this.mInstance, this);
                    tMSBaseLaunchStepCreateBizLaunchStep.setNext(tMSWaitUCReadyStep);
                    tMSBaseLaunchStepCreateBizLaunchStep = tMSWaitUCReadyStep;
                }
                TMSLogger.m78606i("TMSLauncher", Intrinsics.stringPlus("enableWaitWebReady: ", Boolean.valueOf(zEnableWaitWebReady)));
                TMSInstance mInstance3 = this.mInstance;
                Intrinsics.checkNotNullExpressionValue(mInstance3, "mInstance");
                TMSBaseLaunchStep next = tMSBaseLaunchStepCreateBizLaunchStep.setNext(new TMSUniAppInstanceControlStep(mInstance3, this));
                TMSInstance mInstance4 = this.mInstance;
                Intrinsics.checkNotNullExpressionValue(mInstance4, "mInstance");
                next.setNext(new TMSUniPageStep(mInstance4, this));
                tMSResourceStepGroup.execute();
                TMSInstance tMSInstance = this.mInstance;
                if (tMSInstance == null || (performanceMonitor = tMSInstance.getPerformanceMonitor()) == null) {
                    return;
                }
                performanceMonitor.onProperty("enableUniAppNavPrefetchAB", TMSABTestUtils.getExperimentGroupDetailWithDefaultConfig(this.mInstance.getActivity(), "enableUniAppNavPrefetchABV1", "[0,49],[50,99]").getGroupName());
            }
        };
    }

    @Override // com.taobao.themis.kernel.solution.TMSBaseSolution
    @NotNull
    public TMSInstance.ILaunchListener createLaunchListener() {
        return new TMSInstance.ILaunchListener() { // from class: com.taobao.themis.uniapp.solution.TMSBaseUniAppSolution.createLaunchListener.1
            @Override // com.taobao.themis.kernel.TMSInstance.ILaunchListener
            public void onLaunchSuccess() {
            }

            @Override // com.taobao.themis.kernel.TMSInstance.ILaunchListener
            public void onRenderSuccess() {
            }

            @Override // com.taobao.themis.kernel.TMSInstance.ILaunchListener
            public void beforeLaunch() {
                if (((TMSBaseSolution) TMSBaseUniAppSolution.this).mInstance.getContainerType() != TMSContainerType.EMBEDDED) {
                    Activity activity = ((TMSBaseSolution) TMSBaseUniAppSolution.this).mInstance.getActivity();
                    Intrinsics.checkNotNullExpressionValue(activity, "mInstance.activity");
                    TBSystemBarUtils.enableStatusBarImmersive(activity, false);
                }
                ISplashView iSplashView = ((TMSBaseSolution) TMSBaseUniAppSolution.this).mSplashView;
                if (iSplashView == null) {
                    return;
                }
                iSplashView.exit();
            }
        };
    }

    @Override // com.taobao.themis.kernel.solution.TMSBaseSolution, com.taobao.themis.kernel.solution.ITMSSolution
    @NotNull
    public List<IExtension> getInstanceExtension() {
        List<IExtension> instanceExtension = super.getInstanceExtension();
        if (instanceExtension == null) {
            instanceExtension = new ArrayList<>();
        }
        instanceExtension.add(new PreRenderPoolExtension(this.mInstance));
        instanceExtension.add(new SwiperListenerExtension(this.mInstance));
        instanceExtension.add(new TMSUniAppDowngradeToWebExtension(this.mInstance));
        return instanceExtension;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.themis.kernel.solution.TMSBaseSolution
    @Nullable
    public ContainerModel generateContainerModel() {
        JSONObject window;
        List<AppManifest.Page> pages;
        ArrayList arrayList;
        TMSMetaInfoWrapper metaInfo = this.mInstance.getMetaInfo();
        AppManifest.PageFallbackStrategy pageFallbackStrategy = null;
        AppManifest manifest = metaInfo == null ? null : metaInfo.getManifest();
        if (manifest == null) {
            return null;
        }
        AppManifest.Container container = manifest.getContainer();
        AppManifest.Performance performance = container == null ? null : container.getPerformance();
        AppManifest.Container container2 = manifest.getContainer();
        Window windowBuildFromJson = (container2 == null || (window = container2.getWindow()) == null) ? null : new Window.Builder().buildFromJson(window, TMSMetaInfoWrapper.Type.Manifest);
        AppManifest.Container container3 = manifest.getContainer();
        if (container3 == null || (pages = container3.getPages()) == null) {
            arrayList = null;
        } else {
            List<AppManifest.Page> list = pages;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (AppManifest.Page page : list) {
                String id = page.getId();
                String url = page.getUrl();
                String version = page.getVersion();
                String renderer = page.getRenderer();
                boolean external = page.getExternal();
                boolean autofocus = page.getAutofocus();
                JSONObject window2 = page.getWindow();
                Window windowBuildFromJson2 = window2 == null ? pageFallbackStrategy : new Window.Builder().buildFromJson(window2, TMSMetaInfoWrapper.Type.Manifest);
                String pageType = page.getPageType();
                List<String> children = page.getChildren();
                JSONObject groupConfig = page.getGroupConfig();
                QueryPass queryPass = page.getQueryPass();
                AppManifest.PageFallbackStrategy.Companion companion = AppManifest.PageFallbackStrategy.Companion;
                JSONObject fallbackStrategy = page.getFallbackStrategy();
                AppManifest.Container container4 = manifest.getContainer();
                AppManifest.PageFallbackStrategy fallbackStrategy2 = container4 == null ? pageFallbackStrategy : container4.getFallbackStrategy();
                if (fallbackStrategy2 == null) {
                    fallbackStrategy2 = companion.getDEFAULT_PAGE_STRATEGY();
                }
                AppManifest.PageFallbackStrategy pageFallbackStrategyFromJson = companion.fromJson(fallbackStrategy, fallbackStrategy2);
                AppManifest.Container container5 = manifest.getContainer();
                arrayList.add(new PageModel(id, url, version, renderer, external, windowBuildFromJson2, queryPass, autofocus, pageType, children, groupConfig, pageFallbackStrategyFromJson, container5 == null ? false : container5.getEnableFallback()));
                pageFallbackStrategy = null;
            }
        }
        AppManifest.Container container6 = manifest.getContainer();
        return new ContainerModel(arrayList, performance, windowBuildFromJson, container6 == null ? null : container6.getTabBar());
    }

    @Override // com.taobao.themis.kernel.solution.TMSBaseSolution
    @NotNull
    public ISplashView generateSplashView(@NotNull ViewGroup splashViewContainer) {
        Intrinsics.checkNotNullParameter(splashViewContainer, "splashViewContainer");
        return new DefaultSplashView(this.mInstance, splashViewContainer);
    }

    @Override // com.taobao.themis.kernel.solution.TMSBaseSolution, com.taobao.themis.kernel.solution.ITMSSolution
    public boolean reload(@Nullable TMSRenderOptions renderOptions) {
        TMSContainerHelper tMSContainerHelper;
        TMSInstance tMSInstance = this.mInstance;
        if (tMSInstance == null) {
            return false;
        }
        String url = renderOptions == null ? null : renderOptions.url;
        if (url == null) {
            url = tMSInstance.getUrl();
        }
        TMSInstance tMSInstance2 = this.mInstance;
        if (tMSInstance2 == null || (tMSContainerHelper = (TMSContainerHelper) tMSInstance2.getData(TMSContainerHelper.class)) == null) {
            return true;
        }
        Intrinsics.checkNotNullExpressionValue(url, "url");
        tMSContainerHelper.reload(url, new JSONObject());
        return true;
    }

    @Override // com.taobao.themis.kernel.solution.TMSBaseSolution, com.taobao.themis.kernel.solution.ITMSSolution
    @NotNull
    public TMSSolutionType getSolutionType() {
        return TMSSolutionType.UNIAPP;
    }

    @Override // com.taobao.themis.kernel.solution.TMSBaseSolution
    @NotNull
    public ITMSPageFactory createPageFactory(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        return new TMSUniAppPageFactory(instance);
    }
}
