package com.taobao.accs.utl.syncps;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.aranger.ARanger;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes6.dex */
public class SyncChannelSwitch {
    public static final String FILE_CONN_SERVICES = "conn_services.lock";
    public static final String FILE_SCS = "scs.lock";
    private static final String TAG = "SyncChannelSwitch";
    private static Context mContext;

    public static String getOrSetValueInProcessLock(Context context, String str, String str2) {
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock;
        FileLock fileLock = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            randomAccessFile = new RandomAccessFile(new File(context.getDir("accs", 0), str), "rw");
        } catch (Throwable th) {
            th = th;
            randomAccessFile = null;
        }
        try {
            fileLockLock = randomAccessFile.getChannel().lock();
        } catch (Throwable th2) {
            th = th2;
            try {
                ALog.m78455e(TAG, "getChannelEnabledImpl", th, new Object[0]);
                if (0 != 0) {
                    try {
                        fileLock.release();
                    } catch (IOException unused) {
                    }
                }
                if (randomAccessFile != null) {
                }
                return str2;
            } finally {
            }
        }
        if (UtilityImpl.isMainProcessAlive(context) && UtilityImpl.isChannelProcessAlive(context)) {
            String str3 = read(context, randomAccessFile);
            ALog.m78456e(TAG, "read from", FileSchemeHandler.SCHEME, str, "val", str3);
            if (fileLockLock != null) {
                try {
                    fileLockLock.release();
                } catch (IOException unused2) {
                }
            }
            try {
                randomAccessFile.close();
            } catch (IOException unused3) {
            }
            return str3;
        }
        if (!UtilityImpl.isMainProcess(context) && !UtilityImpl.isChannelProcess(context)) {
            String str4 = read(context, randomAccessFile);
            if (fileLockLock != null) {
                try {
                    fileLockLock.release();
                } catch (IOException unused4) {
                }
            }
            try {
                randomAccessFile.close();
            } catch (IOException unused5) {
            }
            return str4;
        }
        ALog.m78456e(TAG, "write to", FileSchemeHandler.SCHEME, str, "val", str2);
        write(context, randomAccessFile, str2);
        if (fileLockLock != null) {
            try {
                fileLockLock.release();
            } catch (IOException unused6) {
            }
        }
        try {
            randomAccessFile.close();
        } catch (IOException unused7) {
        }
        return str2;
    }

    private static String read(Context context, RandomAccessFile randomAccessFile) {
        checkContext(context);
        return readFromFile(randomAccessFile);
    }

    private static void write(Context context, RandomAccessFile randomAccessFile, String str) {
        checkContext(context);
        saveToFile(randomAccessFile, str);
    }

    private static void checkContext(Context context) {
        if (mContext != null) {
            return;
        }
        if (context == null && (context = ARanger.getContext()) == null) {
            throw new NullPointerException("context is NULL");
        }
        mContext = context.getApplicationContext();
    }

    private static String readFromFile(RandomAccessFile randomAccessFile) {
        try {
            String line = randomAccessFile.readLine();
            ALog.m78457i(TAG, "readFromFile", "line", line);
            return line;
        } catch (Throwable th) {
            ALog.m78455e(TAG, "readFromFile", th, new Object[0]);
            return null;
        }
    }

    private static void saveToFile(RandomAccessFile randomAccessFile, String str) {
        try {
            randomAccessFile.setLength(0L);
            randomAccessFile.seek(0L);
            randomAccessFile.write(str.getBytes());
            ALog.m78457i(TAG, "saveToFile success", new Object[0]);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "saveToFile", th, new Object[0]);
        }
    }
}
