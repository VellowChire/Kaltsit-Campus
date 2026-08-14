package com.taobao.phenix.builder;

/* JADX INFO: loaded from: classes6.dex */
public interface ChainBuilders {
    DiskCacheBuilder diskCacheBuilder();

    DiskCacheKVBuilder diskCacheKVBuilder();

    FileLoaderBuilder fileLoaderBuilder();

    HttpLoaderBuilder httpLoaderBuilder();

    boolean isGenericTypeCheckEnabled();

    MemCacheBuilder memCacheBuilder();

    SchedulerBuilder schedulerBuilder();
}
