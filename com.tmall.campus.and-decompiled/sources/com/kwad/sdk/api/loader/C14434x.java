package com.kwad.sdk.api.loader;

import android.text.TextUtils;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.x */
/* JADX INFO: loaded from: classes5.dex */
final class C14434x {
    /* JADX INFO: renamed from: k */
    public static boolean m66561k(File file) {
        return file != null && file.exists() && file.length() > 0 && file.getName().endsWith(".apk");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m66560a(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase().equals(C14435y.getFileMD5(file).toLowerCase());
    }
}
