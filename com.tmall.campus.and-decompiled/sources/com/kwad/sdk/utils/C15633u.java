package com.kwad.sdk.utils;

import com.kwad.sdk.core.p1107d.C14994c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.kwad.sdk.utils.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C15633u {
    /* JADX INFO: renamed from: e */
    public static void m71434e(File file, File file2) {
        if (file.exists() && file.isDirectory()) {
            if (file2.exists()) {
                m71431O(file2);
            }
            if (file2.mkdirs()) {
                m71433a(file, file2, new int[]{0}, m71432P(file));
                m71431O(file);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m71433a(File file, File file2, int[] iArr, int i) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file3 : fileArrListFiles) {
            C14994c.m68247d("DirectoryMover", "moveDirectoryContents file " + file3.getAbsolutePath());
            File file4 = new File(file2, file3.getName());
            if (file3.isDirectory()) {
                if (!file4.mkdirs()) {
                    C14994c.m68247d("DirectoryMover", "无法创建目录: " + file4.getAbsolutePath());
                }
                m71433a(file3, file4, iArr, i);
                if (!file3.delete()) {
                    C14994c.m68247d("DirectoryMover", "无法删除目录: " + file3.getAbsolutePath());
                }
            } else {
                if (!m71435f(file3, file4)) {
                    C14994c.m68247d("DirectoryMover", "无法移动文件: " + file3.getAbsolutePath());
                }
                iArr[0] = iArr[0] + 1;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static boolean m71435f(File file, File file2) {
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                FileChannel channel2 = new FileOutputStream(file2).getChannel();
                try {
                    channel2.transferFrom(channel, 0L, channel.size());
                    boolean zDelete = file.delete();
                    channel2.close();
                    channel.close();
                    return zDelete;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: O */
    private static boolean m71431O(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (!m71431O(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: P */
    private static int m71432P(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return 0;
        }
        int iM71432P = 0;
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                iM71432P++;
            } else if (file2.isDirectory()) {
                iM71432P += m71432P(file2);
            }
        }
        return iM71432P;
    }
}
