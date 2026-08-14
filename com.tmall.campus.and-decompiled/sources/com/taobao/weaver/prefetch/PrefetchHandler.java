package com.taobao.weaver.prefetch;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface PrefetchHandler {
    WMLPrefetchDecision isSupported(String str, Map<String, Object> map);
}
