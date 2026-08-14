package com.octopus.p1218ad.p1232d.p1256b;

import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import android.widget.Toast;
import java.io.File;

/* JADX INFO: renamed from: com.octopus.ad.d.b.c */
/* JADX INFO: compiled from: FileUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17174c {
    /* JADX INFO: renamed from: a */
    public static final File m74442a(Context context) {
        File fileM74445b = m74445b(context);
        if (fileM74445b == null) {
            return null;
        }
        File file = new File(fileM74445b.getPath() + "/Octopus/download/");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: a */
    public static void m74443a(Context context, String str) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(268435456);
                context.startActivity(launchIntentForPackage);
            }
        } catch (Exception unused) {
            Toast.makeText(context, "启动失败:" + str, 1).show();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m74444a(String str) {
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    /* JADX INFO: renamed from: b */
    public static File m74445b(Context context) {
        if (context == null) {
            return null;
        }
        try {
            File externalFilesDir = ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalFilesDir(null) : null;
            return externalFilesDir == null ? context.getFilesDir() : externalFilesDir;
        } catch (Exception unused) {
            return context.getFilesDir();
        }
    }

    /* JADX INFO: renamed from: c */
    public static File m74446c(Context context) {
        File externalCacheDir = ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalCacheDir() : null;
        return externalCacheDir == null ? context.getCacheDir() : externalCacheDir;
    }
}
