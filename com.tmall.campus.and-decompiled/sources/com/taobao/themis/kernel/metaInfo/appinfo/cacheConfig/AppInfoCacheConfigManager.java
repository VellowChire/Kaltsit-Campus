package com.taobao.themis.kernel.metaInfo.appinfo.cacheConfig;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.taobao.themis.kernel.adapter.IConfigAdapter;
import com.taobao.themis.kernel.adapter.IEnvironmentService;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.utils.TMSSPUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class AppInfoCacheConfigManager {
    public static final List<String> DEFAULT_CACHE_TIME_LIST = new ArrayList(Arrays.asList("tms_enginetype_mix"));
    public static volatile Map<String, AppInfoCacheConfig$ExpireConfig> expireConfigMap;
    public static volatile AppInfoCacheConfig$CacheTime globalCacheTime;
    public static volatile AppInfoCacheConfigManager mInstance;

    public AppInfoCacheConfigManager() {
        expireConfigMap = getExpireLocalStorage();
        globalCacheTime = new AppInfoCacheConfig$CacheTime();
    }

    public static synchronized AppInfoCacheConfigManager getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new AppInfoCacheConfigManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mInstance;
    }

    @NonNull
    public AppInfoCacheConfig$CacheTime getCacheTime(String str, String str2, String str3) {
        AppInfoCacheConfig$CacheTime cacheTimeByKey;
        if (TextUtils.isEmpty(str)) {
            cacheTimeByKey = null;
        } else {
            cacheTimeByKey = getCacheTimeByKey("tms_app_" + str);
        }
        if (cacheTimeByKey == null && !TextUtils.isEmpty(str3)) {
            cacheTimeByKey = getCacheTimeByKey("tms_enginetype_" + str3);
        }
        if (cacheTimeByKey == null && !TextUtils.isEmpty(str2)) {
            cacheTimeByKey = getCacheTimeByKey("tms_biztype_" + str2);
        }
        return cacheTimeByKey == null ? globalCacheTime : cacheTimeByKey;
    }

    public final AppInfoCacheConfig$CacheTime getCacheTimeByKey(String str) {
        JSONObject object;
        try {
            String configByGroupAndName = ((IConfigAdapter) TMSAdapterManager.getNotNull(IConfigAdapter.class)).getConfigByGroupAndName("themis_appinfo_cache_config", str, getCacheTimeDefaultValue(str));
            if (!TextUtils.isEmpty(configByGroupAndName) && (object = JSON.parseObject(configByGroupAndName)) != null && !object.isEmpty()) {
                long longValue = object.getLongValue("maxSyncTime");
                long longValue2 = object.getLongValue("maxAsyncTime");
                if (longValue > 0 && longValue2 > 0) {
                    AppInfoCacheConfig$CacheTime appInfoCacheConfig$CacheTime = new AppInfoCacheConfig$CacheTime();
                    appInfoCacheConfig$CacheTime.maxSyncTime = longValue;
                    appInfoCacheConfig$CacheTime.maxAsyncTime = longValue2;
                    return appInfoCacheConfig$CacheTime;
                }
            }
            return null;
        } catch (Exception e) {
            TMSLogger.m78604e("AppInfoCacheConfigManager", "getCacheTimeByBizType error", e);
            return null;
        }
    }

    public final String getCacheTimeDefaultValue(String str) {
        if (TMSConfigUtils.enableAppInfoDefaultCache() && DEFAULT_CACHE_TIME_LIST.contains(str)) {
            return "{\"maxAsyncTime\": 300, \"maxSyncTime\": 2592000}";
        }
        return "";
    }

    @Nullable
    public AppInfoCacheConfig$ExpireConfig getExpireConfig(String str) {
        if (expireConfigMap == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return expireConfigMap.get(str);
    }

    public final synchronized Map<String, AppInfoCacheConfig$ExpireConfig> getExpireLocalStorage() {
        try {
            String string = TMSSPUtils.readString(((IEnvironmentService) TMSAdapterManager.getNotNull(IEnvironmentService.class)).getApplicationContext(), "tms_appInfo_expire_config", null);
            if (!TextUtils.isEmpty(string)) {
                return (Map) JSON.parseObject(string, new TypeReference<Map<String, AppInfoCacheConfig$ExpireConfig>>() { // from class: com.taobao.themis.kernel.metaInfo.appinfo.cacheConfig.AppInfoCacheConfigManager.1
                }, new Feature[0]);
            }
        } catch (Exception e) {
            TMSLogger.m78604e("AppInfoCacheConfigManager", "getConfig error", e);
        }
        return null;
    }
}
