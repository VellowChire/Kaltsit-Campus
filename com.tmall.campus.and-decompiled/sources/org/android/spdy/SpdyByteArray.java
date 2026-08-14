package org.android.spdy;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class SpdyByteArray implements Comparable<SpdyByteArray> {
    private byte[] byteArray;
    int dataLength;
    private boolean isDirectBuffer;
    int length;
    private ByteBuffer mByteBuffer;

    public SpdyByteArray() {
        this.mByteBuffer = null;
        this.isDirectBuffer = false;
        this.byteArray = null;
        this.length = 0;
        this.dataLength = 0;
    }

    public SpdyByteArray(int i) {
        this.mByteBuffer = null;
        this.isDirectBuffer = false;
        this.byteArray = new byte[i];
        this.length = i;
        this.dataLength = 0;
    }

    public void setByteArrayDataLength(int i) {
        this.dataLength = i;
    }

    public byte[] getByteArray() {
        return this.byteArray;
    }

    public int getDataLength() {
        return this.dataLength;
    }

    public void setDirectByteBuffer(ByteBuffer byteBuffer) {
        this.mByteBuffer = byteBuffer;
    }

    public ByteBuffer getByteBuffer() {
        return this.mByteBuffer;
    }

    public void setDirectBufferMode(boolean z) {
        this.isDirectBuffer = z;
    }

    public boolean isUseDirectBuffer() {
        return this.isDirectBuffer;
    }

    public void recycle() {
        Arrays.fill(this.byteArray, (byte) 0);
        this.dataLength = 0;
        this.mByteBuffer = null;
        SpdyBytePool.getInstance().recycle(this);
    }

    @Override // java.lang.Comparable
    public int compareTo(SpdyByteArray spdyByteArray) {
        int i = this.length;
        int i2 = spdyByteArray.length;
        if (i != i2) {
            return i - i2;
        }
        if (this.byteArray == null) {
            return -1;
        }
        if (spdyByteArray.byteArray == null) {
            return 1;
        }
        return hashCode() - spdyByteArray.hashCode();
    }
}
