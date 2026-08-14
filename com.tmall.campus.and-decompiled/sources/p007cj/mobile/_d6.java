package p007cj.mobile;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _d6 {
    /* JADX INFO: renamed from: _a */
    public static File m553_a(Context context, String str) {
        try {
            File file = new File(m554_a(context));
            if (!file.exists()) {
                file.mkdirs();
            }
            if (TextUtils.isEmpty(str)) {
                str = String.valueOf(System.currentTimeMillis());
            }
            return new File(m554_a(context), str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static String m554_a(Context context) {
        return context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS) + File.separator + "ptg_download_dir";
    }

    /* JADX INFO: renamed from: _a */
    public static String m555_a(String str, String str2) {
        return C1973_a.m1220_c(str) + str2;
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m556_a(File file) {
        return file != null && file.exists() && file.length() > 0;
    }
}
