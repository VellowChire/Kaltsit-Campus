package com.taobao.android.dinamicx.template;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.DXABGlobalManager;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXWidgetNodeCacheManager {
    public static final int DEFAULT_CACHE_SIZE = 100;
    public static final int WHITE_DEFAULT_CACHE_SIZE = 20;
    private final String PUBLIC_CACHE;
    private final Map<String, LruCache<String, DXWidgetNode>> cacheCenter;

    private void initPublicCache() {
        if (DXABGlobalManager.isDxScrollHitchRateDinamicX()) {
            this.cacheCenter.put("public_cache", new LruCache<>(200));
        } else {
            this.cacheCenter.put("public_cache", new LruCache<>(100));
        }
    }

    public void initWhiteList() {
        Map<String, Integer> originalWidgetNodeCacheWhiteList = DXConfigCenter.getOriginalWidgetNodeCacheWhiteList();
        if (originalWidgetNodeCacheWhiteList == null || originalWidgetNodeCacheWhiteList.isEmpty()) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78477e("DXConfigCenter", "原型树缓存白名单未命中 or 白名单配置未 Empty ");
                return;
            }
            return;
        }
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXConfigCenter", "原型树缓存白名单命中");
        }
        for (Map.Entry<String, Integer> entry : originalWidgetNodeCacheWhiteList.entrySet()) {
            Integer value = entry.getValue();
            addCacheWhiteBizType(entry.getKey(), value == null ? 20 : value.intValue());
        }
    }

    public static class SingletonHolder {
        private static final DXWidgetNodeCacheManager INSTANCE = new DXWidgetNodeCacheManager();

        private SingletonHolder() {
        }
    }

    public static DXWidgetNodeCacheManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private DXWidgetNodeCacheManager() {
        this.PUBLIC_CACHE = "public_cache";
        this.cacheCenter = new HashMap();
        initPublicCache();
    }

    private void addCacheWhiteBizType(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.cacheCenter) {
            try {
                if (this.cacheCenter.containsKey(str)) {
                    return;
                }
                this.cacheCenter.put(str, new LruCache<>(i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void clearCache(String str, DXTemplateItem dXTemplateItem, DinamicXEngine dinamicXEngine) {
        if (DXTemplateNamePathUtil.isValid(str, dXTemplateItem)) {
            synchronized (this.cacheCenter) {
                try {
                    LruCache<String, DXWidgetNode> lruCache = this.cacheCenter.get(getCacheKey(str, dXTemplateItem));
                    if (lruCache != null) {
                        lruCache.remove(generateIdentify(str, dXTemplateItem, dinamicXEngine));
                    }
                } finally {
                }
            }
        }
    }

    public void clearCache(String str) {
        synchronized (this.cacheCenter) {
            try {
                LruCache<String, DXWidgetNode> lruCache = this.cacheCenter.get(str);
                if (lruCache != null) {
                    lruCache.evictAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void clearAppCache() {
        synchronized (this.cacheCenter) {
            this.cacheCenter.clear();
        }
    }

    public void clearPublicCache() {
        synchronized (this.cacheCenter) {
            try {
                LruCache<String, DXWidgetNode> lruCache = this.cacheCenter.get("public_cache");
                if (lruCache != null) {
                    lruCache.evictAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void putCache(String str, DXTemplateItem dXTemplateItem, DXWidgetNode dXWidgetNode) {
        if (!DXTemplateNamePathUtil.isValid(str, dXTemplateItem) || dXWidgetNode == null) {
            return;
        }
        synchronized (this.cacheCenter) {
            try {
                String cacheKey = getCacheKey(str, dXTemplateItem);
                LruCache<String, DXWidgetNode> lruCache = this.cacheCenter.get(cacheKey);
                if (lruCache != null) {
                    lruCache.put(generateIdentify(str, dXTemplateItem, dXWidgetNode.getEngine()), dXWidgetNode);
                    if (DinamicXEngine.isDebug()) {
                        DXLog.m78473e("往" + cacheKey + "  缓存池中加入模板原型树缓存 " + dXTemplateItem.getIdentifier());
                    }
                }
            } finally {
            }
        }
    }

    public DXWidgetNode getCache(String str, DXTemplateItem dXTemplateItem, DinamicXEngine dinamicXEngine) {
        if (!DXTemplateNamePathUtil.isValid(str, dXTemplateItem)) {
            return null;
        }
        synchronized (this.cacheCenter) {
            try {
                LruCache<String, DXWidgetNode> lruCache = this.cacheCenter.get(getCacheKey(str, dXTemplateItem));
                if (lruCache == null) {
                    return null;
                }
                return lruCache.get(generateIdentify(str, dXTemplateItem, dinamicXEngine));
            } finally {
            }
        }
    }

    private String generateIdentify(String str, DXTemplateItem dXTemplateItem, DinamicXEngine dinamicXEngine) {
        String str2;
        int screenWidth;
        if (DXScreenConfig.isPhone()) {
            return str + dXTemplateItem.getIdentifier() + "_" + DXScreenTool.getScreenWidth(DinamicXEngine.getApplicationContext());
        }
        DXScreenConfig screenConfig = dinamicXEngine.getConfig().getScreenConfig();
        if (screenConfig != null) {
            if (screenConfig.getWindowWidth() > 0) {
                screenWidth = screenConfig.getWindowWidth();
            } else {
                Context currentActivity = dinamicXEngine.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = DinamicXEngine.getApplicationContext();
                }
                screenWidth = DXScreenTool.getScreenWidth(currentActivity);
            }
            str2 = screenWidth + "" + screenConfig.isEnableLandscapeScaleScale() + screenConfig.isEnablePortraitScaleScale();
        } else {
            Context currentActivity2 = dinamicXEngine.getCurrentActivity();
            if (currentActivity2 == null) {
                currentActivity2 = DinamicXEngine.getApplicationContext();
            }
            str2 = DXScreenTool.getScreenWidth(currentActivity2) + "";
        }
        return str + dXTemplateItem.getIdentifier() + "_" + str2;
    }

    private String getCacheKey(@NonNull String str, DXTemplateItem dXTemplateItem) {
        return (this.cacheCenter.get(str) == null || dXTemplateItem == null || dXTemplateItem.getTemplateCachePriority() != 1) ? "public_cache" : str;
    }
}
