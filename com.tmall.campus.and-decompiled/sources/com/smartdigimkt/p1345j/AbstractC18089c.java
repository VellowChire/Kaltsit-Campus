package com.smartdigimkt.p1345j;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.smartdigimkt.p1300c.AbstractC17571i;
import com.smartdigimkt.p1440y2.C19229g;
import java.io.File;
import java.util.UUID;

/* JADX INFO: renamed from: com.smartdigimkt.j.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18089c {
    /* JADX INFO: renamed from: a */
    public static File m77176a(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, UUID.randomUUID() + "");
        if (file2.exists()) {
            file2.delete();
        }
        if (!file2.mkdirs()) {
            return null;
        }
        file2.delete();
        return file.getAbsoluteFile();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m77179b() {
        File fileM77176a;
        if (m77175a() == null) {
            return null;
        }
        Context contextM77175a = m77175a();
        if (contextM77175a == null) {
            fileM77176a = null;
        } else {
            try {
                if (contextM77175a.getPackageManager().checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", contextM77175a.getPackageName()) == 0) {
                    long availableBlocks = 0;
                    if ("mounted".equals(Environment.getExternalStorageState())) {
                        try {
                            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                            availableBlocks = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
                        } catch (Error unused) {
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    if (availableBlocks > 104857600 && Build.VERSION.SDK_INT <= 28) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(Environment.getExternalStorageDirectory().getAbsolutePath());
                        String str = File.separator;
                        sb.append(str);
                        sb.append(Environment.DIRECTORY_DOWNLOADS);
                        sb.append(str);
                        sb.append("sdm_myoffer_download");
                        fileM77176a = m77176a(new File(sb.toString()));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (fileM77176a == null) {
            try {
                File externalFilesDir = m77175a().getExternalFilesDir(null);
                if (externalFilesDir != null && (fileM77176a = m77176a(externalFilesDir)) != null) {
                    fileM77176a = new File(fileM77176a, "sdm_myoffer_download");
                }
            } catch (Throwable unused2) {
            }
        }
        if (fileM77176a == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m77175a().getFilesDir().getAbsoluteFile());
            fileM77176a = new File(AbstractC17571i.m76523a(sb2, File.separator, "sdm_myoffer_download"));
        }
        return fileM77176a.getAbsolutePath();
    }

    /* JADX INFO: renamed from: a */
    public static String m77178a(String str) {
        String strM76523a;
        StringBuilder sb = new StringBuilder();
        String strM77179b = m77179b();
        if (strM77179b != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM77179b);
            strM76523a = AbstractC17571i.m76523a(sb2, File.separator, str);
        } else {
            strM76523a = null;
        }
        return AbstractC17571i.m76523a(sb, strM76523a, ".apk");
    }

    /* JADX INFO: renamed from: a */
    public static String m77177a(int i, String str) {
        return str + "_" + i;
    }

    /* JADX INFO: renamed from: a */
    public static Context m77175a() {
        try {
            return C19229g.m78213f().m78225d().getApplicationContext();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
