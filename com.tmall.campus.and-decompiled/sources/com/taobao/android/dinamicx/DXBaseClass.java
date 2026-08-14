package com.taobao.android.dinamicx;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class DXBaseClass {
    protected String bizType;
    protected DXEngineContext engineContext;

    public DXBaseClass(@NonNull DXEngineContext dXEngineContext) {
        if (dXEngineContext == null) {
            DXEngineConfig dXEngineConfig = new DXEngineConfig(DXEngineConfig.DX_DEFAULT_BIZTYPE);
            this.bizType = dXEngineConfig.bizType;
            this.engineContext = new DXEngineContext(dXEngineConfig);
        } else {
            this.engineContext = dXEngineContext;
            this.bizType = dXEngineContext.getConfig().bizType;
        }
    }

    public DXBaseClass(@NonNull DXEngineConfig dXEngineConfig) {
        this.bizType = (dXEngineConfig == null ? new DXEngineConfig(DXEngineConfig.DX_DEFAULT_BIZTYPE) : dXEngineConfig).bizType;
    }

    public String getBizType() {
        return this.bizType;
    }

    public DXEngineConfig getConfig() {
        return this.engineContext.getConfig();
    }

    public DXEngineContext getEngineContext() {
        return this.engineContext;
    }

    public DXRenderPipeline createPipeline(DXEngineContext dXEngineContext, DXTemplateManager dXTemplateManager) {
        if (DXABGlobalManager.isOpenFlattenOpt()) {
            return new DXOptRenderPipeline(dXEngineContext, dXTemplateManager);
        }
        return new DXRenderPipeline(dXEngineContext, dXTemplateManager);
    }
}
