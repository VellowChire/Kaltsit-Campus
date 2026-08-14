package com.meishu.sdk.core.p1175ad;

import com.meishu.sdk.core.utils.AdErrorInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface IAdEventListener<T> {
    void onAdError(AdErrorInfo adErrorInfo);

    void onAdReady(T t);
}
