package com.kwad.sdk.api.loader;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.kwad.sdk.api.C14395a;
import com.kwad.sdk.api.p1082a.AbstractRunnableC14397b;
import com.kwad.sdk.api.p1082a.C14396a;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.j */
/* JADX INFO: loaded from: classes5.dex */
final class C14420j {
    private static File aIg;
    private static final String aIh;

    static {
        aIh = m66477Ev() ? "dynamic_apk" : "dynamic.apk";
    }

    /* JADX INFO: renamed from: Ev */
    private static boolean m66477Ev() {
        int i = Build.VERSION.SDK_INT;
        return i == 30 || i == 31 || i == 32;
    }

    /* JADX INFO: renamed from: i */
    private static File m66480i(File file) {
        if (file.exists() && file.isFile()) {
            file.delete();
        }
        if (file.exists() && file.isDirectory()) {
            return file;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        if ((file.exists() && file.isDirectory()) || !C14395a.f59571pe.booleanValue()) {
            return file;
        }
        throw new RuntimeException("Can not ensureDir:" + file);
    }

    /* JADX INFO: renamed from: br */
    private static File m66478br(Context context) {
        if (aIg == null) {
            aIg = m66480i(new File(context.getApplicationInfo().dataDir, "ksad_dynamic"));
        }
        return aIg;
    }

    /* JADX INFO: renamed from: v */
    public static File m66482v(Context context, String str) {
        return new File(m66478br(context), "dynamic-" + System.currentTimeMillis() + "-" + str + ".apk");
    }

    /* JADX INFO: renamed from: w */
    public static String m66483w(Context context, String str) {
        return m66480i(new File(m66478br(context), "apk-" + str)).getPath();
    }

    /* JADX INFO: renamed from: x */
    public static File m66484x(Context context, String str) {
        return m66480i(new File(m66478br(context), "apk-" + str));
    }

    /* JADX INFO: renamed from: y */
    public static String m66485y(Context context, String str) {
        return new File(m66483w(context, str), aIh).getPath();
    }

    /* JADX INFO: renamed from: z */
    public static String m66486z(Context context, String str) {
        return m66480i(new File(m66483w(context, str), "dex")).getPath();
    }

    /* JADX INFO: renamed from: A */
    public static String m66475A(Context context, String str) {
        return m66480i(new File(m66483w(context, str), "libs")).getPath();
    }

    /* JADX INFO: renamed from: h */
    public static void m66479h(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                m66479h(file2);
            }
        }
        file.delete();
    }

    /* JADX INFO: renamed from: j */
    public static void m66481j(File file) {
        try {
            m66479h(file);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: B */
    public static void m66476B(final Context context, final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C14396a.m66372a(new AbstractRunnableC14397b() { // from class: com.kwad.sdk.api.loader.j.1
            @Override // com.kwad.sdk.api.p1082a.AbstractRunnableC14397b
            public final void doTask() {
                try {
                    File[] fileArrListFiles = C14420j.m66484x(context, str).getParentFile().listFiles();
                    if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                        return;
                    }
                    for (File file : fileArrListFiles) {
                        if (C14419i.m66467N(str, file.getName().substring(file.getName().indexOf("-") + 1))) {
                            C14420j.m66479h(file);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        });
    }
}
