package com.amap.api.col.p0933l;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Environment;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.amap.api.col.3l.ew */
/* JADX INFO: compiled from: ServiceUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class C3934ew {

    /* JADX INFO: renamed from: b */
    public static AssetManager f6596b = null;

    /* JADX INFO: renamed from: c */
    public static Resources f6597c = null;

    /* JADX INFO: renamed from: e */
    public static boolean f6598e = true;

    /* JADX INFO: renamed from: f */
    public static Context f6599f = null;

    /* JADX INFO: renamed from: g */
    public static String f6600g = "amap_resource";

    /* JADX INFO: renamed from: h */
    public static String f6601h = "1_0_0";

    /* JADX INFO: renamed from: j */
    public static String f6603j = ".jar";

    /* JADX INFO: renamed from: k */
    public static String f6604k = f6600g + f6601h + f6603j;

    /* JADX INFO: renamed from: i */
    public static String f6602i = ".png";

    /* JADX INFO: renamed from: l */
    public static String f6605l = f6600g + f6601h + f6602i;

    /* JADX INFO: renamed from: m */
    public static String f6606m = "";

    /* JADX INFO: renamed from: n */
    public static String f6607n = f6606m + f6604k;

    /* JADX INFO: renamed from: o */
    public static Resources.Theme f6608o = null;

    /* JADX INFO: renamed from: p */
    public static Resources.Theme f6609p = null;

    /* JADX INFO: renamed from: q */
    public static Field f6610q = null;

    /* JADX INFO: renamed from: r */
    public static Field f6611r = null;

    /* JADX INFO: renamed from: s */
    public static Activity f6612s = null;

    /* JADX INFO: renamed from: a */
    public static int f6595a = -1;

    /* JADX INFO: renamed from: a */
    public static boolean m4215a(Context context) {
        try {
            f6599f = context;
            File fileM4216b = m4216b(context);
            if (fileM4216b != null) {
                f6606m = fileM4216b.getAbsolutePath() + "/";
            }
            f6607n = f6606m + f6604k;
            if (!f6598e) {
                return true;
            }
            if (!m4220c(context)) {
                return false;
            }
            AssetManager assetManagerM4210a = m4210a(f6607n);
            f6596b = assetManagerM4210a;
            f6597c = m4212a(context, assetManagerM4210a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static File m4216b(Context context) {
        File filesDir;
        try {
            if (context == null) {
                if (context != null) {
                    context.getFilesDir();
                }
                return null;
            }
            try {
                if (Environment.getExternalStorageState().equals("mounted") && Environment.getExternalStorageDirectory().canWrite()) {
                    filesDir = context.getExternalFilesDir("LBS");
                } else {
                    filesDir = context.getFilesDir();
                }
                if (filesDir == null) {
                    context.getFilesDir();
                }
                return filesDir;
            } catch (Exception e) {
                e.printStackTrace();
                if (0 == 0) {
                    return context.getFilesDir();
                }
                return null;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                context.getFilesDir();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Resources m4211a() {
        Resources resources = f6597c;
        return resources == null ? f6599f.getResources() : resources;
    }

    /* JADX INFO: renamed from: a */
    public static Resources m4212a(Context context, AssetManager assetManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        displayMetrics.setToDefaults();
        return new Resources(assetManager, displayMetrics, context.getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: a */
    public static AssetManager m4210a(String str) {
        AssetManager assetManager = null;
        try {
            Class<?> cls = Class.forName("android.content.res.AssetManager");
            AssetManager assetManager2 = (AssetManager) cls.getConstructor(null).newInstance(null);
            try {
                cls.getDeclaredMethod("addAssetPath", String.class).invoke(assetManager2, str);
                return assetManager2;
            } catch (Throwable th) {
                th = th;
                assetManager = assetManager2;
                C3987gv.m4789b(th, "ResourcesUtil", "getAssetManager(String apkPath)");
                return assetManager;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4220c(Context context) {
        m4222d(context);
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getResources().getAssets().open(f6605l);
            if (m4218b(inputStreamOpen)) {
                return true;
            }
            m4223e();
            OutputStream outputStreamM4214a = m4214a(inputStreamOpen);
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    C3987gv.m4789b(e, "ResourcesUtil", "copyResourceJarToAppFilesDir(Context ctx)");
                }
            }
            if (outputStreamM4214a != null) {
                outputStreamM4214a.close();
            }
            return true;
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                C3987gv.m4789b(th, "ResourcesUtil", "copyResourceJarToAppFilesDir(Context ctx)");
                if (inputStreamOpen == null) {
                    return false;
                }
                try {
                    inputStreamOpen.close();
                    return false;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    C3987gv.m4789b(e2, "ResourcesUtil", "copyResourceJarToAppFilesDir(Context ctx)");
                    return false;
                }
            } finally {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        C3987gv.m4789b(e3, "ResourcesUtil", "copyResourceJarToAppFilesDir(Context ctx)");
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static OutputStream m4214a(InputStream inputStream) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(new File(f6606m, f6604k));
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                return fileOutputStream;
            }
            fileOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4218b(InputStream inputStream) throws IOException {
        File file = new File(f6607n);
        long length = file.length();
        int iAvailable = inputStream.available();
        if (!file.exists() || length != iAvailable) {
            return false;
        }
        inputStream.close();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static void m4223e() {
        File[] fileArrListFiles = new File(f6606m).listFiles(new a());
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            file.delete();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m4222d(Context context) {
        f6606m = context.getFilesDir().getAbsolutePath();
        f6607n = f6606m + "/" + f6604k;
    }

    /* JADX INFO: renamed from: a */
    public static View m4213a(Context context, int i) {
        XmlResourceParser xml = m4211a().getXml(i);
        View viewInflate = null;
        if (!f6598e) {
            return LayoutInflater.from(context).inflate(xml, (ViewGroup) null);
        }
        try {
            int i2 = f6595a;
            if (i2 == -1) {
                i2 = 0;
            }
            viewInflate = LayoutInflater.from(new C3933ev(context, i2, C3934ew.class.getClassLoader())).inflate(xml, (ViewGroup) null);
        } finally {
            try {
            } finally {
            }
        }
        return viewInflate;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.ew$a */
    /* JADX INFO: compiled from: ServiceUtils.java */
    public static class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(C3934ew.f6601h);
            sb.append(C3934ew.f6603j);
            return str.startsWith(C3934ew.f6600g) && !str.endsWith(sb.toString());
        }
    }
}
