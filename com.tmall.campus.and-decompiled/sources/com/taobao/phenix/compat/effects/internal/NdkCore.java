package com.taobao.phenix.compat.effects.internal;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: classes6.dex */
public class NdkCore {
    public static boolean sIsSoInstalled;

    private static native int nativeBlurBitmap(Bitmap bitmap, int i, int i2, int i3);

    static {
        try {
            System.loadLibrary("EffectsCore");
            sIsSoInstalled = true;
            FLog.m78600i("Effects4Phenix", "system load lib%s.so success", "EffectsCore");
        } catch (UnsatisfiedLinkError e) {
            FLog.m78599e("Effects4Phenix", "system load lib%s.so error=%s", "EffectsCore", e);
        }
    }

    public static Bitmap blurBitmap(@NonNull Bitmap bitmap, int i) {
        if (sIsSoInstalled && bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            try {
                if (nativeBlurBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), i) == 0) {
                    return bitmap;
                }
            } catch (UnsatisfiedLinkError e) {
                FLog.m78600i("Effects4Phenix", "native blur bitmap error=%s", e);
            }
        }
        return null;
    }
}
