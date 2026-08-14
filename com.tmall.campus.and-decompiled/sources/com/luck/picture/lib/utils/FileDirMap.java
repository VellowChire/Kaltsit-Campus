package com.luck.picture.lib.utils;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class FileDirMap {
    private static final HashMap<Integer, String> dirMap = new HashMap<>();

    public static void init(Context context) {
        String path;
        String path2;
        String path3;
        if (ActivityCompatHelper.assertValidRequest(context)) {
            HashMap<Integer, String> map = dirMap;
            if (map.get(1) == null) {
                File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
                if (externalFilesDir != null && externalFilesDir.exists()) {
                    path3 = externalFilesDir.getPath();
                } else {
                    path3 = context.getCacheDir().getPath();
                }
                map.put(1, path3);
            }
            if (map.get(2) == null) {
                File externalFilesDir2 = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
                if (externalFilesDir2 != null && externalFilesDir2.exists()) {
                    path2 = externalFilesDir2.getPath();
                } else {
                    path2 = context.getCacheDir().getPath();
                }
                map.put(2, path2);
            }
            if (map.get(3) == null) {
                File externalFilesDir3 = context.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
                if (externalFilesDir3 != null && externalFilesDir3.exists()) {
                    path = externalFilesDir3.getPath();
                } else {
                    path = context.getCacheDir().getPath();
                }
                map.put(3, path);
            }
        }
    }

    public static String getFileDirPath(Context context, int i) {
        HashMap<Integer, String> map = dirMap;
        String str = map.get(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        init(context);
        return map.get(Integer.valueOf(i));
    }

    public static void clear() {
        dirMap.clear();
    }
}
