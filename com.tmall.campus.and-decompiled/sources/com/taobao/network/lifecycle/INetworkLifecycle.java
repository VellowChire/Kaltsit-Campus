package com.taobao.network.lifecycle;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface INetworkLifecycle {
    void onEvent(String str, String str2, Map<String, Object> map);

    void onFinished(String str, Map<String, Object> map);

    void onRequest(String str, String str2, Map<String, Object> map);

    void onValidRequest(String str, String str2, Map<String, Object> map);
}
