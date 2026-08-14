package com.taobao.themis.web.solution;

import android.os.SystemClock;
import android.taobao.windvane.exp.GlobalExperimentManager;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.extra.p001uc.WVCoreSettings;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.webview.CoreEventCallback2;
import android.taobao.windvane.webview.CoreEventCallbackResult;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSTraceUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSWaitUCReadyStep.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSWaitUCReadyStep extends TMSBaseLaunchStep {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final AtomicBoolean sUCInitCompensation = new AtomicBoolean(false);

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onAfterExecute() {
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onBeforeExecute() {
    }

    /* JADX INFO: compiled from: TMSWaitUCReadyStep.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public TMSWaitUCReadyStep(@Nullable TMSInstance tMSInstance, @Nullable TMSBaseLauncher tMSBaseLauncher) {
        super(tMSInstance, tMSBaseLauncher);
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    @NotNull
    public String getName() {
        return "TMSWaitUCReadyStep";
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onExecuting() {
        this.mInstance.getPerformanceMonitor().onStage("TMS_waitUCReadyStep");
        boolean zIsUCStartInit = WVCore.getInstance().isUCStartInit();
        Long mTraceId = this.mTraceId;
        Intrinsics.checkNotNullExpressionValue(mTraceId, "mTraceId");
        TMSTraceUtils.asyncBegin$default("TMSWaitUCReadyStep#initUCCoreAsync", mTraceId.longValue(), null, 4, null);
        if (!zIsUCStartInit && sUCInitCompensation.compareAndSet(false, true)) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            TMSLogger.m78606i("TMSWaitUCReadyStep", " UC init compensation start");
            WVUCWebView.initUCCore();
            TMSLogger.m78606i("TMSWaitUCReadyStep", " UC init compensation end, cost " + (SystemClock.uptimeMillis() - jUptimeMillis) + "ms");
            zIsUCStartInit = WVCore.getInstance().isUCStartInit();
        }
        boolean zEnableWebViewAsyncLoad = TMSConfigUtils.enableWebViewAsyncLoad();
        long jWaitUCReadyTimeout = TMSConfigUtils.waitUCReadyTimeout();
        TMSLogger.m78606i("TMSWaitUCReadyStep", "isUCStartInit: " + zIsUCStartInit + ", enableAsyncLoad: " + zEnableWebViewAsyncLoad + ", timeout: " + jWaitUCReadyTimeout);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final Runnable runnable = new Runnable() { // from class: com.taobao.themis.web.solution.TMSWaitUCReadyStep$onExecuting$task$1
            @Override // java.lang.Runnable
            public final void run() {
                Long mTraceId2 = this.this$0.mTraceId;
                Intrinsics.checkNotNullExpressionValue(mTraceId2, "mTraceId");
                TMSTraceUtils.asyncEnd$default("TMSWaitUCReadyStep#initUCCoreAsync", mTraceId2.longValue(), null, 4, null);
                if (atomicBoolean.compareAndSet(false, true)) {
                    this.this$0.onSuccess();
                }
            }
        };
        if (zEnableWebViewAsyncLoad && zIsUCStartInit) {
            WVCoreSettings.getInstance().setCoreEventCallback2(new CoreEventCallback2() { // from class: com.taobao.themis.web.solution.TMSWaitUCReadyStep.onExecuting.2
                @Override // android.taobao.windvane.webview.CoreEventCallback2
                public void onUCCoreInitFailed(@Nullable CoreEventCallbackResult coreEventCallbackResult) {
                    TMSLogger.m78606i("TMSWaitUCReadyStep", "onUCCoreInitFailed, ready to start next step");
                    TMSWaitUCReadyStep tMSWaitUCReadyStep = TMSWaitUCReadyStep.this;
                    final Runnable runnable2 = runnable;
                    tMSWaitUCReadyStep.switchToMainThread(new Runnable() { // from class: com.taobao.themis.web.solution.TMSWaitUCReadyStep$onExecuting$2$onUCCoreInitFailed$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            runnable2.run();
                        }
                    });
                }

                @Override // android.taobao.windvane.webview.CoreEventCallback
                public void onUCCorePrepared() {
                    TMSLogger.m78606i("TMSWaitUCReadyStep", "onUCCorePrepared, ready to start next step");
                    TMSWaitUCReadyStep tMSWaitUCReadyStep = TMSWaitUCReadyStep.this;
                    final Runnable runnable2 = runnable;
                    tMSWaitUCReadyStep.switchToMainThread(new Runnable() { // from class: com.taobao.themis.web.solution.TMSWaitUCReadyStep$onExecuting$2$onUCCorePrepared$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            runnable2.run();
                        }
                    });
                }
            });
            CommonExtKt.runInMainThreadDelay(new Function0<Unit>() { // from class: com.taobao.themis.web.solution.TMSWaitUCReadyStep.onExecuting.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    if (!atomicBoolean.get()) {
                        CommonExtKt.removeMainThreadCallbacks(runnable);
                        TMSLogger.m78603e("TMSWaitUCReadyStep", "wait UC timeout, create page directly");
                    }
                    runnable.run();
                }
            }, jWaitUCReadyTimeout);
        } else {
            runnable.run();
        }
    }

    public final void switchToMainThread(Runnable runnable) {
        if (GlobalExperimentManager.isFeatureEnabled("wvEnablePostAtFrontOfQueue")) {
            CommonExtKt.postToUiThreadFront(runnable);
        } else {
            CommonExtKt.runInMainThread(runnable);
        }
    }
}
