package com.taobao.android.dinamicx.template.loader.binary;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class DXCodeReader {
    private static final String TAG = "CodeReader_TMTEST";
    private byte[] mCode;
    private int mCount;
    private int mCurIndex;
    private int version;

    public void setCode(byte[] bArr) {
        this.mCode = bArr;
        if (bArr != null) {
            this.mCount = bArr.length;
        } else {
            this.mCount = 0;
        }
        this.mCurIndex = 0;
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public boolean seekBy(int i) {
        return seek(this.mCurIndex + i);
    }

    public boolean seek(int i) {
        int i2 = this.mCount;
        if (i > i2) {
            this.mCurIndex = i2;
            return false;
        }
        if (i < 0) {
            this.mCurIndex = 0;
            return false;
        }
        this.mCurIndex = i;
        return true;
    }

    public void release() {
        if (this.mCode != null) {
            this.mCode = null;
        }
    }

    public byte[] getCode() {
        return this.mCode;
    }

    public int getPos() {
        return this.mCurIndex;
    }

    public int getMaxSize() {
        return this.mCount;
    }

    public boolean isEndOfCode() {
        return this.mCurIndex == this.mCount;
    }

    public byte readByte() {
        int i;
        byte[] bArr = this.mCode;
        if (bArr != null && (i = this.mCurIndex) < this.mCount) {
            this.mCurIndex = i + 1;
            return bArr[i];
        }
        Log.e(TAG, "readByte error mCode:" + this.mCode + "  mCurIndex:" + this.mCurIndex + "  mCount:" + this.mCount);
        return (byte) -1;
    }

    public short readShort() {
        int i;
        byte[] bArr = this.mCode;
        if (bArr != null && (i = this.mCurIndex) < this.mCount - 1) {
            int i2 = i + 1;
            int i3 = (bArr[i] & 255) << 8;
            this.mCurIndex = i + 2;
            return (short) ((bArr[i2] & 255) | i3);
        }
        Log.e(TAG, "readShort error mCode:" + this.mCode + "  mCurIndex:" + this.mCurIndex + "  mCount:" + this.mCount);
        return (short) -1;
    }

    public int readInt() {
        int i;
        byte[] bArr = this.mCode;
        if (bArr != null && (i = this.mCurIndex) < this.mCount - 3) {
            int i2 = i + 3;
            int i3 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
            this.mCurIndex = i + 4;
            return (bArr[i2] & 255) | i3;
        }
        Log.e(TAG, "readInt error mCode:" + this.mCode + "  mCurIndex:" + this.mCurIndex + "  mCount:" + this.mCount);
        return -1;
    }

    public byte[] getSubBytes(int i, int i2) {
        return Arrays.copyOfRange(this.mCode, i, i2);
    }

    public long readLong() {
        int i;
        byte[] bArr = this.mCode;
        if (bArr != null && (i = this.mCurIndex) < this.mCount - 7) {
            int i2 = i + 7;
            long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
            this.mCurIndex = i + 8;
            return (((long) bArr[i2]) & 255) | j;
        }
        Log.e(TAG, "readLong error mCode:" + this.mCode + "  mCurIndex:" + this.mCurIndex + "  mCount:" + this.mCount);
        return -1L;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }
}
