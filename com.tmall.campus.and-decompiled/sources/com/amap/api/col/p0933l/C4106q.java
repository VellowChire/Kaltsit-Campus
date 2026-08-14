package com.amap.api.col.p0933l;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.amap.api.col.3l.q */
/* JADX INFO: compiled from: AmapDelegateListenerManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4106q {

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap<Integer, a> f7911a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.amap.api.col.3l.q$a */
    /* JADX INFO: compiled from: AmapDelegateListenerManager.java */
    public class a<T> {

        /* JADX INFO: renamed from: a */
        public List<T> f7912a = Collections.synchronizedList(new ArrayList());

        /* JADX INFO: renamed from: b */
        public T f7913b = null;

        public a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m5563a(Integer num, T t) {
        ConcurrentHashMap<Integer, a> concurrentHashMap;
        if (t == null || (concurrentHashMap = this.f7911a) == null) {
            return;
        }
        try {
            a aVar = concurrentHashMap.get(num);
            if (aVar == null) {
                aVar = new a();
                this.f7911a.putIfAbsent(num, aVar);
            }
            List<T> list = aVar.f7912a;
            if (list == null || list.contains(t)) {
                return;
            }
            aVar.f7912a.add(t);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final <T> void m5564b(Integer num, T t) {
        ConcurrentHashMap<Integer, a> concurrentHashMap;
        a aVar;
        List<T> list;
        if (t == null || (concurrentHashMap = this.f7911a) == null) {
            return;
        }
        try {
            if (!concurrentHashMap.containsKey(num) || (aVar = this.f7911a.get(num)) == null || (list = aVar.f7912a) == null || !list.contains(t)) {
                return;
            }
            aVar.f7912a.remove(t);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m5562a(Integer num) {
        a aVar;
        List<T> list;
        try {
            if (!this.f7911a.containsKey(num) || (aVar = this.f7911a.get(num)) == null || (list = aVar.f7912a) == null) {
                return;
            }
            list.clear();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> List<T> m5559a(int i) {
        try {
            a aVar = this.f7911a.get(Integer.valueOf(i));
            if (aVar != null) {
                return aVar.f7912a;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m5561a(int i, T t) {
        ConcurrentHashMap<Integer, a> concurrentHashMap = this.f7911a;
        if (concurrentHashMap == null) {
            return;
        }
        try {
            a aVar = concurrentHashMap.get(Integer.valueOf(i));
            if (aVar == null) {
                aVar = new a();
                this.f7911a.putIfAbsent(Integer.valueOf(i), aVar);
            }
            if (aVar.f7913b == t) {
                return;
            }
            m5564b(Integer.valueOf(i), aVar.f7913b);
            aVar.f7913b = t;
            m5563a(Integer.valueOf(i), t);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> void m5560a() {
        ConcurrentHashMap<Integer, a> concurrentHashMap = this.f7911a;
        if (concurrentHashMap == null) {
            return;
        }
        try {
            Iterator<Map.Entry<Integer, a>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                a value = it.next().getValue();
                value.f7912a.clear();
                value.f7913b = null;
            }
            this.f7911a.clear();
        } catch (Throwable unused) {
        }
    }
}
