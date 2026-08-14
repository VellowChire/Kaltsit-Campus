package org.libpag;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.util.Pair;

/* JADX INFO: renamed from: org.libpag.a */
/* JADX INFO: loaded from: classes8.dex */
abstract class AbstractC25690a {
    /* JADX WARN: Removed duplicated region for block: B:19:0x002a  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m86746a(int i, int i2, boolean z) {
        Bitmap bitmapWrapHardwareBuffer;
        if (i == 0 || i2 == 0) {
            return Pair.create(null, null);
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30 || (!z && i3 >= 29)) {
            HardwareBuffer hardwareBufferM86745a = m86745a(i, i2);
            if (hardwareBufferM86745a != null) {
                try {
                    bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBufferM86745a, ColorSpace.get(ColorSpace.Named.SRGB));
                } catch (Exception e) {
                    e.printStackTrace();
                    bitmapWrapHardwareBuffer = null;
                }
                if (bitmapWrapHardwareBuffer != null) {
                    return Pair.create(bitmapWrapHardwareBuffer, hardwareBufferM86745a);
                }
            } else {
                bitmapWrapHardwareBuffer = null;
                if (bitmapWrapHardwareBuffer != null) {
                }
            }
        }
        return Pair.create(Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888), null);
    }

    /* JADX INFO: renamed from: a */
    private static HardwareBuffer m86745a(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        try {
            return HardwareBuffer.create(i, i2, 1, 1, 307L);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
