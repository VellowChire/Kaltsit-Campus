package com.p1450ta.audid.utils;

import com.p1450ta.audid.upload.UtdidKeyFile;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes6.dex */
public class MutiProcessLock {
    public static FileChannel mChannel;
    public static FileLock mLock;
    public static File mLockFile;
    public static FileChannel mSyncUtdidChannel;
    public static File mSyncUtdidFile;
    public static FileLock mSyncUtdidLock;

    public static synchronized void lockUtdidFile() {
        try {
            UtdidLogger.m78448d();
            if (mLockFile == null) {
                mLockFile = new File(UtdidKeyFile.getFileLockPath());
            }
            if (!mLockFile.exists()) {
                try {
                    mLockFile.createNewFile();
                } catch (Exception unused) {
                    return;
                }
            }
            if (mChannel == null) {
                try {
                    mChannel = new RandomAccessFile(mLockFile, "rw").getChannel();
                } catch (Exception unused2) {
                    return;
                }
            }
            try {
                mLock = mChannel.lock();
            } catch (Throwable unused3) {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void releaseUtdidFile() {
        try {
            UtdidLogger.m78448d();
            FileLock fileLock = mLock;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    mLock = null;
                    throw th;
                }
                mLock = null;
            }
            FileChannel fileChannel = mChannel;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    mChannel = null;
                    throw th2;
                }
                mChannel = null;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static synchronized boolean trylockSyncUtdid() {
        try {
            UtdidLogger.m78448d();
            if (mSyncUtdidFile == null) {
                mSyncUtdidFile = new File(UtdidKeyFile.getSyncUtdidFileLockPath());
            }
            if (!mSyncUtdidFile.exists()) {
                try {
                    mSyncUtdidFile.createNewFile();
                } catch (Exception unused) {
                    return false;
                }
            }
            if (mSyncUtdidChannel == null) {
                try {
                    mSyncUtdidChannel = new RandomAccessFile(mSyncUtdidFile, "rw").getChannel();
                } catch (Exception unused2) {
                    return false;
                }
            }
            try {
                FileLock fileLockTryLock = mSyncUtdidChannel.tryLock();
                if (fileLockTryLock != null) {
                    mSyncUtdidLock = fileLockTryLock;
                    return true;
                }
            } catch (Throwable unused3) {
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void releaseSyncUtdid() {
        try {
            UtdidLogger.m78448d();
            FileLock fileLock = mSyncUtdidLock;
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (Exception unused) {
                } catch (Throwable th) {
                    mSyncUtdidLock = null;
                    throw th;
                }
                mSyncUtdidLock = null;
            }
            FileChannel fileChannel = mSyncUtdidChannel;
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (Exception unused2) {
                } catch (Throwable th2) {
                    mSyncUtdidChannel = null;
                    throw th2;
                }
                mSyncUtdidChannel = null;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
