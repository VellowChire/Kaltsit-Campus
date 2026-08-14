package com.ali.alidatabasees;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class DBConnection extends NativeBridgedObject implements Serializable {
    private native long nativeCreateStatement(String str);

    private native long nativePrepareStatement(String str);

    public DBConnection(long j) {
        super(j);
    }

    public PreparedStatement prepareStatement(String str) {
        if (!NativeBridgedObject.sNativeLibraryLoaded) {
            return null;
        }
        long jNativePrepareStatement = nativePrepareStatement(str);
        if (jNativePrepareStatement > 0) {
            return new PreparedStatement(jNativePrepareStatement);
        }
        return null;
    }

    public CallableStatement createStatement(String str) {
        if (!NativeBridgedObject.sNativeLibraryLoaded) {
            return null;
        }
        long jNativeCreateStatement = nativeCreateStatement(str);
        if (jNativeCreateStatement > 0) {
            return new CallableStatement(jNativeCreateStatement);
        }
        return null;
    }
}
