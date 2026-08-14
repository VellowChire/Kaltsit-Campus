package com.taobao.android.protodb;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class RecordSet extends NativeBridgedObject {
    @Keep
    private native long nativeGetRecord();

    @Keep
    private native boolean nativeNext();

    public RecordSet(long j) {
        super(j);
    }

    public boolean next() {
        return nativeNext();
    }

    public Record getRecord() {
        long jNativeGetRecord = nativeGetRecord();
        if (jNativeGetRecord > 0) {
            return new Record(jNativeGetRecord);
        }
        return null;
    }
}
