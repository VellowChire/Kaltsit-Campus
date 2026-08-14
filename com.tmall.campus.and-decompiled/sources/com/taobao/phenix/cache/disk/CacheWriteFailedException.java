package com.taobao.phenix.cache.disk;

/* JADX INFO: loaded from: classes6.dex */
public class CacheWriteFailedException extends Exception {
    public CacheWriteFailedException(DiskCache diskCache, String str) {
        super("disk cache=" + diskCache + " write failed, url=" + str);
    }
}
