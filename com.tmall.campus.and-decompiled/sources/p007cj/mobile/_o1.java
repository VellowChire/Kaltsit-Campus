package p007cj.mobile;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import p007cj.mobile.utils.videocache.StorageUtils;

/* JADX INFO: loaded from: classes.dex */
public final class _o1 {
    /* JADX INFO: renamed from: _a */
    public static File m1012_a(Context context) {
        File externalCacheDir = "mounted".equals(Environment.getExternalStorageState()) ? context.getExternalCacheDir() : null;
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        if (externalCacheDir == null) {
            StringBuilder sbM779_a = _ib.m779_a("/data/data/");
            sbM779_a.append(context.getPackageName());
            sbM779_a.append("/cache/");
            externalCacheDir = new File(sbM779_a.toString());
        }
        return new File(externalCacheDir, StorageUtils.INDIVIDUAL_DIR_NAME);
    }
}
