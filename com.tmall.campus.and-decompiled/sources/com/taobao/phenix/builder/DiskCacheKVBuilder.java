package com.taobao.phenix.builder;

import com.taobao.phenix.cache.disk.DiskCacheKeyValueStore;

/* JADX INFO: loaded from: classes6.dex */
public class DiskCacheKVBuilder {
    public boolean mHaveBuilt;

    public DiskCacheKeyValueStore build() {
        if (this.mHaveBuilt) {
            return null;
        }
        this.mHaveBuilt = true;
        return null;
    }
}
