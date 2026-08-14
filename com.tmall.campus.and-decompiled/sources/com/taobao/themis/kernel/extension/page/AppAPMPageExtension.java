package com.taobao.themis.kernel.extension.page;

import android.app.Activity;
import com.taobao.monitor.procedure.IProcedure;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.extension.page.IAPMPageExtension;
import com.taobao.themis.kernel.monitor.IPerformanceMonitor;
import com.taobao.themis.kernel.monitor.LaunchMonitorData;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.GlobalContainerOptimizationExp;
import com.taobao.themis.kernel.utils.TMSABTestUtils;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.utils.TMSCommonUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IAPMPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class AppAPMPageExtension implements IAPMPageExtension {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public final Lazy mPageProcedure$delegate;

    @NotNull
    public final ITMSPage page;

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
    }

    public AppAPMPageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.mPageProcedure$delegate = LazyKt__LazyJVMKt.lazy(new Function0<IProcedure>() { // from class: com.taobao.themis.kernel.extension.page.AppAPMPageExtension$mPageProcedure$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final IProcedure invoke() {
                if (PageExtKt.isHomePage(this.this$0.getPage())) {
                    if (this.this$0.getPage().getInstance().getStartParams().isFragmentContainer()) {
                        ProcedureManagerProxy procedureManagerProxy = ProcedureManagerProxy.PROXY;
                        PageContext pageContext = this.this$0.getPage().getPageContext();
                        return procedureManagerProxy.getFragmentProcedure(pageContext != null ? pageContext.getCurrentFragment() : null);
                    }
                    PageContext pageContext2 = this.this$0.getPage().getPageContext();
                    if ((pageContext2 == null ? null : pageContext2.getCurrentFragment()) != null) {
                        ProcedureManagerProxy procedureManagerProxy2 = ProcedureManagerProxy.PROXY;
                        PageContext pageContext3 = this.this$0.getPage().getPageContext();
                        return procedureManagerProxy2.getFragmentProcedure(pageContext3 != null ? pageContext3.getCurrentFragment() : null);
                    }
                    return ProcedureManagerProxy.PROXY.getActivityProcedure(this.this$0.getPage().getInstance().getActivity());
                }
                ProcedureManagerProxy procedureManagerProxy3 = ProcedureManagerProxy.PROXY;
                PageContext pageContext4 = this.this$0.getPage().getPageContext();
                return procedureManagerProxy3.getFragmentProcedure(pageContext4 != null ? pageContext4.getCurrentFragment() : null);
            }
        });
    }

    @NotNull
    public final ITMSPage getPage() {
        return this.page;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IAPMPageExtension.DefaultImpls.onBindContext(this);
    }

    public final IProcedure getMPageProcedure() {
        return (IProcedure) this.mPageProcedure$delegate.getValue();
    }

    @Override // com.taobao.themis.kernel.extension.page.IAPMPageExtension
    public void commitPageAPM() {
        Activity currentActivity;
        String str;
        String strName;
        try {
            PageContext pageContext = this.page.getPageContext();
            Activity currentActivity2 = null;
            if (pageContext == null) {
                str = "firstPageRenderStart";
                currentActivity = null;
            } else {
                currentActivity = pageContext.get$activity();
                str = "firstPageRenderStart";
            }
            if (currentActivity != null) {
                addProperties("enableAsyncInitTask", TMSABTestUtils.getExperimentGroupDetail(this.page.getInstance().getActivity(), "enableAsyncInitTask").getGroupName());
                addProperties("enableAsyncExecuteTask", TMSABTestUtils.getExperimentGroupDetail(this.page.getInstance().getActivity(), "enableAsyncExecuteTask").getGroupName());
                addProperties("pauseAndRestartInitTask", TMSABTestUtils.getExperimentGroupDetail(this.page.getInstance().getActivity(), "pauseAndRestartInitTask").getGroupName());
                PageContext pageContext2 = this.page.getPageContext();
                addProperties("postDelayInitWeexV2", TMSABTestUtils.getExperimentGroupDetailV2(pageContext2 == null ? null : pageContext2.get$activity(), "postDelayInitWeexV2").getGroupName());
                PageContext pageContext3 = this.page.getPageContext();
                if (pageContext3 != null) {
                    currentActivity2 = pageContext3.get$activity();
                }
                addProperties("preloadWeexSoFeature", TMSABTestUtils.getPreLoadWeexSoFeature(currentActivity2).getGroupName());
                addProperties("isWeexCart", String.valueOf(TMSABTestUtils.isWeexCart()));
                addProperties("enableSkipHandleOnNewIntent", String.valueOf(TMSConfigUtils.enableSkipHandleOnNewIntent()));
                addProperties("enablePrefetchWeex", String.valueOf(TMSConfigUtils.enablePrefetchWeex()));
                addProperties("initTaskExecutorV2", TMSABTestUtils.getExperimentGroupDetail(this.page.getInstance().getActivity(), "initTaskExecutorV2").getGroupName());
                addProperties("white_skip_pages", TMSConfigUtils.getStringConfigLocal("themis_common_config", "white_skip_pages", "[landing_v2_860,landing_v2_859]"));
                Activity activity = this.page.getInstance().getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "page.getInstance().activity");
                addProperties("enablePreCreateWebview", TMSABTestUtils.getPreCreateWebViewAB(activity).getGroupName());
                Activity activity2 = this.page.getInstance().getActivity();
                Intrinsics.checkNotNullExpressionValue(activity2, "page.getInstance().activity");
                addProperties("DelayPreCreateWebViewToHomeSecondRefreshEnd", TMSABTestUtils.getDelayPreCreateWebViewToHomeSecondRefreshEndAB(activity2).getGroupName());
                addProperties("TMS_globalContainerOptimization", String.valueOf(GlobalContainerOptimizationExp.enable(this.page.getInstance().getActivity())));
            }
            addProperties("isThemis", "true");
            addProperties("tmsSDKVersion", "1.1");
            String appId = this.page.getInstance().getAppId();
            Intrinsics.checkNotNullExpressionValue(appId, "page.getInstance().appId");
            addProperties("tmsAppId", appId);
            String uniAppId = this.page.getInstance().getUniAppId();
            Intrinsics.checkNotNullExpressionValue(uniAppId, "page.getInstance().uniAppId");
            addProperties("uniAppId", uniAppId);
            addProperties("tmsHomePage", String.valueOf(PageExtKt.isHomePage(this.page)));
            addProperties("tmsRenderType", this.page.getRenderType());
            if (!TMSInstanceExtKt.isTinyApp(this.page.getInstance())) {
                addProperties("tmsBizType", "default");
            } else {
                addProperties("tmsBizType", "tinyapp");
            }
            TMSSolutionType type = TMSSolutionType.getType(this.page.getInstance());
            if (type != null && (strName = type.name()) != null) {
                addProperties("tmsSolutionType", strName);
            }
            String stagePoint = this.page.getInstance().getLaunchMonitorData().getStagePoint("isTMSTBFragmentContainer");
            boolean z = false;
            if (stagePoint != null && stagePoint.length() > 0) {
                z = true;
            }
            addProperties("isTMSTBFragmentContainer", String.valueOf(z));
            LaunchMonitorData launchMonitorData = this.page.getInstance().getLaunchMonitorData();
            Intrinsics.checkNotNullExpressionValue(launchMonitorData, "page.getInstance().launchMonitorData");
            if (launchMonitorData.getExtra("recycledActivity") != null) {
                addProperties("recycledActivity", String.valueOf(TMSCommonUtils.parseBoolean(launchMonitorData.getExtra("recycledActivity"))));
            }
            if (launchMonitorData.getExtra("isManifestLocal") != null) {
                String extra = launchMonitorData.getExtra("isManifestLocal");
                Intrinsics.checkNotNullExpressionValue(extra, "launchMonitorData.getExt…Constants.MANIFEST_LOCAL)");
                addProperties("isManifestLocal", extra);
            }
            if (PageExtKt.isHomePage(this.page)) {
                addProperties("tmsEarlyInitTime", String.valueOf(TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(TMSABTestUtils.sTMSEarlyInitTime.get())));
                addProperties("tmsNecessaryInitTime", String.valueOf(TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(TMSABTestUtils.sTMSNecessaryInitTime.get())));
                addProperties("tmsIDLInitTime", String.valueOf(TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(TMSABTestUtils.sTMSIDLEInitTime.get())));
                addProperties("tmsForegroundTime", String.valueOf(TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(TMSABTestUtils.sTMSFORGROUNDTime.get())));
                addProperties("tmsResumedTime", String.valueOf(TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(TMSABTestUtils.sTMSRESUMEDTime.get())));
                addProperties("TMSTBHomeSecondRefreshEndTime", String.valueOf(TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(TMSABTestUtils.sTMSTBHomeSecondRefreshEndTime.get())));
                addProperties("is_tms_afc_mini_kernel", String.valueOf(TMSABTestUtils.sTMSAfcMiniKernel.get()));
                String extra2 = launchMonitorData.getExtra("isLauncherNG");
                Intrinsics.checkNotNullExpressionValue(extra2, "launchMonitorData.getExt…Constants.IS_LAUNCHER_NG)");
                addProperties("isLauncherNG", extra2);
                Activity activity3 = this.page.getInstance().getActivity();
                Intrinsics.checkNotNullExpressionValue(activity3, "page.getInstance().activity");
                addProperties("EnableTMSLaunchNGExperiment", TMSABTestUtils.getEnableTMSLaunchNG(activity3).getGroupName());
                long jConvertSystemCurrentTimeToSystemUpTime = launchMonitorData.containsStagePoint("containerOnCreate") ? TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(launchMonitorData.getStagePoint("containerOnCreate")) : -1L;
                long jConvertSystemCurrentTimeToSystemUpTime2 = launchMonitorData.containsStagePoint("containerStart") ? TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(launchMonitorData.getStagePoint("containerStart")) : -1L;
                if (jConvertSystemCurrentTimeToSystemUpTime2 - jConvertSystemCurrentTimeToSystemUpTime > 10) {
                    addProperties("tmsInitCompleted", "false");
                } else {
                    addProperties("tmsInitCompleted", "true");
                }
                if (launchMonitorData.containsStagePoint("containerStart")) {
                    addStage("TINYAPP_pageStart", jConvertSystemCurrentTimeToSystemUpTime2);
                    addStage("TMS_appStart", jConvertSystemCurrentTimeToSystemUpTime2);
                }
                String str2 = str;
                if (launchMonitorData.containsStagePoint(str2)) {
                    addStage("TMS_renderStart", TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(launchMonitorData.getStagePoint(str2)));
                }
                if (launchMonitorData.containsStagePoint("appInfoStepStart")) {
                    addStage("TMS_appInfoStart", TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(launchMonitorData.getStagePoint("appInfoStepStart")));
                }
                if (launchMonitorData.containsStagePoint("appInfoStepFinish")) {
                    addStage("TMS_appInfoFinish", TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(launchMonitorData.getStagePoint("appInfoStepFinish")));
                }
                if (launchMonitorData.getExtra("appInfoStrategy") != null) {
                    String extra3 = launchMonitorData.getExtra("appInfoStrategy");
                    Intrinsics.checkNotNullExpressionValue(extra3, "launchMonitorData.getExt…nstants.APPINFO_STRATEGY)");
                    addProperties("tmsAppInfoStrategy", extra3);
                }
                if (launchMonitorData.containsStagePoint("containerOnCreate")) {
                    addStage("TINYAPP_containerOnCreate", TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(launchMonitorData.getStagePoint("containerOnCreate")));
                    addStage("TMS_containerOnCreate", TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(launchMonitorData.getStagePoint("containerOnCreate")));
                }
            }
            String stagePoint2 = launchMonitorData.getStagePoint("remoteGfxFromNetwork");
            if (stagePoint2 != null) {
                addProperties("TMS_gfxLoadFromNetwork", stagePoint2);
            }
            String stagePoint3 = launchMonitorData.getStagePoint("remoteGfxLoadTime");
            if (stagePoint3 != null) {
                addProperties("TMS_gfxLoadSpeedTime", stagePoint3);
            }
            if (launchMonitorData.containsStagePoint("Canvas_finishLoad")) {
                addStage("Canvas_finishLoad", TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(launchMonitorData.getStagePoint("Canvas_finishLoad")));
            }
            if (launchMonitorData.containsStagePoint("Canvas_FirstFrameTime")) {
                addStage("Canvas_FirstFrameTime", TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(launchMonitorData.getStagePoint("Canvas_FirstFrameTime")));
            }
            if (TMSConfigUtils.enableAddUniAppPoints()) {
                final IPerformanceMonitor performanceMonitor = this.page.getInstance().getPerformanceMonitor();
                performanceMonitor.iterateStage(new Function2<String, Long, Unit>() { // from class: com.taobao.themis.kernel.extension.page.AppAPMPageExtension$commitPageAPM$4$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo86887invoke(String str3, Long l) {
                        invoke(str3, l.longValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@NotNull String stage, long j) {
                        Intrinsics.checkNotNullParameter(stage, "stage");
                        this.this$0.addStage(stage, j);
                    }
                });
                performanceMonitor.iterateProperty(new Function2<String, Object, Unit>() { // from class: com.taobao.themis.kernel.extension.page.AppAPMPageExtension$commitPageAPM$4$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo86887invoke(String str3, Object obj) {
                        invoke2(str3, obj);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull String key, @NotNull Object value) {
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(value, "value");
                        try {
                            this.addProperties(key, value.toString());
                        } catch (Exception e) {
                            TMSLogger.m78605e("APMPageExtension", e);
                        }
                    }
                });
            }
        } catch (Exception e) {
            TMSLogger.m78604e("APMPageExtension", e.getMessage(), e);
        }
    }

    public final void addStage(String str, long j) {
        IProcedure mPageProcedure = getMPageProcedure();
        if (mPageProcedure != null) {
            mPageProcedure.stage(str, j);
        }
        if (PageExtKt.isHomePage(this.page)) {
            IProcedure launcherProcedure = ProcedureManagerProxy.PROXY.getLauncherProcedure();
            Intrinsics.checkNotNullExpressionValue(launcherProcedure, "PROXY.launcherProcedure");
            launcherProcedure.stage(str, j);
        }
    }

    public final void addProperties(String str, String str2) {
        IProcedure mPageProcedure = getMPageProcedure();
        if (mPageProcedure != null) {
            mPageProcedure.addProperty(str, str2);
        }
        if (PageExtKt.isHomePage(this.page)) {
            IProcedure launcherProcedure = ProcedureManagerProxy.PROXY.getLauncherProcedure();
            Intrinsics.checkNotNullExpressionValue(launcherProcedure, "PROXY.launcherProcedure");
            launcherProcedure.addProperty(str, str2);
        }
    }

    @Override // com.taobao.themis.kernel.extension.page.IAPMPageExtension
    @Nullable
    public IProcedure getProcedure() {
        return getMPageProcedure();
    }

    /* JADX INFO: compiled from: IAPMPageExtension.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
