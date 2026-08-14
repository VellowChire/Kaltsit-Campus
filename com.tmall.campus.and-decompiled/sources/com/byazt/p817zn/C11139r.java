package com.byazt.p817zn;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zn.r */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 474})
public class C11139r<K, V> extends HashMap<K, V> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public C11139r<String, Object> m54614vf(K k, V v) {
        put(k, v);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public C11139r<String, Object> m54615vf(Map<? extends K, ? extends V> map) {
        putAll(map);
        return this;
    }
}
