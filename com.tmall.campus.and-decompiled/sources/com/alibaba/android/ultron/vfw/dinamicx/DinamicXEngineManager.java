package com.alibaba.android.ultron.vfw.dinamicx;

import androidx.annotation.NonNull;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.taobao.android.dinamic.dinamic.AbsDinamicEventHandler;
import com.taobao.android.dinamic.exception.DinamicException;
import com.taobao.android.dinamicx.DXAbsEventHandler;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DinamicXEngineRouter;

/* JADX INFO: loaded from: classes2.dex */
public class DinamicXEngineManager {
    public DinamicXEngineRouter mDxEngineRouter = null;
    public ViewEngine mViewEngine;

    public static DinamicXEngineManager create(@NonNull ViewEngine viewEngine) {
        if (viewEngine == null) {
            throw new IllegalArgumentException("params viewEngine can not be null");
        }
        return new DinamicXEngineManager(viewEngine);
    }

    public DinamicXEngineManager(ViewEngine viewEngine) {
        this.mViewEngine = viewEngine;
        init();
    }

    @NonNull
    public DinamicXEngineRouter getDxEngine() {
        return this.mDxEngineRouter;
    }

    public void registerEventHandler(long j, DXAbsEventHandler dXAbsEventHandler) {
        this.mDxEngineRouter.registerEventHandler(j, dXAbsEventHandler);
    }

    public void registerEventHandlerV2(String str, AbsDinamicEventHandler absDinamicEventHandler) throws DinamicException {
        this.mDxEngineRouter.v2RegisterEventHandler(str, absDinamicEventHandler);
    }

    public final void init() {
        if (this.mDxEngineRouter == null) {
            this.mDxEngineRouter = new DinamicXEngineRouter(new DXEngineConfig.Builder(this.mViewEngine.getModuleName()).withUsePipelineCache(false).withDowngradeType(2).build());
        }
    }
}
