package p007cj.mobile.adsdk.lib.doodle;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import p007cj.mobile._b0;
import p007cj.mobile._b5;
import p007cj.mobile._bn;
import p007cj.mobile._bp;
import p007cj.mobile._bv;
import p007cj.mobile._c1;
import p007cj.mobile._fm;
import p007cj.mobile._fr;
import p007cj.mobile._g1;
import p007cj.mobile._lv;
import p007cj.mobile.adsdk.lib.doodle.C1938_a;

/* JADX INFO: loaded from: classes.dex */
public final class Doodle {
    public static void cacheBitmap(String str, Bitmap bitmap, boolean z) {
        _g1.m698_a(new _b0(str), bitmap, z);
    }

    public static int checkConfigApply(Context context) {
        return nativeCheckConfigApply(context);
    }

    public static int checkConfigRevert(Context context) {
        return nativeCheckConfigRevert(context);
    }

    public static int checkImage(Context context, String str, String[] strArr) {
        return nativeCheckImage(context, str, strArr);
    }

    public static int checkLink(Context context, String[] strArr) {
        return nativeCheckLink(context, strArr);
    }

    public static void clear(ImageView imageView) {
        if (imageView != null) {
            _bp.m470_b(imageView);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void clear(_bv _bvVar) {
        if (_bvVar instanceof View) {
            _bp.m470_b((View) _bvVar);
        }
    }

    public static void clearCache(String str) {
        String str2;
        String str3 = str;
        if (str3 == null || str.isEmpty()) {
            return;
        }
        _b0 _b0Var = new _b0(str3);
        C1939_b.f2511_a.m1163_a(_b0Var);
        _g1.m699_b(_b0Var);
        _b5 _b5Var = _b5.NOT_SET;
        String str4 = _bn.f395_a;
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else if (str3.contains("://")) {
            str2 = str3;
        } else {
            str2 = "file://" + str3;
        }
        StringBuilder sb = new StringBuilder(128);
        if (!TextUtils.isEmpty(null)) {
            str2 = null;
        }
        sb.append(str2);
        sb.append(':');
        sb.append('s');
        sb.append(0);
        sb.append('x');
        sb.append(0);
        sb.append(':');
        sb.append('c');
        sb.append(_b5Var.f339_a);
        sb.append(':');
        sb.append('f');
        sb.append(_c1.m486_a(1));
        sb.append(':');
        sb.append('u');
        sb.append('0');
        sb.append(':');
        sb.append('d');
        sb.append('1');
        _b0 _b0Var2 = new _b0(sb.toString());
        C1938_a c1938_a = C1943_f.f2537_m;
        c1938_a.m1163_a(_b0Var2);
        _g1.m699_b(_b0Var2);
        if (TextUtils.isEmpty(str)) {
            str3 = "";
        } else if (!str3.contains("://")) {
            str3 = "file://" + str3;
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(TextUtils.isEmpty(null) ? str3 : null);
        sb2.append(':');
        sb2.append('s');
        sb2.append(0);
        sb2.append('x');
        sb2.append(0);
        sb2.append(':');
        sb2.append('c');
        sb2.append(_b5Var.f339_a);
        sb2.append(':');
        sb2.append('f');
        sb2.append(_c1.m486_a(1));
        sb2.append(':');
        sb2.append('u');
        sb2.append('0');
        sb2.append(':');
        sb2.append('d');
        sb2.append('0');
        _b0 _b0Var3 = new _b0(sb2.toString());
        c1938_a.m1163_a(_b0Var3);
        _g1.m699_b(_b0Var3);
    }

    public static String clearCrashHistory() {
        return nativeClearCrashHistory();
    }

    public static void clearMemory() {
        synchronized (_fr.class) {
            _fr.m689_a(0L);
        }
    }

    public static _bn config() {
        return _bn.f399_e;
    }

    public static File downloadOnly(String str) {
        return C1939_b.m1173_a(str);
    }

    public static Bitmap getCacheBitmap(String str) {
        return _g1.m696_a(new _b0(str));
    }

    public static File getCacheFile(String str) {
        String strM1170_c;
        _b0 _b0Var = new _b0(str);
        C1938_a c1938_a = C1939_b.f2511_a;
        synchronized (c1938_a) {
            try {
                if (c1938_a.m1167_a()) {
                    C1938_a._b _bVar = (C1938_a._b) c1938_a.f2503_h.get(_b0Var);
                    if (_bVar != null) {
                        int i = c1938_a.f2500_e;
                        _bVar.f2509_c = i;
                        c1938_a.f2502_g.putInt(_bVar.f2508_b, i);
                        c1938_a.f2500_e++;
                    }
                    strM1170_c = _bVar != null ? c1938_a.m1170_c(_b0Var) : null;
                } else {
                    strM1170_c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (strM1170_c == null || !new File(strM1170_c).exists()) {
            c1938_a.m1163_a(_b0Var);
            strM1170_c = null;
        }
        if (strM1170_c != null) {
            return new File(strM1170_c);
        }
        return null;
    }

    public static int getCrashCounts(long j) {
        return nativeGetCrashCounts(j);
    }

    public static float getScale(int i, int i2, int i3, int i4, _b5 _b5Var, boolean z) {
        return Decoder.getScale(i, i2, i3, i4, _b5Var, z);
    }

    public static String getVersion() {
        return nativeGetVersion();
    }

    public static int imagePreload(Context context, String str, String str2, String str3) {
        return nativeImagePreload(context, str, str2, str3);
    }

    public static int imageUnload(Context context, String str, String str2) {
        return nativeImageUnload(context, str, str2);
    }

    public static boolean isImageLoaded(String str) {
        return nativeIsImageLoaded(str);
    }

    public static _lv load(int i) {
        return new _lv(i);
    }

    public static _lv load(Uri uri) {
        return new _lv(uri);
    }

    public static _lv load(File file) {
        return new _lv(file != null ? file.getPath() : "");
    }

    public static _lv load(String str) {
        return new _lv(str);
    }

    private static native int nativeCheckConfigApply(Context context);

    private static native int nativeCheckConfigRevert(Context context);

    private static native int nativeCheckImage(Context context, String str, String[] strArr);

    private static native int nativeCheckLink(Context context, String[] strArr);

    private static native String nativeClearCrashHistory();

    private static native int nativeGetCrashCounts(long j);

    private static native String nativeGetVersion();

    private static native int nativeImagePreload(Context context, String str, String str2, String str3);

    private static native int nativeImageUnload(Context context, String str, String str2);

    private static native boolean nativeIsImageLoaded(String str);

    private static native String nativeSetCrashFilePath(String str);

    public static void notifyDestroy(Object obj) {
        _fm.m684_a(obj, 3);
    }

    public static void notifyPause(Object obj) {
        _fm.m684_a(obj, 1);
    }

    public static void notifyResume(Object obj) {
        _fm.m684_a(obj, 2);
    }

    public static void pauseRequests() {
        _bp.f402_a = true;
    }

    public static void resumeRequests() {
        if (_bp.f402_a) {
            _bp.f402_a = false;
            synchronized (_bp.class) {
                try {
                    Iterator<_lv> it = _bp.f403_b.values().iterator();
                    while (it.hasNext()) {
                        _bp.m468_a(it.next());
                    }
                    _bp.f403_b.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static String setCrashFilePath(String str) {
        return nativeSetCrashFilePath(str);
    }

    public static void trimMemory(int i) {
        synchronized (_fr.class) {
            try {
                if (i >= 60) {
                    _fr.m689_a(0L);
                } else if (i >= 40 || i == 15) {
                    _fr.m689_a(Math.max(_fr.f1034_b >> 1, _fr.f1033_a));
                } else {
                    LinkedHashMap linkedHashMap = _fr.f1035_c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
