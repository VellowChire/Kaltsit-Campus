package com.anythink.core.common.p202v;

import android.text.TextUtils;
import android.webkit.URLUtil;
import java.io.File;
import java.net.URL;

/* JADX INFO: renamed from: com.anythink.core.common.v.aj */
/* JADX INFO: loaded from: classes2.dex */
public class C5179aj {

    /* JADX INFO: renamed from: a */
    private static final String f17572a = "aj";

    /* JADX INFO: renamed from: a */
    private static String m14353a(String str) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? str : new URL(str).getPath();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m14354a(String str, String str2) {
        try {
            File canonicalFile = new File(str).getCanonicalFile();
            File canonicalFile2 = new File(str2).getCanonicalFile();
            if (canonicalFile.exists() && canonicalFile2.exists()) {
                return canonicalFile.getPath().startsWith(canonicalFile2.getPath());
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
