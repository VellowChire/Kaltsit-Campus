package com.taobao.android.dinamicx;

import android.content.Context;
import android.os.Trace;
import android.view.ViewGroup;
import com.taobao.android.dinamicx.asyncrender.DXAsyncRenderCallback;
import com.taobao.android.dinamicx.asyncrender.DXBaseRenderWorkTask;
import com.taobao.android.dinamicx.asyncrender.DXViewPoolManager;
import com.taobao.android.dinamicx.asyncrender.ViewContext;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.event.DXControlEventCenter;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class DXPreRenderWorkTask extends DXBaseRenderWorkTask {
    public static final String TAG = "DXPreRenderWorkTask";
    private final DXAsyncRenderCallback<DXResult<DXRootView>> callback;

    public DXPreRenderWorkTask(DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions, DXTemplateManager dXTemplateManager, DXPipelineCacheManager dXPipelineCacheManager, DXEngineContext dXEngineContext, DXControlEventCenter dXControlEventCenter) {
        this(dXRuntimeContext, dXRenderOptions, dXTemplateManager, dXPipelineCacheManager, dXEngineContext, dXControlEventCenter, null);
    }

    public DXPreRenderWorkTask(DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions, DXTemplateManager dXTemplateManager, DXPipelineCacheManager dXPipelineCacheManager, DXEngineContext dXEngineContext, DXControlEventCenter dXControlEventCenter, DXAsyncRenderCallback<DXResult<DXRootView>> dXAsyncRenderCallback) {
        super(dXRuntimeContext, dXRenderOptions, dXTemplateManager, dXPipelineCacheManager, dXEngineContext, dXControlEventCenter);
        this.callback = dXAsyncRenderCallback;
    }

    @Override // com.taobao.android.dinamicx.asyncrender.DXBaseRenderWorkTask, java.lang.Runnable
    public void run() {
        if (DXGlobalCenter.idxPerformanceInterface != null && DXConfigCenter.dinamicOpenOptimizeLauncher()) {
            DXGlobalCenter.idxPerformanceInterface.bindCPU();
        }
        final DXRuntimeContext dXRuntimeContext = getDXRuntimeContext();
        if (dXRuntimeContext == null) {
            return;
        }
        try {
            Trace.beginSection("dx_prerender_" + dXRuntimeContext.getTemplateId());
            super.run();
            DXEngineContext engineContext = getEngineContext();
            DXEngineConfig engineConfig = getEngineConfig();
            DXRenderPipeline dXRenderPipeline = getDXRenderPipeline(engineConfig, engineContext);
            dXRuntimeContext.setDxRenderPipeline(new WeakReference<>(dXRenderPipeline));
            dXRuntimeContext.getRuntimeContextBase().contextWeakReference = new WeakReference<>(new ViewContext(dXRuntimeContext.getContext().getApplicationContext()));
            DXRootView dXRootView = new DXRootView(dXRuntimeContext.getContext());
            dXRootView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
            dXRootView.dxTemplateItem = dXRuntimeContext.getDxTemplateItem();
            if (engineContext != null && engineContext.getEngine() != null) {
                dXRootView.setBindingXManagerWeakReference(engineContext.getEngine().bindingXManager);
            }
            dXRuntimeContext.runtimeContextBase.rootViewWeakReference = new WeakReference<>(dXRootView);
            final DXResult<DXRootView> dXResultRenderInRootView = dXRenderPipeline.renderInRootView(dXRootView, dXRuntimeContext, -1, this.options);
            this.isDone = true;
            if (dXResultRenderInRootView != null && dXResultRenderInRootView.result != null) {
                DXViewPoolManager.getInstance().cacheV3View(dXResultRenderInRootView.result, dXRuntimeContext.getDxTemplateItem(), engineConfig.bizType);
                if (this.callback != null) {
                    if (dXRuntimeContext.hasError()) {
                        DXRunnableManager.runOnUIThreadAtFrontOfQueue(new Runnable() { // from class: com.taobao.android.dinamicx.DXPreRenderWorkTask.1
                            @Override // java.lang.Runnable
                            public void run() {
                                DXPreRenderWorkTask.this.callback.onRenderFailed(dXRuntimeContext, null);
                            }
                        });
                    } else {
                        DXRunnableManager.runOnUIThreadAtFrontOfQueue(new Runnable() { // from class: com.taobao.android.dinamicx.DXPreRenderWorkTask.2
                            @Override // java.lang.Runnable
                            public void run() {
                                DXPreRenderWorkTask.this.callback.onRenderSuccess(dXResultRenderInRootView);
                            }
                        });
                    }
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // com.taobao.android.dinamicx.asyncrender.DXBaseRenderWorkTask
    public DXTemplateManager createDXTemplateManager(DXEngineContext dXEngineContext, Context context) {
        return new DXTemplateManager(dXEngineContext, context);
    }

    @Override // com.taobao.android.dinamicx.asyncrender.DXBaseRenderWorkTask
    public DXRenderPipeline createDXRenderPipeline(DXEngineContext dXEngineContext, DXTemplateManager dXTemplateManager) {
        if (DXABGlobalManager.isOpenFlattenOpt()) {
            return new DXOptRenderPipeline(dXEngineContext, dXTemplateManager);
        }
        return new DXRenderPipeline(dXEngineContext, dXTemplateManager);
    }
}
