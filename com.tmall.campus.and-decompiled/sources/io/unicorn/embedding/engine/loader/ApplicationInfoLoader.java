package io.unicorn.embedding.engine.loader;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
final class ApplicationInfoLoader {
    @NonNull
    private static ApplicationInfo getApplicationInfo(@NonNull Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    public static FlutterApplicationInfo load(@NonNull Context context) {
        return new FlutterApplicationInfo(getApplicationInfo(context).nativeLibraryDir);
    }
}
