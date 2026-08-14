package com.ali.alidatabasees;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class NativeBridgedObject implements Serializable {
    static boolean sNativeLibraryLoaded;
    private long mNativePointer;

    private native void freeNativeObject();

    static {
        try {
            System.loadLibrary("sqlite3");
            System.loadLibrary("CXXCommonKit");
            System.loadLibrary("AliDatabaseESW");
            sNativeLibraryLoaded = true;
        } catch (Throwable unused) {
            sNativeLibraryLoaded = false;
        }
    }

    public NativeBridgedObject(long j) {
        this.mNativePointer = j;
    }

    public long getNativePointer() {
        return this.mNativePointer;
    }

    public synchronized void freeNativeBridgedObject() {
        freeNativeObject();
        this.mNativePointer = 0L;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (!sNativeLibraryLoaded || this.mNativePointer <= 0) {
            return;
        }
        freeNativeObject();
    }
}
