package com.taobao.android.dinamicx.asyncrender;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.util.Pools;
import com.taobao.android.dinamic.tempate.DinamicTemplate;
import com.taobao.android.dinamic.view.ViewResult;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXViewPoolManager {
    private final Map<String, Map<String, Pools.Pool<ViewResult>>> v2TemplateViewCache = new ConcurrentHashMap();
    private final Map<String, Map<String, Pools.Pool<DXRootView>>> v3TemplateViewCache = new ConcurrentHashMap();
    private final Map<String, Map<String, Pools.Pool<DXRootView>>> butterTemplateViewCache = new ConcurrentHashMap();
    private final Map<String, Map<String, DXRootView>> viewCache = new ConcurrentHashMap();

    public static DXViewPoolManager getInstance() {
        return DXViewPoolManagerHolder.INSTANCE;
    }

    public static class DXViewPoolManagerHolder {
        private static final DXViewPoolManager INSTANCE = new DXViewPoolManager();

        private DXViewPoolManagerHolder() {
        }
    }

    public static String getV2TemplateKey(DinamicTemplate dinamicTemplate) {
        if (dinamicTemplate == null) {
            return "";
        }
        return dinamicTemplate.name + "_" + dinamicTemplate.version;
    }

    public void putCacheView(String str, String str2, DXRootView dXRootView) {
        if (dXRootView == null || TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        Map<String, DXRootView> concurrentHashMap = this.viewCache.get(str);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.viewCache.put(str, concurrentHashMap);
        }
        concurrentHashMap.put(str2, dXRootView);
    }

    public DXRootView getCacheView(Context context, String str, String str2) {
        Map<String, DXRootView> map;
        DXRootView dXRootViewRemove;
        if (str2 == null || TextUtils.isEmpty(str) || (map = this.viewCache.get(str)) == null || (dXRootViewRemove = map.remove(str2)) == null) {
            return null;
        }
        if ((dXRootViewRemove.getContext() instanceof ViewContext) && context != null) {
            ((ViewContext) dXRootViewRemove.getContext()).setCurrentContext(context);
        }
        return dXRootViewRemove;
    }

    public void cacheV2ViewResult(ViewResult viewResult, DinamicTemplate dinamicTemplate, String str) {
        if (viewResult == null || TextUtils.isEmpty(str) || dinamicTemplate == null) {
            return;
        }
        String v2TemplateKey = getV2TemplateKey(dinamicTemplate);
        Map<String, Pools.Pool<ViewResult>> concurrentHashMap = this.v2TemplateViewCache.get(str);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.v2TemplateViewCache.put(str, concurrentHashMap);
        }
        Pools.Pool<ViewResult> synchronizedPool = concurrentHashMap.get(v2TemplateKey);
        if (synchronizedPool == null) {
            synchronizedPool = new Pools.SynchronizedPool<>(6);
            concurrentHashMap.put(v2TemplateKey, synchronizedPool);
        }
        synchronizedPool.release(viewResult);
    }

    public ViewResult obtainV2View(Context context, DinamicTemplate dinamicTemplate, String str) {
        Map<String, Pools.Pool<ViewResult>> map;
        Pools.Pool<ViewResult> pool;
        if (dinamicTemplate == null || TextUtils.isEmpty(str) || (map = this.v2TemplateViewCache.get(str)) == null || (pool = map.get(getV2TemplateKey(dinamicTemplate))) == null) {
            return null;
        }
        ViewResult viewResultAcquire = pool.acquire();
        if (viewResultAcquire != null && viewResultAcquire.getView() != null) {
            Context context2 = viewResultAcquire.getView().getContext();
            if ((context2 instanceof ViewContext) && context != null) {
                ((ViewContext) context2).setCurrentContext(context);
            }
        }
        return viewResultAcquire;
    }

    public void clearV2Cache(String str) {
        Map<String, Map<String, Pools.Pool<ViewResult>>> map;
        if (TextUtils.isEmpty(str) || (map = this.v2TemplateViewCache) == null) {
            return;
        }
        map.remove(str);
    }

    public void cacheButterView(DXRootView dXRootView, DXTemplateItem dXTemplateItem, String str) {
        if (dXRootView == null || TextUtils.isEmpty(str) || dXTemplateItem == null) {
            return;
        }
        Map<String, Pools.Pool<DXRootView>> concurrentHashMap = this.butterTemplateViewCache.get(str);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.butterTemplateViewCache.put(str, concurrentHashMap);
        }
        Pools.Pool<DXRootView> synchronizedPool = concurrentHashMap.get(dXTemplateItem.getIdentifier());
        if (synchronizedPool == null) {
            synchronizedPool = new Pools.SynchronizedPool<>(8);
            concurrentHashMap.put(dXTemplateItem.getIdentifier(), synchronizedPool);
        }
        synchronizedPool.release(dXRootView);
    }

    public DXRootView obtainButterView(Context context, DXTemplateItem dXTemplateItem, String str) {
        Map<String, Pools.Pool<DXRootView>> map;
        Pools.Pool<DXRootView> pool;
        if (dXTemplateItem == null || TextUtils.isEmpty(str) || (map = this.butterTemplateViewCache.get(str)) == null || (pool = map.get(dXTemplateItem.getIdentifier())) == null) {
            return null;
        }
        DXRootView dXRootViewAcquire = pool.acquire();
        if (dXRootViewAcquire != null && (dXRootViewAcquire.getContext() instanceof ViewContext) && context != null) {
            ((ViewContext) dXRootViewAcquire.getContext()).setCurrentContext(context);
        }
        return dXRootViewAcquire;
    }

    public void clearButterCache(String str) {
        Map<String, Map<String, Pools.Pool<DXRootView>>> map;
        if (TextUtils.isEmpty(str) || (map = this.butterTemplateViewCache) == null) {
            return;
        }
        map.remove(str);
        this.viewCache.remove(str);
    }

    public void cacheV3View(DXRootView dXRootView, DXTemplateItem dXTemplateItem, String str) {
        if (dXRootView == null || TextUtils.isEmpty(str) || dXTemplateItem == null) {
            return;
        }
        Map<String, Pools.Pool<DXRootView>> concurrentHashMap = this.v3TemplateViewCache.get(str);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.v3TemplateViewCache.put(str, concurrentHashMap);
        }
        Pools.Pool<DXRootView> synchronizedPool = concurrentHashMap.get(dXTemplateItem.getIdentifier());
        if (synchronizedPool == null) {
            synchronizedPool = new Pools.SynchronizedPool<>(6);
            concurrentHashMap.put(dXTemplateItem.getIdentifier(), synchronizedPool);
        }
        synchronizedPool.release(dXRootView);
    }

    public DXRootView obtainV3View(Context context, DXTemplateItem dXTemplateItem, String str) {
        Map<String, Pools.Pool<DXRootView>> map;
        Pools.Pool<DXRootView> pool;
        if (dXTemplateItem == null || TextUtils.isEmpty(str) || (map = this.v3TemplateViewCache.get(str)) == null || (pool = map.get(dXTemplateItem.getIdentifier())) == null) {
            return null;
        }
        DXRootView dXRootViewAcquire = pool.acquire();
        if (dXRootViewAcquire != null && (dXRootViewAcquire.getContext() instanceof ViewContext) && context != null) {
            ((ViewContext) dXRootViewAcquire.getContext()).setCurrentContext(context);
        }
        return dXRootViewAcquire;
    }

    public void clearV3Cache(String str) {
        Map<String, Map<String, Pools.Pool<DXRootView>>> map;
        if (TextUtils.isEmpty(str) || (map = this.v3TemplateViewCache) == null) {
            return;
        }
        map.remove(str);
    }

    public Map<String, Map<String, Pools.Pool<ViewResult>>> getV2TemplateViewCache() {
        return this.v2TemplateViewCache;
    }

    public Map<String, Map<String, Pools.Pool<DXRootView>>> getV3TemplateViewCache() {
        return this.v3TemplateViewCache;
    }
}
