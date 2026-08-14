package io.unicorn.util;

import android.content.Context;

/* JADX INFO: loaded from: classes8.dex */
public final class PathUtils {
    public static String getFilesDir(Context context) {
        return context.getFilesDir().getPath();
    }

    public static String getCacheDirectory(Context context) {
        return context.getCodeCacheDir().getPath();
    }
}
