package com.ali.alidatabasees;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Database extends NativeBridgedObject implements Serializable {
    private native void nativeCloseDatabase();

    private native long nativeCreateStatement(String str);

    private native void nativeDeleteDatabase();

    private native void nativeInTransaction();

    private static native long nativeOpenDatabase(DBConfig dBConfig);

    private native long nativePrepareStatement(String str);

    public static Database openDatabase(DBConfig dBConfig) {
        if (!NativeBridgedObject.sNativeLibraryLoaded) {
            return null;
        }
        long jNativeOpenDatabase = nativeOpenDatabase(dBConfig);
        if (jNativeOpenDatabase > 0) {
            return new Database(jNativeOpenDatabase);
        }
        return null;
    }

    private Database(long j) {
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

    public void inTransaction() {
        if (NativeBridgedObject.sNativeLibraryLoaded) {
            nativeInTransaction();
        }
    }

    public void close() {
        if (NativeBridgedObject.sNativeLibraryLoaded) {
            nativeCloseDatabase();
        }
    }

    public void delete() {
        if (NativeBridgedObject.sNativeLibraryLoaded) {
            nativeDeleteDatabase();
        }
    }
}
