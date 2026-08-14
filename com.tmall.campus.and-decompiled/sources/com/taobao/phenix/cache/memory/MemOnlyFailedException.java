package com.taobao.phenix.cache.memory;

/* JADX INFO: loaded from: classes6.dex */
public class MemOnlyFailedException extends Exception {
    public MemOnlyFailedException() {
        super("no memory cache , MemCache cannot conduct final result at memOnly=true");
    }
}
