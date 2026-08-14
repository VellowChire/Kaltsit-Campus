package com.p1574uc.webview.export.multiprocess;

import com.p1574uc.webview.export.multiprocess.helper.C23740c;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
class DexLoader {
    private static final String TAG = "DexLoader";
    private static final int sLibLoadResult;

    private static native long nativeLoadDexByFdOnL(int i);

    private static native Object nativeLoadDexByFdOnLAbove(int i);

    static {
        int i;
        try {
            System.loadLibrary("dexloaderuc");
            e = null;
            i = 0;
        } catch (NullPointerException e) {
            e = e;
            i = -1004;
        } catch (SecurityException e2) {
            e = e2;
            i = -1002;
        } catch (UnsatisfiedLinkError e3) {
            e = e3;
            i = -1003;
        } catch (Throwable th) {
            e = th;
            i = -1001;
        }
        if (e != null) {
            C23740c.m81755c(TAG, "load libdexloaderuc.so exception: ".concat(String.valueOf(e)));
        }
        sLibLoadResult = i;
    }

    public static Object loadDexByFd(int i) {
        if (sLibLoadResult != 0) {
            throw new RuntimeException("load library libdexloaderuc.so failed!");
        }
        return loadDexByFdOnLAbove(i);
    }

    private static long loadDexByFdOnL(int i) {
        return nativeLoadDexByFdOnL(i);
    }

    private static Object loadDexByFdOnLAbove(int i) {
        return nativeLoadDexByFdOnLAbove(i);
    }
}
