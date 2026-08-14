package com.taobao.phenix.compat;

import android.annotation.SuppressLint;
import com.taobao.phenix.cache.disk.DiskCache;
import com.taobao.phenix.cache.disk.DiskCacheSupplier;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleDiskCacheSupplier implements DiskCacheSupplier {
    public final int[] SUPPORT_PRIORITIES = {17};

    @SuppressLint({"UseSparseArrays"})
    public Map<Integer, DiskCache> mPriorityMap = new HashMap();

    @Override // com.taobao.phenix.cache.disk.DiskCacheSupplier
    public synchronized DiskCache get(int i) {
        for (int i2 : this.SUPPORT_PRIORITIES) {
            if (i2 == i) {
                return ensureDiskCache(i);
            }
        }
        return null;
    }

    private synchronized DiskCache ensureDiskCache(int i) {
        DiskCache simpleDiskCache;
        simpleDiskCache = this.mPriorityMap.get(Integer.valueOf(i));
        if (simpleDiskCache == null) {
            simpleDiskCache = new SimpleDiskCache(i);
            this.mPriorityMap.put(Integer.valueOf(i), simpleDiskCache);
        }
        return simpleDiskCache;
    }

    @Override // com.taobao.phenix.cache.disk.DiskCacheSupplier
    public synchronized Collection<DiskCache> getAll() {
        try {
            for (int i : this.SUPPORT_PRIORITIES) {
                ensureDiskCache(i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mPriorityMap.values();
    }
}
