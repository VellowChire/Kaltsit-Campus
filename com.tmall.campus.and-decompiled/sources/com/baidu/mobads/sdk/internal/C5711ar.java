package com.baidu.mobads.sdk.internal;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ar */
/* JADX INFO: loaded from: classes2.dex */
class C5711ar implements Comparator<Map.Entry<String, Long>> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5710aq f21105a;

    public C5711ar(C5710aq c5710aq) {
        this.f21105a = c5710aq;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Map.Entry<String, Long> entry, Map.Entry<String, Long> entry2) {
        return entry2.getValue().compareTo(entry.getValue());
    }
}
