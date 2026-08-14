package com.taobao.pexode.decoder;

import androidx.annotation.Keep;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class WebPConvert {
    public static boolean sIsSoInstalled;

    public static native int nativeProcess(byte[] bArr, String str);

    public static native void nativeUseBugFix(boolean z);

    static {
        try {
            System.loadLibrary("dwebp");
            sIsSoInstalled = true;
            FLog.m78600i("Pexode", "system load lib%s.so result=%b", "WebPConvert", true);
        } catch (UnsatisfiedLinkError e) {
            FLog.m78599e("Pexode", "system load lib%s.so error=%s", "WebPConvert", e);
        }
    }
}
