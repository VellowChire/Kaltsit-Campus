package android.taobao.windvane.file;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class WVFileUtils {
    public static String sAuthority;

    public static Uri getFileUri(Context context, File file) {
        if (file != null && context != null) {
            try {
                if (context.getApplicationInfo().targetSdkVersion >= 24) {
                    String str = sAuthority;
                    if (TextUtils.isEmpty(str)) {
                        str = context.getPackageName() + ".interactProvider";
                    }
                    return FileProvider.getUriForFile(context, str, file);
                }
                return Uri.fromFile(file);
            } catch (Throwable th) {
                TaoLog.m25w("WVUtils", "Failed to get file uri:" + th.getMessage());
            }
        }
        return null;
    }
}
