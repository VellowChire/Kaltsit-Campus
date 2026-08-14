package anetwork.channel.aidl.adapter;

import android.os.RemoteException;
import anet.channel.AwcnConfig;
import anet.channel.bytes.ByteArray;
import anet.channel.util.ALog;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.entity.RequestConfig;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class ParcelableInputStreamImpl extends ParcelableInputStream.Stub {
    public static final ByteArray EOS = ByteArray.create(0);
    public int blockIndex;
    public int blockOffset;
    public int contentLength;
    public final ReentrantLock lock;
    public final Condition newDataArrive;
    public final AtomicBoolean isClosed = new AtomicBoolean(false);
    public LinkedList<ByteArray> byteList = new LinkedList<>();
    public int rto = 10000;
    public String seqNo = "";

    public ParcelableInputStreamImpl() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.newDataArrive = reentrantLock.newCondition();
    }

    public void write(ByteArray byteArray) {
        if (this.isClosed.get()) {
            return;
        }
        if (!AwcnConfig.isFixWriteStreamErrorEnable()) {
            this.lock.lock();
            try {
                if (this.byteList == null) {
                    ALog.m356e("anet.ParcelableInputStreamImpl", "[test] write byteList ", this.seqNo, new Object[0]);
                }
                this.byteList.add(byteArray);
                this.newDataArrive.signal();
                this.lock.unlock();
                return;
            } finally {
            }
        }
        this.lock.lock();
        ALog.m356e("anet.ParcelableInputStreamImpl", "[new][test] write byteList 1", this.seqNo, new Object[0]);
        if (this.isClosed.get()) {
            ALog.m356e("anet.ParcelableInputStreamImpl", "[new][test] write already close! ", this.seqNo, new Object[0]);
            this.lock.unlock();
            return;
        }
        try {
            if (this.byteList != null) {
                ALog.m356e("anet.ParcelableInputStreamImpl", "[new][test] write byteList 2", this.seqNo, new Object[0]);
                this.byteList.add(byteArray);
                this.newDataArrive.signal();
            } else {
                ALog.m356e("anet.ParcelableInputStreamImpl", "[new][test] write byteList ", this.seqNo, new Object[0]);
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void writeEnd() {
        write(EOS);
    }

    public final void recycleCurrentItem() {
        this.lock.lock();
        try {
            this.byteList.set(this.blockIndex, EOS).recycle();
        } finally {
            this.lock.unlock();
        }
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int available() throws RemoteException {
        if (this.isClosed.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.lock.lock();
        try {
            int dataLength = 0;
            if (this.blockIndex != this.byteList.size()) {
                ListIterator<ByteArray> listIterator = this.byteList.listIterator(this.blockIndex);
                while (listIterator.hasNext()) {
                    dataLength += listIterator.next().getDataLength();
                }
                int i = dataLength - this.blockOffset;
                this.lock.unlock();
                return i;
            }
            this.lock.unlock();
            return 0;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public void close() throws RemoteException {
        if (!AwcnConfig.isFixWriteStreamErrorEnable()) {
            if (this.isClosed.compareAndSet(false, true)) {
                this.lock.lock();
                try {
                    for (ByteArray byteArray : this.byteList) {
                        if (byteArray != EOS) {
                            byteArray.recycle();
                        }
                    }
                    this.byteList.clear();
                    this.byteList = null;
                    ALog.m356e("anet.ParcelableInputStreamImpl", "[old][test] close byteList", this.seqNo, new Object[0]);
                    this.blockIndex = -1;
                    this.blockOffset = -1;
                    this.contentLength = 0;
                    this.lock.unlock();
                    return;
                } finally {
                }
            }
            return;
        }
        try {
            this.lock.lock();
            if (this.isClosed.compareAndSet(false, true)) {
                for (ByteArray byteArray2 : this.byteList) {
                    if (byteArray2 != EOS) {
                        byteArray2.recycle();
                    }
                }
                this.byteList.clear();
                this.byteList = null;
                ALog.m356e("anet.ParcelableInputStreamImpl", "[new][test] close byteList", this.seqNo, new Object[0]);
                this.blockIndex = -1;
                this.blockOffset = -1;
                this.contentLength = 0;
            }
            this.lock.unlock();
        } finally {
        }
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int readByte() throws RemoteException {
        byte b;
        if (this.isClosed.get()) {
            throw new RuntimeException("Stream is closed");
        }
        this.lock.lock();
        while (true) {
            try {
                try {
                    if (this.blockIndex == this.byteList.size() && !this.newDataArrive.await(this.rto, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    ByteArray byteArray = this.byteList.get(this.blockIndex);
                    if (byteArray == EOS) {
                        b = -1;
                        break;
                    }
                    if (this.blockOffset < byteArray.getDataLength()) {
                        byte[] buffer = byteArray.getBuffer();
                        int i = this.blockOffset;
                        b = buffer[i];
                        this.blockOffset = i + 1;
                        break;
                    }
                    recycleCurrentItem();
                    this.blockIndex++;
                    this.blockOffset = 0;
                } catch (InterruptedException unused) {
                    close();
                    throw new RuntimeException("await interrupt");
                }
            } finally {
                this.lock.unlock();
            }
        }
        return b;
    }

    /* JADX WARN: Finally extract failed */
    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int readBytes(byte[] bArr, int i, int i2) throws RemoteException {
        int i3;
        if (this.isClosed.get()) {
            throw new RuntimeException("Stream is closed");
        }
        bArr.getClass();
        if (i < 0 || i2 < 0 || (i3 = i2 + i) > bArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.lock.lock();
        int i4 = i;
        while (i4 < i3) {
            try {
                try {
                    if (this.blockIndex == this.byteList.size() && !this.newDataArrive.await(this.rto, TimeUnit.MILLISECONDS)) {
                        close();
                        throw new RuntimeException("await timeout.");
                    }
                    ByteArray byteArray = this.byteList.get(this.blockIndex);
                    if (byteArray == EOS) {
                        break;
                    }
                    int dataLength = byteArray.getDataLength() - this.blockOffset;
                    int i5 = i3 - i4;
                    if (dataLength < i5) {
                        System.arraycopy(byteArray.getBuffer(), this.blockOffset, bArr, i4, dataLength);
                        i4 += dataLength;
                        recycleCurrentItem();
                        this.blockIndex++;
                        this.blockOffset = 0;
                    } else {
                        System.arraycopy(byteArray.getBuffer(), this.blockOffset, bArr, i4, i5);
                        this.blockOffset += i5;
                        i4 += i5;
                    }
                } catch (InterruptedException unused) {
                    close();
                    throw new RuntimeException("await interrupt");
                }
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.lock.unlock();
        int i6 = i4 - i;
        if (i6 > 0) {
            return i6;
        }
        return -1;
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int read(byte[] bArr) throws RemoteException {
        return readBytes(bArr, 0, bArr.length);
    }

    /* JADX WARN: Finally extract failed */
    @Override // anetwork.channel.aidl.ParcelableInputStream
    public long skip(int i) throws RemoteException {
        ByteArray byteArray;
        this.lock.lock();
        int i2 = 0;
        while (i2 < i) {
            try {
                if (this.blockIndex != this.byteList.size() && (byteArray = this.byteList.get(this.blockIndex)) != EOS) {
                    int dataLength = byteArray.getDataLength();
                    int i3 = this.blockOffset;
                    int i4 = i - i2;
                    if (dataLength - i3 < i4) {
                        i2 += dataLength - i3;
                        recycleCurrentItem();
                        this.blockIndex++;
                        this.blockOffset = 0;
                    } else {
                        this.blockOffset = i3 + i4;
                        i2 = i;
                    }
                }
            } catch (Throwable th) {
                this.lock.unlock();
                throw th;
            }
        }
        this.lock.unlock();
        return i2;
    }

    @Override // anetwork.channel.aidl.ParcelableInputStream
    public int length() throws RemoteException {
        return this.contentLength;
    }

    public void init(RequestConfig requestConfig, int i) {
        this.contentLength = i;
        this.seqNo = requestConfig.seqNo;
        this.rto = requestConfig.readTimeout;
    }
}
