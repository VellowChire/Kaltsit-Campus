package com.taobao.phenix.bytes;

import com.taobao.phenix.common.UnitedLog;
import com.taobao.tcommon.core.BytesPool;
import com.taobao.tcommon.log.FLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class LinkedBytesPool implements BytesPool {
    public static final Comparator<byte[]> BUF_COMPARATOR = new Comparator<byte[]>() { // from class: com.taobao.phenix.bytes.LinkedBytesPool.1
        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    };
    public List<byte[]> mBuffersByLastUse = new LinkedList();
    public List<byte[]> mBuffersBySize = new ArrayList(64);
    public int mCurrentSize = 0;
    public int mEvicts;
    public int mHits;
    public int mMisses;
    public int mPuts;
    public int mSizeLimit;

    public LinkedBytesPool(int i) {
        this.mSizeLimit = i;
    }

    @Override // com.taobao.tcommon.core.BytesPool
    public synchronized byte[] offer(int i) {
        for (int i2 = 0; i2 < this.mBuffersBySize.size(); i2++) {
            byte[] bArr = this.mBuffersBySize.get(i2);
            if (bArr.length >= i) {
                this.mCurrentSize -= bArr.length;
                this.mBuffersBySize.remove(i2);
                this.mBuffersByLastUse.remove(bArr);
                this.mHits++;
                UnitedLog.m78568d("BytesPool", "success get buffer from pool, request=%d, result=%d", Integer.valueOf(i), Integer.valueOf(bArr.length));
                report();
                return bArr;
            }
        }
        this.mMisses++;
        UnitedLog.m78568d("BytesPool", "failed get buffer from pool, request=%d", Integer.valueOf(i));
        report();
        return new byte[i];
    }

    @Override // com.taobao.tcommon.core.BytesPool
    public synchronized void release(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.mSizeLimit && !this.mBuffersByLastUse.contains(bArr)) {
                this.mPuts++;
                this.mBuffersByLastUse.add(bArr);
                int iBinarySearch = Collections.binarySearch(this.mBuffersBySize, bArr, BUF_COMPARATOR);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                this.mBuffersBySize.add(iBinarySearch, bArr);
                this.mCurrentSize += bArr.length;
                trim(this.mSizeLimit);
                UnitedLog.m78568d("BytesPool", "release a buffer into pool, length=%d", Integer.valueOf(bArr.length));
            }
        }
    }

    @Override // com.taobao.tcommon.core.BytesPool
    public synchronized void resize(int i) {
        this.mSizeLimit = i;
    }

    @Override // com.taobao.tcommon.core.BytesPool
    public void clear() {
        trim(0);
    }

    public final synchronized void trim(int i) {
        while (this.mCurrentSize > i) {
            byte[] bArrRemove = this.mBuffersByLastUse.remove(0);
            this.mBuffersBySize.remove(bArrRemove);
            this.mCurrentSize -= bArrRemove.length;
            this.mEvicts++;
        }
    }

    public final void report() {
        if (FLog.isLoggable(3)) {
            UnitedLog.m78568d("BytesPool", "%d/%d , puts:%d, misses:%d, hits:%d, evicts:%d", Integer.valueOf(this.mCurrentSize), Integer.valueOf(this.mSizeLimit), Integer.valueOf(this.mPuts), Integer.valueOf(this.mMisses), Integer.valueOf(this.mHits), Integer.valueOf(this.mEvicts));
        }
    }
}
