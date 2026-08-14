package com.byazt.p772xn;

import java.util.Map;

/* JADX INFO: renamed from: com.byazt.xn.qa */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC10800qa<T> {
    String getCacheKey();

    int getFileSize();

    Map<String, String> getHeaders();

    int getHeight();

    InterfaceC10810y getHttpTime();

    T getOriginResult();

    T getResult();

    String getUrl();

    int getWidth();

    boolean isGif();

    boolean isLocal();

    void setResult(T t);
}
