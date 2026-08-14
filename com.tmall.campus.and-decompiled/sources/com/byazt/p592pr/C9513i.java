package com.byazt.p592pr;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.permissions.PermissionConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: renamed from: com.byazt.pr.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 497, 73})
public class C9513i {

    /* JADX INFO: renamed from: a */
    public static String f42542a = null;

    /* JADX INFO: renamed from: dt */
    public static int f42543dt = 30;

    /* JADX INFO: renamed from: fo */
    public static int f42544fo = 8;

    /* JADX INFO: renamed from: g */
    public static int f42545g = 4;

    /* JADX INFO: renamed from: i */
    public static long f42546i = 15360;

    /* JADX INFO: renamed from: l */
    public static int f42547l = 32;

    /* JADX INFO: renamed from: mj */
    public static int f42548mj = 1;

    /* JADX INFO: renamed from: t */
    public static int f42549t = 1;

    /* JADX INFO: renamed from: vf */
    public static String f42550vf = "images";

    /* JADX INFO: renamed from: w */
    public static int f42551w = 0;

    /* JADX INFO: renamed from: y */
    public static int f42552y = 2;

    /* JADX INFO: renamed from: z */
    public static int f42553z = 16;

    /* JADX INFO: renamed from: vf */
    public static boolean m45498vf(Context context, String str) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr.length > 0) {
                for (String str2 : strArr) {
                    if (str.equals(str2)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static File m45493vf() {
        try {
            File file = new File(Environment.getExternalStorageDirectory(), Environment.DIRECTORY_DCIM + File.separator + f42550vf);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "JPG_Playable_Photo.jpg");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            f42542a = file2.getAbsolutePath();
            return file2;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static File m45494vf(String str) {
        try {
            File file = new File(Environment.getExternalStorageDirectory(), Environment.DIRECTORY_DCIM + File.separator + PictureMimeType.CAMERA);
            if (!file.exists()) {
                file.mkdirs();
            }
            Calendar calendar = Calendar.getInstance();
            File file2 = new File(file, (calendar.get(12) + "_" + calendar.get(13) + "_" + calendar.get(14)) + "_" + str);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            return file2;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m45491a(String str) {
        byte[] bArrDecode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    /* JADX INFO: renamed from: vf */
    public static File m45495vf(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            File fileM45494vf = m45494vf(str);
            if (fileM45494vf != null && fileM45494vf.exists()) {
                byte[] bArrDecode = Base64.decode(str2, 2);
                fileOutputStream = new FileOutputStream(fileM45494vf);
                try {
                    fileOutputStream.write(bArrDecode, 0, bArrDecode.length);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    try {
                        fileOutputStream.close();
                    } catch (IOException e) {
                        C8826qa.m41139vf(e);
                    }
                    return fileM45494vf;
                } catch (IOException unused) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            C8826qa.m41139vf(e2);
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e3) {
                            C8826qa.m41139vf(e3);
                        }
                    }
                    throw th;
                }
            }
            return null;
        } catch (IOException unused2) {
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m45497vf(Context context, int i) {
        boolean zM45498vf;
        boolean zM45498vf2;
        if (f42551w == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                zM45498vf = m45498vf(context, PermissionConfig.READ_MEDIA_IMAGES);
                zM45498vf2 = true;
            } else {
                zM45498vf = m45498vf(context, "android.permission.READ_EXTERNAL_STORAGE");
                zM45498vf2 = m45498vf(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean zM45498vf3 = m45498vf(context, "android.permission.CAMERA");
            boolean zM45498vf4 = m45498vf(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (zM45498vf && zM45498vf2) {
                f42551w |= f42548mj;
            }
            if (zM45498vf3 && packageManager.hasSystemFeature("android.hardware.camera")) {
                f42551w |= f42552y;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                f42551w |= f42545g;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                f42551w |= f42544fo;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                f42551w |= f42553z;
            }
            if (zM45498vf4 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                f42551w |= f42547l;
            }
        }
        return (f42551w & i) != 0;
    }

    @RequiresApi(api = 23)
    /* JADX INFO: renamed from: vf */
    public static boolean m45496vf(Context context) {
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33) {
            z = context.checkSelfPermission(PermissionConfig.READ_MEDIA_IMAGES) == 0;
        } else {
            z = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
            if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                z2 = false;
            }
            return !z2 && z;
        }
        z2 = true;
        if (z2) {
        }
    }

    @RequiresApi(api = 23)
    /* JADX INFO: renamed from: a */
    public static boolean m45492a(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }
}
