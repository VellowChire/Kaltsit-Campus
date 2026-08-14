package com.ali.alidatabasees;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class CallableStatement extends Statement implements Serializable {
    private native long nativeExecuteQuery();

    private native long nativeExecuteUpdate();

    public CallableStatement(long j) {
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
}
