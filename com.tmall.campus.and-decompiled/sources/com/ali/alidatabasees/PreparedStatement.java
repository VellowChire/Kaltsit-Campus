package com.ali.alidatabasees;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class PreparedStatement extends Statement implements Serializable {
    private native void nativeAddBatch();

    private native long nativeExecuteQuery();

    private native long nativeExecuteUpdate();

    private native int nativeGetParamsCount();

    private native void nativeSetBinary(int i, byte[] bArr, int i2);

    private native void nativeSetDouble(int i, double d);

    private native void nativeSetInt(int i, int i2);

    private native void nativeSetLong(int i, long j);

    private native void nativeSetNull(int i);

    private native void nativeSetString(int i, String str);

    public Result executeUpdateWithBatchValues(List<Map<Integer, Object>> list) {
        return null;
    }

    public PreparedStatement(long j) {
        super(j);
    }

    @Override // com.ali.alidatabasees.Statement
    public Result executeUpdate() {
        long jNativeExecuteUpdate = nativeExecuteUpdate();
        if (jNativeExecuteUpdate > 0) {
            return new Result(jNativeExecuteUpdate);
        }
        return null;
    }

    @Override // com.ali.alidatabasees.Statement
    public ResultSet executeQuery() {
        long jNativeExecuteQuery = nativeExecuteQuery();
        if (jNativeExecuteQuery > 0) {
            return new ResultSet(jNativeExecuteQuery);
        }
        return null;
    }

    public void setNull(int i) {
        nativeSetNull(i);
    }

    public void setDouble(int i, double d) {
        nativeSetDouble(i, d);
    }

    public void setInt(int i, int i2) {
        nativeSetInt(i, i2);
    }

    public void setLong(int i, long j) {
        nativeSetLong(i, j);
    }

    public void setString(int i, String str) {
        nativeSetString(i, str);
    }

    public void setBinary(int i, byte[] bArr) {
        nativeSetBinary(i, bArr, bArr.length);
    }

    public void addBatch() {
        nativeAddBatch();
    }

    public int getParamsCount() {
        return nativeGetParamsCount();
    }
}
