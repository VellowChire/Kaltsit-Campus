package com.alibaba.analytics.utils;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes2.dex */
public class MutiProcessLock {
    public static FileChannel fChannel;
    public static FileLock mLock;
    public static File mLockFile;

    public static synchronized boolean lock(Context context) {
        FileLock fileLockTryLock;
        if (context == null) {
            return true;
        }
        try {
            if (mLockFile == null) {
                mLockFile = new File(context.getFilesDir() + File.separator + "Analytics.Lock");
            }
            boolean zExists = mLockFile.exists();
            if (!zExists) {
                try {
                    zExists = mLockFile.createNewFile();
                } catch (IOException unused) {
                }
            }
            if (!zExists) {
                return true;
            }
            if (fChannel == null) {
                try {
                    fChannel = new RandomAccessFile(mLockFile, "rw").getChannel();
                } catch (Exception unused2) {
                    return false;
                }
            }
            try {
                fileLockTryLock = fChannel.tryLock();
                if (fileLockTryLock != null) {
                    mLock = fileLockTryLock;
                    return true;
                }
            } catch (Throwable unused3) {
                fileLockTryLock = null;
            }
            Log.d("TAG", "mLock:" + fileLockTryLock);
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void release() {
        try {
            FileLock fileLock = mLock;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                } catch (Throwable th) {
                    mLock = null;
                    throw th;
                }
                mLock = null;
            }
            FileChannel fileChannel = fChannel;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    fChannel = null;
                    throw th2;
                }
                fChannel = null;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
