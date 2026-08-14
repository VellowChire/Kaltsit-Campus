package com.xiaomi.clientreport.processor;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.data.C24091a;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.push.C24532z;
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
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.clientreport.processor.e */
/* JADX INFO: loaded from: classes8.dex */
public class C24106e {
    /* JADX INFO: renamed from: a */
    public static PerfClientReport m83765a(PerfClientReport perfClientReport, String str) {
        long[] jArrM83773a;
        if (perfClientReport == null || (jArrM83773a = m83773a(str)) == null) {
            return null;
        }
        perfClientReport.perfCounts = jArrM83773a[0];
        perfClientReport.perfLatencies = jArrM83773a[1];
        return perfClientReport;
    }

    /* JADX INFO: renamed from: a */
    public static PerfClientReport m83766a(String str) {
        PerfClientReport blankInstance = null;
        try {
            String[] strArrM83774a = m83774a(str);
            if (strArrM83774a == null || strArrM83774a.length < 4 || TextUtils.isEmpty(strArrM83774a[0]) || TextUtils.isEmpty(strArrM83774a[1]) || TextUtils.isEmpty(strArrM83774a[2]) || TextUtils.isEmpty(strArrM83774a[3])) {
                return null;
            }
            blankInstance = PerfClientReport.getBlankInstance();
            blankInstance.production = Integer.parseInt(strArrM83774a[0]);
            blankInstance.clientInterfaceId = strArrM83774a[1];
            blankInstance.reportType = Integer.parseInt(strArrM83774a[2]);
            blankInstance.code = Integer.parseInt(strArrM83774a[3]);
            return blankInstance;
        } catch (Exception unused) {
            AbstractC24090b.m83717c("parse per key error");
            return blankInstance;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m83767a(PerfClientReport perfClientReport) {
        return perfClientReport.production + "#" + perfClientReport.clientInterfaceId + "#" + perfClientReport.reportType + "#" + perfClientReport.code;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public static HashMap<String, String> m83768a(String str) throws Throwable {
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return map;
        }
        ?? r1 = 0;
        ?? length = 0;
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        ?? Split = line.split("%%%");
                        length = Split.length;
                        if (length >= 2) {
                            length = 0;
                            length = 0;
                            if (!TextUtils.isEmpty(Split[0]) && !TextUtils.isEmpty(Split[1])) {
                                length = Split[0];
                                map.put(length, Split[1]);
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        AbstractC24090b.m83713a(e);
                        C24532z.m86369a(bufferedReader);
                        r1 = bufferedReader;
                    } catch (Throwable th) {
                        th = th;
                        r1 = bufferedReader2;
                        C24532z.m86369a((Closeable) r1);
                        throw th;
                    }
                }
                C24532z.m86369a(bufferedReader2);
                r1 = length;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f7  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.BufferedReader, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<String> m83769a(Context context, String str) throws Throwable {
        File file;
        RandomAccessFile randomAccessFile;
        ?? bufferedReader;
        PerfClientReport perfClientReportM83765a;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str) || !new File(str).exists()) {
            return arrayList;
        }
        FileLock fileLock = null;
        try {
            file = new File(str + ".lock");
            try {
                C24532z.m86374a(file);
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    FileLock fileLockLock = randomAccessFile.getChannel().lock();
                    try {
                        bufferedReader = new BufferedReader(new FileReader(str));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                String[] strArrSplit = line.split("%%%");
                                if (strArrSplit.length >= 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1]) && (perfClientReportM83765a = m83765a(m83766a(strArrSplit[0]), strArrSplit[1])) != null) {
                                    arrayList.add(perfClientReportM83765a.toJsonString());
                                }
                            } catch (Exception e) {
                                e = e;
                                fileLock = fileLockLock;
                                bufferedReader = bufferedReader;
                                try {
                                    AbstractC24090b.m83713a(e);
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException e2) {
                                            AbstractC24090b.m83713a(e2);
                                        }
                                    }
                                    C24532z.m86369a(randomAccessFile);
                                    C24532z.m86369a((Closeable) bufferedReader);
                                    if (file != null) {
                                    }
                                    return arrayList;
                                } catch (Throwable th) {
                                    th = th;
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException e3) {
                                            AbstractC24090b.m83713a(e3);
                                        }
                                    }
                                    C24532z.m86369a(randomAccessFile);
                                    C24532z.m86369a((Closeable) bufferedReader);
                                    if (file == null) {
                                        throw th;
                                    }
                                    file.delete();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileLock = fileLockLock;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                C24532z.m86369a(randomAccessFile);
                                C24532z.m86369a((Closeable) bufferedReader);
                                if (file == null) {
                                }
                            }
                        }
                        if (fileLockLock != null && fileLockLock.isValid()) {
                            try {
                                fileLockLock.release();
                            } catch (IOException e4) {
                                AbstractC24090b.m83713a(e4);
                            }
                        }
                        C24532z.m86369a(randomAccessFile);
                        C24532z.m86369a((Closeable) bufferedReader);
                    } catch (Exception e5) {
                        e = e5;
                        bufferedReader = 0;
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader = 0;
                    }
                } catch (Exception e6) {
                    e = e6;
                    bufferedReader = 0;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = 0;
                }
            } catch (Exception e7) {
                e = e7;
                randomAccessFile = null;
                bufferedReader = randomAccessFile;
                AbstractC24090b.m83713a(e);
                if (fileLock != null) {
                    fileLock.release();
                }
                C24532z.m86369a(randomAccessFile);
                C24532z.m86369a((Closeable) bufferedReader);
                if (file != null) {
                    file.delete();
                }
                return arrayList;
            } catch (Throwable th5) {
                th = th5;
                randomAccessFile = null;
                bufferedReader = randomAccessFile;
                if (fileLock != null) {
                }
                C24532z.m86369a(randomAccessFile);
                C24532z.m86369a((Closeable) bufferedReader);
                if (file == null) {
                }
            }
        } catch (Exception e8) {
            e = e8;
            file = null;
            randomAccessFile = null;
        } catch (Throwable th6) {
            th = th6;
            file = null;
            randomAccessFile = null;
        }
        file.delete();
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m83770a(String str, HashMap<String, String> map) throws Throwable {
        BufferedWriter bufferedWriter;
        Throwable th;
        Exception e;
        if (TextUtils.isEmpty(str) || map == null || map.size() == 0) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            bufferedWriter = new BufferedWriter(new FileWriter(file));
            try {
                try {
                    for (String str2 : map.keySet()) {
                        bufferedWriter.write(str2 + "%%%" + map.get(str2));
                        bufferedWriter.newLine();
                    }
                } catch (Exception e2) {
                    e = e2;
                    AbstractC24090b.m83713a(e);
                }
            } catch (Throwable th2) {
                th = th2;
                C24532z.m86369a(bufferedWriter);
                throw th;
            }
        } catch (Exception e3) {
            bufferedWriter = null;
            e = e3;
        } catch (Throwable th3) {
            bufferedWriter = null;
            th = th3;
            C24532z.m86369a(bufferedWriter);
            throw th;
        }
        C24532z.m86369a(bufferedWriter);
    }

    /* JADX INFO: renamed from: a */
    public static void m83771a(String str, C24091a[] c24091aArr) {
        RandomAccessFile randomAccessFile;
        if (c24091aArr == null || c24091aArr.length <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        FileLock fileLockLock = null;
        try {
            File file = new File(str + ".lock");
            C24532z.m86374a(file);
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (Throwable unused) {
            randomAccessFile = null;
        }
        try {
            fileLockLock = randomAccessFile.getChannel().lock();
            HashMap<String, String> mapM83768a = m83768a(str);
            for (C24091a c24091a : c24091aArr) {
                if (c24091a != null) {
                    String strM83767a = m83767a((PerfClientReport) c24091a);
                    long j = ((PerfClientReport) c24091a).perfCounts;
                    long j2 = ((PerfClientReport) c24091a).perfLatencies;
                    if (!TextUtils.isEmpty(strM83767a) && j > 0 && j2 >= 0) {
                        m83772a(mapM83768a, strM83767a, j, j2);
                    }
                }
            }
            m83770a(str, mapM83768a);
            if (fileLockLock != null && fileLockLock.isValid()) {
                try {
                    fileLockLock.release();
                } catch (IOException e) {
                    e = e;
                    AbstractC24090b.m83713a(e);
                }
            }
        } catch (Throwable unused2) {
            try {
                AbstractC24090b.m83717c("failed to write perf to file ");
                if (fileLockLock != null && fileLockLock.isValid()) {
                    try {
                        fileLockLock.release();
                    } catch (IOException e2) {
                        e = e2;
                        AbstractC24090b.m83713a(e);
                    }
                }
                C24532z.m86369a(randomAccessFile);
            } catch (Throwable th) {
                if (fileLockLock != null && fileLockLock.isValid()) {
                    try {
                        fileLockLock.release();
                    } catch (IOException e3) {
                        AbstractC24090b.m83713a(e3);
                    }
                }
                C24532z.m86369a(randomAccessFile);
                throw th;
            }
        }
        C24532z.m86369a(randomAccessFile);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m83772a(HashMap<String, String> map, String str, long j, long j2) {
        long[] jArrM83773a;
        StringBuilder sb;
        String str2 = map.get(str);
        if (!TextUtils.isEmpty(str2) && (jArrM83773a = m83773a(str2)) != null) {
            long j3 = jArrM83773a[0];
            if (j3 > 0) {
                long j4 = jArrM83773a[1];
                if (j4 < 0) {
                    sb = new StringBuilder();
                } else {
                    j += j3;
                    j2 += j4;
                    sb = new StringBuilder();
                }
            }
        }
        sb.append(j);
        sb.append("#");
        sb.append(j2);
        map.put(str, sb.toString());
    }

    /* JADX INFO: renamed from: a */
    public static long[] m83773a(String str) {
        long[] jArr = new long[2];
        try {
            String[] strArrSplit = str.split("#");
            if (strArrSplit.length >= 2) {
                jArr[0] = Long.parseLong(strArrSplit[0].trim());
                jArr[1] = Long.parseLong(strArrSplit[1].trim());
            }
            return jArr;
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m83774a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split("#");
    }
}
