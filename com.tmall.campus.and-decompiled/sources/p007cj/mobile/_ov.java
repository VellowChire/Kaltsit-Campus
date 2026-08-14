package p007cj.mobile;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class _ov {

    /* JADX INFO: renamed from: _a */
    public static Context f2299_a;

    /* JADX INFO: renamed from: _b */
    public static ContentResolver f2300_b;

    /* JADX INFO: renamed from: _c */
    public static volatile String f2301_c;

    /* JADX INFO: renamed from: _d */
    public static volatile Point f2302_d;

    /* JADX INFO: renamed from: _a */
    public static int m1065_a(Bitmap bitmap) {
        if (bitmap != null) {
            return bitmap.getAllocationByteCount();
        }
        return 0;
    }

    /* JADX INFO: renamed from: _a */
    public static String m1066_a(int i) {
        if (i == 0) {
            return "";
        }
        try {
            Resources resources = f2299_a.getResources();
            return "android.resource://" + resources.getResourcePackageName(i) + "/" + resources.getResourceTypeName(i) + "/" + resources.getResourceEntryName(i);
        } catch (Exception e) {
            _fq.m687_a("Doodle", e);
            return "";
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1067_a() {
        try {
            WindowManager windowManager = (WindowManager) f2299_a.getSystemService(AtomString.ATOM_EXT_window);
            if (windowManager != null) {
                Point point = new Point();
                windowManager.getDefaultDisplay().getSize(point);
                if (point.x > 0 && point.y > 0) {
                    f2302_d = point;
                }
            }
        } catch (Exception unused) {
        }
        if (f2302_d == null) {
            f2302_d = new Point(1080, 1920);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1068_a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m1069_a(File file) {
        if (file == null) {
            return false;
        }
        try {
            return file.delete();
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m1070_a(InputStream inputStream, File file) {
        File parentFile;
        if (inputStream != null) {
            if (file.isFile() || ((parentFile = file.getParentFile()) != null && ((parentFile.isDirectory() || parentFile.mkdirs()) && file.createNewFile()))) {
                byte[] bArrM428_a = _ay.m428_a();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                while (true) {
                    try {
                        int i = inputStream.read(bArrM428_a, 0, bArrM428_a.length);
                        if (i <= 0) {
                            break;
                        }
                        fileOutputStream.write(bArrM428_a, 0, i);
                    } catch (Throwable th) {
                        m1068_a(fileOutputStream);
                        m1068_a((Closeable) inputStream);
                        if (bArrM428_a != null) {
                            byte[][] bArr = _ay.f325_b;
                            synchronized (bArr) {
                                try {
                                    int i2 = _ay.f324_a;
                                    if (i2 < 10) {
                                        _ay.f324_a = i2 + 1;
                                        bArr[i2] = bArrM428_a;
                                    }
                                } finally {
                                }
                            }
                        }
                        throw th;
                    }
                }
                fileOutputStream.getFD().sync();
                m1068_a(fileOutputStream);
                m1068_a((Closeable) inputStream);
                byte[][] bArr2 = _ay.f325_b;
                synchronized (bArr2) {
                    try {
                        int i3 = _ay.f324_a;
                        if (i3 < 10) {
                            _ay.f324_a = i3 + 1;
                            bArr2[i3] = bArrM428_a;
                        }
                    } finally {
                    }
                }
                return true;
            }
            m1068_a((Closeable) inputStream);
        }
        return false;
    }

    /* JADX INFO: renamed from: _a */
    public static byte[] m1071_a(InputStream inputStream) throws Throwable {
        int iAvailable = inputStream.available();
        if (iAvailable > 134217728) {
            throw new IOException("File too large:" + iAvailable);
        }
        byte[] bArrM429_a = _ay.m429_a(iAvailable);
        int length = bArrM429_a.length;
        int i = 0;
        while (true) {
            try {
                int i2 = inputStream.read(bArrM429_a, i, length - i);
                if (i2 <= 0) {
                    byte[] bArrCopyOf = Arrays.copyOf(bArrM429_a, i);
                    _ay.m427_a(bArrM429_a);
                    return bArrCopyOf;
                }
                i += i2;
                if (i == length) {
                    int i3 = length << 1;
                    if (i3 > 134217728) {
                        throw new IOException("Required buffer too large:" + i3);
                    }
                    byte[] bArrM429_a2 = _ay.m429_a(i3);
                    try {
                        System.arraycopy(bArrM429_a, 0, bArrM429_a2, 0, length);
                        length = bArrM429_a2.length;
                        _ay.m427_a(bArrM429_a);
                        bArrM429_a = bArrM429_a2;
                    } catch (Throwable th) {
                        th = th;
                        bArrM429_a = bArrM429_a2;
                        _ay.m427_a(bArrM429_a);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: _b */
    public static String m1072_b() {
        if (f2301_c == null) {
            synchronized (_ov.class) {
                try {
                    if (f2301_c == null) {
                        String path = _bn.f395_a;
                        if (path == null || path.isEmpty()) {
                            File cacheDir = f2299_a.getCacheDir();
                            if (cacheDir != null) {
                                path = cacheDir.getPath();
                            } else {
                                path = "/data/data/" + f2299_a.getPackageName() + "/cache";
                            }
                        } else {
                            int length = path.length() - 1;
                            if (path.charAt(length) == '/') {
                                path = path.substring(0, length);
                            }
                        }
                        f2301_c = path;
                    }
                } finally {
                }
            }
        }
        return f2301_c;
    }
}
