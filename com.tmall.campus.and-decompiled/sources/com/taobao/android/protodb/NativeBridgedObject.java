package com.taobao.android.protodb;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class NativeBridgedObject {
    private static boolean sNativeLibraryLoaded;

    @Keep
    private final long mNativePointer;

    @Keep
    private native void freeNativeObject();

    public static boolean loadNativeLibraryV3() {
        try {
            System.loadLibrary("ProtoDB");
            sNativeLibraryLoaded = true;
        } catch (Throwable unused) {
            sNativeLibraryLoaded = false;
        }
        return sNativeLibraryLoaded;
    }

    public static boolean loadNativeLibraryV4() {
        try {
            System.loadLibrary("ProtoDB2");
            sNativeLibraryLoaded = true;
        } catch (Throwable unused) {
            sNativeLibraryLoaded = false;
        }
        return sNativeLibraryLoaded;
    }

    public NativeBridgedObject(long j) {
        this.mNativePointer = j;
    }

    public long getNativePointer() {
        return this.mNativePointer;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (sNativeLibraryLoaded) {
            freeNativeObject();
        }
    }
}
