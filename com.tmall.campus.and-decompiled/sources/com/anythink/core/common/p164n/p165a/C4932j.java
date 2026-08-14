package com.anythink.core.common.p164n.p165a;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.n.a.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4932j<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: a */
    private int f15444a;

    public C4932j() {
        this((byte) 0);
    }

    private C4932j(byte b) {
        super(256, 1.0f, true);
        this.f15444a = 256;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry<K, V> entry) {
        return size() > this.f15444a;
    }
}
