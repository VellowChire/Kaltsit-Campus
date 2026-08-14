package com.taobao.phenix.compat;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.taobao.fresco.disk.cache.DiskStorageCache;
import com.taobao.fresco.disk.cache.FileCache;
import com.taobao.fresco.disk.common.BinaryResource;
import com.taobao.fresco.disk.common.WriterCallback;
import com.taobao.fresco.disk.storage.DefaultDiskStorage;
import com.taobao.phenix.cache.disk.DiskCache;
import com.taobao.phenix.entity.ResponseData;
import com.taobao.tcommon.log.FLog;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleDiskCache implements DiskCache {
    public final String mCacheSubDir;
    public FileCache mFileCache;
    public int mLimitSize;
    public final int mPriority;

    @Override // com.taobao.phenix.cache.disk.DiskCache
    public int[] getCatalogs(String str) {
        return null;
    }

    @Override // com.taobao.phenix.cache.disk.DiskCache
    public boolean isSupportCatalogs() {
        return false;
    }

    public SimpleDiskCache(int i) {
        this(i, "images");
    }

    public SimpleDiskCache(int i, String str) {
        this.mPriority = i;
        this.mCacheSubDir = str;
    }

    @Override // com.taobao.phenix.cache.disk.DiskCache
    public int getPriority() {
        return this.mPriority;
    }

    @Override // com.taobao.phenix.cache.disk.DiskCache
    public void clear() {
        this.mFileCache.clearAll();
    }

    @Override // com.taobao.phenix.cache.disk.DiskCache
    public void maxSize(int i) {
        this.mLimitSize = i;
    }

    @Override // com.taobao.phenix.cache.disk.DiskCache
    public boolean open(Context context) {
        if (this.mFileCache == null) {
            this.mFileCache = new DiskStorageCache(DefaultDiskStorage.instance(getCacheRootDir(context), 1), new DiskStorageCache.Params(0L, r1 / 2, this.mLimitSize), NoOpCacheEventListener.instance());
        }
        return this.mFileCache.isEnabled();
    }

    public final File getCacheRootDir(Context context) {
        File externalCacheDir;
        if (context == null || context.getApplicationContext() == null || !"mounted".equals(Environment.getExternalStorageState()) || (externalCacheDir = context.getApplicationContext().getExternalCacheDir()) == null) {
            return null;
        }
        return new File(externalCacheDir, this.mCacheSubDir);
    }

    public final boolean isNotAvailable(String str) {
        FileCache fileCache;
        return TextUtils.isEmpty(str) || (fileCache = this.mFileCache) == null || !fileCache.isEnabled();
    }

    @Override // com.taobao.phenix.cache.disk.DiskCache
    public boolean remove(String str, int i) {
        if (isNotAvailable(str)) {
            return false;
        }
        this.mFileCache.remove(new SimpleCacheKey(str, i));
        return true;
    }

    @Override // com.taobao.phenix.cache.disk.DiskCache
    public ResponseData get(String str, int i) {
        BinaryResource resource;
        if (isNotAvailable(str) || (resource = this.mFileCache.getResource(new SimpleCacheKey(str, i))) == null) {
            return null;
        }
        try {
            return new ResponseData(resource.openStream(), (int) resource.size());
        } catch (Exception e) {
            FLog.m78599e("NonCatalogDiskCache", "read bytes from cache file error:%s", e.getMessage());
            return null;
        }
    }

    @Override // com.taobao.phenix.cache.disk.DiskCache
    public boolean put(String str, int i, final byte[] bArr, final int i2, final int i3) {
        if (isNotAvailable(str)) {
            return false;
        }
        try {
            return this.mFileCache.insert(new SimpleCacheKey(str, i), new WriterCallback() { // from class: com.taobao.phenix.compat.SimpleDiskCache.2
                @Override // com.taobao.fresco.disk.common.WriterCallback
                public void write(OutputStream outputStream) throws IOException {
                    outputStream.write(bArr, i2, i3);
                }
            }) != null;
        } catch (IOException unused) {
            return false;
        }
    }
}
