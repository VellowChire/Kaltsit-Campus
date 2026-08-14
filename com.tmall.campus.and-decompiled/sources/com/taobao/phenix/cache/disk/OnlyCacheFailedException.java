package com.taobao.phenix.cache.disk;

/* JADX INFO: loaded from: classes6.dex */
public class OnlyCacheFailedException extends Exception {
    public OnlyCacheFailedException(String str) {
        super("No disk cache , " + str + " cannot conduct final result at OnlyCache()");
    }
}
