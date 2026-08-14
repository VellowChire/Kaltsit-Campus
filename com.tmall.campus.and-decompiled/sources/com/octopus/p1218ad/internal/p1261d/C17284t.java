package com.octopus.p1218ad.internal.p1261d;

import android.content.Context;
import android.os.Environment;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.io.File;
import p007cj.mobile.utils.videocache.StorageUtils;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.t */
/* JADX INFO: compiled from: StorageUtils.java */
/* JADX INFO: loaded from: classes6.dex */
final class C17284t {
    /* JADX INFO: renamed from: a */
    public static File m75318a(Context context) {
        return new File(m75319a(context, true), StorageUtils.INDIVIDUAL_DIR_NAME);
    }

    /* JADX INFO: renamed from: a */
    private static File m75319a(Context context, boolean z) {
        String externalStorageState;
        try {
            externalStorageState = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            externalStorageState = "";
        }
        File fileM75320b = (z && "mounted".equals(externalStorageState)) ? m75320b(context) : null;
        if (fileM75320b == null) {
            fileM75320b = context.getCacheDir();
        }
        if (fileM75320b != null) {
            return fileM75320b;
        }
        String str = "/data/data/" + context.getPackageName() + "/cache/";
        C17238f.m75101d(C17238f.f63752u, "Can't define system cache directory! '" + str + "%s' will be used.");
        return new File(str);
    }

    /* JADX INFO: renamed from: b */
    private static File m75320b(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), MUSConfig.ANDROID), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        C17238f.m75101d(C17238f.f63752u, "Unable to create external cache directory");
        return null;
    }
}
