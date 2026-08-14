package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import com.taobao.android.weex_framework.module.builtin.WXStorageModule;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* JADX INFO: renamed from: com.amap.api.col.3l.gk */
/* JADX INFO: compiled from: FileStorageModel.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3976gk {

    /* JADX INFO: renamed from: a */
    public static final String f7057a = C3957fs.m4543c("SYmFja3Vwcw");

    /* JADX INFO: renamed from: b */
    public static final String f7058b = C3957fs.m4543c("SLmFkaXU");

    /* JADX INFO: renamed from: c */
    public static final String f7059c = C3957fs.m4543c("JIw");

    /* JADX INFO: renamed from: a */
    public static synchronized void m4721a(Context context, String str, String str2) {
        FileChannel channel;
        RandomAccessFile randomAccessFile;
        if (context != null) {
            if (context.checkCallingOrSelfPermission(C3957fs.m4543c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX0VYVEVSTkFMX1NUT1JBR0U=")) == 0 && context.checkCallingOrSelfPermission(C3957fs.m4543c("EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfRVhURVJOQUxfU1RPUkFHRQ==")) == 0) {
                String strM4720a = m4720a(context);
                if (TextUtils.isEmpty(strM4720a)) {
                    return;
                }
                String str3 = str + f7059c + str2;
                File file = new File(strM4720a + File.separator + f7057a);
                File file2 = new File(file, f7058b);
                FileLock fileLockTryLock = null;
                try {
                    if (!file.exists() || file.isDirectory()) {
                        file.mkdirs();
                    }
                    file2.createNewFile();
                    randomAccessFile = new RandomAccessFile(file2, "rws");
                    try {
                        channel = randomAccessFile.getChannel();
                    } catch (Throwable unused) {
                        channel = null;
                    }
                } catch (Throwable unused2) {
                    channel = null;
                    randomAccessFile = null;
                }
                try {
                    fileLockTryLock = channel.tryLock();
                    if (fileLockTryLock != null) {
                        channel.write(ByteBuffer.wrap(str3.getBytes("UTF-8")));
                    }
                    if (fileLockTryLock != null) {
                        try {
                            fileLockTryLock.release();
                        } catch (IOException unused3) {
                        }
                    }
                    try {
                        channel.close();
                    } catch (IOException unused4) {
                    }
                    try {
                        randomAccessFile.close();
                    } catch (Throwable unused5) {
                    }
                } catch (Throwable unused6) {
                    if (fileLockTryLock != null) {
                        try {
                            fileLockTryLock.release();
                        } catch (IOException unused7) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused8) {
                        }
                    }
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Throwable unused9) {
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4720a(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || (context.getApplicationInfo().targetSdkVersion >= 30 && i >= 30)) {
            return context.getApplicationContext().getExternalFilesDir("").getAbsolutePath();
        }
        StorageManager storageManager = (StorageManager) context.getSystemService(WXStorageModule.NAME);
        try {
            Class<?> cls = Class.forName(C3957fs.m4543c("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = storageManager.getClass().getMethod(C3957fs.m4543c("FZ2V0Vm9sdW1lTGlzdA"), new Class[0]);
            Method method2 = cls.getMethod(C3957fs.m4543c("ZZ2V0UGF0aA"), new Class[0]);
            Method method3 = cls.getMethod(C3957fs.m4543c("AaXNSZW1vdmFibGUK"), new Class[0]);
            Object objInvoke = method.invoke(storageManager, new Object[0]);
            int length = Array.getLength(objInvoke);
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = Array.get(objInvoke, i2);
                String str = (String) method2.invoke(obj, new Object[0]);
                if (!((Boolean) method3.invoke(obj, new Object[0])).booleanValue()) {
                    return str;
                }
            }
            return null;
        } catch (Throwable unused) {
            return Environment.getExternalStorageDirectory().getAbsolutePath();
        }
    }
}
