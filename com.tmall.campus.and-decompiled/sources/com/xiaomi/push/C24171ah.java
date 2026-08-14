package com.xiaomi.push;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.ah */
/* JADX INFO: loaded from: classes8.dex */
public class C24171ah {
    /* JADX INFO: renamed from: a */
    public static boolean m84024a(Context context, String str, long j) throws Throwable {
        RandomAccessFile randomAccessFile;
        if (!C24318g.m84973c(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            return true;
        }
        FileLock fileLockLock = null;
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), "lcfp.lock");
                C24532z.m86374a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    fileLockLock = randomAccessFile.getChannel().lock();
                    boolean zM84025b = m84025b(context, str, j);
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    C24532z.m86369a(randomAccessFile);
                    return zM84025b;
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused2) {
                        }
                    }
                    C24532z.m86369a(randomAccessFile);
                    return true;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0 && fileLockLock.isValid()) {
                    try {
                        fileLockLock.release();
                    } catch (IOException unused3) {
                    }
                }
                C24532z.m86369a((Closeable) null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            randomAccessFile = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                fileLockLock.release();
            }
            C24532z.m86369a((Closeable) null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3 A[Catch: all -> 0x00e3, IOException -> 0x00e6, LOOP:0: B:40:0x00cd->B:42:0x00d3, LOOP_END, TRY_LEAVE, TryCatch #9 {IOException -> 0x00e6, all -> 0x00e3, blocks: (B:39:0x00c9, B:40:0x00cd, B:42:0x00d3), top: B:65:0x00c9 }] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m84025b(Context context, String str, long j) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2;
        Iterator it;
        File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), "lcfp");
        ArrayList arrayList = new ArrayList();
        String str2 = str + SymbolExpUtil.SYMBOL_COLON + context.getPackageName() + SymbolExpUtil.SYMBOL_COMMA + System.currentTimeMillis();
        if (file.exists()) {
            try {
                bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            String[] strArrSplit = line.split(SymbolExpUtil.SYMBOL_COLON);
                            if (strArrSplit.length == 2) {
                                if (TextUtils.equals(strArrSplit[0], String.valueOf(str))) {
                                    String[] strArrSplit2 = strArrSplit[1].split(SymbolExpUtil.SYMBOL_COMMA);
                                    if (strArrSplit2.length == 2) {
                                        long j2 = Long.parseLong(strArrSplit2[1]);
                                        if (!TextUtils.equals(strArrSplit2[0], context.getPackageName()) && Math.abs(r2 - j2) < 1000 * j * 0.9f) {
                                            C24532z.m86369a(bufferedReader2);
                                            return false;
                                        }
                                    }
                                } else {
                                    arrayList.add(line);
                                }
                            }
                        } catch (Exception unused) {
                            arrayList.clear();
                            C24532z.m86369a(bufferedReader2);
                            arrayList.add(str2);
                            bufferedWriter2 = new BufferedWriter(new FileWriter(file));
                            try {
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                }
                                C24532z.m86369a(bufferedWriter2);
                            } catch (IOException e) {
                                e = e;
                                bufferedWriter = bufferedWriter2;
                                try {
                                    AbstractC24090b.m83718d(e.toString());
                                    C24532z.m86369a(bufferedWriter);
                                } catch (Throwable th) {
                                    th = th;
                                    C24532z.m86369a(bufferedWriter);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedWriter = bufferedWriter2;
                                C24532z.m86369a(bufferedWriter);
                                throw th;
                            }
                            return true;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = bufferedReader2;
                        C24532z.m86369a(bufferedReader);
                        throw th;
                    }
                }
            } catch (Exception unused2) {
                bufferedReader2 = null;
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
                C24532z.m86369a(bufferedReader);
                throw th;
            }
        } else if (!C24532z.m86374a(file)) {
            return true;
        }
        arrayList.add(str2);
        try {
            bufferedWriter2 = new BufferedWriter(new FileWriter(file));
            it = arrayList.iterator();
            while (it.hasNext()) {
                bufferedWriter2.write((String) it.next());
                bufferedWriter2.newLine();
                bufferedWriter2.flush();
            }
            C24532z.m86369a(bufferedWriter2);
        } catch (IOException e2) {
            e = e2;
            bufferedWriter = null;
        } catch (Throwable th5) {
            th = th5;
            bufferedWriter = null;
        }
        return true;
    }
}
