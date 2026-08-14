package com.alibaba.appmonitor.pool;

import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BalancedPool {
    public static BalancedPool instance = new BalancedPool();
    public Map<Class<? extends Reusable>, ReuseItemPool<? extends Reusable>> reuseItemPools = new HashMap();

    public static BalancedPool getInstance() {
        return instance;
    }

    public <T extends Reusable> T poll(Class<T> cls, Object... objArr) throws IllegalAccessException, InstantiationException {
        T tNewInstance = (T) getPool(cls).poll();
        if (tNewInstance == null) {
            try {
                tNewInstance = cls.newInstance();
            } catch (Exception e) {
                ExceptionEventBuilder.log(ExceptionEventBuilder.ExceptionType.AP, e);
            }
        }
        if (tNewInstance != null) {
            tNewInstance.fill(objArr);
        }
        return tNewInstance;
    }

    public <T extends Reusable> void offer(T t) {
        if (t != null) {
            getPool(t.getClass()).offer(t);
        }
    }

    public final synchronized <T extends Reusable> ReuseItemPool<T> getPool(Class<T> cls) {
        ReuseItemPool<T> reuseItemPool;
        reuseItemPool = (ReuseItemPool) this.reuseItemPools.get(cls);
        if (reuseItemPool == null) {
            reuseItemPool = new ReuseItemPool<>();
            this.reuseItemPools.put(cls, reuseItemPool);
        }
        return reuseItemPool;
    }
}
