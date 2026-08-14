package com.taobao.android.dinamicx;

import android.util.Log;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprEngine;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dxv4common.v4protocol.IDXAttrProxy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class DXEngineContext {
    private final String bizType;
    private final WeakReference<DXEngineConfig> config;
    private WeakReference<DXExprEngine> dxExprEngineWeakReference;
    private WeakReference<DXExprImpl> dxExprImplWeakReference;
    private WeakReference<DinamicXEngine> engineWeakReference;
    private final String expandLruCacheInstanceIdentify;
    private boolean fixScrollConflictWithAngle;
    private boolean isBlackExprVM;
    private final boolean isEnableNewPipelineCache;
    private boolean isInImageBlackList;
    private final int pipelineCacheMaxSize;
    private int rlLruMaxSize;
    private boolean supportViewReuse;
    private boolean useNewQueryNodeById;
    private boolean useNewRefreshLayout;
    private boolean useRLLruDataSource;
    private final String validSubBizType;

    public DXEngineContext(DXEngineConfig dXEngineConfig) {
        this.isBlackExprVM = false;
        this.useNewQueryNodeById = false;
        this.useRLLruDataSource = false;
        this.rlLruMaxSize = 500;
        this.supportViewReuse = false;
        this.useNewRefreshLayout = false;
        this.fixScrollConflictWithAngle = false;
        this.config = new WeakReference<>(dXEngineConfig);
        this.bizType = dXEngineConfig.getBizType();
        if (DXConfigCenter.isBlackVMBiz(dXEngineConfig.bizType)) {
            this.isBlackExprVM = true;
        }
        if (DXConfigCenter.initUseNewQueryNodeByIdBiztype(dXEngineConfig.getBizType())) {
            this.useNewQueryNodeById = true;
        }
        if (DXConfigCenter.useRLLruDataSource(dXEngineConfig.getBizType())) {
            this.useRLLruDataSource = true;
            this.rlLruMaxSize = DXConfigCenter.getRLLruMaxSize();
        }
        if (DXConfigCenter.isFixScrollConflictWithAngle(dXEngineConfig.getBizType())) {
            this.fixScrollConflictWithAngle = true;
        }
        this.supportViewReuse = DXConfigCenter.isSupportViewReuse(dXEngineConfig.getBizType());
        Log.e("DXEngineContext", "supportViewReuse " + this.supportViewReuse);
        DXRemoteLog.remoteLoge("DXEngineContext supportViewReuse" + this.supportViewReuse);
        if (DXConfigCenter.useNewRefreshLayout(dXEngineConfig.getBizType())) {
            this.useNewRefreshLayout = true;
        }
        this.isEnableNewPipelineCache = DXConfigCenter.isEnableNewPipelineCache(dXEngineConfig.getBizType());
        this.pipelineCacheMaxSize = DXConfigCenter.getPipelineCacheMaxSize(dXEngineConfig.getBizType(), dXEngineConfig.getSubBizType());
        this.validSubBizType = DXConfigCenter.isValidSubBizType(dXEngineConfig.getBizType(), dXEngineConfig.getSubBizType()) ? dXEngineConfig.getSubBizType() : DXEngineConfig.DX_DEFAULT_SUB_BIZTYPE;
        this.expandLruCacheInstanceIdentify = generateExpandLruCacheInstanceIdentify();
        if (DXConfigCenter.isInImageBlackList(dXEngineConfig.getBizType())) {
            this.isInImageBlackList = true;
        }
    }

    public DXEngineConfig getConfig() {
        DinamicXEngine engine = getEngine();
        if (engine == null) {
            return this.config.get();
        }
        return engine.getConfig();
    }

    public String getBizType() {
        return this.bizType;
    }

    public void setEngine(DinamicXEngine dinamicXEngine) {
        this.engineWeakReference = new WeakReference<>(dinamicXEngine);
    }

    public DinamicXEngine getEngine() {
        WeakReference<DinamicXEngine> weakReference = this.engineWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public DXExprEngine getDXExprEngine() {
        WeakReference<DXExprEngine> weakReference = this.dxExprEngineWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setDXExprEngine(DXExprEngine dXExprEngine) {
        this.dxExprEngineWeakReference = new WeakReference<>(dXExprEngine);
    }

    public DXExprImpl getDXExprImpl() {
        WeakReference<DXExprImpl> weakReference = this.dxExprImplWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setDXExprImpl(DXExprImpl dXExprImpl) {
        this.dxExprImplWeakReference = new WeakReference<>(dXExprImpl);
    }

    public void postMessage(DXRootView dXRootView, Object obj) {
        if (getEngine() != null) {
            getEngine().postMessage(dXRootView, obj);
        }
    }

    public long fetchRemoteTimeSync() {
        DXRemoteTimeInterface dxRemoteTimeInterface;
        if (getEngine() == null || (dxRemoteTimeInterface = getEngine().getDxRemoteTimeInterface()) == null) {
            return -1L;
        }
        return dxRemoteTimeInterface.fetchRemoteTimeSync();
    }

    public boolean isBlackExprVM() {
        return this.isBlackExprVM;
    }

    public boolean isUseNewQueryNodeById() {
        return this.useNewQueryNodeById;
    }

    public boolean isUseRLLruDataSource() {
        return this.useRLLruDataSource;
    }

    public int getRLLruMaxSize() {
        return this.rlLruMaxSize;
    }

    public IDXDataProxy getIdxDataProxy() {
        DinamicXEngine engine = getEngine();
        if (engine == null) {
            return null;
        }
        return engine.getIdxDataProxy();
    }

    public IDXAttrProxy getIdxAttrProxy() {
        DinamicXEngine engine = getEngine();
        if (engine == null) {
            return null;
        }
        return engine.getIdXAttrProxy();
    }

    public boolean isSupportViewReuse() {
        return (getConfig() == null || getConfig().getViewRecycleStrategy() == 0 || !this.supportViewReuse) ? false : true;
    }

    public boolean isUseNewRefreshLayout() {
        return this.useNewRefreshLayout;
    }

    public boolean isEnableNewPipelineCache() {
        return this.isEnableNewPipelineCache;
    }

    public int getPipelineCacheMaxSize() {
        return this.pipelineCacheMaxSize;
    }

    @NonNull
    public String getExpandLruCacheInstanceIdentify() {
        return this.expandLruCacheInstanceIdentify;
    }

    public String generateExpandLruCacheInstanceIdentify() {
        return getConfig().getBizType() + "|" + this.validSubBizType;
    }

    public boolean isFixScrollConflictWithAngle() {
        return this.fixScrollConflictWithAngle;
    }

    public boolean isInImageBlackList() {
        return this.isInImageBlackList;
    }
}
