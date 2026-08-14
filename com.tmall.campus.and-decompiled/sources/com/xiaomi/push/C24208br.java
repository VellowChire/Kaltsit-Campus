package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.manager.C24093a;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;

/* JADX INFO: renamed from: com.xiaomi.push.br */
/* JADX INFO: loaded from: classes8.dex */
public class C24208br {
    /* JADX INFO: renamed from: a */
    public static String m84210a() {
        return Build.VERSION.RELEASE + "-" + Build.VERSION.INCREMENTAL;
    }

    /* JADX INFO: renamed from: a */
    public static String m84211a(Context context) {
        String strM84218a = C24211bu.m84216a(context).m84218a("sp_client_report_status", "sp_client_report_key", "");
        if (!TextUtils.isEmpty(strM84218a)) {
            return strM84218a;
        }
        String strM84193a = C24204bn.m84193a(20);
        C24211bu.m84216a(context).m84220a("sp_client_report_status", "sp_client_report_key", strM84193a);
        return strM84193a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011f  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m84212a(Context context, String str, String str2) throws Throwable {
        File file;
        RandomAccessFile randomAccessFile;
        Exception e;
        File externalFilesDir = context.getExternalFilesDir(str2);
        if (externalFilesDir != null) {
            if (!externalFilesDir.exists()) {
                externalFilesDir.mkdirs();
            }
            File externalFilesDir2 = context.getExternalFilesDir(str);
            if (externalFilesDir2 != null) {
                if (!externalFilesDir2.exists()) {
                    externalFilesDir2.mkdirs();
                    return;
                }
                File[] fileArrListFiles = externalFilesDir2.listFiles(new C24209bs());
                if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                FileLock fileLockLock = null;
                File file2 = null;
                RandomAccessFile randomAccessFile2 = null;
                for (File file3 : fileArrListFiles) {
                    if (file3 != null) {
                        try {
                        } catch (Exception e2) {
                            file = file2;
                            randomAccessFile = randomAccessFile2;
                            e = e2;
                        } catch (Throwable th) {
                            th = th;
                        }
                        if (TextUtils.isEmpty(file3.getAbsolutePath())) {
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e3) {
                                    AbstractC24090b.m83713a(e3);
                                }
                            }
                            C24532z.m86369a(randomAccessFile2);
                            if (file2 == null) {
                                file2.delete();
                            }
                        } else {
                            file = new File(file3.getAbsolutePath() + ".lock");
                            try {
                                C24532z.m86374a(file);
                                randomAccessFile = new RandomAccessFile(file, "rw");
                                try {
                                    try {
                                        fileLockLock = randomAccessFile.getChannel().lock();
                                        File file4 = new File(externalFilesDir.getAbsolutePath() + File.separator + file3.getName() + jCurrentTimeMillis);
                                        try {
                                            C24532z.m86376b(file3, file4);
                                        } catch (IOException e4) {
                                            e4.printStackTrace();
                                            file3.delete();
                                            file4.delete();
                                        }
                                        file3.delete();
                                        if (fileLockLock != null && fileLockLock.isValid()) {
                                            try {
                                                fileLockLock.release();
                                            } catch (IOException e5) {
                                                AbstractC24090b.m83713a(e5);
                                            }
                                        }
                                        C24532z.m86369a(randomAccessFile);
                                    } catch (Exception e6) {
                                        e = e6;
                                        AbstractC24090b.m83713a(e);
                                        if (fileLockLock != null && fileLockLock.isValid()) {
                                            try {
                                                fileLockLock.release();
                                            } catch (IOException e7) {
                                                AbstractC24090b.m83713a(e7);
                                            }
                                        }
                                        C24532z.m86369a(randomAccessFile);
                                        if (file != null) {
                                        }
                                        randomAccessFile2 = randomAccessFile;
                                        file2 = file;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    randomAccessFile2 = randomAccessFile;
                                    file2 = file;
                                    if (fileLockLock != null && fileLockLock.isValid()) {
                                        try {
                                            fileLockLock.release();
                                        } catch (IOException e8) {
                                            AbstractC24090b.m83713a(e8);
                                        }
                                    }
                                    C24532z.m86369a(randomAccessFile2);
                                    if (file2 == null) {
                                        throw th;
                                    }
                                    file2.delete();
                                    throw th;
                                }
                            } catch (Exception e9) {
                                randomAccessFile = randomAccessFile2;
                                e = e9;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            file.delete();
                            randomAccessFile2 = randomAccessFile;
                            file2 = file;
                        }
                    } else {
                        if (fileLockLock != null) {
                            fileLockLock.release();
                        }
                        C24532z.m86369a(randomAccessFile2);
                        if (file2 == null) {
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m84213a(Context context, String str) {
        File file = new File(str);
        long maxFileLength = C24093a.m83721a(context).m83729a().getMaxFileLength();
        if (!file.exists()) {
            C24532z.m86374a(file);
            return true;
        }
        try {
            if (file.length() <= maxFileLength) {
                return true;
            }
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
        }
        return false;
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: a */
    public static byte[] m84214a(String str) {
        byte[] bArrCopyOf = Arrays.copyOf(C24201bk.m84183a(str), 16);
        bArrCopyOf[0] = 68;
        bArrCopyOf[15] = 84;
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: a */
    public static File[] m84215a(Context context, String str) {
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir != null) {
            return externalFilesDir.listFiles(new C24210bt());
        }
        return null;
    }
}
