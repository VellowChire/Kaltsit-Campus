package com.octopus.p1218ad.p1232d.p1256b;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* JADX INFO: renamed from: com.octopus.ad.d.b.h */
/* JADX INFO: compiled from: OctopusStorageUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17179h {
    /* JADX INFO: renamed from: a */
    public static File m74460a(Context context) {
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
}
