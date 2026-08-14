package com.taobao.pexode.entity;

import com.taobao.pexode.DecodeHelper;
import com.taobao.tcommon.log.FLog;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class RewindableInputStream extends RewindableStream {
    public byte[] mBuffer;
    public int mBufferSize;
    public int mBufferedSoFar;
    public boolean mClosed;
    public final InputStream mHostStream;
    public final boolean mMarkSupported;
    public int mOffset;
    public boolean mReachedEOF;

    @Override // com.taobao.pexode.entity.RewindableStream
    public int getBufferOffset() {
        return 0;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public FileDescriptor getFD() {
        return null;
    }

    public RewindableInputStream(InputStream inputStream, int i) {
        this(3, inputStream, i);
    }

    public RewindableInputStream(int i, InputStream inputStream, int i2) {
        super(i);
        this.mHostStream = inputStream;
        this.mMarkSupported = inputStream.markSupported();
        setBufferSize(i2);
    }

    public void setBufferSize(int i) {
        this.mBufferSize = i;
        if (this.mMarkSupported) {
            this.mHostStream.mark(i);
        }
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public byte[] getBuffer() {
        return this.mBuffer;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public int getBufferLength() {
        int i = this.mBufferedSoFar;
        return i > 0 ? i : this.mBufferSize;
    }

    @Override // com.taobao.pexode.entity.RewindableStream
    public void rewind() throws IOException {
        if (this.mMarkSupported) {
            this.mHostStream.reset();
        } else if (this.mOffset > this.mBufferedSoFar) {
            throw new IOException("cannot rewind cause input stream offset too far");
        }
        this.mOffset = 0;
        this.mReachedEOF = false;
    }

    public final int readFromBuffer(byte[] bArr, int i, int i2) {
        int iMin = Math.min(i2, this.mBufferedSoFar - this.mOffset);
        System.arraycopy(this.mBuffer, this.mOffset, bArr, i, iMin);
        this.mOffset += iMin;
        return iMin;
    }

    public final int bufferAndWriteTo(byte[] bArr, int i, int i2) throws IOException {
        int iMin = Math.min(i2, this.mBufferSize - this.mBufferedSoFar);
        int i3 = this.mBufferedSoFar + iMin;
        byte[] bArr2 = this.mBuffer;
        if (bArr2 == null || i3 > bArr2.length) {
            byte[] bArrOfferBytes = DecodeHelper.instance().offerBytes(Math.min(i3 + iMin, this.mBufferSize));
            byte[] bArr3 = this.mBuffer;
            if (bArr3 != null) {
                System.arraycopy(bArr3, 0, bArrOfferBytes, 0, this.mBufferedSoFar);
                DecodeHelper.instance().releaseBytes(this.mBuffer);
            }
            this.mBuffer = bArrOfferBytes;
        }
        int i4 = -1;
        int i5 = 0;
        while (true) {
            int i6 = this.mOffset;
            int i7 = this.mHostStream.read(this.mBuffer, i6, iMin - i5);
            if (i7 < 0) {
                this.mReachedEOF = true;
                FLog.m78597d("Pexode", "bufferAndWriteTo() read stream end -1 now", new Object[0]);
                break;
            }
            if (i7 > 0) {
                int i8 = this.mBufferedSoFar + i7;
                this.mBufferedSoFar = i8;
                this.mOffset = i8;
                System.arraycopy(this.mBuffer, i6, bArr, i + i5, i7);
            }
            i5 += i7;
            i4 = i5;
            if (i5 == iMin) {
                break;
            }
        }
        return i4;
    }

    public final int readDirectlyFromStream(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.mHostStream.read(bArr, i, i2);
        if (i3 < 0) {
            this.mReachedEOF = true;
            return -1;
        }
        if (i3 > 0) {
            this.mOffset += i3;
            DecodeHelper.instance().releaseBytes(this.mBuffer);
            this.mBuffer = null;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int directlyFromStream;
        int iBufferAndWriteTo;
        if (bArr == null || i < 0 || i2 <= 0) {
            throw new IOException("read parameters illegal");
        }
        int fromBuffer = -1;
        if (this.mReachedEOF) {
            return -1;
        }
        if (this.mMarkSupported) {
            i3 = i2;
        } else {
            if (this.mOffset < this.mBufferedSoFar) {
                fromBuffer = readFromBuffer(bArr, i, i2);
                i3 = i2 - fromBuffer;
            } else {
                i3 = i2;
            }
            if (i3 > 0 && this.mBufferedSoFar < this.mBufferSize && (iBufferAndWriteTo = bufferAndWriteTo(bArr, (i + i2) - i3, i3)) >= 0) {
                i3 -= iBufferAndWriteTo;
                fromBuffer = fromBuffer < 0 ? iBufferAndWriteTo : fromBuffer + iBufferAndWriteTo;
            }
        }
        return (this.mReachedEOF || i3 <= 0 || (directlyFromStream = readDirectlyFromStream(bArr, (i + i2) - i3, i3)) < 0) ? fromBuffer : fromBuffer < 0 ? directlyFromStream : fromBuffer + directlyFromStream;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) > 0) {
            return bArr[0];
        }
        return -1;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mHostStream.close();
        this.mClosed = true;
    }
}
