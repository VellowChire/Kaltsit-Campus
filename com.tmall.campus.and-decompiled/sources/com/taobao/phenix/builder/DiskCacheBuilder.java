package com.taobao.phenix.builder;

import android.util.SparseIntArray;
import com.taobao.phenix.cache.disk.DiskCache;
import com.taobao.phenix.cache.disk.DiskCacheSupplier;
import com.taobao.phenix.cache.disk.NonOpDiskCacheSupplier;
import com.taobao.phenix.common.UnitedLog;
import com.taobao.tcommon.core.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public class DiskCacheBuilder {
    public DiskCacheSupplier mDiskCacheSupplier;
    public boolean mHaveBuilt;
    public final SparseIntArray mPrioritySizes;

    public DiskCacheBuilder() {
        SparseIntArray sparseIntArray = new SparseIntArray(4);
        this.mPrioritySizes = sparseIntArray;
        sparseIntArray.put(17, 83886080);
        sparseIntArray.put(34, 10485760);
        sparseIntArray.put(51, 31457280);
        sparseIntArray.put(68, 10485760);
        sparseIntArray.put(85, 20971520);
        sparseIntArray.put(102, 10485760);
    }

    public DiskCacheBuilder with(DiskCacheSupplier diskCacheSupplier) {
        Preconditions.checkState(!this.mHaveBuilt, "DiskCacheBuilder has been built, not allow with() now");
        this.mDiskCacheSupplier = diskCacheSupplier;
        return this;
    }

    public synchronized DiskCacheSupplier build() {
        if (this.mHaveBuilt) {
            return this.mDiskCacheSupplier;
        }
        if (this.mDiskCacheSupplier == null) {
            this.mDiskCacheSupplier = new NonOpDiskCacheSupplier();
            UnitedLog.m78579w("DiskCache", "use default non-operation DiskCacheSupplier, cause not implement a custom DiskCacheSupplier", new Object[0]);
        }
        this.mHaveBuilt = true;
        Preconditions.checkNotNull(this.mDiskCacheSupplier.get(17), "DiskCache for the priority(TOP_USED_1) cannot be null");
        for (DiskCache diskCache : this.mDiskCacheSupplier.getAll()) {
            diskCache.maxSize(this.mPrioritySizes.get(diskCache.getPriority(), 0));
        }
        return this.mDiskCacheSupplier;
    }
}
