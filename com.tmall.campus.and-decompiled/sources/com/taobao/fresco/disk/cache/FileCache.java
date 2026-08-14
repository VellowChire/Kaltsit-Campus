package com.taobao.fresco.disk.cache;

import com.taobao.fresco.disk.common.BinaryResource;
import com.taobao.fresco.disk.common.WriterCallback;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface FileCache {
    void clearAll();

    BinaryResource getResource(CacheKey cacheKey);

    BinaryResource insert(CacheKey cacheKey, WriterCallback writerCallback) throws IOException;

    boolean isEnabled();

    void remove(CacheKey cacheKey);
}
