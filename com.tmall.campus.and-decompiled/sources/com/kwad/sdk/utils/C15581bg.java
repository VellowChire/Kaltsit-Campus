package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.core.p1107d.C14994c;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bg */
/* JADX INFO: loaded from: classes5.dex */
public final class C15581bg {
    private static String bqd;
    private static File bqe;

    /* JADX INFO: renamed from: Wm */
    private static boolean m71137Wm() {
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                return true;
            }
            return !Environment.isExternalStorageRemovable();
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            return false;
        }
    }

    /* JADX INFO: renamed from: ed */
    private static String m71138ed(Context context) {
        if (!TextUtils.isEmpty(bqd)) {
            return bqd;
        }
        String path = null;
        if (m71137Wm()) {
            try {
                File externalFilesDir = context.getExternalFilesDir(null);
                if (externalFilesDir != null) {
                    path = externalFilesDir.getPath();
                }
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        if (TextUtils.isEmpty(path)) {
            path = context.getFilesDir().getPath();
        }
        String str = path + File.separator + "ksadsdk";
        bqd = str;
        return str;
    }

    /* JADX INFO: renamed from: ee */
    public static File m71139ee(Context context) {
        File file = bqe;
        if (file != null) {
            return file;
        }
        String path = null;
        if (m71137Wm()) {
            try {
                File externalCacheDir = context.getExternalCacheDir();
                if (externalCacheDir != null) {
                    path = externalCacheDir.getPath();
                }
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        if (TextUtils.isEmpty(path)) {
            path = context.getCacheDir().getPath();
        }
        File file2 = new File(path + File.separator + "ksadsdk");
        bqe = file2;
        if (!file2.exists()) {
            bqe.mkdirs();
        }
        return bqe;
    }

    /* JADX INFO: renamed from: ef */
    public static File m71140ef(Context context) {
        File file = new File(m71138ed(context) + File.separator + "Download");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: eg */
    public static File m71141eg(Context context) {
        File file = new File(m71138ed(context) + File.separator + "downloadFileSync/.temp");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: eh */
    public static File m71142eh(Context context) {
        String strM71138ed;
        if (C14250a.f59543pe.booleanValue()) {
            strM71138ed = m71138ed(context);
        } else {
            strM71138ed = context.getFilesDir().getAbsolutePath() + File.separator + "ksadsdk";
        }
        return new File(strM71138ed + File.separator + "ksadlog");
    }

    /* JADX INFO: renamed from: ei */
    public static String m71143ei(Context context) {
        File filesDir;
        if (context == null || (filesDir = context.getFilesDir()) == null) {
            return "";
        }
        return filesDir.getPath() + File.separator + "ksadsdk";
    }

    public static String getTkJsRootDir(Context context) {
        if (context == null) {
            return "";
        }
        return m71143ei(context) + File.separator + "ksad/download/js";
    }

    public static String getTkJsFileDir(Context context, String str) {
        if (context == null) {
            return "";
        }
        String strM71143ei = m71143ei(context);
        StringBuilder sb = new StringBuilder();
        sb.append(strM71143ei);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("ksad/download/js");
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ej */
    public static String m71144ej(Context context) {
        return m71139ee(context).getPath() + "/cookie";
    }
}
