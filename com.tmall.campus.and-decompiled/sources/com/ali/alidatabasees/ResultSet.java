package com.ali.alidatabasees;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ResultSet extends Result implements Serializable {
    private native byte[] nativeGetBinary(int i);

    private native byte[] nativeGetBinaryByColumnName(String str);

    private native int nativeGetColumnIndex(String str);

    private native String nativeGetColumnName(int i);

    private native int nativeGetColumnType(int i);

    private native int nativeGetColumnsCount();

    private native double nativeGetDouble(int i);

    private native double nativeGetDoubleByColumnName(String str);

    private native int nativeGetInt(int i);

    private native int nativeGetIntByColumnName(String str);

    private native long nativeGetLong(int i);

    private native long nativeGetLongByColumnName(String str);

    private native String nativeGetString(int i);

    private native String nativeGetStringByColumnName(String str);

    private native boolean nativeNext();

    public ResultSet(long j) {
        super(j);
    }

    public boolean next() {
        return nativeNext();
    }

    public String getString(int i) {
        return nativeGetString(i);
    }

    public double getDouble(int i) {
        return nativeGetDouble(i);
    }

    public int getInt(int i) {
        return nativeGetInt(i);
    }

    public long getLong(int i) {
        return nativeGetLong(i);
    }

    public byte[] getBinary(int i) {
        return nativeGetBinary(i);
    }

    public String getString(String str) {
        return nativeGetStringByColumnName(str);
    }

    public double getDouble(String str) {
        return nativeGetDoubleByColumnName(str);
    }

    public int getInt(String str) {
        return nativeGetIntByColumnName(str);
    }

    public long getLong(String str) {
        return nativeGetLongByColumnName(str);
    }

    public byte[] getBinary(String str) {
        return nativeGetBinaryByColumnName(str);
    }

    public int getColumnsCount() {
        return nativeGetColumnsCount();
    }

    public int getColumnIndex(String str) {
        return nativeGetColumnIndex(str);
    }

    public String getColumnName(int i) {
        return nativeGetColumnName(i);
    }

    public int getColumnType(int i) {
        return nativeGetColumnType(i);
    }
}
