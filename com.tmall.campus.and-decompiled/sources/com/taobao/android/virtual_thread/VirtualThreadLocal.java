package com.taobao.android.virtual_thread;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class VirtualThreadLocal<T> {
    private static final WeakHashMap<Thread, HashMap<VirtualThreadLocal<?>, Object>> globalMap = new WeakHashMap<>();

    public T initialValue() {
        return null;
    }

    @Nullable
    public T get() {
        HashMap<VirtualThreadLocal<?>, Object> map;
        T t;
        Thread threadCurrentVirtualThread = VThread.currentVirtualThread();
        WeakHashMap<Thread, HashMap<VirtualThreadLocal<?>, Object>> weakHashMap = globalMap;
        synchronized (weakHashMap) {
            map = weakHashMap.get(threadCurrentVirtualThread);
        }
        return (map == null || (t = (T) map.get(this)) == null) ? setInitialValue() : t;
    }

    private T setInitialValue() {
        T tInitialValue = initialValue();
        set(tInitialValue);
        return tInitialValue;
    }

    public void set(@Nullable T t) {
        HashMap<VirtualThreadLocal<?>, Object> map;
        Thread threadCurrentVirtualThread = VThread.currentVirtualThread();
        WeakHashMap<Thread, HashMap<VirtualThreadLocal<?>, Object>> weakHashMap = globalMap;
        synchronized (weakHashMap) {
            try {
                map = weakHashMap.get(threadCurrentVirtualThread);
                if (map == null) {
                    map = new HashMap<>();
                    weakHashMap.put(threadCurrentVirtualThread, map);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        map.put(this, t);
    }

    public void remove() {
        HashMap<VirtualThreadLocal<?>, Object> map;
        Thread threadCurrentVirtualThread = VThread.currentVirtualThread();
        WeakHashMap<Thread, HashMap<VirtualThreadLocal<?>, Object>> weakHashMap = globalMap;
        synchronized (weakHashMap) {
            map = weakHashMap.get(threadCurrentVirtualThread);
        }
        if (map != null) {
            map.remove(this);
        }
    }
}
