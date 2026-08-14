package com.taobao.phenix.cache.disk;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public interface DiskCacheSupplier {
    DiskCache get(int i);

    Collection<DiskCache> getAll();
}
