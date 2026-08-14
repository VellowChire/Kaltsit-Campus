package com.kuaishou.weapon.p887p0;

import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.File;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.dl */
/* JADX INFO: loaded from: classes5.dex */
public class C12989dl {
    /* JADX INFO: renamed from: a */
    public static boolean m58543a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m58542a(new File(str));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m58542a(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead() && file.length() > 0;
    }

    /* JADX INFO: renamed from: b */
    public static void m58545b(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length > 0) {
            for (File file2 : fileArrListFiles) {
                if (!file2.isDirectory()) {
                    file2.delete();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m58547c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        m58547c(file2.getAbsolutePath());
                    } else {
                        file2.delete();
                    }
                }
            }
            file.delete();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m58544a(String str, String str2) {
        if (str == null || TextUtils.isEmpty(str) || str2 == null || TextUtils.isEmpty(str2) || !m58543a(str)) {
            return false;
        }
        try {
            Runtime.getRuntime().exec("chmod " + str2 + TextNode.PADDING_TEXT + str + "\n").waitFor();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m58541a(String str, Boolean bool) {
        if (bool.booleanValue()) {
            m58544a("771", new File(str).getParentFile().getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m58546b(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String[] strArrSplit = str.split("\\.");
                String[] strArrSplit2 = str2.split("\\.");
                for (int i = 0; i < strArrSplit.length && i < strArrSplit2.length; i++) {
                    int iIntValue = Integer.valueOf(strArrSplit[i]).intValue() - Integer.valueOf(strArrSplit2[i]).intValue();
                    if (iIntValue != 0) {
                        return iIntValue > 0;
                    }
                }
                if (strArrSplit.length > strArrSplit2.length) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
