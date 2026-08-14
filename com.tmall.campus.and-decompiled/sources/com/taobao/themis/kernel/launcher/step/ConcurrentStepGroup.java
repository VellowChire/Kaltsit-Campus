package com.taobao.themis.kernel.launcher.step;

import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.executor.ExecutorType;
import com.taobao.themis.kernel.executor.IExecutorService;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConcurrentStepGroup.kt */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ConcurrentStepGroup extends TMSBaseLaunchStep {

    @NotNull
    public final TMSInstance instance;
    public boolean isExecuting;

    @NotNull
    public final List<ConcurrentStep> steps;

    public abstract void onStepFinish(@NotNull ConcurrentStep concurrentStep);

    @NotNull
    public final TMSInstance getInstance() {
        return this.instance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentStepGroup(@NotNull TMSInstance instance, @NotNull TMSBaseLauncher launcher) {
        super(instance, launcher);
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.instance = instance;
        this.steps = new ArrayList();
    }

    public final void stepFinish(@NotNull ConcurrentStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        this.steps.remove(step);
        onStepFinish(step);
        if (this.steps.isEmpty() && this.error == null) {
            onSuccess();
        }
    }

    public final void addConcurrentStep(@NotNull ConcurrentStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        if (this.isExecuting) {
            TMSLogger.m78603e("ConcurrentStepGroup", "cannot add steps after executing");
        } else {
            TMSLogger.m78603e("ConcurrentStepGroup", Intrinsics.stringPlus("add step : ", step.getName()));
            this.steps.add(step);
        }
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onExecuting() {
        Executor executor;
        this.isExecuting = true;
        if (this.steps.isEmpty()) {
            onSuccess();
            return;
        }
        for (final ConcurrentStep concurrentStep : CollectionsKt___CollectionsKt.toList(this.steps)) {
            IExecutorService iExecutorService = (IExecutorService) TMSAdapterManager.get(IExecutorService.class);
            if (iExecutorService != null && (executor = iExecutorService.getExecutor(ExecutorType.NORMAL)) != null) {
                executor.execute(new Runnable() { // from class: com.taobao.themis.kernel.launcher.step.ConcurrentStepGroup$onExecuting$1$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        concurrentStep.execute();
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: ConcurrentStepGroup.kt */
    public static abstract class ConcurrentStep extends TMSBaseLaunchStep {

        @NotNull
        public final ConcurrentStepGroup group;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConcurrentStep(@NotNull TMSInstance instance, @NotNull TMSBaseLauncher launcher, @NotNull ConcurrentStepGroup group) {
            super(instance, launcher);
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(launcher, "launcher");
            Intrinsics.checkNotNullParameter(group, "group");
            this.group = group;
            String mParentTraceId = group.mLogTraceId;
            this.mParentTraceId = mParentTraceId;
            Intrinsics.checkNotNullExpressionValue(mParentTraceId, "mParentTraceId");
            this.mLogTraceId = TMSRemoteLogger.generateSubTraceId(mParentTraceId);
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void next() {
            this.group.stepFinish(this);
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void onError(@Nullable TMSError tMSError) {
            this.group.onError(tMSError);
            this.group.stepFinish(this);
        }
    }
}
