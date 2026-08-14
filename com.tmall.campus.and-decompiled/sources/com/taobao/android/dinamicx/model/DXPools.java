package com.taobao.android.dinamicx.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DXPools {

    public interface DXPool<T extends DXPoolItem> {
        @Nullable
        T acquire();

        @Nullable
        T acquire(Object obj);

        boolean release(@NonNull T t);
    }

    public interface DXPoolItem {
        Object getKey();
    }

    private DXPools() {
    }

    public static class DXSynchronizedPool<T extends DXPoolItem> extends DXSimplePool<T> {
        private final Object mLock;

        public DXSynchronizedPool(int i) {
            super(i);
            this.mLock = new Object();
        }

        @Override // com.taobao.android.dinamicx.model.DXPools.DXSimplePool, com.taobao.android.dinamicx.model.DXPools.DXPool
        public T acquire() {
            T t;
            synchronized (this.mLock) {
                t = (T) super.acquire();
            }
            return t;
        }

        @Override // com.taobao.android.dinamicx.model.DXPools.DXSimplePool, com.taobao.android.dinamicx.model.DXPools.DXPool
        public T acquire(Object obj) {
            T t;
            synchronized (this.mLock) {
                t = (T) super.acquire(obj);
            }
            return t;
        }

        @Override // com.taobao.android.dinamicx.model.DXPools.DXSimplePool, com.taobao.android.dinamicx.model.DXPools.DXPool
        public boolean release(@NonNull T t) {
            boolean zRelease;
            synchronized (this.mLock) {
                zRelease = super.release(t);
            }
            return zRelease;
        }
    }

    public static class DXSimplePool<T extends DXPoolItem> implements DXPool<T> {
        private int mMaxPoolSize;
        private final ArrayList<T> mPool;
        private int mPoolSize;

        public DXSimplePool(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.mMaxPoolSize = i;
            this.mPool = new ArrayList<>(i);
        }

        @Override // com.taobao.android.dinamicx.model.DXPools.DXPool
        public T acquire() {
            int i = this.mPoolSize;
            if (i <= 0) {
                return null;
            }
            T t = this.mPool.get(i - 1);
            this.mPool.remove(t);
            this.mPoolSize--;
            return t;
        }

        @Override // com.taobao.android.dinamicx.model.DXPools.DXPool
        public T acquire(Object obj) {
            if (this.mPoolSize <= 0) {
                return null;
            }
            for (T t : this.mPool) {
                if (t.getKey() == obj) {
                    this.mPool.remove(t);
                    this.mPoolSize--;
                    return t;
                }
            }
            return null;
        }

        @Override // com.taobao.android.dinamicx.model.DXPools.DXPool
        public boolean release(@NonNull T t) {
            if (isInPool(t) || this.mPoolSize >= this.mMaxPoolSize) {
                return false;
            }
            this.mPool.add(t);
            this.mPoolSize++;
            return true;
        }

        private boolean isInPool(@NonNull T t) {
            for (int i = 0; i < this.mPoolSize; i++) {
                if (this.mPool.get(i) == t) {
                    return true;
                }
            }
            return false;
        }
    }
}
