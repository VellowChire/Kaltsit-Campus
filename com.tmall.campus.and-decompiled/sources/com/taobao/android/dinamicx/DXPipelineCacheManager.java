package com.taobao.android.dinamicx;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.collection.LruCache;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes6.dex */
public class DXPipelineCacheManager extends DXBaseClass {
    LruCache<String, DXPipelineCacheObj> expandWidgetLruCache;

    public DXPipelineCacheManager(@NonNull DXEngineContext dXEngineContext) {
        super(dXEngineContext);
        this.expandWidgetLruCache = new LruCache<>(getConfig().getPipelineCacheMaxCount());
    }

    public boolean needReadExpandedWidgetNode(DXWidgetNode dXWidgetNode, DXRenderOptions dXRenderOptions) {
        DXEngineConfig config = getConfig();
        if (config == null || !config.isUsePipelineCache() || dXRenderOptions.isControlEvent()) {
            return false;
        }
        return (dXWidgetNode == null || dXWidgetNode.getParentWidget() == null) && dXRenderOptions.getRenderType() != 1 && dXRenderOptions.isUsePipelineCache();
    }

    public Pair<DXWidgetNode, Integer> readExpandedWidgetNode(DXRuntimeContext dXRuntimeContext, View view) {
        DXWidgetNode dXWidgetNode;
        try {
            DXPipelineCacheObj expandWidgetLruCache = getExpandWidgetLruCache(dXRuntimeContext);
            if (expandWidgetLruCache == null || (dXWidgetNode = expandWidgetLruCache.cacheWidgetNode) == null || dXRuntimeContext.getData() != dXWidgetNode.getDXRuntimeContext().getData()) {
                return null;
            }
            if (expandWidgetLruCache.hasError()) {
                dXRuntimeContext.dxError.dxErrorInfoList.addAll(expandWidgetLruCache.error.dxErrorInfoList);
            }
            dXWidgetNode.bindRuntimeContext(dXRuntimeContext, true);
            if (view != null) {
                DXUtils.setExpandWidgetNodeOnView(view, dXWidgetNode);
            }
            return new Pair<>(dXWidgetNode, Integer.valueOf(expandWidgetLruCache.stage));
        } catch (Exception e) {
            DXAppMonitor.trackerError(this.bizType, dXRuntimeContext.getDxTemplateItem(), DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.RENDER_GET_EXPAND_TREE_CRASH, DXError.GET_EXPAND_TREE_CRASH, DXExceptionUtil.getStackTrace(e));
            return null;
        }
    }

    public void putExpandWidgetLruCache(DXRuntimeContext dXRuntimeContext, DXPipelineCacheObj dXPipelineCacheObj) {
        String cacheIdentify = dXRuntimeContext.getCacheIdentify();
        DXEngineConfig config = getConfig();
        LruCache<String, DXPipelineCacheObj> expandWidgetInstance = getExpandWidgetInstance(true);
        if (config == null || !config.isUsePipelineCache() || TextUtils.isEmpty(cacheIdentify) || dXPipelineCacheObj == null || expandWidgetInstance == null) {
            return;
        }
        expandWidgetInstance.put(cacheIdentify, dXPipelineCacheObj);
    }

    public DXPipelineCacheObj getExpandWidgetLruCache(DXRuntimeContext dXRuntimeContext) {
        String cacheIdentify = dXRuntimeContext.getCacheIdentify();
        DXEngineConfig config = getConfig();
        LruCache<String, DXPipelineCacheObj> expandWidgetInstance = getExpandWidgetInstance(false);
        if (config == null || !config.isUsePipelineCache() || TextUtils.isEmpty(cacheIdentify) || expandWidgetInstance == null) {
            return null;
        }
        return expandWidgetInstance.get(cacheIdentify);
    }

    @Deprecated
    public DXPipelineCacheObj getExpandWidgetLruCache(String str) {
        LruCache<String, DXPipelineCacheObj> lruCache;
        DXEngineConfig config = getConfig();
        if (config == null || !config.isUsePipelineCache() || TextUtils.isEmpty(str) || (lruCache = this.expandWidgetLruCache) == null) {
            return null;
        }
        return lruCache.get(str);
    }

    public DXPipelineCacheObj buildPipelineCacheObj(DXWidgetNode dXWidgetNode, int i, DXError dXError) {
        DinamicXEngine engine;
        boolean zIsEnableNewPipelineCache;
        DXRuntimeContext dXRuntimeContext;
        if (dXWidgetNode == null || (dXRuntimeContext = dXWidgetNode.getDXRuntimeContext()) == null || dXRuntimeContext.getEngineContext() == null) {
            engine = null;
            zIsEnableNewPipelineCache = false;
        } else {
            zIsEnableNewPipelineCache = dXRuntimeContext.getEngineContext().isEnableNewPipelineCache();
            engine = dXRuntimeContext.getEngineContext().getEngine();
        }
        DXPipelineCacheObj dXPipelineCacheObj = zIsEnableNewPipelineCache ? new DXPipelineCacheObj(engine, DXCacheManagerCenter.getInstance().getRecycledEngineQueue()) : new DXPipelineCacheObj(engine);
        dXPipelineCacheObj.cacheWidgetNode = dXWidgetNode;
        dXPipelineCacheObj.stage = i;
        dXPipelineCacheObj.error = dXError;
        return dXPipelineCacheObj;
    }

    public void removeCache(String str) {
        LruCache<String, DXPipelineCacheObj> expandWidgetInstance;
        if (TextUtils.isEmpty(str) || (expandWidgetInstance = getExpandWidgetInstance(false)) == null) {
            return;
        }
        expandWidgetInstance.remove(str);
    }

    public int getSize() {
        LruCache<String, DXPipelineCacheObj> expandWidgetInstance = getExpandWidgetInstance(false);
        if (expandWidgetInstance == null) {
            return 0;
        }
        return expandWidgetInstance.size();
    }

    public void clearCache() {
        LruCache<String, DXPipelineCacheObj> expandWidgetInstance = getExpandWidgetInstance(false);
        if (expandWidgetInstance != null) {
            expandWidgetInstance.evictAll();
        }
        DXEngineContext engineContext = getEngineContext();
        if (engineContext == null || !engineContext.isEnableNewPipelineCache()) {
            return;
        }
        DXCacheManagerCenter.getInstance().clearCacheInstance(engineContext);
    }

    public LruCache<String, DXPipelineCacheObj> getExpandWidgetInstance(boolean z) {
        DXEngineContext engineContext = getEngineContext();
        if (engineContext.getConfig() != null && engineContext.isEnableNewPipelineCache()) {
            LruCache<String, DXPipelineCacheObj> expandWidgetLruCacheInstance = DXCacheManagerCenter.getInstance().getExpandWidgetLruCacheInstance(engineContext, z);
            if (DinamicXEngine.isDebug() && z) {
                String[] strArr = new String[1];
                StringBuilder sb = new StringBuilder();
                sb.append("优化开，使用新的PipelineCache -> ");
                sb.append(engineContext.getExpandLruCacheInstanceIdentify());
                sb.append(ResponseProtocolType.COMMENT);
                sb.append(expandWidgetLruCacheInstance);
                sb.append(" size: ");
                sb.append(expandWidgetLruCacheInstance == null ? 0 : expandWidgetLruCacheInstance.size());
                strArr[0] = sb.toString();
                DXLog.m78477e("DXNewPipelineCache", strArr);
            }
            return expandWidgetLruCacheInstance;
        }
        if (DinamicXEngine.isDebug() && z) {
            DXLog.m78477e("DXNewPipelineCache", "优化关，使用旧PipelineCache: " + this.expandWidgetLruCache + " size: " + this.expandWidgetLruCache.size());
        }
        return this.expandWidgetLruCache;
    }

    public static class DXPipelineCacheObj extends WeakReference<DinamicXEngine> {
        public DXWidgetNode cacheWidgetNode;
        public DXError error;
        public int stage;

        public DXPipelineCacheObj(DinamicXEngine dinamicXEngine) {
            super(dinamicXEngine);
        }

        public DXPipelineCacheObj(DinamicXEngine dinamicXEngine, ReferenceQueue<? super DinamicXEngine> referenceQueue) {
            super(dinamicXEngine, referenceQueue);
        }

        public boolean hasError() {
            List<DXError.DXErrorInfo> list;
            DXError dXError = this.error;
            return (dXError == null || (list = dXError.dxErrorInfoList) == null || list.size() <= 0) ? false : true;
        }
    }
}
