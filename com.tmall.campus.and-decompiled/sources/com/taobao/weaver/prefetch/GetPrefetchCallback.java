package com.taobao.weaver.prefetch;

/* JADX INFO: loaded from: classes7.dex */
public interface GetPrefetchCallback {
    void onComplete(PrefetchDataResponse prefetchDataResponse);

    void onError(PrefetchDataResponse prefetchDataResponse);
}
