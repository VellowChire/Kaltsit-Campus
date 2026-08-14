package com.taobao.android;

import android.app.ActivityManager;
import android.content.Context;
import com.anythink.china.p097a.C4422c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliMonitorBalancedPool implements AliMonitorIPool {
    private static AliMonitorBalancedPool instance = new AliMonitorBalancedPool();
    private Map<Class<? extends AliMonitorReusable>, AliMonitorReuseItemPool<? extends AliMonitorReusable>> reuseItemPools = new HashMap();

    public static AliMonitorBalancedPool getInstance() {
        return instance;
    }

    private AliMonitorBalancedPool() {
    }

    @Override // com.taobao.android.AliMonitorIPool
    public <T extends AliMonitorReusable> T poll(Class<T> cls, Object... objArr) throws IllegalAccessException, InstantiationException {
        T tNewInstance = (T) getPool(cls).poll();
        if (tNewInstance == null) {
            try {
                tNewInstance = cls.newInstance();
            } catch (Exception unused) {
            }
        }
        if (tNewInstance != null) {
            tNewInstance.fill(objArr);
        }
        return tNewInstance;
    }

    @Override // com.taobao.android.AliMonitorIPool
    public <T extends AliMonitorReusable> void offer(T item) {
        if (item != null) {
            getPool(item.getClass()).offer(item);
        }
    }

    private synchronized <T extends AliMonitorReusable> AliMonitorReuseItemPool<T> getPool(Class<T> type) {
        AliMonitorReuseItemPool<T> aliMonitorReuseItemPool;
        aliMonitorReuseItemPool = (AliMonitorReuseItemPool) this.reuseItemPools.get(type);
        if (aliMonitorReuseItemPool == null) {
            aliMonitorReuseItemPool = new AliMonitorReuseItemPool<>();
            this.reuseItemPools.put(type, aliMonitorReuseItemPool);
        }
        return aliMonitorReuseItemPool;
    }

    public static long getMaxMemAllocatedSize(Context context) {
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        return Math.min(jMaxMemory, activityManager != null ? (long) (activityManager.getMemoryClass() * 1048576) : 0L) < C4422c.f10182A ? 131072L : 262144L;
    }
}
