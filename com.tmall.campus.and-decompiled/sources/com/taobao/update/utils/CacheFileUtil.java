package com.taobao.update.utils;

import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public class CacheFileUtil {
    public static void deleteDir(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                deleteDir(file2);
            }
        }
        file.delete();
    }
}
