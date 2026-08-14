package com.kwad.sdk.crash.p1142a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15547ab;
import com.kwad.sdk.utils.C15637y;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.sdk.crash.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15261a {
    private static Context aWI;
    private static String bem;

    public static void init(@NonNull Context context, @Nullable String str) {
        aWI = context;
        bem = str;
        bem = C15637y.m71448T(context, "kwad_ex");
    }

    /* JADX INFO: renamed from: Qm */
    public static File m69592Qm() {
        File file;
        if (!TextUtils.isEmpty(bem)) {
            file = new File(bem);
        } else {
            Context contextM70789HD = aWI;
            if (contextM70789HD == null) {
                contextM70789HD = ServiceProvider.m70651Ud();
            }
            if (contextM70789HD == null) {
                try {
                    contextM70789HD = C15547ab.m70789HD();
                } catch (Throwable unused) {
                }
            }
            file = contextM70789HD != null ? new File(getDataDir(contextM70789HD), "kwad_ex") : null;
        }
        if (file != null && !file.exists()) {
            file.mkdir();
        }
        return file;
    }

    /* JADX INFO: renamed from: Qn */
    public static File m69593Qn() {
        return new File(m69592Qm(), "java_crash/dump");
    }

    private static File getDataDir(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return new File(context.getExternalFilesDir(null).getAbsolutePath());
        }
        File dataDir = context.getDataDir();
        if (dataDir != null) {
            return dataDir;
        }
        File file = new File(Environment.getDataDirectory().getPath() + "/data/" + context.getPackageName());
        if (file.exists()) {
            return file;
        }
        return new File("/data/data/" + context.getPackageName());
    }

    /* JADX INFO: renamed from: Qo */
    public static File m69594Qo() {
        return new File(m69592Qm(), "anr_log/dump");
    }

    /* JADX INFO: renamed from: Qp */
    public static File m69595Qp() {
        return new File(m69592Qm(), "native_crash_log/dump");
    }

    /* JADX INFO: renamed from: A */
    public static boolean m69591A(File file) {
        if (file == null) {
            return false;
        }
        return file.exists() || file.mkdirs();
    }
}
