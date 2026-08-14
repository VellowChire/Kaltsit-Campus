package com.kwad.sdk.wrapper;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.sdk.wrapper.a */
/* JADX INFO: loaded from: classes5.dex */
final class C15656a {
    private static File aIg;

    /* JADX INFO: renamed from: i */
    private static File m71543i(File file) {
        if (file.exists() && file.isFile()) {
            file.delete();
        }
        if (file.exists() && file.isDirectory()) {
            return file;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.exists()) {
            file.isDirectory();
        }
        return file;
    }

    /* JADX INFO: renamed from: br */
    private static File m71542br(Context context) {
        if (aIg == null) {
            aIg = m71543i(new File(context.getApplicationInfo().dataDir, "ksad_dynamic"));
        }
        return aIg;
    }

    /* JADX INFO: renamed from: w */
    private static String m71544w(Context context, String str) {
        return m71543i(new File(m71542br(context), "apk-" + str)).getPath();
    }

    /* JADX INFO: renamed from: y */
    public static String m71545y(Context context, String str) {
        File file = new File(m71544w(context, str), "dynamic.apk");
        if (file.exists()) {
            return file.getPath();
        }
        return new File(m71544w(context, str), "dynamic_apk").getPath();
    }
}
