package android.taobao.windvane.extra.storage;

import com.taobao.alivfssdk.cache.AVFSCache;
import com.taobao.alivfssdk.cache.AVFSCacheManager;
import com.taobao.alivfssdk.cache.IAVFSCache;

/* JADX INFO: loaded from: classes.dex */
public class WVStorageImpl implements IStorage {
    public IAVFSCache mAvfsCache;
    public String mNamespace;

    public WVStorageImpl(String str) {
        AVFSCache aVFSCacheCacheForModule;
        this.mNamespace = str;
        AVFSCacheManager aVFSCacheManager = AVFSCacheManager.getInstance();
        if (aVFSCacheManager == null || (aVFSCacheCacheForModule = aVFSCacheManager.cacheForModule(str)) == null) {
            return;
        }
        this.mAvfsCache = aVFSCacheCacheForModule.getSQLiteCache();
    }

    @Override // android.taobao.windvane.extra.storage.IStorage
    public boolean write(String str, String str2) {
        IAVFSCache iAVFSCache = this.mAvfsCache;
        if (iAVFSCache != null) {
            return iAVFSCache.setObjectForKey(str, str2);
        }
        return false;
    }

    @Override // android.taobao.windvane.extra.storage.IStorage
    public String read(String str) {
        IAVFSCache iAVFSCache = this.mAvfsCache;
        if (iAVFSCache != null) {
            return (String) iAVFSCache.objectForKey(str);
        }
        return null;
    }

    @Override // android.taobao.windvane.extra.storage.IStorage
    public boolean remove(String str) {
        IAVFSCache iAVFSCache = this.mAvfsCache;
        if (iAVFSCache != null) {
            return iAVFSCache.removeObjectForKey(str);
        }
        return false;
    }
}
