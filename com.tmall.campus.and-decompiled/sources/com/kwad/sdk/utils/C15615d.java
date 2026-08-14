package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.kwad.sdk.utils.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15615d {
    /* JADX INFO: renamed from: cM */
    public static boolean m71333cM(@NonNull Context context) {
        try {
            if (context.getApplicationInfo().targetSdkVersion >= 29 && Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy()) {
                if (!C15579be.useStoragePermissionDisable()) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }
}
