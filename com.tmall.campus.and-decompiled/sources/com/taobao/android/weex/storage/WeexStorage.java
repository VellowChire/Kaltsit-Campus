package com.taobao.android.weex.storage;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheConfig;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexStorage implements IWeexStorage {
    private static final long CACHE_LIMIT_SIZE = 10485760;
    private static final String CACHE_MODULE_NAME = "WeexStorage_";
    private static final String LOG_TAG = "WeexStorage";

    @Nullable
    private volatile IAVFSCache mAVFSCache;
    private final String mType;

    public WeexStorage(String str) {
        this.mType = str;
    }

    private synchronized boolean ensureCache() {
        try {
            if (this.mAVFSCache == null) {
                AVFSCache aVFSCacheCacheForModule = AVFSCacheManager.getInstance().cacheForModule(CACHE_MODULE_NAME + this.mType, false);
                if (aVFSCacheCacheForModule != null) {
                    AVFSCacheConfig aVFSCacheConfig = new AVFSCacheConfig();
                    aVFSCacheConfig.limitSize = Long.valueOf(CACHE_LIMIT_SIZE);
                    aVFSCacheCacheForModule.moduleConfig(aVFSCacheConfig);
                    this.mAVFSCache = aVFSCacheCacheForModule.getFileCache();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mAVFSCache != null;
    }

    @Override // com.taobao.android.weex.storage.IWeexStorage
    public boolean isFileExist(@NonNull String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (this.mAVFSCache == null) {
                ensureCache();
            }
            return this.mAVFSCache.containObjectForKey(str);
        } catch (Throwable th) {
            MUSLog.m78527e(LOG_TAG, th);
            return false;
        }
    }

    @Override // com.taobao.android.weex.storage.IWeexStorage
    public void removeCache(String str) {
        try {
            if (this.mAVFSCache == null) {
                ensureCache();
            }
            this.mAVFSCache.removeObjectForKey(str);
        } catch (Throwable th) {
            MUSLog.m78527e(LOG_TAG, th);
        }
    }

    @Override // com.taobao.android.weex.storage.IWeexStorage
    @Nullable
    public byte[] loadBytes(@NonNull String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (this.mAVFSCache == null) {
                ensureCache();
            }
            return (byte[]) this.mAVFSCache.objectForKey(str);
        } catch (Throwable th) {
            MUSLog.m78527e(LOG_TAG, th);
            return null;
        }
    }

    @Override // com.taobao.android.weex.storage.IWeexStorage
    public boolean saveBytes(String str, byte[] bArr) {
        try {
            if (TextUtils.isEmpty(str) || bArr == null) {
                return false;
            }
            if (this.mAVFSCache == null) {
                ensureCache();
            }
            return this.mAVFSCache.setObjectForKey(str, bArr);
        } catch (Throwable th) {
            MUSLog.m78527e(LOG_TAG, th);
            return false;
        }
    }

    @Override // com.taobao.android.weex.storage.IWeexStorage
    public void removeAllCache() {
        try {
            if (this.mAVFSCache == null) {
                ensureCache();
            }
            this.mAVFSCache.removeAllObject();
        } catch (Throwable th) {
            MUSLog.m78527e(LOG_TAG, th);
        }
    }

    @Override // com.taobao.android.weex.storage.IWeexStorage
    public boolean saveString(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str) || str2 == null) {
                return false;
            }
            if (this.mAVFSCache == null) {
                ensureCache();
            }
            return this.mAVFSCache.setObjectForKey(str, str2);
        } catch (Throwable th) {
            MUSLog.m78527e(LOG_TAG, th);
            return false;
        }
    }

    @Override // com.taobao.android.weex.storage.IWeexStorage
    public String loadString(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (this.mAVFSCache == null) {
                ensureCache();
            }
            return (String) this.mAVFSCache.objectForKey(str);
        } catch (Throwable th) {
            MUSLog.m78527e(LOG_TAG, th);
            return null;
        }
    }

    @Override // com.taobao.android.weex.storage.IWeexStorage
    public boolean save(String str, Object obj) {
        try {
            if (TextUtils.isEmpty(str) || obj == null) {
                return false;
            }
            if (this.mAVFSCache == null) {
                ensureCache();
            }
            return this.mAVFSCache.setObjectForKey(str, obj);
        } catch (Throwable th) {
            MUSLog.m78527e(LOG_TAG, th);
            return false;
        }
    }

    @Override // com.taobao.android.weex.storage.IWeexStorage
    public Object load(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (this.mAVFSCache == null) {
                ensureCache();
            }
            return this.mAVFSCache.objectForKey(str);
        } catch (Throwable th) {
            MUSLog.m78527e(LOG_TAG, th);
            return null;
        }
    }
}
