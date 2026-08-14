package org.libpag;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import android.util.Pair;
import org.extra.tools.AbstractC25671a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGDecoder {
    private long nativeContext;

    static {
        AbstractC25671a.m86683b("pag");
        nativeInit();
    }

    private PAGDecoder(long j) {
        this.nativeContext = j;
    }

    public static PAGDecoder Make(PAGComposition pAGComposition) {
        return Make(pAGComposition, pAGComposition.frameRate(), 1.0f);
    }

    private static native long MakeFrom(PAGComposition pAGComposition, float f, float f2);

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    public native boolean checkFrameChanged(int i);

    public native boolean copyFrameTo(Bitmap bitmap, int i);

    public void finalize() {
        nativeFinalize();
    }

    public Bitmap frameAtIndex(int i) {
        boolean zCopyFrameTo;
        Pair pairM86746a = AbstractC25690a.m86746a(width(), height(), false);
        Object obj = pairM86746a.first;
        if (obj == null) {
            return null;
        }
        Object obj2 = pairM86746a.second;
        if (obj2 != null) {
            zCopyFrameTo = readFrame(i, (HardwareBuffer) obj2);
            ((HardwareBuffer) pairM86746a.second).close();
        } else {
            zCopyFrameTo = copyFrameTo((Bitmap) obj, i);
        }
        if (zCopyFrameTo) {
            return (Bitmap) pairM86746a.first;
        }
        return null;
    }

    public native float frameRate();

    public native int height();

    public native int numFrames();

    public native boolean readFrame(int i, HardwareBuffer hardwareBuffer);

    public void release() {
        nativeRelease();
    }

    public native int width();

    public static PAGDecoder Make(PAGComposition pAGComposition, float f, float f2) {
        long jMakeFrom = MakeFrom(pAGComposition, f, f2);
        if (jMakeFrom == 0) {
            return null;
        }
        return new PAGDecoder(jMakeFrom);
    }
}
