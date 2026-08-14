package com.taobao.android.dinamicx;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.collection.LruCache;
import com.taobao.android.dinamicx.DXPipelineCacheManager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXCacheManagerCenter {
    private static final DXCacheManagerCenter INSTANCE = new DXCacheManagerCenter();
    private final Map<String, LruCache<String, DXPipelineCacheManager.DXPipelineCacheObj>> expandCacheInstances = new ConcurrentHashMap();
    private final ReferenceQueue<DinamicXEngine> recycledEngineQueue = new ReferenceQueue<>();

    public static DXCacheManagerCenter getInstance() {
        return INSTANCE;
    }

    private DXCacheManagerCenter() {
    }

    @Nullable
    public LruCache<String, DXPipelineCacheManager.DXPipelineCacheObj> getExpandWidgetLruCacheInstance(@Nullable DXEngineContext dXEngineContext, boolean z) {
        expungeStaleCacheObj();
        return getExpandWidgetLruCacheInstanceInternal(dXEngineContext, z);
    }

    public void clearCacheInstance(@Nullable DXEngineContext dXEngineContext) {
        LruCache<String, DXPipelineCacheManager.DXPipelineCacheObj> expandWidgetLruCacheInstanceInternal;
        DXWidgetNode dXWidgetNode;
        expungeStaleCacheObj();
        if (dXEngineContext == null || (expandWidgetLruCacheInstanceInternal = getExpandWidgetLruCacheInstanceInternal(dXEngineContext, false)) == null) {
            return;
        }
        Iterator<Map.Entry<String, DXPipelineCacheManager.DXPipelineCacheObj>> it = expandWidgetLruCacheInstanceInternal.snapshot().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, DXPipelineCacheManager.DXPipelineCacheObj> next = it.next();
            String key = next.getKey();
            DXPipelineCacheManager.DXPipelineCacheObj value = next.getValue();
            if (key != null) {
                if (value == null || (dXWidgetNode = value.cacheWidgetNode) == null) {
                    it.remove();
                } else {
                    DXRuntimeContext dXRuntimeContext = dXWidgetNode.getDXRuntimeContext();
                    if (dXRuntimeContext == null) {
                        it.remove();
                    } else {
                        DXEngineContext engineContext = dXRuntimeContext.getEngineContext();
                        if (engineContext == null || engineContext.getEngine() == dXEngineContext.getEngine()) {
                            value.cacheWidgetNode = null;
                            it.remove();
                        }
                    }
                }
            }
        }
    }

    public ReferenceQueue<DinamicXEngine> getRecycledEngineQueue() {
        return this.recycledEngineQueue;
    }

    @Nullable
    public LruCache<String, DXPipelineCacheManager.DXPipelineCacheObj> getExpandWidgetLruCacheInstanceInternal(@Nullable DXEngineContext dXEngineContext, boolean z) {
        if (dXEngineContext == null) {
            return null;
        }
        String expandLruCacheInstanceIdentify = dXEngineContext.getExpandLruCacheInstanceIdentify();
        LruCache<String, DXPipelineCacheManager.DXPipelineCacheObj> lruCache = this.expandCacheInstances.get(expandLruCacheInstanceIdentify);
        if (lruCache != null || !z) {
            return lruCache;
        }
        LruCache<String, DXPipelineCacheManager.DXPipelineCacheObj> lruCache2 = new LruCache<>(dXEngineContext.getPipelineCacheMaxSize());
        this.expandCacheInstances.put(expandLruCacheInstanceIdentify, lruCache2);
        return lruCache2;
    }

    public void expungeStaleCacheObj() {
        DXPipelineCacheManager.DXPipelineCacheObj dXPipelineCacheObj;
        DXWidgetNode dXWidgetNode;
        while (true) {
            Reference<? extends DinamicXEngine> referencePoll = this.recycledEngineQueue.poll();
            if (referencePoll == null) {
                return;
            }
            if ((referencePoll instanceof DXPipelineCacheManager.DXPipelineCacheObj) && (dXWidgetNode = (dXPipelineCacheObj = (DXPipelineCacheManager.DXPipelineCacheObj) referencePoll).cacheWidgetNode) != null && dXWidgetNode.getDXRuntimeContext() != null) {
                DXRuntimeContext dXRuntimeContext = dXPipelineCacheObj.cacheWidgetNode.getDXRuntimeContext();
                LruCache<String, DXPipelineCacheManager.DXPipelineCacheObj> expandWidgetLruCacheInstanceInternal = getExpandWidgetLruCacheInstanceInternal(dXRuntimeContext.getEngineContext(), false);
                if (expandWidgetLruCacheInstanceInternal != null) {
                    String cacheIdentify = dXRuntimeContext.getCacheIdentify();
                    if (!TextUtils.isEmpty(cacheIdentify)) {
                        expandWidgetLruCacheInstanceInternal.remove(cacheIdentify);
                    }
                }
            }
        }
    }
}
