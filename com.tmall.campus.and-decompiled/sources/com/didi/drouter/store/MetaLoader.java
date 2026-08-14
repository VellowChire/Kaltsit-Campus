package com.didi.drouter.store;

import androidx.annotation.RestrictTo;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class MetaLoader {
    public abstract void load(Map<?, ?> data);

    public void put(String uri, RouterMeta meta, Map<String, Map<String, RouterMeta>> data) {
        Map<String, RouterMeta> concurrentHashMap = data.get("RegexRouter");
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            data.put("RegexRouter", concurrentHashMap);
        }
        concurrentHashMap.put(uri, meta);
    }

    public void put(Class<?> clz, RouterMeta meta, Map<Class<?>, Set<RouterMeta>> data) {
        Set<RouterMeta> setNewSetFromMap = data.get(clz);
        if (setNewSetFromMap == null) {
            setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
            data.put(clz, setNewSetFromMap);
        }
        setNewSetFromMap.add(meta);
    }
}
