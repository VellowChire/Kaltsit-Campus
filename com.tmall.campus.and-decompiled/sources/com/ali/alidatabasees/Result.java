package com.ali.alidatabasees;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Result extends NativeBridgedObject implements Serializable {
    private native int nativeGetChanges();

    private native long nativeGetLastInsertedRowID();

    public Result(long j) {
        super(j);
    }

    public long getLastInsertedRowID() {
        return nativeGetLastInsertedRowID();
    }

    public int getChanges() {
        return nativeGetChanges();
    }

    public void close() {
        freeNativeBridgedObject();
    }
}
