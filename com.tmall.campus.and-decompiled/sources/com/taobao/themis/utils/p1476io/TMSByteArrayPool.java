package com.taobao.themis.utils.p1476io;

import androidx.collection.LruCache;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class TMSByteArrayPool {
    public final int mSizeLimit;
    public final BytePool mBuffersFastCache = new BytePool(12);
    public final Object mSizeLock = new Object();
    public final AtomicBoolean mIsTriming = new AtomicBoolean(false);
    public int mCurrentSize = 0;

    public static /* synthetic */ int access$320(TMSByteArrayPool tMSByteArrayPool, int i) {
        int i2 = tMSByteArrayPool.mCurrentSize - i;
        tMSByteArrayPool.mCurrentSize = i2;
        return i2;
    }

    public TMSByteArrayPool(int i) {
        this.mSizeLimit = i;
    }

    public byte[] getBuf(int i) {
        byte[] bArrPoll;
        LinkedList<byte[]> linkedList = this.mBuffersFastCache.get(Integer.valueOf(i));
        if (linkedList != null && (bArrPoll = linkedList.poll()) != null) {
            synchronized (this.mSizeLock) {
                this.mCurrentSize -= bArrPoll.length;
            }
            return bArrPoll;
        }
        return new byte[i];
    }

    public class BytePool extends LruCache<Integer, LinkedList<byte[]>> {
        public BytePool(int i) {
            super(i);
        }

        @Override // androidx.collection.LruCache
        public void entryRemoved(boolean z, Integer num, LinkedList<byte[]> linkedList, LinkedList<byte[]> linkedList2) {
            synchronized (TMSByteArrayPool.this.mSizeLock) {
                if (z || linkedList2 != null) {
                    TMSByteArrayPool.access$320(TMSByteArrayPool.this, num.intValue() * linkedList.size());
                }
            }
        }
    }

    public class ConcurrentLinkedList<T> extends LinkedList<T> {
        private ConcurrentLinkedList() {
        }

        @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
        public T poll() {
            T t;
            synchronized (this) {
                t = (T) super.poll();
            }
            return t;
        }

        @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
        public boolean offer(T t) {
            boolean zOffer;
            synchronized (this) {
                zOffer = super.offer(t);
            }
            return zOffer;
        }
    }
}
