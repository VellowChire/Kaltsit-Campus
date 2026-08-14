package com.taobao.pexode.common;

import android.graphics.Bitmap;
import com.taobao.tcommon.log.FLog;
import java.io.FileDescriptor;

/* JADX INFO: loaded from: classes6.dex */
public class NdkCore {
    public static boolean sIsSoInstalled;

    private static native boolean nativeCpuSupportNEON();

    private static native String nativeGetCpuAbi(String str);

    private static native String nativeGetCpuAbiList();

    private static native boolean nativeIsSeekable(FileDescriptor fileDescriptor);

    private static native int nativeLoadedVersionTest();

    public static native void nativePinBitmap(Bitmap bitmap) throws RuntimeException;

    public static native void nativePinBitmapWithAddr(Bitmap bitmap, long[] jArr) throws Exception;

    public static native void nativeUnpinBitmap(Bitmap bitmap) throws RuntimeException;

    static {
        try {
            System.loadLibrary("pexcore");
            sIsSoInstalled = nativeLoadedVersionTest() == 2;
            FLog.m78600i("Pexode", "system load lib%s.so success", "pexcore");
        } catch (UnsatisfiedLinkError e) {
            FLog.m78599e("Pexode", "system load lib%s.so error=%s", "pexcore", e);
        }
    }

    public static boolean isSoInstalled() {
        return sIsSoInstalled;
    }
}
