package com.taobao.themis.kernel.launcher.step;

import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.extension.instance.HomeViewLifeCycleExtension;
import com.taobao.themis.kernel.extension.instance.IAppLifeCycleExtension;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.monitor.IRumPerformanceMonitor;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSBasePageStep.kt */
/* JADX INFO: loaded from: classes7.dex */
public abstract class TMSBasePageStep extends TMSBaseLaunchStep {
    @Nullable
    public abstract ITMSPage generateHomePage();

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onAfterExecute() {
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onBeforeExecute() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSBasePageStep(@NotNull TMSInstance instance, @NotNull TMSBaseLauncher launcher) {
        super(instance, launcher);
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onExecuting() {
        if (Intrinsics.areEqual(this.mInstance.getStartParams().getExtraData().getString("tms_weex_async_create"), "true")) {
            executePageStep();
        } else {
            CommonExtKt.runInMainThread(new Function0<Unit>() { // from class: com.taobao.themis.kernel.launcher.step.TMSBasePageStep.onExecuting.1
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
                    TMSBasePageStep.this.executePageStep();
                }
            });
        }
    }

    public final void executePageStep() {
        TMSInstance tMSInstance = this.mInstance;
        if (tMSInstance == null || tMSInstance.isDestroy()) {
            return;
        }
        this.mInstance.getPerformanceMonitor().onStage("firstPageStartCreate");
        TMSInstance mInstance = this.mInstance;
        Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
        IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(mInstance);
        if (iRumPerformanceMonitorRumPerformanceMonitor != null) {
            iRumPerformanceMonitorRumPerformanceMonitor.addPoint("firstPageStartCreate");
        }
        this.mInstance.getLaunchMonitorData().addPoint("firstPageRenderStart");
        TMSInstance mInstance2 = this.mInstance;
        Intrinsics.checkNotNullExpressionValue(mInstance2, "mInstance");
        IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor2 = CommonExtKt.rumPerformanceMonitor(mInstance2);
        if (iRumPerformanceMonitorRumPerformanceMonitor2 != null) {
            iRumPerformanceMonitorRumPerformanceMonitor2.addPoint("engineInitStart");
        }
        TMSInstance mInstance3 = this.mInstance;
        Intrinsics.checkNotNullExpressionValue(mInstance3, "mInstance");
        IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor3 = CommonExtKt.rumPerformanceMonitor(mInstance3);
        if (iRumPerformanceMonitorRumPerformanceMonitor3 != null) {
            iRumPerformanceMonitorRumPerformanceMonitor3.addPoint("pageCreateStart");
        }
        ITMSPage iTMSPageGenerateHomePage = generateHomePage();
        TMSInstance mInstance4 = this.mInstance;
        Intrinsics.checkNotNullExpressionValue(mInstance4, "mInstance");
        IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor4 = CommonExtKt.rumPerformanceMonitor(mInstance4);
        if (iRumPerformanceMonitorRumPerformanceMonitor4 != null) {
            iRumPerformanceMonitorRumPerformanceMonitor4.addPoint("pageCreateEnd");
        }
        if (iTMSPageGenerateHomePage == null) {
            onError(TMSError.TMS_ERR_CAN_NOT_CREATE_PAGE);
            return;
        }
        if (TMSConfigUtils.enableOptLifeCycleSticky()) {
            Object extension = this.mInstance.getExtension(IAppLifeCycleExtension.class);
            HomeViewLifeCycleExtension homeViewLifeCycleExtension = extension instanceof HomeViewLifeCycleExtension ? (HomeViewLifeCycleExtension) extension : null;
            if (homeViewLifeCycleExtension != null) {
                homeViewLifeCycleExtension.handleHomePageStickyLifeCycle(iTMSPageGenerateHomePage);
            }
        }
        this.mInstance.getLaunchMonitorData().addPoint("firstPageCreated");
        iTMSPageGenerateHomePage.addRenderListener(new ITMSPage.RenderListener() { // from class: com.taobao.themis.kernel.launcher.step.TMSBasePageStep.executePageStep.1
            @Override // com.taobao.themis.kernel.page.ITMSPage.RenderListener
            public void onRenderReady(@NotNull ITMSPage page) {
                Intrinsics.checkNotNullParameter(page, "page");
                TMSBasePageStep.this.mListener.onRenderReady();
            }

            @Override // com.taobao.themis.kernel.page.ITMSPage.RenderListener
            public void onRenderSuccess(@NotNull ITMSPage page) {
                Intrinsics.checkNotNullParameter(page, "page");
                TMSBasePageStep.this.mListener.onRenderSuccess();
                TMSBasePageStep.this.mInstance.getLaunchMonitorData().addPoint("firstPageRenderSuccess");
            }
        });
        onSuccess();
    }
}
