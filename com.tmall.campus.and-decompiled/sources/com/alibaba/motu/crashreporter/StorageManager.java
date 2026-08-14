package com.alibaba.motu.crashreporter;

import android.content.Context;
import com.alibaba.motu.tbrest.utils.StringUtils;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes2.dex */
public final class StorageManager {
    public final Context mContext;
    public final String mProcessName;
    public final File mProcessTombstoneDir;
    public final String mProcessTombstoneDirPath;
    public final File mTombstoneDir;
    public final String mTombstoneDirPath;

    public StorageManager(Context context, String str) {
        this.mContext = context;
        File dir = context.getDir("tombstone", 0);
        this.mTombstoneDir = dir;
        String absolutePath = dir.getAbsolutePath();
        this.mTombstoneDirPath = absolutePath;
        String str2 = absolutePath + File.separator + str;
        this.mProcessTombstoneDirPath = str2;
        File file = new File(str2);
        this.mProcessTombstoneDir = file;
        this.mProcessName = str;
        if (file.exists() && file.isFile()) {
            file.delete();
        }
        file.mkdirs();
    }

    public File getProcessTombstoneFile(String str) {
        if (!StringUtils.isBlank(str)) {
            String str2 = File.separator;
            if (!str.contains(str2)) {
                return new File(this.mProcessTombstoneDirPath + str2 + str);
            }
        }
        throw new IllegalArgumentException("file name can't not empty or contains " + File.separator);
    }

    public File[] listProcessTombstoneFiles(FileFilter fileFilter) {
        return this.mProcessTombstoneDir.listFiles(fileFilter);
    }
}
