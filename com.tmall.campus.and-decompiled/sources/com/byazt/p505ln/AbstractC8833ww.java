package com.byazt.p505ln;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.ln.ww */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 30})
public abstract class AbstractC8833ww {

    /* JADX INFO: renamed from: vf */
    public final ConcurrentHashMap<Integer, ConcurrentHashMap<Integer, Runnable>> f39203vf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo41177vf(int i);

    /* JADX INFO: renamed from: vf */
    public void m41176vf(int i, int i2, Runnable runnable) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        ConcurrentHashMap<Integer, Runnable> concurrentHashMap = this.f39203vf.get(Integer.valueOf(i));
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.f39203vf.put(Integer.valueOf(i), concurrentHashMap);
        }
        concurrentHashMap.put(Integer.valueOf(i2), runnable);
    }

    /* JADX INFO: renamed from: vf */
    public void m41175vf(int i, int i2) {
        ConcurrentHashMap<Integer, Runnable> concurrentHashMap;
        if (i <= 0 || i2 <= 0 || (concurrentHashMap = this.f39203vf.get(Integer.valueOf(i))) == null) {
            return;
        }
        concurrentHashMap.remove(Integer.valueOf(i2));
    }

    /* JADX INFO: renamed from: a */
    public void m41173a(int i) {
        this.f39203vf.remove(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: t */
    public void m41174t(int i) {
        Runnable value;
        ConcurrentHashMap<Integer, Runnable> concurrentHashMapRemove = this.f39203vf.remove(Integer.valueOf(i));
        if (concurrentHashMapRemove != null) {
            for (Map.Entry<Integer, Runnable> entry : concurrentHashMapRemove.entrySet()) {
                if (entry != null && (value = entry.getValue()) != null) {
                    value.run();
                }
            }
        }
    }
}
