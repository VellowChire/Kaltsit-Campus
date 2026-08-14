package com.byazt.p772xn;

import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.xn.cp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10779cp {
    void clearAllCache();

    void clearCache(double d);

    void clearDiskCache(double d);

    void clearMemoryCache(double d);

    InterfaceC10787h from(String str);

    InputStream getCacheStream(String str, String str2);

    InputStream getDiskCacheStream(String str, String str2, String str3);

    boolean hasDiskCache(String str, String str2, String str3);
}
