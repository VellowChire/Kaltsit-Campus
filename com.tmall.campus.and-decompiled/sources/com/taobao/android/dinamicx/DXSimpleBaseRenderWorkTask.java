package com.taobao.android.dinamicx;

import android.os.Looper;
import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DXSimpleBaseRenderWorkTask implements Runnable {
    protected static ThreadLocal<DXSimpleRenderPipeline> pipelineThreadLocal = new ThreadLocal<>();
    protected DXPipelineCacheManager dxPipelineCacheManager;
    public boolean isDone;
    public DXRenderOptions options;
    public DXRuntimeContext runtimeContext;
    protected WeakReference<View> viewWeakReference;

    public abstract void onRunTask();

    public DXSimpleBaseRenderWorkTask(DXRuntimeContext dXRuntimeContext, DXRenderOptions dXRenderOptions, DXEngineContext dXEngineContext, DXPipelineCacheManager dXPipelineCacheManager, View view) {
        this.runtimeContext = dXRuntimeContext;
        this.options = dXRenderOptions;
        this.dxPipelineCacheManager = dXPipelineCacheManager;
        this.viewWeakReference = new WeakReference<>(view);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Field declaredField = Looper.class.getDeclaredField("sThreadLocal");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(Looper.getMainLooper());
            if (obj instanceof ThreadLocal) {
                ((ThreadLocal) obj).set(Looper.getMainLooper());
            }
            onRunTask();
        } catch (Throwable unused) {
        }
    }

    public DXSimpleRenderPipeline getPipeline() {
        DXSimpleRenderPipeline dXSimpleRenderPipeline = pipelineThreadLocal.get();
        DXEngineContext engineContext = getEngineContext();
        DXEngineConfig engineConfig = getEngineConfig();
        if (dXSimpleRenderPipeline != null && engineConfig.getEngineId() == dXSimpleRenderPipeline.getConfig().getEngineId()) {
            return dXSimpleRenderPipeline;
        }
        DXSimpleRenderPipeline dXSimpleRenderPipeline2 = new DXSimpleRenderPipeline(engineContext, 3, UUID.randomUUID().toString());
        pipelineThreadLocal.set(dXSimpleRenderPipeline2);
        return dXSimpleRenderPipeline2;
    }

    public DXEngineContext getEngineContext() {
        return this.runtimeContext.getEngineContext();
    }

    public DXEngineConfig getEngineConfig() {
        DXEngineContext engineContext = getEngineContext();
        if (engineContext == null) {
            return null;
        }
        return engineContext.getConfig();
    }
}
