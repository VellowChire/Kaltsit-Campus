package com.taobao.android.dinamicx.model;

import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes6.dex */
public class DXReadWriteLongSparseArray<E> extends DXLongSparseArray<E> {
    private final ReentrantReadWriteLock.ReadLock readLock;
    private final ReentrantReadWriteLock reentrantReadWriteLock;
    private final ReentrantReadWriteLock.WriteLock writeLock;

    public DXReadWriteLongSparseArray() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.reentrantReadWriteLock = reentrantReadWriteLock;
        this.readLock = reentrantReadWriteLock.readLock();
        this.writeLock = reentrantReadWriteLock.writeLock();
    }

    public DXReadWriteLongSparseArray(int i) {
        super(i);
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.reentrantReadWriteLock = reentrantReadWriteLock;
        this.readLock = reentrantReadWriteLock.readLock();
        this.writeLock = reentrantReadWriteLock.writeLock();
    }

    public DXReadWriteLongSparseArray(DXLongSparseArray<E> dXLongSparseArray) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.reentrantReadWriteLock = reentrantReadWriteLock;
        this.readLock = reentrantReadWriteLock.readLock();
        this.writeLock = reentrantReadWriteLock.writeLock();
        putAll((DXLongSparseArray) dXLongSparseArray);
    }

    @Override // com.taobao.android.dinamicx.model.DXLongSparseArray
    public void putAll(DXLongSparseArray<E> dXLongSparseArray) {
        try {
            try {
                this.writeLock.lock();
                super.putAll((DXLongSparseArray) dXLongSparseArray);
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
            }
        } finally {
            this.writeLock.unlock();
        }
    }

    @Override // androidx.collection.LongSparseArray
    public void put(long j, E e) {
        try {
            try {
                this.writeLock.lock();
                super.put(j, e);
            } catch (Exception e2) {
                DXExceptionUtil.printStack(e2);
            }
        } finally {
            this.writeLock.unlock();
        }
    }

    @Override // androidx.collection.LongSparseArray
    public E get(long j, E e) {
        try {
            try {
                this.readLock.lock();
                return (E) super.get(j, e);
            } catch (Exception e2) {
                DXExceptionUtil.printStack(e2);
                this.readLock.unlock();
                return null;
            }
        } finally {
            this.readLock.unlock();
        }
    }

    @Override // androidx.collection.LongSparseArray
    public E get(long j) {
        try {
            try {
                this.readLock.lock();
                return (E) super.get(j);
            } catch (Exception e) {
                DXExceptionUtil.printStack(e);
                this.readLock.unlock();
                return null;
            }
        } finally {
            this.readLock.unlock();
        }
    }
}
