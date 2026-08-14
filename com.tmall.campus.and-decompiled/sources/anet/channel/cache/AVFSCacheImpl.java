package anet.channel.cache;

import android.text.TextUtils;
import anet.channel.util.ALog;
import anet.channel.util.StringUtils;
import anetwork.channel.cache.Cache;
import anetwork.channel.cache.CacheConfig;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheConfig;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;

/* JADX INFO: loaded from: classes.dex */
public class AVFSCacheImpl implements Cache {
    public static boolean isAvfsCacheExist = true;
    public static Object nullAllObjectRemoveCallback;
    public static Object nullObjectRemoveCallback;
    public static Object nullObjectSetCallback;
    public IAVFSCache avfsCacheOperator;
    public final CacheConfig cacheConfig;
    public final String moduleName;

    static {
        try {
            Class.forName("com.taobao.alivfssdk.cache.AVFSCacheManager");
            nullObjectSetCallback = new IAVFSCache.OnObjectSetCallback() { // from class: anet.channel.cache.AVFSCacheImpl.1
            };
            nullObjectRemoveCallback = new IAVFSCache.OnObjectRemoveCallback() { // from class: anet.channel.cache.AVFSCacheImpl.2
            };
            nullAllObjectRemoveCallback = new IAVFSCache.OnAllObjectRemoveCallback() { // from class: anet.channel.cache.AVFSCacheImpl.3
            };
        } catch (ClassNotFoundException unused) {
            isAvfsCacheExist = false;
            ALog.m359w("anet.AVFSCacheImpl", "no alivfs sdk!", null, new Object[0]);
        }
    }

    public AVFSCacheImpl() {
        this(null);
    }

    public AVFSCacheImpl(CacheConfig cacheConfig) {
        cacheConfig = cacheConfig == null ? CacheConfig.create("", 5242880L) : cacheConfig;
        this.cacheConfig = cacheConfig;
        this.moduleName = TextUtils.isEmpty(cacheConfig.getBizName()) ? "networksdk.httpcache" : StringUtils.concatString("networksdk.httpcache", ".", cacheConfig.getBizName());
    }

    public void initialize() {
        AVFSCache aVFSCacheCacheForModule;
        if (isAvfsCacheExist && (aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(this.moduleName)) != null) {
            long cacheSize = (this.cacheConfig.getCacheSize() <= 0 || this.cacheConfig.getCacheSize() >= 104857600) ? 5242880L : this.cacheConfig.getCacheSize();
            AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
            aVFSCacheConfig.limitSize = Long.valueOf(cacheSize);
            aVFSCacheConfig.fileMemMaxSize = 1048576L;
            aVFSCacheCacheForModule.moduleConfig(aVFSCacheConfig);
            this.avfsCacheOperator = aVFSCacheCacheForModule.getFileCache();
        }
    }

    @Override // anetwork.channel.cache.Cache
    public Cache.Entry get(String str) {
        if (!isAvfsCacheExist) {
            return null;
        }
        try {
            IAVFSCache fileCache = getFileCache();
            if (fileCache != null) {
                return (Cache.Entry) fileCache.objectForKey(StringUtils.md5ToHex(str));
            }
        } catch (Exception e) {
            ALog.m355e("anet.AVFSCacheImpl", "get cache failed", null, e, new Object[0]);
        }
        return null;
    }

    @Override // anetwork.channel.cache.Cache
    public void put(String str, Cache.Entry entry) {
        if (isAvfsCacheExist) {
            try {
                IAVFSCache fileCache = getFileCache();
                if (fileCache != null) {
                    fileCache.setObjectForKey(StringUtils.md5ToHex(str), entry, (IAVFSCache.OnObjectSetCallback) nullObjectSetCallback);
                }
            } catch (Exception e) {
                ALog.m355e("anet.AVFSCacheImpl", "put cache failed", null, e, new Object[0]);
            }
        }
    }

    @Override // anetwork.channel.cache.Cache
    public void remove(String str) {
        if (isAvfsCacheExist) {
            try {
                IAVFSCache fileCache = getFileCache();
                if (fileCache != null) {
                    fileCache.removeObjectForKey(StringUtils.md5ToHex(str), (IAVFSCache.OnObjectRemoveCallback) nullObjectRemoveCallback);
                }
            } catch (Exception e) {
                ALog.m355e("anet.AVFSCacheImpl", "remove cache failed", null, e, new Object[0]);
            }
        }
    }

    @Override // anetwork.channel.cache.Cache
    public void clear() {
        if (isAvfsCacheExist) {
            try {
                IAVFSCache fileCache = getFileCache();
                if (fileCache != null) {
                    fileCache.removeAllObject((IAVFSCache.OnAllObjectRemoveCallback) nullAllObjectRemoveCallback);
                }
            } catch (Exception e) {
                ALog.m355e("anet.AVFSCacheImpl", "clear cache failed", null, e, new Object[0]);
            }
        }
    }

    public final IAVFSCache getFileCache() {
        return this.avfsCacheOperator;
    }
}
