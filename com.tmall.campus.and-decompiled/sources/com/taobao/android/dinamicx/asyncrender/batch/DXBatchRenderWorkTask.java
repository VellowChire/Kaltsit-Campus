package com.taobao.android.dinamicx.asyncrender.batch;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXPipelineCacheManager;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.DXTemplateManager;
import com.taobao.android.dinamicx.asyncrender.DXAsyncRenderCallback;
import com.taobao.android.dinamicx.asyncrender.DXBaseRenderWorkTask;
import com.taobao.android.dinamicx.template.download.DXPriorityRunnable;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.event.DXControlEventCenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DXBatchRenderWorkTask<T> implements DXAsyncRenderCallback<T>, Runnable {
    protected DXBatchAsyncRenderCallback callback;
    protected DXControlEventCenter controlEventCenter;
    protected DXPipelineCacheManager dxPipelineCacheManager;
    protected boolean isBatch;
    protected DXRenderOptions renderOptions;
    protected List<DXBaseRenderWorkTask> renderTasks;
    protected List<DXRuntimeContext> runtimeContexts;
    protected DXTemplateManager templateManager;

    public abstract List<DXBaseRenderWorkTask> onCreateRenderTask(DXRenderOptions dXRenderOptions);

    public DXBatchRenderWorkTask(DXTemplateManager dXTemplateManager, DXPipelineCacheManager dXPipelineCacheManager, DXControlEventCenter dXControlEventCenter, @Nullable DXRenderOptions dXRenderOptions, @NonNull List<DXRuntimeContext> list, @Nullable DXBatchAsyncRenderCallback dXBatchAsyncRenderCallback, boolean z) {
        this.templateManager = dXTemplateManager;
        this.dxPipelineCacheManager = dXPipelineCacheManager;
        this.controlEventCenter = dXControlEventCenter;
        this.renderOptions = initRenderOptions(dXRenderOptions);
        this.runtimeContexts = list;
        this.callback = dXBatchAsyncRenderCallback;
        this.isBatch = z;
    }

    public static DXRenderOptions prefetchOptions() {
        return new DXRenderOptions.Builder().withPreType(1).withToStage(4).build();
    }

    public static DXRenderOptions preRenderOptions() {
        return DXRenderOptions.DEFAULT_PRERENDER_OPTIONS;
    }

    @Override // com.taobao.android.dinamicx.asyncrender.DXAsyncRenderCallback
    public void onRenderSuccess(T t) {
        tryCallbackResult();
    }

    @Override // com.taobao.android.dinamicx.asyncrender.DXAsyncRenderCallback
    public void onRenderFailed(DXRuntimeContext dXRuntimeContext, Throwable th) {
        tryCallbackResult();
    }

    @Override // java.lang.Runnable
    public void run() {
        for (DXBaseRenderWorkTask dXBaseRenderWorkTask : this.renderTasks) {
            if (this.renderOptions.isCanceled()) {
                break;
            } else {
                dXBaseRenderWorkTask.run();
            }
        }
        callbackResult();
    }

    public void runTasks() {
        if (checkOptions()) {
            List<DXBaseRenderWorkTask> listCreateRenderTasks = createRenderTasks();
            this.renderTasks = listCreateRenderTasks;
            if (listCreateRenderTasks == null || listCreateRenderTasks.isEmpty()) {
                return;
            }
            if (this.isBatch) {
                Iterator<DXBaseRenderWorkTask> it = this.renderTasks.iterator();
                while (it.hasNext()) {
                    runRenderTask(it.next());
                }
                return;
            }
            runRenderTask(this);
        }
    }

    public void cancel() {
        this.renderOptions.setCanceled(true);
    }

    public boolean isDone() {
        List<DXBaseRenderWorkTask> list = this.renderTasks;
        if (list == null) {
            return false;
        }
        for (DXBaseRenderWorkTask dXBaseRenderWorkTask : list) {
            if (!dXBaseRenderWorkTask.isDone && !dXBaseRenderWorkTask.isFailed && !this.renderOptions.isCanceled()) {
                return false;
            }
        }
        return true;
    }

    public List<DXBaseRenderWorkTask> createRenderTasks() {
        return onCreateRenderTask(this.renderOptions);
    }

    public DXRenderOptions initRenderOptions(@Nullable DXRenderOptions dXRenderOptions) {
        DXRenderOptions.Builder builderPrefetchOptionBuilder = prefetchOptionBuilder();
        if (dXRenderOptions != null) {
            builderPrefetchOptionBuilder.withFromStage(dXRenderOptions.getFromStage()).withToStage(dXRenderOptions.getToStage()).withHeightSpec(dXRenderOptions.getHeightSpec()).withWidthSpec(dXRenderOptions.getWidthSpec()).withObjectUserContext(dXRenderOptions.getObjectUserContext()).withOpenTraceContext(dXRenderOptions.getOpenTraceContext()).withUserContext(dXRenderOptions.getUserContext()).withIsControlEvent(dXRenderOptions.isControlEvent()).withPreType(dXRenderOptions.getRenderType());
        }
        return builderPrefetchOptionBuilder.build();
    }

    public DXRenderOptions.Builder prefetchOptionBuilder() {
        return new DXRenderOptions.Builder().withPreType(1).withToStage(4);
    }

    public void runRenderTask(Runnable runnable) {
        if (this.renderOptions.getRenderType() == 1) {
            DXRunnableManager.runForPrefetch(new DXPriorityRunnable(2, runnable));
        } else if (this.renderOptions.getRenderType() == 2) {
            DXRunnableManager.runForPreRender(new DXPriorityRunnable(2, runnable));
        }
    }

    public DXAsyncRenderCallback<T> getAsyncRenderCallback() {
        if (!this.isBatch || this.callback == null) {
            return null;
        }
        return this;
    }

    private void tryCallbackResult() {
        if (isDone()) {
            callbackResult();
        }
    }

    private void callbackResult() {
        if (this.callback == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (DXBaseRenderWorkTask dXBaseRenderWorkTask : this.renderTasks) {
            DXRuntimeContext dXRuntimeContext = dXBaseRenderWorkTask.getDXRuntimeContext();
            if (dXRuntimeContext != null) {
                if (dXBaseRenderWorkTask.isDone || this.renderOptions.isCanceled()) {
                    arrayList.add(dXRuntimeContext);
                } else if (dXBaseRenderWorkTask.isFailed) {
                    arrayList2.add(dXRuntimeContext);
                }
            }
        }
        this.callback.onRenderComplete(arrayList, arrayList2);
    }

    private boolean checkOptions() {
        return this.renderOptions.getRenderType() == 1 || this.renderOptions.getRenderType() == 2;
    }
}
