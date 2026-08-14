package com.taobao.analysis.p1452v3;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public interface FalcoMetrics {
    void onCommit(String str, String str2, Map<String, Double> map, Map<String, String> map2);

    void onRegister(String str, String str2, Set<String> set, Set<String> set2);
}
